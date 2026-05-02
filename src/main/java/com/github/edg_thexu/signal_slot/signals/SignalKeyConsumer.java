package com.github.edg_thexu.signal_slot.signals;

/**
 * @param <T> 方便做类型推导
 */
public class SignalKeyConsumer<T> extends SignalKey {
    public SignalKeyConsumer(String name) {
        super(name);
    }
}