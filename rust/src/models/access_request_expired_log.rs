// this file is @generated

/// An open request passed its deadline without a decision.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestExpiredLog {
    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestExpiredLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(organization_id: uuid::Uuid, request_id: uuid::Uuid) -> Self {
        Self {
            organization_id,
            request_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestExpiredLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.required("request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            request_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestExpiredLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestExpiredLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestExpiredLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
