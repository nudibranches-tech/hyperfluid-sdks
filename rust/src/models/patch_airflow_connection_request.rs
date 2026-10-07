// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchAirflowConnectionRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub bucket_ref: Option<Option<String>>,

    /// Travels with `trino_ref`, never alone: a target edit replaces the whole
    /// payload (see the `PATCH` handler), so changing the catalog of a Trino
    /// connection names its dock again in the same request. The console form
    /// reads both back from the projection, so it always has them to send.
    ///
    /// Same charset as the create body's, and checked for the same reason.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub catalog: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub managed_postgresql_ref: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub permission_level: Option<Option<PermissionLevel>>,

    /// A collision challenge copied from the current safe projection. The
    /// controller consumes it once after its own final observation.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub takeover_challenge: Option<Option<uuid::Uuid>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub trino_ref: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchAirflowConnectionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            bucket_ref: None,
            catalog: None,
            managed_postgresql_ref: None,
            permission_level: None,
            takeover_challenge: None,
            trino_ref: None,
            extra: serde_json::Map::new(),
        }
    }
}
