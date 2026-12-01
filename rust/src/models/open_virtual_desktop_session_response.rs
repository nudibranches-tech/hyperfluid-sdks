// this file is @generated

/// What a browser needs to open a desktop: the one-session credential and a
/// 60-second token. Sent with `Cache-Control: no-store`; its `Debug` never
/// prints the token or the password.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpenVirtualDesktopSessionResponse {
    pub clipboard: bool,

    /// `<ClusterIP>:3389`: informational, the gateway takes the destination
    /// from the token.
    pub destination: String,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub file_transfer: bool,

    /// `wss://<host>/jet/rdp`, where the browser connects.
    pub gateway_url: String,

    /// The one-session guest password (ADR-0078 D5).
    pub password: String,

    /// The latest instant the gateway keeps the session (`jet_ttl`).
    pub session_expires_at: chrono::DateTime<chrono::Utc>,

    pub session_id: uuid::Uuid,

    /// The association token. Valid for `token_ttl_secs` (60 s) plus the
    /// gateway's clock leeway.
    pub token: String,

    /// The guest account to log in as.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenVirtualDesktopSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clipboard: bool,
        destination: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        file_transfer: bool,
        gateway_url: impl Into<String>,
        password: impl Into<String>,
        session_expires_at: chrono::DateTime<chrono::Utc>,
        session_id: uuid::Uuid,
        token: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            clipboard,
            destination: destination.into(),
            expires_at,
            file_transfer,
            gateway_url: gateway_url.into(),
            password: password.into(),
            session_expires_at,
            session_id,
            token: token.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenVirtualDesktopSessionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clipboard")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("expires_at")?;
        let field_3 = fields.required("file_transfer")?;
        let field_4 = fields.required("gateway_url")?;
        let field_5 = fields.required("password")?;
        let field_6 = fields.required("session_expires_at")?;
        let field_7 = fields.required("session_id")?;
        let field_8 = fields.required("token")?;
        let field_9 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            destination: field_1,
            expires_at: field_2,
            file_transfer: field_3,
            gateway_url: field_4,
            password: field_5,
            session_expires_at: field_6,
            session_id: field_7,
            token: field_8,
            username: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenVirtualDesktopSessionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clipboard", &self.clipboard)?;
        out.put("destination", &self.destination)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("file_transfer", &self.file_transfer)?;
        out.put("gateway_url", &self.gateway_url)?;
        out.put("password", &self.password)?;
        out.put("session_expires_at", &self.session_expires_at)?;
        out.put("session_id", &self.session_id)?;
        out.put("token", &self.token)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenVirtualDesktopSessionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenVirtualDesktopSessionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
