// this file is @generated
use serde::{Deserialize, Serialize};

/// Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the
/// console wizard — keep this exact shape: `enabled` is always present,
/// `domain` is the platform mail domain (e.g. `"agents.acme-cloud.eu"`) and
/// `null` when managed mail is disabled.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedMailConfigResponse {
    /// Domain managed mailboxes are provisioned under. `null` iff `enabled`
    /// is false.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub domain: Option<String>,

    /// True when the platform is configured for managed mailboxes
    /// (`HF_MAIL_DOMAIN` set on the console).
    pub enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedMailConfigResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool) -> Self {
        Self {
            domain: None,
            enabled,
            extra: serde_json::Map::new(),
        }
    }
}
