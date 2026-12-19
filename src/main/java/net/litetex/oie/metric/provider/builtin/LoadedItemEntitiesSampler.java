package net.litetex.oie.metric.provider.builtin;

import java.util.Map;
import java.util.stream.Collectors;

import io.opentelemetry.api.common.Attributes;
import net.litetex.oie.metric.CommonAttributeKeys;
import net.litetex.oie.metric.measurement.TypedObservableLongMeasurement;
import net.litetex.oie.metric.provider.CachedMetricSampler;
import net.litetex.oie.metric.provider.PausableNullSettingMetricSampler;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.entity.EntityTypeTest;


public class LoadedItemEntitiesSampler extends PausableNullSettingMetricSampler<Long, TypedObservableLongMeasurement>
{
	public LoadedItemEntitiesSampler()
	{
		super("loaded_item_entities", CachedMetricSampler::typedLongGauge, 0L);
	}
	
	@Override
	protected Map<Attributes, Long> getSamples()
	{
		return this.server.levels.values()
			.stream()
			.flatMap(world -> {
				final String formattedWorldName = this.oie().formatWorldName(world);
				
				return world.getEntities(EntityTypeTest.forClass(ItemEntity.class), _ -> true)
					.stream()
					.collect(Collectors.groupingBy(
						itemEntity -> itemEntity.getItem().typeHolder().unwrapKey(),
						Collectors.counting()))
					.entrySet()
					.stream()
					.filter(e -> e.getKey().isPresent())
					.map(e -> Map.entry(
						Attributes.builder()
							.put(CommonAttributeKeys.WORLD, formattedWorldName)
							.put("type", this.oie().formatIdentifier(e.getKey().get().identifier()))
							.build(),
						e.getValue()
					));
			})
			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}
}
