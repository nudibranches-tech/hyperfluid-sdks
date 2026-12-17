// this file is @generated
use super::secret_ref::SecretRef;

/// [`ImapTransportConfig`] for an edit: leaving both `password` and
/// `password_secret` unset keeps the mailbox password the connector has.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdateImapTransportConfig {
    pub ca_cert: Option<String>,

    pub catch_all: Option<bool>,

    pub folder: String,

    pub host: String,

    /// A new password, as a literal. Omit both password fields to keep the
    /// current one.
    pub password: Option<String>,

    pub password_secret: Option<SecretRef>,

    pub port: i32,

    pub use_tls: Option<bool>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateImapTransportConfig {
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

impl crate::models::codec::Decode for UpdateImapTransportConfig {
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

impl crate::models::codec::Encode for UpdateImapTransportConfig {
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

impl serde::Serialize for UpdateImapTransportConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateImapTransportConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
