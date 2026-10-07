// this file is @generated
use serde::{Deserialize, Serialize};

use super::{antivirus_config::AntivirusConfig, email_auth_policy::EmailAuthPolicy};

/// Security policy applied to every email, regardless of transport.
/// Verdicts from SPF/DKIM/DMARC are always surfaced in attachment metadata so downstream
/// consumers can apply their own policy on top of whatever the pipeline enforces.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct InboundEmailSecurityConfig {
    /// If set, only these MIME content-types are accepted.
    /// Takes precedence over `blocked_content_types`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowed_content_types: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub antivirus: Option<AntivirusConfig>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub auth_policy: Option<EmailAuthPolicy>,

    /// MIME content-types that are always rejected (e.g. `["application/x-msdownload"]`).
    /// Matched as a prefix so `"application/x-"` blocks all `application/x-*` types.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub blocked_content_types: Option<Vec<String>>,

    /// Maximum size in bytes for a single attachment. `null` = unlimited.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_attachment_bytes: Option<i64>,

    /// Maximum total raw email size in bytes. `null` = unlimited.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_email_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboundEmailSecurityConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowed_content_types: None,
            antivirus: None,
            auth_policy: None,
            blocked_content_types: None,
            max_attachment_bytes: None,
            max_email_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}
