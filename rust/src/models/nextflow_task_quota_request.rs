// this file is @generated

/// Ceiling on the task namespace. `None` fields resolve to the platform
/// defaults.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct NextflowTaskQuotaRequest {
    pub cpu: Option<String>,

    pub max_pods: Option<i32>,

    pub memory: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowTaskQuotaRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            max_pods: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cpu`.
    #[must_use]
    pub fn cpu(mut self, cpu: impl Into<String>) -> Self {
        self.cpu = Some(cpu.into());
        self
    }

    /// Sets `max_pods`.
    #[must_use]
    pub fn max_pods(mut self, max_pods: impl Into<i32>) -> Self {
        self.max_pods = Some(max_pods.into());
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(memory.into());
        self
    }
}

impl crate::models::codec::Decode for NextflowTaskQuotaRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu")?;
        let field_1 = fields.optional("max_pods")?;
        let field_2 = fields.optional("memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            max_pods: field_1,
            memory: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowTaskQuotaRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "max_pods", &self.max_pods)?;
        crate::models::codec::put_some(out, "memory", &self.memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowTaskQuotaRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowTaskQuotaRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
