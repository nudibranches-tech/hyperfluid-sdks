// this file is @generated
use serde::{Deserialize, Serialize};

use super::condition::Condition;

/// An org-global authorization guardrail (the restrictive counterpart to a
/// per-principal [`Grant`]). For any request matching `(action, resource)`,
/// access is denied unless every requirement holds — evaluated for *all*
/// principals, ANDed into the decision after the identity allow/deny pass.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrganizationPolicy {
    /// Action pattern: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`).
    pub action: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// All must hold for access; otherwise the guardrail denies.
    pub requirements: Vec<Condition>,

    /// Resource id pattern within `resource_type` (exact / ancestor folder /
    /// `*`-suffixed wildcard, e.g. `prod/asia/*`).
    pub resource_id: String,

    pub resource_type: String,

    /// Two-tier key — see `Grant::resource_uuid`. `Some` = attached (the
    /// bucket-policy analogue, immune to slug-reuse snap-back); `None` = the
    /// org-global SCP pattern.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_uuid: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationPolicy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        requirements: Vec<Condition>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            description: None,
            id,
            organization_id,
            requirements,
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            resource_uuid: None,
            extra: serde_json::Map::new(),
        }
    }
}
