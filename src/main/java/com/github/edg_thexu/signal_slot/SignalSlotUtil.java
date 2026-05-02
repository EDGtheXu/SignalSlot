package com.github.edg_thexu.signal_slot;

import com.github.edg_thexu.signal_slot.signals.SignalKeyBiConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyTriConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyBiConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyTriConsumer;

import java.util.function.BiConsumer;

public class SignalSlotUtil {

    public static <T> SignalKeyConsumer<T> createSignalConsumer(String name) {
        return new SignalKeyConsumer<>(name);
    }
    public static <T1, T2> SignalKeyBiConsumer<T1, T2> createSignalBiConsumer(String name) {
        return new SignalKeyBiConsumer<>(name);
    }
    public static <T1, T2, T3> SignalKeyTriConsumer<T1, T2, T3> createSignalTriConsumer(String name) {
        return new SignalKeyTriConsumer<>(name);
    }


    public static <O, T> SlotKeyConsumer<O, T> createSlotConsumer(String name, BiConsumer<O, T> consumer) {
        return new SlotKeyConsumer<>(name, consumer);
    }
    public static <O, T1, T2> SlotKeyBiConsumer<O, T1, T2> createSlotBiConsumer(String name, SlotKeyBiConsumer.TriConsumer<O, T1, T2> consumer) {
        return new SlotKeyBiConsumer<>(name, consumer);
    }
    public static <O, T1, T2, T3> SlotKeyTriConsumer<O, T1, T2, T3> createSlotTriConsumer(String name, SlotKeyTriConsumer.QuaConsumer<O, T1, T2, T3> consumer) {
        return new SlotKeyTriConsumer<>(name, consumer);
    }


    public static SignalSlotContext create() {
        return new SignalSlotContext();
    }
}
