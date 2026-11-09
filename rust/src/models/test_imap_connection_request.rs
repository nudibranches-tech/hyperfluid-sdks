// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct TestImapConnectionRequest {
    pub ca_cert: Option<Option<String>>,

    pub folder: String,

    pub host: String,

    /// The mailbox password, as a literal.
    ///
    /// Optional since #4237: a caller whose password already lives in the
    /// secret manager sends `password_secret_id` instead, and exactly one of the
    /// two is required. Nothing is persisted either way — this endpoint opens a
    /// session and closes it — but the literal form means the password travels
    /// in a request body, and a console that only ever holds a secret id can now
    /// avoid that.
    pub password: Option<Option<String>>,

    /// A `plaintext` Passe-Partout secret in **this** organization holding the
    /// password.
    ///
    /// Deliberately a bare id and not a `{organization_id, secret_id}` pair: the
    /// organization is the route's, so this endpoint cannot express a read
    /// outside the caller's own tenant. The secret is still put through the
    /// admission gate ([`SecretUsage::PipelineImapProbePassword`]), so one member
    /// cannot dereference another's private secret by probing a mail server
    /// with it.
    pub password_secret_id: Option<Option<uuid::Uuid>>,

    pub port: i32,

    pub use_tls: Option<bool>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImapConnectionRequest {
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
            folder: folder.into(),
            host: host.into(),
            password: None,
            password_secret_id: None,
            port,
            use_tls: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ca_cert`.
    #[must_use]
    pub fn ca_cert(mut self, ca_cert: impl Into<String>) -> Self {
        self.ca_cert = Some(Some(ca_cert.into()));
        self
    }

    /// Sends `ca_cert` as `null`, clearing it.
    #[must_use]
    pub fn clear_ca_cert(mut self) -> Self {
        self.ca_cert = Some(None);
        self
    }

    /// Sets `password`.
    #[must_use]
    pub fn password(mut self, password: impl Into<String>) -> Self {
        self.password = Some(Some(password.into()));
        self
    }

    /// Sends `password` as `null`, clearing it.
    #[must_use]
    pub fn clear_password(mut self) -> Self {
        self.password = Some(None);
        self
    }

    /// Sets `password_secret_id`.
    #[must_use]
    pub fn password_secret_id(mut self, password_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.password_secret_id = Some(Some(password_secret_id.into()));
        self
    }

    /// Sends `password_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_password_secret_id(mut self) -> Self {
        self.password_secret_id = Some(None);
        self
    }

    /// Sets `use_tls`.
    #[must_use]
    pub fn use_tls(mut self, use_tls: impl Into<bool>) -> Self {
        self.use_tls = Some(use_tls.into());
        self
    }
}

impl crate::models::codec::Decode for TestImapConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("ca_cert")?;
        let field_1 = fields.required("folder")?;
        let field_2 = fields.required("host")?;
        let field_3 = fields.nullable("password")?;
        let field_4 = fields.nullable("password_secret_id")?;
        let field_5 = fields.required("port")?;
        let field_6 = fields.optional("use_tls")?;
        let field_7 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            ca_cert: field_0,
            folder: field_1,
            host: field_2,
            password: field_3,
            password_secret_id: field_4,
            port: field_5,
            use_tls: field_6,
            username: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestImapConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ca_cert", &self.ca_cert)?;
        out.put("folder", &self.folder)?;
        out.put("host", &self.host)?;
        crate::models::codec::put_some(out, "password", &self.password)?;
        crate::models::codec::put_some(out, "password_secret_id", &self.password_secret_id)?;
        out.put("port", &self.port)?;
        crate::models::codec::put_some(out, "use_tls", &self.use_tls)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestImapConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestImapConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
