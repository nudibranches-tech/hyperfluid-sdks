// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasVerification {
    pub reviewed_at: String,

    pub runtime_verified: bool,

    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasVerification {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        reviewed_at: impl Into<String>,
        runtime_verified: bool,
        status: impl Into<String>,
    ) -> Self {
        Self {
            reviewed_at: reviewed_at.into(),
            runtime_verified,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasVerification {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("reviewed_at")?;
        let field_1 = fields.required("runtime_verified")?;
        let field_2 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            reviewed_at: field_0,
            runtime_verified: field_1,
            status: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasVerification {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("reviewed_at", &self.reviewed_at)?;
        out.put("runtime_verified", &self.runtime_verified)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasVerification {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasVerification {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
