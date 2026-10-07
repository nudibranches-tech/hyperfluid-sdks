// this file is @generated
use serde::{Deserialize, Serialize};

/// An `EgressAllowlist` CR as returned by the harbor-scoped egress-allowlists API.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EgressAllowlistResponse {
    /// RFC 3339 creation timestamp, straight off `metadata.creationTimestamp`
    /// (same string-passthrough as `buckets::HFBucketView::created_at` — avoids
    /// a `k8s_openapi::jiff` <-> `chrono` conversion for a display-only field).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    pub fqdns: Vec<String>,

    /// Kubernetes CRD name — the identifier referenced from
    /// `DevWorkstation.spec.network.allowlists`.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressAllowlistResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdns: Vec<String>, name: impl Into<String>) -> Self {
        Self {
            created_at: None,
            description: None,
            display_name: None,
            fqdns,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
