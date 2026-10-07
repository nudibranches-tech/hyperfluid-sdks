// this file is @generated
use serde::{Deserialize, Serialize};

/// A persisted authorization grant. Exactly one of `role_id` / `permission_id`
/// is set (role-bundle grant vs fine-grained grant). The resource *type* is not
/// stored: it is derived from each permission's family at projection time, so a
/// grant can't drift from the permission it gates.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Grant {
    /// Optional principal-attribute condition (JSONB), echoed verbatim.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub condition: Option<serde_json::Value>,

    /// `"allow"` | `"deny"`.
    pub effect: String,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_id: Option<uuid::Uuid>,

    pub principal_id: uuid::Uuid,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Two-tier key. `Some` = ATTACHED tier: bound to one concrete resource by
    /// its immutable DB id, so it survives a slug rename and is cascade-GC'd by
    /// exact uuid match on that resource's delete (and `scope_path` is that
    /// resource's exact path, never a wildcard). `None` = PATTERN tier: keyed
    /// only by `scope_path`. Never enters the OPA projection — GC/identity only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_uuid: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub role_id: Option<uuid::Uuid>,

    /// A path in the org's resource tree the grant is scoped to: exact, an
    /// ancestor folder (matches descendants), or a `*`-suffixed wildcard. `None`
    /// = org-wide. The enforcement key the OPA projection composes into an HRN.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Grant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effect: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        principal_id: uuid::Uuid,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            condition: None,
            effect: effect.into(),
            id,
            organization_id,
            permission_id: None,
            principal_id,
            principal_type: principal_type.into(),
            resource_uuid: None,
            role_id: None,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}
