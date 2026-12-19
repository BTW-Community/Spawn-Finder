package net.dravigen.spawn_finder.mixin;

/*
@Mixin(MapGenStronghold.class)
public abstract class MapGenStrongholdMixin extends MapGenStructure {
	
	@Redirect(method = "canSpawnStructureAtCoords", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/WorldChunkManager;findBiomePosition(IIILjava/util/List;Ljava/util/Random;)Lnet/minecraft/src/ChunkPosition;"))
	private ChunkPosition spawnAroundCustomSpawn(WorldChunkManager instance, int x, int z, int range, List list,
			Random rand) {
		if (customSpawnCoord != null && !ConfigUtils.getBoolean(ConfigUtils.disableCustomSpawnKey)) {
			return instance.findBiomePosition(x + customSpawnCoord.x, z + customSpawnCoord.z, range, list, rand);
		}
		else {
			return instance.findBiomePosition(x, z, range, list, rand);
		}
	}
}*/
