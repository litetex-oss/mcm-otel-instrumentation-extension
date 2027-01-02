package net.litetex.oie.metric.provider.builtin.events;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.LongCounter;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.EventLongCounterMetricSampler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;


public class ChunkEventUnloadSampler extends EventLongCounterMetricSampler
{
	public ChunkEventUnloadSampler()
	{
		super("event_chunk_unload");
	}
	
	@Override
	protected void register(final LongCounter metric, final MinecraftServer server)
	{
		server.getAllLevels().forEach(level -> metric.add(0, this.createAttributes(level)));
		
		ServerChunkEvents.CHUNK_UNLOAD.register((level, _) ->
			metric.add(
				1,
				this.createAttributes(level)));
	}
	
	private Attributes createAttributes(final ServerLevel level)
	{
		return Attributes.of(
			CommonAttributeKeys.WORLD,
			this.oie().formatWorldName(level)
		);
	}
}
