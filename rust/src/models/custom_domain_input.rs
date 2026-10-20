// this file is @generated
use serde::{Deserialize, Serialize};

use super::custom_domain_tls_mode_input::CustomDomainTlsModeInput;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CustomDomainInput {
    /// FQDN to expose, e.g. `app.acme.com`.
    pub fqdn: String,

    pub tls_mode: CustomDomainTlsModeInput,

    /// Required when `tls_mode == "secret"`; ignored otherwise.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tls_secret_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, tls_mode: CustomDomainTlsModeInput) -> Self {
        Self {
            fqdn: fqdn.into(),
            tls_mode,
            tls_secret_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tls_secret_name`.
    #[must_use]
    pub fn tls_secret_name(mut self, tls_secret_name: impl Into<String>) -> Self {
        self.tls_secret_name = Some(tls_secret_name.into());
        self
    }
}
