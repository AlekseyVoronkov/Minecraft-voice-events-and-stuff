package com.example.examplemod;

import com.example.examplemod.network.AnnounceTriggerSwapPacket;
import com.example.examplemod.network.PacketHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import org.vosk.Model;
import org.vosk.Recognizer;
import javax.sound.sampled.*;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.file.Path;
import java.util.Random;

public class VoiceListener {
    private static volatile boolean running = false;
    private static Thread listenerThread;
    private static String trigger = "а";
    private static String[] triggerLetters = {"а", "у", "и", "о", "е"};
    private static int triggerCount = 0;
    private static int triggerSwapCount = 5;
    static Random random = new Random();
    public static void init() {
        if (running) {
            ExampleMod.LOGGER.info("VoiceListener.init() called, but already running. Skipping.");
            return;
        }

        ExampleMod.LOGGER.info("--- Starting Voice Listener Initialization ---");

        Path configPath = Minecraft.getInstance().gameDirectory.toPath().resolve("config");
        File modelDir = configPath.resolve("vosk-model").toFile();

        ExampleMod.LOGGER.info("Checking for Vosk model at absolute path: " + modelDir.getAbsolutePath());

        if (modelDir.exists() && modelDir.isDirectory()) {
            ExampleMod.LOGGER.info("SUCCESS: Model directory found!");
        } else {
            ExampleMod.LOGGER.error("FATAL: Model directory NOT found. Initialization aborted.");
            ExampleMod.LOGGER.error("Reason -> Exists: " + modelDir.exists() + " | Is Directory: " + modelDir.isDirectory());
            Minecraft.getInstance().tell( () -> sendErrorToChat("Vosk model NOT found! Check logs for details.") );
            return;
        }

        running = true;
        listenerThread = new Thread(() -> {
            try {
                ExampleMod.LOGGER.info("Attempting to load Vosk model...");
                Model model = new Model(modelDir.getPath());
                ExampleMod.LOGGER.info("Vosk model loaded successfully.");

                Recognizer recognizer = new Recognizer(model, 16000);

                AudioFormat format = new AudioFormat(16000, 16, 1, true, false);
                TargetDataLine microphone = (TargetDataLine) AudioSystem.getLine(
                        new DataLine.Info(TargetDataLine.class, format));
                microphone.open(format);
                microphone.start();

                byte[] buffer = new byte[4096];
                sendToChat("Voice model active");
                ExampleMod.LOGGER.info("Microphone listener started successfully.");

                while (running) {
                    int bytesRead = microphone.read(buffer, 0, buffer.length);

                    if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                        String rawJsonResult = recognizer.getResult();
                        ExampleMod.LOGGER.info("Current result: " + rawJsonResult);

                        String rawText = parseJsonText(rawJsonResult);

                        if (!rawText.isEmpty()) {
                            String fixedText = detectAndFixEncoding(rawText);
                            ExampleMod.LOGGER.info("Fixed text: " + fixedText);

                            if (fixedText.contains(trigger)) {
                                String playerName = Minecraft.getInstance().player != null ? Minecraft.getInstance().player.getName().toString() : "";
                                handleTrigger(playerName, fixedText);
                            }
                        }
                    }

                    try { Thread.sleep(10);} catch (InterruptedException e) { break; }
                }
                microphone.close();
            } catch (Exception e) {
                ExampleMod.LOGGER.error("FATAL ERROR in VoiceListener thread:", e);
                sendErrorToChat("Voice module crashed! Reason: " + e.getMessage());
            }
        });
        listenerThread.start();
    }

    public static void stop() {
        running = false;
        if (listenerThread != null) {
            listenerThread.interrupt();
        }
    }

    public static void sendToChat(String message) {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.displayClientMessage(Component.literal(message), false);
        }
    }

    private static void handleTrigger(String playerName, String result) {
        if (triggerCount >= triggerSwapCount) {
            triggerSwapCount = random.nextInt(3, 10);
            triggerCount = 0;
            trigger = triggerLetters[random.nextInt(0, triggerLetters.length)];

            PacketHandler.CHANNEL.send(new AnnounceTriggerSwapPacket(playerName),
                    net.minecraftforge.network.PacketDistributor.ALL.noArg());

            sendToChat("АХАХАХА НОВЫЙ ТРИгЕР");
            ExampleMod.LOGGER.info("Trigger was swaped");
        } else {
            var messageBuilder = Component.literal("");
            messageBuilder.append(playerName + " said: ");

            String[] parts = result.split(java.util.regex.Pattern.quote(trigger));

            Style redStyle = Style.EMPTY.withColor(ChatFormatting.RED);

            for (int i = 0; i < parts.length; i++) {
                messageBuilder.append(parts[i]);
                if (i < parts.length - 1) {
                    messageBuilder.append(Component.literal(trigger).setStyle(redStyle));
                }
            }

            if (Minecraft.getInstance().player != null) {
                Minecraft.getInstance().player.displayClientMessage(messageBuilder, false);
            }

            Minecraft.getInstance().execute(CustomVoiceEvent::RandomVoiceEvent);
            ++triggerCount;
            ExampleMod.LOGGER.info("Trigger detected");
        }
        ExampleMod.LOGGER.info("Said: " + result);
    }
    private static String detectAndFixEncoding(String rawText) {
        if (rawText.contains("Ð")) {
            try {
                byte[] bytes = rawText.getBytes("ISO-8859-1");
                return new String(bytes, "windows-1251");
            } catch (UnsupportedEncodingException e) {
                return rawText;
            }
        } else {
            return rawText;
        }
    }
    public static void sendErrorToChat(String message) {
        if (Minecraft.getInstance().player != null) {
            Component text = Component.literal(message)
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF5555)));
            Minecraft.getInstance().player.displayClientMessage(text, false);
        }
    }

    private static String parseJsonText(String json) {
        String key = "\"text\"";
        int keyIndex = json.indexOf(key);
        if (keyIndex == -1) return "";
        int startIndex = json.indexOf("\"", keyIndex + key.length() + 1);
        if (startIndex == -1) return "";
        int endIndex = json.indexOf("\"", startIndex + 1);
        if (endIndex == -1) return "";
        return json.substring(startIndex + 1, endIndex);
    }
    public static String getTrigger() {
        return trigger;
    }
}