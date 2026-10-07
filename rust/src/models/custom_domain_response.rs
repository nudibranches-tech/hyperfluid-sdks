// this file is @generated
use serde::{Deserialize, Serialize};

/// Combined spec + status for one `customDomains[]` entry, returned to the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomDomainResponse {
    /// Live TLS Secret backing the route (either user-provided or cert-manager-issued).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub certificate_secret_name: Option<String>,

    pub fqdn: String,

    /// Operator-supplied explanation for every non-`ready` state.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Addresses this FQDN currently resolves to, as last observed by the operator.
    /// Populated when the entry is stuck in `pendingDns`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub observed_addresses: Option<Vec<String>>,

    /// Per-domain lifecycle from `status.customDomains[]`. One of
    /// `pendingVerification`, `conflict`, `pendingDns`, `provisioning`, `ready`,
    /// `error`. `None` until the operator has reconciled this entry.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub state: Option<String>,

    /// IPv4 address the user must point this FQDN at with an `A` record.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub target: Option<String>,

    /// `"acme"` or `"secret"`.
    pub tls_mode: String,

    /// User-provided TLS Secret name when `tls_mode == "secret"`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tls_secret_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, tls_mode: impl Into<String>) -> Self {
        Self {
            certificate_secret_name: None,
            fqdn: fqdn.into(),
            message: None,
            observed_addresses: None,
            state: None,
            target: None,
            tls_mode: tls_mode.into(),
            tls_secret_name: None,
            extra: serde_json::Map::new(),
        }
    }
}
