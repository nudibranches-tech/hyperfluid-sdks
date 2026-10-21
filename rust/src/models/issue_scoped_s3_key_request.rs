// this file is @generated
use serde::{Deserialize, Serialize};

use super::scoped_bucket_request::ScopedBucketRequest;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct IssueScopedS3KeyRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub label: Option<String>,

    /// The S3 verbs to grant, shared across every bucket in `scopes`, as
    /// permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset
    /// of the data-plane verbs; control-plane verbs are refused.
    pub permissions: Vec<String>,

    /// The buckets (and, per bucket, optional prefixes within it) the key is
    /// confined to. At least one is required. Every bucket here is resolved
    /// under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment)
    /// -- one zone, one Ceph tenant -- so they must all live in that one zone;
    /// the frontend enforces this by only offering same-zone buckets.
    pub scopes: Vec<ScopedBucketRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub zone_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssueScopedS3KeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permissions: Vec<String>, scopes: Vec<ScopedBucketRequest>) -> Self {
        Self {
            label: None,
            permissions,
            scopes,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(label.into());
        self
    }

    /// Sets `zone_id`.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }
}
