package net.litetex.oie.metric.provider.builtin.events;

import io.opentelemetry.api.metrics.LongCounter;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.server.MinecraftServer;


public class EntityEventUnloadSampler extends EntityEventSampler
{
	public EntityEventUnloadSampler()
	{
		super("event_entity_unload");
	}
	
	@Override
	protected void register(final LongCounter metric, final MinecraftServer server)
	{
		ServerEntityEvents.ENTITY_UNLOAD.register((entity, level) ->
			metric.add(
				1,
				this.createAttributes(entity, level)));
	}
}
