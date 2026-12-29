// this file is @generated
use super::{
    kafka_authorization_mode_dto::KafkaAuthorizationModeDto,
    kafka_external_access_dto::KafkaExternalAccessDto, kafka_size_preset_dto::KafkaSizePresetDto,
    workload_egress::WorkloadEgress,
};

/// A field left out is left alone; a JSON `null` on a resource field clears its override.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfServiceRequest {
    pub authorization: Option<Option<KafkaAuthorizationModeDto>>,

    pub broker_replicas: Option<Option<i32>>,

    pub consumer_lag_metrics: Option<Option<bool>>,

    pub cpu_limit: Option<Option<String>>,

    pub cpu_request: Option<Option<String>>,

    pub cruise_control: Option<Option<bool>>,

    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub external_access: Option<Option<KafkaExternalAccessDto>>,

    /// Switches to `grants` although principals other than the cluster's own service accounts
    /// used it in the last 7 days (they lose access). Not stored.
    pub force: Option<Option<bool>>,

    pub memory_limit: Option<Option<String>>,

    pub memory_request: Option<Option<String>>,

    pub min_insync_replicas: Option<Option<i32>>,

    pub replication_factor: Option<Option<i32>>,

    pub schema_registry_enabled: Option<Option<bool>>,

    pub size: Option<Option<KafkaSizePresetDto>>,

    /// `true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running
    /// postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a
    /// node pool migration); `false` wakes it.
    pub sleep_mode: Option<Option<bool>>,

    pub storage_size_gb: Option<Option<i32>>,

    pub tiered_storage: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfServiceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            authorization: None,
            broker_replicas: None,
            consumer_lag_metrics: None,
            cpu_limit: None,
            cpu_request: None,
            cruise_control: None,
            description: None,
            egress: None,
            external_access: None,
            force: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas: None,
            replication_factor: None,
            schema_registry_enabled: None,
            size: None,
            sleep_mode: None,
            storage_size_gb: None,
            tiered_storage: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `authorization`.
    #[must_use]
    pub fn authorization(mut self, authorization: impl Into<KafkaAuthorizationModeDto>) -> Self {
        self.authorization = Some(Some(authorization.into()));
        self
    }

    /// Sends `authorization` as `null`, clearing it.
    #[must_use]
    pub fn clear_authorization(mut self) -> Self {
        self.authorization = Some(None);
        self
    }

    /// Sets `broker_replicas`.
    #[must_use]
    pub fn broker_replicas(mut self, broker_replicas: impl Into<i32>) -> Self {
        self.broker_replicas = Some(Some(broker_replicas.into()));
        self
    }

    /// Sends `broker_replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_broker_replicas(mut self) -> Self {
        self.broker_replicas = Some(None);
        self
    }

    /// Sets `consumer_lag_metrics`.
    #[must_use]
    pub fn consumer_lag_metrics(mut self, consumer_lag_metrics: impl Into<bool>) -> Self {
        self.consumer_lag_metrics = Some(Some(consumer_lag_metrics.into()));
        self
    }

    /// Sends `consumer_lag_metrics` as `null`, clearing it.
    #[must_use]
    pub fn clear_consumer_lag_metrics(mut self) -> Self {
        self.consumer_lag_metrics = Some(None);
        self
    }

    /// Sets `cpu_limit`.
    #[must_use]
    pub fn cpu_limit(mut self, cpu_limit: impl Into<String>) -> Self {
        self.cpu_limit = Some(Some(cpu_limit.into()));
        self
    }

    /// Sends `cpu_limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_cpu_limit(mut self) -> Self {
        self.cpu_limit = Some(None);
        self
    }

    /// Sets `cpu_request`.
    #[must_use]
    pub fn cpu_request(mut self, cpu_request: impl Into<String>) -> Self {
        self.cpu_request = Some(Some(cpu_request.into()));
        self
    }

    /// Sends `cpu_request` as `null`, clearing it.
    #[must_use]
    pub fn clear_cpu_request(mut self) -> Self {
        self.cpu_request = Some(None);
        self
    }

    /// Sets `cruise_control`.
    #[must_use]
    pub fn cruise_control(mut self, cruise_control: impl Into<bool>) -> Self {
        self.cruise_control = Some(Some(cruise_control.into()));
        self
    }

    /// Sends `cruise_control` as `null`, clearing it.
    #[must_use]
    pub fn clear_cruise_control(mut self) -> Self {
        self.cruise_control = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `external_access`.
    #[must_use]
    pub fn external_access(mut self, external_access: impl Into<KafkaExternalAccessDto>) -> Self {
        self.external_access = Some(Some(external_access.into()));
        self
    }

    /// Sends `external_access` as `null`, clearing it.
    #[must_use]
    pub fn clear_external_access(mut self) -> Self {
        self.external_access = Some(None);
        self
    }

    /// Sets `force`.
    #[must_use]
    pub fn force(mut self, force: impl Into<bool>) -> Self {
        self.force = Some(Some(force.into()));
        self
    }

    /// Sends `force` as `null`, clearing it.
    #[must_use]
    pub fn clear_force(mut self) -> Self {
        self.force = Some(None);
        self
    }

    /// Sets `memory_limit`.
    #[must_use]
    pub fn memory_limit(mut self, memory_limit: impl Into<String>) -> Self {
        self.memory_limit = Some(Some(memory_limit.into()));
        self
    }

    /// Sends `memory_limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_memory_limit(mut self) -> Self {
        self.memory_limit = Some(None);
        self
    }

    /// Sets `memory_request`.
    #[must_use]
    pub fn memory_request(mut self, memory_request: impl Into<String>) -> Self {
        self.memory_request = Some(Some(memory_request.into()));
        self
    }

    /// Sends `memory_request` as `null`, clearing it.
    #[must_use]
    pub fn clear_memory_request(mut self) -> Self {
        self.memory_request = Some(None);
        self
    }

    /// Sets `min_insync_replicas`.
    #[must_use]
    pub fn min_insync_replicas(mut self, min_insync_replicas: impl Into<i32>) -> Self {
        self.min_insync_replicas = Some(Some(min_insync_replicas.into()));
        self
    }

    /// Sends `min_insync_replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_min_insync_replicas(mut self) -> Self {
        self.min_insync_replicas = Some(None);
        self
    }

    /// Sets `replication_factor`.
    #[must_use]
    pub fn replication_factor(mut self, replication_factor: impl Into<i32>) -> Self {
        self.replication_factor = Some(Some(replication_factor.into()));
        self
    }

    /// Sends `replication_factor` as `null`, clearing it.
    #[must_use]
    pub fn clear_replication_factor(mut self) -> Self {
        self.replication_factor = Some(None);
        self
    }

    /// Sets `schema_registry_enabled`.
    #[must_use]
    pub fn schema_registry_enabled(mut self, schema_registry_enabled: impl Into<bool>) -> Self {
        self.schema_registry_enabled = Some(Some(schema_registry_enabled.into()));
        self
    }

    /// Sends `schema_registry_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_schema_registry_enabled(mut self) -> Self {
        self.schema_registry_enabled = Some(None);
        self
    }

    /// Sets `size`.
    #[must_use]
    pub fn size(mut self, size: impl Into<KafkaSizePresetDto>) -> Self {
        self.size = Some(Some(size.into()));
        self
    }

    /// Sends `size` as `null`, clearing it.
    #[must_use]
    pub fn clear_size(mut self) -> Self {
        self.size = Some(None);
        self
    }

    /// Sets `sleep_mode`.
    #[must_use]
    pub fn sleep_mode(mut self, sleep_mode: impl Into<bool>) -> Self {
        self.sleep_mode = Some(Some(sleep_mode.into()));
        self
    }

    /// Sends `sleep_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_sleep_mode(mut self) -> Self {
        self.sleep_mode = Some(None);
        self
    }

    /// Sets `storage_size_gb`.
    #[must_use]
    pub fn storage_size_gb(mut self, storage_size_gb: impl Into<i32>) -> Self {
        self.storage_size_gb = Some(Some(storage_size_gb.into()));
        self
    }

    /// Sends `storage_size_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_size_gb(mut self) -> Self {
        self.storage_size_gb = Some(None);
        self
    }

    /// Sets `tiered_storage`.
    #[must_use]
    pub fn tiered_storage(mut self, tiered_storage: impl Into<bool>) -> Self {
        self.tiered_storage = Some(Some(tiered_storage.into()));
        self
    }

    /// Sends `tiered_storage` as `null`, clearing it.
    #[must_use]
    pub fn clear_tiered_storage(mut self) -> Self {
        self.tiered_storage = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateKafkaHfServiceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("authorization")?;
        let field_1 = fields.nullable("broker_replicas")?;
        let field_2 = fields.nullable("consumer_lag_metrics")?;
        let field_3 = fields.nullable("cpu_limit")?;
        let field_4 = fields.nullable("cpu_request")?;
        let field_5 = fields.nullable("cruise_control")?;
        let field_6 = fields.nullable("description")?;
        let field_7 = fields.nullable("egress")?;
        let field_8 = fields.nullable("external_access")?;
        let field_9 = fields.nullable("force")?;
        let field_10 = fields.nullable("memory_limit")?;
        let field_11 = fields.nullable("memory_request")?;
        let field_12 = fields.nullable("min_insync_replicas")?;
        let field_13 = fields.nullable("replication_factor")?;
        let field_14 = fields.nullable("schema_registry_enabled")?;
        let field_15 = fields.nullable("size")?;
        let field_16 = fields.nullable("sleep_mode")?;
        let field_17 = fields.nullable("storage_size_gb")?;
        let field_18 = fields.nullable("tiered_storage")?;
        let rest = fields.rest()?;
        Ok(Self {
            authorization: field_0,
            broker_replicas: field_1,
            consumer_lag_metrics: field_2,
            cpu_limit: field_3,
            cpu_request: field_4,
            cruise_control: field_5,
            description: field_6,
            egress: field_7,
            external_access: field_8,
            force: field_9,
            memory_limit: field_10,
            memory_request: field_11,
            min_insync_replicas: field_12,
            replication_factor: field_13,
            schema_registry_enabled: field_14,
            size: field_15,
            sleep_mode: field_16,
            storage_size_gb: field_17,
            tiered_storage: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfServiceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "authorization", &self.authorization)?;
        crate::models::codec::put_some(out, "broker_replicas", &self.broker_replicas)?;
        crate::models::codec::put_some(out, "consumer_lag_metrics", &self.consumer_lag_metrics)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        crate::models::codec::put_some(out, "cruise_control", &self.cruise_control)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "external_access", &self.external_access)?;
        crate::models::codec::put_some(out, "force", &self.force)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        crate::models::codec::put_some(out, "min_insync_replicas", &self.min_insync_replicas)?;
        crate::models::codec::put_some(out, "replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(
            out,
            "schema_registry_enabled",
            &self.schema_registry_enabled,
        )?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::put_some(out, "sleep_mode", &self.sleep_mode)?;
        crate::models::codec::put_some(out, "storage_size_gb", &self.storage_size_gb)?;
        crate::models::codec::put_some(out, "tiered_storage", &self.tiered_storage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateKafkaHfServiceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateKafkaHfServiceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
