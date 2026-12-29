// this file is @generated
use super::session_shared_with::SessionSharedWith;

/// One of the caller's sessions an app is signed in through.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConnectedAppSession {
    /// The session the request was made from.
    pub current: bool,

    pub id: String,

    pub ip_address: Option<String>,

    pub last_access_at: chrono::DateTime<chrono::Utc>,

    pub shared_with: Option<SessionSharedWith>,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConnectedAppSession {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: bool,
        id: impl Into<String>,
        last_access_at: chrono::DateTime<chrono::Utc>,
        started_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            current,
            id: id.into(),
            ip_address: None,
            last_access_at,
            shared_with: None,
            started_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConnectedAppSession {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("ip_address")?;
        let field_3 = fields.required("last_access_at")?;
        let field_4 = fields.optional("shared_with")?;
        let field_5 = fields.required("started_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            id: field_1,
            ip_address: field_2,
            last_access_at: field_3,
            shared_with: field_4,
            started_at: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConnectedAppSession {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "ip_address", &self.ip_address)?;
        out.put("last_access_at", &self.last_access_at)?;
        crate::models::codec::put_some(out, "shared_with", &self.shared_with)?;
        out.put("started_at", &self.started_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConnectedAppSession {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConnectedAppSession {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
