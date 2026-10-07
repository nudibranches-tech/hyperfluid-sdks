// this file is @generated
use serde::{Deserialize, Serialize};

use super::authz_break_glass_used_log::AuthzBreakGlassUsedLog;

/// A request was allowed via the platform break-glass bypass. Audited
/// unconditionally: this is the one path that overrides deny and guardrails.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventAuthzBreakGlassUsedVariant {
    pub data: AuthzBreakGlassUsedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventAuthzBreakGlassUsedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: AuthzBreakGlassUsedLog) -> Self {
        Self {
            data,
            r#type: "authz_break_glass_used".into(),
            extra: serde_json::Map::new(),
        }
    }
}
