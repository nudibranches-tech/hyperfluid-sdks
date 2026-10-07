// this file is @generated
use serde::{Deserialize, Serialize};

/// Backup written to the harbor's default per-org Ceph bucket. The operator
/// resolves the endpoint, bucket name, and credentials at reconcile time from
/// the OrgStorage → HarborStorageBinding chain. The named HFBucket CR must
/// exist in the harbor's org namespace.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct BackupTargetSourceRequestInternalVariant {
    /// Name of the HFBucket CR in the harbor's org namespace
    /// (e.g. `"my-harbor-backup"`). The bucket must already exist.
    pub bucket_name: String,

    pub mode: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetSourceRequestInternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            mode: "internal".into(),
            extra: serde_json::Map::new(),
        }
    }
}
