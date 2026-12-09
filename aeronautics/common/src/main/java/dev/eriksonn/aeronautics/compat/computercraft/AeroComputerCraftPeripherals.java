package dev.eriksonn.aeronautics.compat.computercraft;

import dev.eriksonn.aeronautics.compat.computercraft.peripherals.HotAirBurnerPeripheral;
import dev.eriksonn.aeronautics.compat.computercraft.peripherals.SteamVentPeripheral;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.simulated_team.simulated.service.ServiceUtil;
import dev.simulated_team.simulated.service.SimModCompatibilityService;
import dev.simulated_team.simulated.service.compat.SimPeripheralService;

public class AeroComputerCraftPeripherals implements SimModCompatibilityService {
    @Override
    public void init() {
        final SimPeripheralService service = ServiceUtil.load(SimPeripheralService.class);

        service.addPeripheral(AeroBlockEntityTypes.HOT_AIR_BURNER, HotAirBurnerPeripheral::new);
        service.addPeripheral(AeroBlockEntityTypes.STEAM_VENT, SteamVentPeripheral::new);
    }

    @Override
    public String getModId() {
        return "computercraft";
    }
}
