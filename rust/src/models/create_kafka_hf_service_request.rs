// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateKafkaHfServiceRequest {
    pub broker_replicas: Option<i32>,

    pub cpu_limit: Option<Option<String>>,

    pub cpu_request: Option<Option<String>>,

    pub description: Option<String>,

    pub memory_limit: Option<Option<String>>,

    pub memory_request: Option<Option<String>>,

    pub min_insync_replicas: Option<i32>,

    pub name: String,

    pub replication_factor: Option<i32>,

    pub schema_registry_enabled: Option<bool>,

    pub storage_size_gb: Option<i32>,

    /// Volume backend (a `VolumeBackend` id, from
    /// `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers'
    /// volumes sit on. Absent, the platform resolves the default when the
    /// cluster is reconciled and nothing is stored in the KafkaHFService spec.
    /// `403` when the backend is not granted to the environment, `422` when it
    /// is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
    pub volume_backend: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfServiceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            broker_replicas: None,
            cpu_limit: None,
            cpu_request: None,
            description: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas: None,
            name: name.into(),
            replication_factor: None,
            schema_registry_enabled: None,
            storage_size_gb: None,
            volume_backend: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `broker_replicas`.
    #[must_use]
    pub fn broker_replicas(mut self, broker_replicas: impl Into<i32>) -> Self {
        self.broker_replicas = Some(broker_replicas.into());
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
        self.description = Some(description.into());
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
        self.min_insync_replicas = Some(min_insync_replicas.into());
        self
    }

    /// Sets `replication_factor`.
    #[must_use]
    pub fn replication_factor(mut self, replication_factor: impl Into<i32>) -> Self {
        self.replication_factor = Some(replication_factor.into());
        self
    }

    /// Sets `schema_registry_enabled`.
    #[must_use]
    pub fn schema_registry_enabled(mut self, schema_registry_enabled: impl Into<bool>) -> Self {
        self.schema_registry_enabled = Some(schema_registry_enabled.into());
        self
    }

    /// Sets `storage_size_gb`.
    #[must_use]
    pub fn storage_size_gb(mut self, storage_size_gb: impl Into<i32>) -> Self {
        self.storage_size_gb = Some(storage_size_gb.into());
        self
    }

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateKafkaHfServiceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("broker_replicas")?;
        let field_1 = fields.nullable("cpu_limit")?;
        let field_2 = fields.nullable("cpu_request")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.nullable("memory_limit")?;
        let field_5 = fields.nullable("memory_request")?;
        let field_6 = fields.optional("min_insync_replicas")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.optional("replication_factor")?;
        let field_9 = fields.optional("schema_registry_enabled")?;
        let field_10 = fields.optional("storage_size_gb")?;
        let field_11 = fields.nullable("volume_backend")?;
        let rest = fields.rest()?;
        Ok(Self {
            broker_replicas: field_0,
            cpu_limit: field_1,
            cpu_request: field_2,
            description: field_3,
            memory_limit: field_4,
            memory_request: field_5,
            min_insync_replicas: field_6,
            name: field_7,
            replication_factor: field_8,
            schema_registry_enabled: field_9,
            storage_size_gb: field_10,
            volume_backend: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateKafkaHfServiceRequest {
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
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(
            out,
            "schema_registry_enabled",
            &self.schema_registry_enabled,
        )?;
        crate::models::codec::put_some(out, "storage_size_gb", &self.storage_size_gb)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateKafkaHfServiceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateKafkaHfServiceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
