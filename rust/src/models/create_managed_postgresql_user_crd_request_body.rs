// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateManagedPostgresqlUserCrdRequestBody {
    /// Optional description (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_level: Option<PermissionLevel>,

    /// User-defined tags (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Postgres role name. Lowercase letters, digits and underscores; must start
    /// with a letter or underscore. The CRD `metadata.name` is derived by
    /// replacing `_` with `-`, so the same identifier shows up in the UI, the
    /// Postgres cluster, and Kubernetes.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlUserCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(username: impl Into<String>) -> Self {
        Self {
            description: None,
            permission_level: None,
            tags: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `permission_level`.
    #[must_use]
    pub fn permission_level(mut self, permission_level: impl Into<PermissionLevel>) -> Self {
        self.permission_level = Some(permission_level.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
