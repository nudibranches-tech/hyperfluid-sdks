// this file is @generated
use super::secret_ref::SecretRef;

/// Poll an IMAP mailbox for new messages
#[derive(Clone, Debug, PartialEq)]
pub struct InboundEmailSourceConfigImapVariant {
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

    pub transport: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboundEmailSourceConfigImapVariant {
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
            transport: "imap".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ca_cert`.
    #[must_use]
    pub fn ca_cert(mut self, ca_cert: impl Into<String>) -> Self {
        self.ca_cert = Some(ca_cert.into());
        self
    }

    /// Sets `catch_all`.
    #[must_use]
    pub fn catch_all(mut self, catch_all: impl Into<bool>) -> Self {
        self.catch_all = Some(catch_all.into());
        self
    }

    /// Sets `password`.
    #[must_use]
    pub fn password(mut self, password: impl Into<String>) -> Self {
        self.password = Some(password.into());
        self
    }

    /// Sets `password_secret`.
    #[must_use]
    pub fn password_secret(mut self, password_secret: impl Into<SecretRef>) -> Self {
        self.password_secret = Some(password_secret.into());
        self
    }

    /// Sets `use_tls`.
    #[must_use]
    pub fn use_tls(mut self, use_tls: impl Into<bool>) -> Self {
        self.use_tls = Some(use_tls.into());
        self
    }
}

impl crate::models::codec::Decode for InboundEmailSourceConfigImapVariant {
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
        let field_9 = fields.required("transport")?;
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
            transport: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboundEmailSourceConfigImapVariant {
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
        out.put("transport", &self.transport)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboundEmailSourceConfigImapVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboundEmailSourceConfigImapVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
