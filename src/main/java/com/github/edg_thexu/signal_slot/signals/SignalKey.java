package com.github.edg_thexu.signal_slot.signals;

import java.util.Objects;
/**
 * Java中方法引用不是同一个对象，因此需要id从hashmap查询
 */
public class SignalKey {
    final String name;

    public SignalKey(String name) {
        this.name = name;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SignalKey other)) return false;
        return Objects.equals(name, other.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

}