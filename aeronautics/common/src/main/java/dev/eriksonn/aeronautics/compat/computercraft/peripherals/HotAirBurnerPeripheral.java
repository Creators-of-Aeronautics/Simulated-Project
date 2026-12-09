package dev.eriksonn.aeronautics.compat.computercraft.peripherals;

import dan200.computercraft.api.lua.LuaFunction;
import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerBlockEntity;
import dev.simulated_team.simulated.compat.computercraft.peripherals.SimPeripheral;

public class HotAirBurnerPeripheral extends SimPeripheral<HotAirBurnerBlockEntity> {
    public HotAirBurnerPeripheral(final HotAirBurnerBlockEntity blockEntity) {
        super(blockEntity);
    }

    @Override
    public String getType() {
        return "hot_air_burner";
    }

    @LuaFunction
    public int getMaxOutput() {
        return this.blockEntity.hotAirAmountBehaviour.getValue();
    }

    @LuaFunction
    public void setMaxOutput(final int maxOutput) {
        this.blockEntity.hotAirAmountBehaviour.setValue(maxOutput);
    }
}
