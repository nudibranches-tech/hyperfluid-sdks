// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TestImapConnectionRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ca_cert: Option<String>,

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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub password: Option<String>,

    /// A `plaintext` Passe-Partout secret in **this** organization holding the
    /// password.
    ///
    /// Deliberately a bare id and not a `{organization_id, secret_id}` pair: the
    /// organization is the route's, so this endpoint cannot express a read
    /// outside the caller's own tenant. The secret is still put through the
    /// admission gate ([`SecretUsage::PipelineImapProbePassword`]), so one member
    /// cannot dereference another's private secret by probing a mail server
    /// with it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub password_secret_id: Option<uuid::Uuid>,

    pub port: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub use_tls: Option<bool>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.ca_cert = Some(ca_cert.into());
        self
    }

    /// Sets `password`.
    #[must_use]
    pub fn password(mut self, password: impl Into<String>) -> Self {
        self.password = Some(password.into());
        self
    }

    /// Sets `password_secret_id`.
    #[must_use]
    pub fn password_secret_id(mut self, password_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.password_secret_id = Some(password_secret_id.into());
        self
    }

    /// Sets `use_tls`.
    #[must_use]
    pub fn use_tls(mut self, use_tls: impl Into<bool>) -> Self {
        self.use_tls = Some(use_tls.into());
        self
    }
}
