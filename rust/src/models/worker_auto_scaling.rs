// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct WorkerAutoScaling {
    pub enabled: Option<bool>,

    pub max_replicas: Option<i32>,

    pub min_replicas: Option<i32>,

    pub target_cpu_utilization: Option<i32>,

    pub target_memory_utilization: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkerAutoScaling {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            max_replicas: None,
            min_replicas: None,
            target_cpu_utilization: None,
            target_memory_utilization: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `max_replicas`.
    #[must_use]
    pub fn max_replicas(mut self, max_replicas: impl Into<i32>) -> Self {
        self.max_replicas = Some(max_replicas.into());
        self
    }

    /// Sets `min_replicas`.
    #[must_use]
    pub fn min_replicas(mut self, min_replicas: impl Into<i32>) -> Self {
        self.min_replicas = Some(min_replicas.into());
        self
    }

    /// Sets `target_cpu_utilization`.
    #[must_use]
    pub fn target_cpu_utilization(mut self, target_cpu_utilization: impl Into<i32>) -> Self {
        self.target_cpu_utilization = Some(target_cpu_utilization.into());
        self
    }

    /// Sets `target_memory_utilization`.
    #[must_use]
    pub fn target_memory_utilization(mut self, target_memory_utilization: impl Into<i32>) -> Self {
        self.target_memory_utilization = Some(target_memory_utilization.into());
        self
    }
}

impl crate::models::codec::Decode for WorkerAutoScaling {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("enabled")?;
        let field_1 = fields.optional("max_replicas")?;
        let field_2 = fields.optional("min_replicas")?;
        let field_3 = fields.optional("target_cpu_utilization")?;
        let field_4 = fields.optional("target_memory_utilization")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            max_replicas: field_1,
            min_replicas: field_2,
            target_cpu_utilization: field_3,
            target_memory_utilization: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkerAutoScaling {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "max_replicas", &self.max_replicas)?;
        crate::models::codec::put_some(out, "min_replicas", &self.min_replicas)?;
        crate::models::codec::put_some(
            out,
            "target_cpu_utilization",
            &self.target_cpu_utilization,
        )?;
        crate::models::codec::put_some(
            out,
            "target_memory_utilization",
            &self.target_memory_utilization,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkerAutoScaling {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkerAutoScaling {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
