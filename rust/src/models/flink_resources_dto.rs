// this file is @generated

/// CPU and memory of one pod, as Kubernetes quantities (`500m`, `2`, `2048Mi`, `4Gi`).
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkResourcesDto {
    pub cpu: String,

    pub memory: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkResourcesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cpu: impl Into<String>, memory: impl Into<String>) -> Self {
        Self {
            cpu: cpu.into(),
            memory: memory.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkResourcesDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu")?;
        let field_1 = fields.required("memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            memory: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkResourcesDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu", &self.cpu)?;
        out.put("memory", &self.memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkResourcesDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkResourcesDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
