// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdPauseInfo {
    pub at: chrono::DateTime<chrono::Utc>,

    pub by_name: String,

    pub by_user_id: uuid::Uuid,

    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdPauseInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        by_name: impl Into<String>,
        by_user_id: uuid::Uuid,
        reason: impl Into<String>,
    ) -> Self {
        Self {
            at,
            by_name: by_name.into(),
            by_user_id,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdPauseInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("by_name")?;
        let field_2 = fields.required("by_user_id")?;
        let field_3 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by_name: field_1,
            by_user_id: field_2,
            reason: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdPauseInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("by_name", &self.by_name)?;
        out.put("by_user_id", &self.by_user_id)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdPauseInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdPauseInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
