// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchManagedPostgresqlUserCrdRequestBody {
    /// Optional description (DB-only).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub permission_level: Option<Option<PermissionLevel>>,

    /// User-defined tags (DB-only).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchManagedPostgresqlUserCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            permission_level: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }
}
