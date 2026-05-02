import com.github.edg_thexu.signal_slot.ISignal;

public class Main {
    public static void main(String[] args) {

        SignalObj signalObj = new SignalObj();

        SlotObj slotObj = new SlotObj();
        SlotObj slotObj2 = new SlotObj();

        signalObj.connect(SignalObj.SIGNAL_ONE, slotObj, SlotObj.SLOT_ONE);
        // or
        ISignal.connect(signalObj, SignalObj.SIGNAL_ONE, slotObj2, SlotObj.SLOT_TWO);

        signalObj.emit(SignalObj.SIGNAL_ONE, 1);

        signalObj.disConnect(SignalObj.SIGNAL_ONE, slotObj, SlotObj.SLOT_ONE);

        signalObj.emit(SignalObj.SIGNAL_ONE, 2);

    }
}