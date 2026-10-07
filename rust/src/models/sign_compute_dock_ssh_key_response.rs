// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SignComputeDockSshKeyResponse {
    /// The signed OpenSSH user certificate (`ssh-...-cert-v01@openssh.com ...`),
    /// to be written next to the caller's private key as `*-cert.pub`.
    pub certificate: String,

    /// The single principal the certificate is valid for — derived from the
    /// authenticated caller, never from the request.
    pub principal: String,

    /// Certificate lifetime in seconds (3h). The certificate cannot be renewed.
    pub ttl_seconds: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignComputeDockSshKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        certificate: impl Into<String>,
        principal: impl Into<String>,
        ttl_seconds: i32,
    ) -> Self {
        Self {
            certificate: certificate.into(),
            principal: principal.into(),
            ttl_seconds,
            extra: serde_json::Map::new(),
        }
    }
}
