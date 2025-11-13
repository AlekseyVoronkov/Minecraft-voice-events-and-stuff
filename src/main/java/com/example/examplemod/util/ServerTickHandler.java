package com.example.examplemod.util;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Mod.EventBusSubscriber
public class ServerTickHandler {

    private static final List<RepeatingTask> PENDING_TASKS = new CopyOnWriteArrayList<>();

    public static void scheduleTask(int interval, int duration, Runnable task) {
        PENDING_TASKS.add(new RepeatingTask(interval, duration, task));
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            for (RepeatingTask task : PENDING_TASKS) {
                task.tick();
            }

            PENDING_TASKS.removeIf(RepeatingTask::isFinished);
        }
    }
}