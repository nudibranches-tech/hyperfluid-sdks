// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// Poll an IMAP mailbox for new messages
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct InboundEmailSourceConfigImapVariant {
    /// Optional PEM-encoded CA certificate for TLS verification
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ca_cert: Option<String>,

    /// Whether to process all messages (true) or only those with attachments (false)
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub password: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub password_secret: Option<SecretRef>,

    /// IMAP server port (usually 993 for SSL/TLS)
    pub port: i32,

    /// Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub use_tls: Option<bool>,

    /// IMAP username
    pub username: String,

    pub transport: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
