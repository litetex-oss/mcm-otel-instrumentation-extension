package net.litetex.oie.metric.provider.builtin.events;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.LongCounter;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.EventLongCounterMetricSampler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.FullChunkStatus;


public class ChunkEventStatusChangeSampler extends EventLongCounterMetricSampler
{
	private static final AttributeKey<String> ATTR_OLD = AttributeKey.stringKey("old");
	private static final AttributeKey<String> ATTR_NEW = AttributeKey.stringKey("new");
	private static final AttributeKey<Long> ATTR_NEW_TICKET_LEVEL = AttributeKey.longKey("new_ticket_level");
	private static final AttributeKey<Boolean> ATTR_TICKET_LEVEL_DECREASE =
		AttributeKey.booleanKey("ticket_level_decrease");
	
	protected ChunkEventStatusChangeSampler()
	{
		super("event_chunk_full_chunk_status_change");
	}
	
	@Override
	protected void register(final LongCounter metric, final MinecraftServer server)
	{
		ServerChunkEvents.FULL_CHUNK_STATUS_CHANGE.register(
			(level, _, oldChunkStatus, newChunkStatus) -> {
				metric.add(
					1,
					Attributes.of(
						CommonAttributeKeys.WORLD,
						this.oie().formatWorldName(level),
						ATTR_OLD,
						toName(oldChunkStatus),
						ATTR_NEW,
						toName(newChunkStatus),
						ATTR_NEW_TICKET_LEVEL,
						toTicketLevel(newChunkStatus),
						ATTR_TICKET_LEVEL_DECREASE,
						newChunkStatus.isOrAfter(oldChunkStatus)
					));
			});
	}
	
	@SuppressWarnings("checkstyle:MagicNumber")
	private static long toTicketLevel(final FullChunkStatus fullChunkStatus)
	{
		return switch(fullChunkStatus)
		{
			case ENTITY_TICKING -> 31;
			case BLOCK_TICKING -> 32;
			case FULL -> 33;
			case INACCESSIBLE -> 34;
		};
	}
	
	private static String toName(final FullChunkStatus fullChunkStatus)
	{
		return switch(fullChunkStatus)
		{
			case ENTITY_TICKING -> "ENTITY_TICKING";
			case BLOCK_TICKING -> "LAZY";
			case FULL -> "BORDER";
			case INACCESSIBLE -> "INACCESSIBLE";
		};
	}
}
