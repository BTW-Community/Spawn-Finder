package net.dravigen.spawn_finder.mixin;

import com.prupe.mcpatcher.mal.biome.BiomeAPI;
import net.dravigen.spawn_finder.config.ConfigUtils;
import net.minecraft.src.BiomeGenBase;
import net.minecraft.src.Block;
import net.minecraft.src.World;
import net.minecraft.src.WorldProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.dravigen.spawn_finder.SpawnFinderAddon.allBiomesName;
import static net.dravigen.spawn_finder.SpawnFinderAddon.onlyBiome;

@Mixin(WorldProvider.class)
public class WorldProviderMixin {
	@Shadow
	public World worldObj;
	
	
	@Inject(method = "canCoordinateBeSpawn", at = @At("RETURN"), cancellable = true)
	private void canSpawnHereFromList(int par1, int par2, CallbackInfoReturnable<Boolean> cir) {
		if (!allBiomesName.contains(onlyBiome) || ConfigUtils.getBoolean(ConfigUtils.disableCustomSpawnKey)) return;
		
		int id = this.worldObj.getFirstUncoveredBlock(par1, par2);
		
		BiomeGenBase biome = BiomeAPI.findBiomeByName(onlyBiome);
		
		cir.setReturnValue(id == Block.grass.blockID ||
								   (id == Block.waterStill.blockID &&
										   (biome == BiomeGenBase.ocean || biome == BiomeGenBase.river) ||
										   id == Block.ice.blockID &&
												   (biome == BiomeGenBase.frozenRiver ||
														   biome == BiomeGenBase.frozenOcean)) ||
								   (id == Block.sand.blockID &&
										   (biome == BiomeGenBase.desert || biome == BiomeGenBase.beach)));
	}
}
