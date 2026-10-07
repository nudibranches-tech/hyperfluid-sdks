// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_origin::ResourceOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfBucketView {
    /// RFC 3339 timestamp of when the HFBucket CR was created in the cluster.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<String>,

    pub harbor_name: String,

    pub name: String,

    pub namespace: String,

    /// True when the operator has marked the bucket as Ready in `.status`.
    pub ready: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceOrigin>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_message: Option<String>,

    /// Storage zone the bucket lives in (`"default"` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfBucketView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_name: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        ready: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            created_at: None,
            harbor_name: harbor_name.into(),
            name: name.into(),
            namespace: namespace.into(),
            ready,
            source: None,
            status_message: None,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
