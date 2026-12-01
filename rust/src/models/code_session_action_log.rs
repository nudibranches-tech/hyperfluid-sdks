// this file is @generated

/// Audit payload for a write on a Code session by someone other than its
/// owner (ADR-0074).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionActionLog {
    /// `delete`, `fork`.
    pub action: String,

    pub harbor_id: uuid::Uuid,

    /// The session owner's identity-provider id.
    pub owner_user_id: String,

    pub session_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionActionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        harbor_id: uuid::Uuid,
        owner_user_id: impl Into<String>,
        session_id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            harbor_id,
            owner_user_id: owner_user_id.into(),
            session_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionActionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("owner_user_id")?;
        let field_3 = fields.required("session_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            harbor_id: field_1,
            owner_user_id: field_2,
            session_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionActionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("owner_user_id", &self.owner_user_id)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionActionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionActionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
