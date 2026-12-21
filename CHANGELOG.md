# 3.0.1
* Fix error detection when no real opentelemetry implementation was loaded

# 3.0.0
* New metrics
  * `players_latency` - Latency Ping (in ms) per player
  * `loaded_item_entities` - Loaded item entities (with type)
  * Event based
    * `event_chunk_load_total` - Incremented when a chunk is loaded
    * `event_chunk_unload_total` - Incremented when a chunk is unloaded
    * `event_chunk_full_chunk_status_change_total` - Incremented when a chunk changes it's full chunk status (e.g. `LAZY` → `BORDER`)
    * `event_entity_load_total` - Incremented when an entity is loaded
    * `event_entity_unload_total` - Incremented when an entity is unloaded
    * These metrics require the `fabric-api`
* Reworked dashboard
  * Now uses tabs
* Various minor optimizations

# 2.3.0
* Updated to 26.4

# 2.2.1
* Fixed an error in `PlayersOnlineSampler` that could happen when players quickly joined and left the server

# 2.2.0
* Updated to 26.3

# 2.1.0
* Updated to 26.2

# 2.0.0
* Changed configuration system
  * Configuration is now done using snake-case instead of camelCase
  * It's now possible to use system properties and environment variables for configuration
  * See README for details

# 1.4.0
* Updated to 26.1

# 1.3.0
* Updated to 1.21.11

# 1.2.3
* Migrated to "official" mappings in preparation for the removal of obfuscation
* Now targeting 1.21.10
* Updated dependencies

# 1.2.2
* Fixed a crash when the server is stopped

# 1.2.1
* Now targeting 1.21.9
* Updated opentelemetry-api

# 1.2.0
* Add an option to change the suffix of counters (``counterSuffix``). Defaults to ``_total`` for new configurations.
  * You might have to re-generate your config
* Change dashboard to use native OpenTelemetry ingestion (and not prometheus remote write)
  * This causes some counters to no longer include the ``_total`` suffix.
* Improve error handling when encountering a not parseable config file
* Now targeting 1.21.8
* Updated opentelemetry-api

# 1.1.0
* Now targeting 1.21.6
* [25w21a] Fix compilation

# 1.0.1
* Updated opentelemetry-api

# 1.0.0
_Initial stable release_
* No noteworthy changes since 0.1

# 0.1.X
* Fixed integration with OpenTelemetry Agent, see [OpenTelemetry Agent Helper Extension for Fabric](https://github.com/litetex-oss/otel-fabric-helper-extension) for details
* Updated docs

# 0.0.X
_Initial release for integration testing with monitoring systems_
