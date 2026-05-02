package com.github.edg_thexu.signal_slot;

import com.github.edg_thexu.signal_slot.signals.SignalKeyBiConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyConsumer;
import com.github.edg_thexu.signal_slot.signals.SignalKeyTriConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyBiConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyConsumer;
import com.github.edg_thexu.signal_slot.slots.SlotKeyTriConsumer;

/**
 * 信号对象，需要连接其他槽的对象实现这个接口，可以方便地使用信号槽
 */
public interface ISignal {

    SignalSlotContext getConnectContext();

    default <O, T> void connect(SignalKeyConsumer<T> signal, Object slotObject, SlotKeyConsumer<O, T> slotKey){
        getConnectContext().connect(signal, slotObject, slotKey);
    }
    default <O, T1, T2> void connect(SignalKeyBiConsumer<T1, T2> signal, Object slotObject, SlotKeyBiConsumer<O, T1, T2> slotKey){
        getConnectContext().connect(signal, slotObject, slotKey);
    }
    default <O, T1, T2, T3> void connect(SignalKeyTriConsumer<T1, T2, T3> signal, Object slotObject, SlotKeyTriConsumer<O, T1, T2, T3> slotKey){
        getConnectContext().connect(signal, slotObject, slotKey);
    }


    default <T> void emit(SignalKeyConsumer<T> signal, T data) {
        getConnectContext().emit(signal, data);
    }
    default <T1, T2> void emit(SignalKeyBiConsumer<T1, T2> signal, T1 data1, T2 data2) {
        getConnectContext().emit(signal, data1, data2);
    }
    default <T1, T2, T3> void emit(SignalKeyTriConsumer<T1, T2, T3> signal, T1 data1, T2 data2, T3 data3) {
        getConnectContext().emit(signal, data1, data2, data3);
    }


    default <O, T> void disConnect(SignalKeyConsumer<T> signal, Object slotObject, SlotKeyConsumer<O, T> slotKey){
        getConnectContext().disConnect(signal, slotObject, slotKey);
    }
    default <O, T1, T2> void disConnect(SignalKeyBiConsumer<T1, T2> signal, Object slotObject, SlotKeyBiConsumer<O, T1, T2> slotKey){
        getConnectContext().disConnect(signal, slotObject, slotKey);
    }
    default <O, T1, T2, T3> void disConnect(SignalKeyTriConsumer<T1, T2, T3> signal, Object slotObject, SlotKeyTriConsumer<O, T1, T2, T3> slotKey){
        getConnectContext().disConnect(signal, slotObject, slotKey);
    }



    static <O, T> void connect(ISignal signalObj, SignalKeyConsumer<T> signal, Object slotObject, SlotKeyConsumer<O, T> slotKey) {
        signalObj.connect(signal, slotObject, slotKey);
    }
    static <O, T1, T2> void connect(ISignal signalObj, SignalKeyBiConsumer<T1, T2> signal, Object slotObject, SlotKeyBiConsumer<O, T1, T2> slotKey) {
        signalObj.connect(signal, slotObject, slotKey);
    }
    static <O, T1, T2, T3> void connect(ISignal signalObj, SignalKeyTriConsumer<T1, T2, T3> signal, Object slotObject, SlotKeyTriConsumer<O, T1, T2, T3> slotKey) {
        signalObj.connect(signal, slotObject, slotKey);
    }
}

