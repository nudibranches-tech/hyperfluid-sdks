// this file is @generated

/// A signed-in session of the caller.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccountSession {
    /// Client ids the session holds tokens for.
    pub clients: Vec<String>,

    /// The session the request was made from.
    pub current: bool,

    pub id: String,

    pub ip_address: Option<String>,

    pub last_access_at: chrono::DateTime<chrono::Utc>,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccountSession {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clients: Vec<String>,
        current: bool,
        id: impl Into<String>,
        last_access_at: chrono::DateTime<chrono::Utc>,
        started_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            clients,
            current,
            id: id.into(),
            ip_address: None,
            last_access_at,
            started_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccountSession {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clients")?;
        let field_1 = fields.required("current")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("ip_address")?;
        let field_4 = fields.required("last_access_at")?;
        let field_5 = fields.required("started_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            clients: field_0,
            current: field_1,
            id: field_2,
            ip_address: field_3,
            last_access_at: field_4,
            started_at: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccountSession {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clients", &self.clients)?;
        out.put("current", &self.current)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "ip_address", &self.ip_address)?;
        out.put("last_access_at", &self.last_access_at)?;
        out.put("started_at", &self.started_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccountSession {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccountSession {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
