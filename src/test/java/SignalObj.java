import com.github.edg_thexu.signal_slot.ISignal;
import com.github.edg_thexu.signal_slot.SignalSlotContext;
import com.github.edg_thexu.signal_slot.SignalSlotUtil;
import com.github.edg_thexu.signal_slot.signals.SignalKeyConsumer;

public class SignalObj implements ISignal {

    public static SignalKeyConsumer<Integer> SIGNAL_ONE = SignalSlotUtil.createSignalConsumer("one");

    SignalSlotContext ctx = SignalSlotUtil.create();

    public SignalObj() {

    }

    @Override
    public SignalSlotContext getConnectContext() {
        return ctx;
    }
}
