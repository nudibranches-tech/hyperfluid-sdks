// this file is @generated

/// Applying an approved request failed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestApplyFailedLog {
    pub attempts: i32,

    pub error: String,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestApplyFailedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i32,
        error: impl Into<String>,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> Self {
        Self {
            attempts,
            error: error.into(),
            organization_id,
            request_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestApplyFailedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attempts")?;
        let field_1 = fields.required("error")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            attempts: field_0,
            error: field_1,
            organization_id: field_2,
            request_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestApplyFailedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attempts", &self.attempts)?;
        out.put("error", &self.error)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestApplyFailedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestApplyFailedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
