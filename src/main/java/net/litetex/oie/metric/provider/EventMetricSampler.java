package net.litetex.oie.metric.provider;

import java.util.function.BiFunction;

import io.opentelemetry.api.metrics.Meter;
import net.minecraft.server.MinecraftServer;


public abstract class EventMetricSampler<METRIC_TYPE> extends BaseMetricSampler
{
	protected final BiFunction<Meter, String, METRIC_TYPE> metricCreator;
	
	protected EventMetricSampler(final String name, final BiFunction<Meter, String, METRIC_TYPE> metricCreator)
	{
		super(name);
		this.metricCreator = metricCreator;
	}
	
	@Override
	public void register(final Meter meter, final MinecraftServer server)
	{
		this.register(this.metricCreator.apply(meter, this.name()), server);
	}
	
	protected abstract void register(final METRIC_TYPE metric, final MinecraftServer server);
	
	@Override
	public void close()
	{
		// Nothing to do
	}
}
