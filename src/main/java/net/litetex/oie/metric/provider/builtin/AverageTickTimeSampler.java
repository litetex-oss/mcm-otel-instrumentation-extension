package net.litetex.oie.metric.provider.builtin;

import io.opentelemetry.api.metrics.ObservableDoubleMeasurement;
import net.litetex.oie.metric.provider.AbstractMetricSampler;
import net.litetex.oie.metric.provider.BaseMetricSampler;


public class AverageTickTimeSampler extends AbstractMetricSampler<ObservableDoubleMeasurement>
{
	public AverageTickTimeSampler()
	{
		super("average_tick_time", BaseMetricSampler::doubleGauge);
	}
	
	@Override
	protected void sample(final ObservableDoubleMeasurement measurement)
	{
		measurement.record(this.server.getCurrentSmoothedTickTime());
	}
}
