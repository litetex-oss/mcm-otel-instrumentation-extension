package net.litetex.oie.metric.provider.builtin.events;

import java.util.Map;

import io.opentelemetry.api.common.Attributes;
import net.litetex.oie.external.org.springframework.util.ConcurrentReferenceHashMap;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.provider.EventLongCounterMetricSampler;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;


public abstract class EntityEventSampler extends EventLongCounterMetricSampler
{
	private static final Map<EntityType<?>, Identifier> CACHED_ENTITY_TYPE_IDS =
		new ConcurrentReferenceHashMap<>(16, ConcurrentReferenceHashMap.ReferenceType.WEAK);
	
	public EntityEventSampler(final String name)
	{
		super(name);
	}
	
	protected Attributes createAttributes(final Entity entity, final ServerLevel level)
	{
		return Attributes.of(
			CommonAttributeKeys.WORLD,
			this.oie().formatWorldName(level),
			CommonAttributeKeys.TYPE,
			this.oie().formatIdentifier(
				CACHED_ENTITY_TYPE_IDS.computeIfAbsent(
					entity.getType(),
					BuiltInRegistries.ENTITY_TYPE::getKey))
		);
	}
}
