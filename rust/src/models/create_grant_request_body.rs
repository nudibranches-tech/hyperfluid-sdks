// this file is @generated
use serde::{Deserialize, Serialize};

use super::effect::Effect;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateGrantRequestBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub effect: Option<Effect>,

    pub permission_id: uuid::Uuid,

    /// Optional exact-resource anchor: the immutable DB id of the one resource
    /// this grant targets. Set it (with `scope_path` = that resource's exact path,
    /// no wildcard) for a grant managed from the resource itself — it then
    /// survives a slug rename and is cascade-removed when the resource is deleted.
    /// Omit for a path/pattern grant.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_uuid: Option<uuid::Uuid>,

    /// Optional scope: a path in the org resource tree (exact, an ancestor
    /// folder, or a `*`-suffixed wildcard), interpreted within the permission's
    /// own resource family. Omit (or empty) for an org-wide grant. The resource
    /// *type* is derived from `permission_id` — never sent — so a grant's type
    /// can't drift from the permission it gates.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGrantRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permission_id: uuid::Uuid) -> Self {
        Self {
            effect: None,
            permission_id,
            resource_uuid: None,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `effect`.
    #[must_use]
    pub fn effect(mut self, effect: impl Into<Effect>) -> Self {
        self.effect = Some(effect.into());
        self
    }

    /// Sets `resource_uuid`.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets `scope_path`.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }
}
