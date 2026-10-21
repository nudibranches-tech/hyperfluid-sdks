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

    /// Sets `allowed_content_types`.
    #[must_use]
    pub fn allowed_content_types(mut self, allowed_content_types: impl Into<Vec<String>>) -> Self {
        self.allowed_content_types = Some(allowed_content_types.into());
        self
    }

    /// Sets `antivirus`.
    #[must_use]
    pub fn antivirus(mut self, antivirus: impl Into<AntivirusConfig>) -> Self {
        self.antivirus = Some(antivirus.into());
        self
    }

    /// Sets `auth_policy`.
    #[must_use]
    pub fn auth_policy(mut self, auth_policy: impl Into<EmailAuthPolicy>) -> Self {
        self.auth_policy = Some(auth_policy.into());
        self
    }

    /// Sets `blocked_content_types`.
    #[must_use]
    pub fn blocked_content_types(mut self, blocked_content_types: impl Into<Vec<String>>) -> Self {
        self.blocked_content_types = Some(blocked_content_types.into());
        self
    }

    /// Sets `max_attachment_bytes`.
    #[must_use]
    pub fn max_attachment_bytes(mut self, max_attachment_bytes: impl Into<i64>) -> Self {
        self.max_attachment_bytes = Some(max_attachment_bytes.into());
        self
    }

    /// Sets `max_email_bytes`.
    #[must_use]
    pub fn max_email_bytes(mut self, max_email_bytes: impl Into<i64>) -> Self {
        self.max_email_bytes = Some(max_email_bytes.into());
        self
    }
}
