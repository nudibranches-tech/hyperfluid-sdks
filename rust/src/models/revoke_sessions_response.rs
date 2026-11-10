// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RevokeSessionsResponse {
    pub revoked: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RevokeSessionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revoked: i64) -> Self {
        Self {
            revoked,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RevokeSessionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("revoked")?;
        let rest = fields.rest()?;
        Ok(Self {
            revoked: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RevokeSessionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("revoked", &self.revoked)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RevokeSessionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RevokeSessionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
