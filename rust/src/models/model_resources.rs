// this file is @generated

/// Resource requests for the model serving instance.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ModelResources {
    /// CPU request (e.g. "2", "4")
    pub cpu: Option<String>,

    /// Number of GPUs (0 for CPU-only)
    pub gpu: Option<i32>,

    /// Memory request (e.g. "8Gi", "16Gi")
    pub memory: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelResources {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            gpu: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelResources {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu")?;
        let field_1 = fields.optional("gpu")?;
        let field_2 = fields.optional("memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            gpu: field_1,
            memory: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelResources {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "gpu", &self.gpu)?;
        crate::models::codec::put_some(out, "memory", &self.memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelResources {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelResources {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
