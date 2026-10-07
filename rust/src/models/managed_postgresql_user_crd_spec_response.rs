// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlUserCrdSpecResponse {
    pub cluster_name: String,

    pub permission_level: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlUserCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cluster_name: impl Into<String>,
        permission_level: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            cluster_name: cluster_name.into(),
            permission_level: permission_level.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}
