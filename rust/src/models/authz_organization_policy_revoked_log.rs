// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for a guardrail removed by cascade-GC on resource delete.
/// One entry is written per removed guardrail.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuthzOrganizationPolicyRevokedLog {
    /// The removed guardrail's action pattern (e.g. `secret:*` or `*`).
    pub action: String,

    /// Id of the removed guardrail.
    pub policy_id: uuid::Uuid,

    /// The removed guardrail's resource-id pattern (e.g. `team-a/*`).
    pub resource_pattern: String,

    /// Canonical path of the deleted resource (e.g. `team-a` or `team-a/sales-db`).
    pub triggering_resource_path: String,

    /// Resource family whose deletion triggered the cascade (e.g. `harbor`).
    pub triggering_resource_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthzOrganizationPolicyRevokedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        policy_id: uuid::Uuid,
        resource_pattern: impl Into<String>,
        triggering_resource_path: impl Into<String>,
        triggering_resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            policy_id,
            resource_pattern: resource_pattern.into(),
            triggering_resource_path: triggering_resource_path.into(),
            triggering_resource_type: triggering_resource_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
