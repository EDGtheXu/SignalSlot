package com.github.edg_thexu.signal_slot.slots;

import java.util.Objects;

/**
 * Java中方法引用不是同一个对象，因此需要id从hashmap查询
 */
public class SlotKey {
    final String name;
    Object consumer;

    public SlotKey(String name, Object consumer) {
        this.name = name;
        this.consumer = consumer;
    }

    public Object getConsumer(){
        return consumer;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SlotKey other)) return false;
        return Objects.equals(name, other.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }


}