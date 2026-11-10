// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfServiceRequest {
    pub broker_replicas: Option<Option<i32>>,

    pub cpu_limit: Option<Option<String>>,

    pub cpu_request: Option<Option<String>>,

    pub description: Option<Option<String>>,

    pub memory_limit: Option<Option<String>>,

    pub memory_request: Option<Option<String>>,

    pub min_insync_replicas: Option<Option<i32>>,

    pub replication_factor: Option<Option<i32>>,

    pub schema_registry_enabled: Option<Option<bool>>,

    pub storage_size_gb: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfServiceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            broker_replicas: None,
            cpu_limit: None,
            cpu_request: None,
            description: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas: None,
            replication_factor: None,
            schema_registry_enabled: None,
            storage_size_gb: None,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for UpdateKafkaHfServiceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("broker_replicas")?;
        let field_1 = fields.nullable("cpu_limit")?;
        let field_2 = fields.nullable("cpu_request")?;
        let field_3 = fields.nullable("description")?;
        let field_4 = fields.nullable("memory_limit")?;
        let field_5 = fields.nullable("memory_request")?;
        let field_6 = fields.nullable("min_insync_replicas")?;
        let field_7 = fields.nullable("replication_factor")?;
        let field_8 = fields.nullable("schema_registry_enabled")?;
        let field_9 = fields.nullable("storage_size_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            broker_replicas: field_0,
            cpu_limit: field_1,
            cpu_request: field_2,
            description: field_3,
            memory_limit: field_4,
            memory_request: field_5,
            min_insync_replicas: field_6,
            replication_factor: field_7,
            schema_registry_enabled: field_8,
            storage_size_gb: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfServiceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "broker_replicas", &self.broker_replicas)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        crate::models::codec::put_some(out, "min_insync_replicas", &self.min_insync_replicas)?;
        crate::models::codec::put_some(out, "replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(
            out,
            "schema_registry_enabled",
            &self.schema_registry_enabled,
        )?;
        crate::models::codec::put_some(out, "storage_size_gb", &self.storage_size_gb)?;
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
