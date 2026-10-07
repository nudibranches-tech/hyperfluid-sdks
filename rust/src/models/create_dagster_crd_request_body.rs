// this file is @generated
use serde::{Deserialize, Serialize};

use super::node_tier::NodeTier;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDagsterCrdRequestBody {
    /// Image of the user-code (code location) gRPC server. When omitted, the
    /// operator-default image is used.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub code_location_image: Option<String>,

    /// Name of an existing object-storage bucket for Dagster compute logs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub compute_log_bucket: Option<String>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub node_tier: Option<NodeTier>,

    /// Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    /// Dagster's run/event/schedule storage. When omitted, the operator
    /// provisions a dedicated `ManagedPostgreSQL`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub postgres_ref: Option<String>,

    /// Sleep mode: scale webserver + daemon to 0 (schedules stop firing).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sleep_mode: Option<bool>,

    /// User-defined tags (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Number of Dagster webserver replicas (0-10).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub webserver_replicas: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDagsterCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            code_location_image: None,
            compute_log_bucket: None,
            description: None,
            name: name.into(),
            node_tier: None,
            postgres_ref: None,
            sleep_mode: None,
            tags: None,
            webserver_replicas: None,
            extra: serde_json::Map::new(),
        }
    }
}
