package dev.eriksonn.aeronautics.compat.computercraft.peripherals;

import dan200.computercraft.api.lua.LuaFunction;
import dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent.SteamVentBlockEntity;
import dev.simulated_team.simulated.compat.computercraft.peripherals.SimPeripheral;

public class SteamVentPeripheral extends SimPeripheral<SteamVentBlockEntity> {
    public SteamVentPeripheral(SteamVentBlockEntity blockEntity) {
        super(blockEntity);
    }

    @Override
    public String getType() {
        return "steam_vent";
    }

    @LuaFunction
    public int getMaxOutput() {
        return this.blockEntity.steamAmountBehaviour.getValue();
    }

    @LuaFunction
    public void setMaxOutput(final int maxOutput) {
        this.blockEntity.steamAmountBehaviour.setValue(maxOutput);
    }
}
