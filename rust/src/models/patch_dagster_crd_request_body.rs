// this file is @generated
use serde::{Deserialize, Serialize};

use super::node_tier::NodeTier;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchDagsterCrdRequestBody {
    /// Image of the user-code (code location) gRPC server.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub code_location_image: Option<Option<String>>,

    /// Optional description (DB-only, not stored in the CRD).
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
    pub node_tier: Option<Option<NodeTier>>,

    /// Sleep mode: scale webserver + daemon to 0.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub sleep_mode: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in the CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Number of Dagster webserver replicas (0-10).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub webserver_replicas: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchDagsterCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            code_location_image: None,
            description: None,
            node_tier: None,
            sleep_mode: None,
            tags: None,
            webserver_replicas: None,
            extra: serde_json::Map::new(),
        }
    }
}
