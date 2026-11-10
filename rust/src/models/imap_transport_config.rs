// this file is @generated
use super::secret_ref::SecretRef;

/// IMAP transport configuration (used within InboundEmailSourceConfig)
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImapTransportConfig {
    /// Optional PEM-encoded CA certificate for TLS verification
    pub ca_cert: Option<String>,

    /// Whether to process all messages (true) or only those with attachments (false)
    pub catch_all: Option<bool>,

    /// IMAP folder to poll (e.g. "INBOX")
    pub folder: String,

    /// IMAP server host
    pub host: String,

    /// The mailbox password, as a literal.
    ///
    /// Optional since #4237: a caller may send `password_secret` instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged — and it
    /// remains the only form an already-created connector has.
    pub password: Option<String>,

    pub password_secret: Option<SecretRef>,

    /// IMAP server port (usually 993 for SSL/TLS)
    pub port: i32,

    /// Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs.
    pub use_tls: Option<bool>,

    /// IMAP username
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImapTransportConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        folder: impl Into<String>,
        host: impl Into<String>,
        port: i32,
        username: impl Into<String>,
    ) -> Self {
        Self {
            ca_cert: None,
            catch_all: None,
            folder: folder.into(),
            host: host.into(),
            password: None,
            password_secret: None,
            port,
            use_tls: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImapTransportConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ca_cert")?;
        let field_1 = fields.optional("catch_all")?;
        let field_2 = fields.required("folder")?;
        let field_3 = fields.required("host")?;
        let field_4 = fields.optional("password")?;
        let field_5 = fields.optional("password_secret")?;
        let field_6 = fields.required("port")?;
        let field_7 = fields.optional("use_tls")?;
        let field_8 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            ca_cert: field_0,
            catch_all: field_1,
            folder: field_2,
            host: field_3,
            password: field_4,
            password_secret: field_5,
            port: field_6,
            use_tls: field_7,
            username: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImapTransportConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ca_cert", &self.ca_cert)?;
        crate::models::codec::put_some(out, "catch_all", &self.catch_all)?;
        out.put("folder", &self.folder)?;
        out.put("host", &self.host)?;
        crate::models::codec::put_some(out, "password", &self.password)?;
        crate::models::codec::put_some(out, "password_secret", &self.password_secret)?;
        out.put("port", &self.port)?;
        crate::models::codec::put_some(out, "use_tls", &self.use_tls)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImapTransportConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImapTransportConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
