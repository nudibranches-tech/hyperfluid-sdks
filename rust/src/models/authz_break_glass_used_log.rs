// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for a break-glass bypass. One entry per authorized request that
/// resolved via the platform recovery subject.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuthzBreakGlassUsedLog {
    /// The action that was allowed (`<resource_type>:<action>`).
    pub action: String,

    /// Canonical HRN of the targeted resource.
    pub resource_hrn: String,

    /// The break-glass subject that was used.
    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthzBreakGlassUsedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        resource_hrn: impl Into<String>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            resource_hrn: resource_hrn.into(),
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}
