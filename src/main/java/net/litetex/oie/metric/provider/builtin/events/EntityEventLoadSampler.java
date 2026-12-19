package net.litetex.oie.metric.provider.builtin.events;

import io.opentelemetry.api.metrics.LongCounter;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.server.MinecraftServer;


public class EntityEventLoadSampler extends EntityEventSampler
{
	public EntityEventLoadSampler()
	{
		super("event_entity_load");
	}
	
	@Override
	protected void register(final LongCounter metric, final MinecraftServer server)
	{
		ServerEntityEvents.ENTITY_LOAD.register((entity, level) ->
			metric.add(
				1,
				this.createAttributes(entity, level)));
	}
}
