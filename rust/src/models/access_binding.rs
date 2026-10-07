// this file is @generated
use serde::{Deserialize, Serialize};

/// One access binding at a resource scope, for the resource-anchored "Access"
/// view (who can do what *here*). A flattened `grants` row joined with the
/// principal's display name and the role/permission name, so the UI can list
/// bindings on a resource without N per-principal lookups. Each binding is a
/// `grants` row, so `grant_id` is what the delete-grant endpoint revokes.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AccessBinding {
    /// `"allow"` | `"deny"`.
    pub effect: String,

    /// The `grants` row id — pass to the delete-grant endpoint to revoke.
    pub grant_id: uuid::Uuid,

    /// `true` when the binding is not attached to exactly this resource but
    /// reaches it through inheritance — an org-wide grant, an ancestor folder,
    /// or a covering wildcard. Inherited bindings are read-only on this resource
    /// (managed on the ancestor they are attached to). Only populated by the
    /// inheritance-aware listing; defaults to `false` for the exact-scope list.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inherited: Option<bool>,

    /// Set when the binding confers a single permission; `permission_key` is its
    /// `resource:action` label.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_key: Option<String>,

    pub principal_id: uuid::Uuid,

    /// Human-readable principal: a user's email or a service account's name
    /// (falls back to the id for an orphaned row).
    pub principal_name: String,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Attached-tier anchor: the concrete resource id when bound from the
    /// resource itself (survives a slug rename). `None` = pattern-tier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_uuid: Option<uuid::Uuid>,

    /// Set when the binding confers a whole role bundle; `role_name` is its label.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub role_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub role_name: Option<String>,

    /// The resource path the binding is scoped to (matches the query `scope_path`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessBinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effect: impl Into<String>,
        grant_id: uuid::Uuid,
        principal_id: uuid::Uuid,
        principal_name: impl Into<String>,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            effect: effect.into(),
            grant_id,
            inherited: None,
            permission_id: None,
            permission_key: None,
            principal_id,
            principal_name: principal_name.into(),
            principal_type: principal_type.into(),
            resource_uuid: None,
            role_id: None,
            role_name: None,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}
