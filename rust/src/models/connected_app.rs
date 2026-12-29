// this file is @generated
use super::{connected_app_id::ConnectedAppId, connected_app_session::ConnectedAppSession};

/// An app signed in as the caller, or that they approved.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConnectedApp {
    /// When the caller approved the app, if they did.
    pub approved_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: ConnectedAppId,

    /// Most recently used first. Empty for an app that is approved but signed
    /// in nowhere: its next sign-in does not ask for approval.
    pub sessions: Vec<ConnectedAppSession>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConnectedApp {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<ConnectedAppId>, sessions: Vec<ConnectedAppSession>) -> Self {
        Self {
            approved_at: None,
            id: id.into(),
            sessions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConnectedApp {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("approved_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("sessions")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_at: field_0,
            id: field_1,
            sessions: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConnectedApp {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "approved_at", &self.approved_at)?;
        out.put("id", &self.id)?;
        out.put("sessions", &self.sessions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConnectedApp {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConnectedApp {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
