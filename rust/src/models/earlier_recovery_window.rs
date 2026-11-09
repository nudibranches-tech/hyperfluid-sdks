// this file is @generated

/// What an archive a database wrote before its current one can restore, kept
/// until `expires_at` (ADR-0047 D8).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EarlierRecoveryWindow {
    pub end: chrono::DateTime<chrono::Utc>,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EarlierRecoveryWindow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: chrono::DateTime<chrono::Utc>,
        expires_at: chrono::DateTime<chrono::Utc>,
        start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            end,
            expires_at,
            start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EarlierRecoveryWindow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("expires_at")?;
        let field_2 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            expires_at: field_1,
            start: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EarlierRecoveryWindow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("start", &self.start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EarlierRecoveryWindow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EarlierRecoveryWindow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
