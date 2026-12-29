// this file is @generated
use super::{
    temporary_password_state::TemporaryPasswordState,
    temporary_password_unavailable_reason::TemporaryPasswordUnavailableReason,
};

/// The caller's temporary password for one database. The password itself is
/// known to the client that generated it, and to nobody else.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemporaryPasswordInfo {
    /// Whether one can be asked for: `false` comes with a reason.
    pub available: bool,

    /// When it ends, or ended, by itself.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The longest one may last, in minutes (0: none).
    pub max_minutes: i32,

    /// The `password_id` it was asked for with: a client that made one can tell
    /// that another one took its place.
    pub password_id: Option<uuid::Uuid>,

    pub state: TemporaryPasswordState,

    pub unavailable_reason: Option<TemporaryPasswordUnavailableReason>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemporaryPasswordInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        max_minutes: i32,
        state: impl Into<TemporaryPasswordState>,
    ) -> Self {
        Self {
            available,
            expires_at: None,
            max_minutes,
            password_id: None,
            state: state.into(),
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemporaryPasswordInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("expires_at")?;
        let field_2 = fields.required("max_minutes")?;
        let field_3 = fields.optional("password_id")?;
        let field_4 = fields.required("state")?;
        let field_5 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            expires_at: field_1,
            max_minutes: field_2,
            password_id: field_3,
            state: field_4,
            unavailable_reason: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemporaryPasswordInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("max_minutes", &self.max_minutes)?;
        crate::models::codec::put_some(out, "password_id", &self.password_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemporaryPasswordInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemporaryPasswordInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
