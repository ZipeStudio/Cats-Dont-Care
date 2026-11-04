package me.zipestudio.cdc.entrypoint;

//? if fabric {

import me.zipestudio.cdc.CatsDontCare;
import net.fabricmc.api.ModInitializer;

public class CommonEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		CatsDontCare.onInitialize();
	}
}

//?} elif neoforge {

/*import me.zipestudio.cdc.CatsDontCare;
import net.neoforged.fml.common.Mod;

@Mod(CatsDontCare.MOD_ID)
public class CommonEntrypoint {

	public CommonEntrypoint() {
		CatsDontCare.onInitialize();
	}

}

*///?} elif forge {

/*import me.zipestudio.cdc.CatsDontCare;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;

@Mod(CatsDontCare.MOD_ID)
public class CommonEntrypoint {

	public CommonEntrypoint() {
		CatsDontCare.onInitialize();
		DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientEntrypoint::onInitializeClient);
	}

}

*///?}
