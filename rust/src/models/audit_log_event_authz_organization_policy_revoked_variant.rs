// this file is @generated
use serde::{Deserialize, Serialize};

use super::authz_organization_policy_revoked_log::AuthzOrganizationPolicyRevokedLog;

/// A guardrail (`organization_policy`) was removed by cascade-GC when its
/// resource subtree was deleted. Audited because dropping a deny-unless
/// guardrail *widens* access.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventAuthzOrganizationPolicyRevokedVariant {
    pub data: AuthzOrganizationPolicyRevokedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventAuthzOrganizationPolicyRevokedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: AuthzOrganizationPolicyRevokedLog) -> Self {
        Self {
            data,
            r#type: "authz_organization_policy_revoked".into(),
            extra: serde_json::Map::new(),
        }
    }
}
