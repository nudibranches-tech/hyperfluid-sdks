// this file is @generated
use serde::{Deserialize, Serialize};

/// One fully-resolved effective permission for a principal: a permission the
/// principal can exercise — directly, expanded from a role bundle, or inherited
/// through a group — together with the scope it applies at and its effect. This
/// is the exact projection the OPA enforcement reads, filtered to one subject,
/// so the "resolved access" preview can never drift from what is enforced.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResolvedGrant {
    /// `true` when the grant carries a principal-attribute condition, so the
    /// effective access is conditional rather than unconditional.
    pub conditional: bool,

    /// `"allow"` | `"deny"`.
    pub effect: String,

    /// `resource:action` permission key.
    pub permission_key: String,

    /// Scope key within the family (a harbor slug, a folder path, or a `*`
    /// wildcard); `None` with `resource_type` = organization-wide.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_id: Option<String>,

    /// Resource family the scope targets; `None` = organization-wide.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_type: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResolvedGrant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditional: bool,
        effect: impl Into<String>,
        permission_key: impl Into<String>,
    ) -> Self {
        Self {
            conditional,
            effect: effect.into(),
            permission_key: permission_key.into(),
            resource_id: None,
            resource_type: None,
            extra: serde_json::Map::new(),
        }
    }
}
