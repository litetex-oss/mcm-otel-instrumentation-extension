package net.litetex.oie.metric.provider.builtin.events;

import java.util.stream.Stream;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.LongCounter;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.EventLongCounterMetricSampler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;


public class ChunkEventLoadSampler extends EventLongCounterMetricSampler
{
	private static final AttributeKey<Boolean> ATTR_GENERATED = AttributeKey.booleanKey("generated");
	
	public ChunkEventLoadSampler()
	{
		super("event_chunk_load");
	}
	
	@Override
	protected void register(final LongCounter metric, final MinecraftServer server)
	{
		server.getAllLevels().forEach(level ->
			Stream.of(true, false).forEach(generated ->
				metric.add(0, this.createAttributes(level, generated))
			));
		
		ServerChunkEvents.CHUNK_LOAD.register((level, _, generated) ->
			metric.add(
				1,
				this.createAttributes(level, generated)));
	}
	
	private Attributes createAttributes(final ServerLevel level, final boolean generated)
	{
		return Attributes.of(
			CommonAttributeKeys.WORLD,
			this.oie().formatWorldName(level),
			ATTR_GENERATED,
			generated
		);
	}
}
