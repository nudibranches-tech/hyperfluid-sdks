// this file is @generated
use serde::{Deserialize, Serialize};

use super::platform_admin_action_log::PlatformAdminActionLog;

/// A platform administrator changed org-level commercial state from the
/// cockpit (plan, quota overrides, feature toggles). The actor is the
/// VALIDATED platform-realm JWT subject, recorded at the mutation site.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventPlatformAdminActionVariant {
    pub data: PlatformAdminActionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventPlatformAdminActionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: PlatformAdminActionLog) -> Self {
        Self {
            data,
            r#type: "platform_admin_action".into(),
            extra: serde_json::Map::new(),
        }
    }
}
