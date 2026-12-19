package net.litetex.oie.metric.provider.builtin.events;

import java.util.Set;

import net.fabricmc.loader.api.FabricLoader;
import net.litetex.oie.OIE;
import net.litetex.oie.metric.provider.MetricSampler;
import net.litetex.oie.metric.provider.SamplerProvider;
import net.minecraft.server.MinecraftServer;


public class BuiltinEventSamplerProvider implements SamplerProvider
{
	@Override
	public boolean applicable(final MinecraftServer server)
	{
		return FabricLoader.getInstance().isModLoaded("fabric-api")
			&& OIE.instance().config().metrics().enableEventSamplers();
	}
	
	@Override
	public Set<MetricSampler> createSamplers()
	{
		return Set.of(
			new ChunkEventStatusChangeSampler(),
			new ChunkEventLoadSampler(),
			new ChunkEventUnloadSampler(),
			new EntityEventLoadSampler(),
			new EntityEventUnloadSampler()
		);
	}
}
