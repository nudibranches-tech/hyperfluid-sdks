// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct GeneratePlanRequest {
    /// A hint for the AI that writes the Tasks.
    pub guidance: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GeneratePlanRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            guidance: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `guidance`.
    #[must_use]
    pub fn guidance(mut self, guidance: impl Into<String>) -> Self {
        self.guidance = Some(Some(guidance.into()));
        self
    }

    /// Sends `guidance` as `null`, clearing it.
    #[must_use]
    pub fn clear_guidance(mut self) -> Self {
        self.guidance = Some(None);
        self
    }
}

impl crate::models::codec::Decode for GeneratePlanRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("guidance")?;
        let rest = fields.rest()?;
        Ok(Self {
            guidance: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GeneratePlanRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "guidance", &self.guidance)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GeneratePlanRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GeneratePlanRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
