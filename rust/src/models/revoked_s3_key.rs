// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RevokedS3Key {
    /// Keys the published floor cuts along with this one -- every key for the
    /// same principal at a lower epoch. The floor is a minimum, so it cannot
    /// spare them, and reporting them is the only way the caller learns.
    pub also_revoked: Vec<String>,

    pub effective_within_seconds: i32,

    pub id: uuid::Uuid,

    pub revoked_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RevokedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        also_revoked: Vec<String>,
        effective_within_seconds: i32,
        id: uuid::Uuid,
        revoked_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            also_revoked,
            effective_within_seconds,
            id,
            revoked_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RevokedS3Key {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("also_revoked")?;
        let field_1 = fields.required("effective_within_seconds")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("revoked_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            also_revoked: field_0,
            effective_within_seconds: field_1,
            id: field_2,
            revoked_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RevokedS3Key {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("also_revoked", &self.also_revoked)?;
        out.put("effective_within_seconds", &self.effective_within_seconds)?;
        out.put("id", &self.id)?;
        out.put("revoked_at", &self.revoked_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RevokedS3Key {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RevokedS3Key {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
