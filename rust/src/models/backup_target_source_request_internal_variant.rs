// this file is @generated
use serde::{Deserialize, Serialize};

/// Backup written to a bucket of this environment, on whichever storage
/// backend the bucket lives. The operator resolves the endpoint, bucket
/// name, and credentials at reconcile time, through the bucket's own
/// storage gateway. The bucket must already exist, belong to this
/// environment, and sit on a backend the organization's grant covers for
/// it (403 otherwise).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct BackupTargetSourceRequestInternalVariant {
    /// The bucket's object name (e.g. `"my-harbor-backup"`), as the
    /// bucket routes and `HFBucket` name it. The bucket must already exist.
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
