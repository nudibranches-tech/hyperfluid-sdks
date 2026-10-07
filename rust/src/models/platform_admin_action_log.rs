// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for a cockpit mutation. `actor` is the platform admin's
/// email (fallback: Keycloak sub); `action` is a stable machine key
/// (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
/// `feature_override_cleared`); `details` carries the action-specific payload
/// as string key/values (new plan slug, the limits written, the flag…) —
/// stringly-typed so the event enum keeps its `Eq` derive.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PlatformAdminActionLog {
    pub action: String,

    pub actor: String,

    pub details: std::collections::HashMap<String, serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlatformAdminActionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        actor: impl Into<String>,
        details: std::collections::HashMap<String, serde_json::Value>,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            details,
            extra: serde_json::Map::new(),
        }
    }
}
