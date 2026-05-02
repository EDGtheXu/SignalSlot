import com.github.edg_thexu.signal_slot.SignalSlotUtil;
import com.github.edg_thexu.signal_slot.slots.SlotKeyConsumer;

public class SlotObj {

    public static SlotKeyConsumer<SlotObj, Integer> SLOT_ONE = SignalSlotUtil.createSlotConsumer("one", SlotObj::slot1);
    public static SlotKeyConsumer<SlotObj, Integer> SLOT_TWO = SignalSlotUtil.createSlotConsumer("two", SlotObj::slot2);

    public void slot1(int a){
        System.out.println("Slot: " + a);
    }
    public void slot2(int a){
        System.out.println("Slot2: " + a);
    }

}
