// this file is @generated
use serde::{Deserialize, Serialize};

use super::{secret_scope::SecretScope, secret_type::SecretType};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSecretRequestBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10
    /// segments of at least 3 characters each.
    ///
    /// With `scope: user` this is a **leaf**: the stored name becomes
    /// `users/<your oidc sub>/<name>`, so the budget left for it is 212
    /// characters and 8 segments. `users` is a reserved top-level segment and is
    /// refused in either scope. Every response echoes the full stored name.
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scope: Option<SecretScope>,

    pub secret_type: SecretType,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    pub value: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSecretRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, secret_type: SecretType, value: serde_json::Value) -> Self {
        Self {
            description: None,
            name: name.into(),
            scope: None,
            secret_type,
            tags: None,
            value,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<SecretScope>) -> Self {
        self.scope = Some(scope.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
