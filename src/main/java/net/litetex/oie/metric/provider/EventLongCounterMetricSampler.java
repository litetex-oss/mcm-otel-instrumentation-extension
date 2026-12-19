package net.litetex.oie.metric.provider;

import io.opentelemetry.api.metrics.LongCounter;
import net.litetex.oie.OIE;


public abstract class EventLongCounterMetricSampler extends EventMetricSampler<LongCounter>
{
	protected EventLongCounterMetricSampler(final String name)
	{
		super(name, (m, n) -> OIE.instance().metricsCreator().createLongCounter(n));
	}
}
