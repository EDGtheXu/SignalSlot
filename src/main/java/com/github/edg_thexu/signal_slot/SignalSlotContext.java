package com.github.edg_thexu.signal_slot;

import com.github.edg_thexu.signal_slot.signals.SignalKey;
import com.github.edg_thexu.signal_slot.signals.SignalKeyBiConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyTriConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKey;
import com.github.edg_thexu.signal_slot.slots.SlotKeyBiConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyTriConsumer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

/**
 * 链接上下文，存储信号对象的连接
 */
public class SignalSlotContext {

    Map<SignalKey, Set<Connect>> connectMap;

    SignalSlotContext() {
        this.connectMap = new HashMap<>();
    }

    void connect(SignalKey signal, Object slotObject, SlotKey slotKey) {
        Connect connect = new Connect(slotObject, slotKey);
        Set<Connect> connects = connectMap.getOrDefault(signal, new HashSet<>());
        connectMap.put(signal, connects);
        connects.add(connect);
    }

    void disConnect(SignalKey signal, Object slotObject, SlotKey slotKey) {
        Set<Connect> connects = connectMap.get(signal);
        connects.removeIf(connect -> connect.slotObject() == slotObject && connect.slotKey().equals(slotKey));
    }

     <T> void emit(SignalKeyConsumer<T> signal, T data) {
         Set<Connect> connects = connectMap.getOrDefault(signal, new HashSet<>());
         for (Connect connect : connects) {
             Object slotObj = connect.slotObject();
             var slotFunc = (BiConsumer<Object, T>) connect.slotKey().getConsumer();
             slotFunc.accept(slotObj, data);
         }
    }
    <T1, T2> void emit(SignalKeyBiConsumer<T1, T2> signal, T1 data1, T2 data2) {
        Set<Connect> connects = connectMap.getOrDefault(signal, new HashSet<>());
        for (Connect connect : connects) {
            Object slotObj = connect.slotObject();
            var slotFunc = (SlotKeyBiConsumer.TriConsumer<Object, T1, T2>) connect.slotKey().getConsumer();
            slotFunc.accept(slotObj, data1, data2);
        }
    }
    <T1, T2, T3> void emit(SignalKeyTriConsumer<T1, T2, T3> signal, T1 data1, T2 data2, T3 data3) {
        Set<Connect> connects = connectMap.getOrDefault(signal, new HashSet<>());
        for (Connect connect : connects) {
            Object slotObj = connect.slotObject();
            var slotFunc = (SlotKeyTriConsumer.QuaConsumer<Object, T1, T2, T3>) connect.slotKey().getConsumer();
            slotFunc.accept(slotObj, data1, data2, data3);
        }
    }

    private record Connect(Object slotObject, SlotKey slotKey) {
    }
}
