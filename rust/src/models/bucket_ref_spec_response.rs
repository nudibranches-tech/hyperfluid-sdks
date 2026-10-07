// this file is @generated
use serde::{Deserialize, Serialize};

use super::bucket_field::BucketField;

/// An env var whose value is one fact about an `HFBucket` of the harbor,
/// resolved by the operator (`valueFrom.bucket`). Listed apart from
/// `secret_refs` so the UI never renders it as a secret-manager entry with an
/// empty name.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BucketRefSpecResponse {
    /// `HFBucket` CR name in the harbor's org namespace.
    pub bucket_name: String,

    pub env_var_name: String,

    pub field: BucketField,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketRefSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        env_var_name: impl Into<String>,
        field: BucketField,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            env_var_name: env_var_name.into(),
            field,
            extra: serde_json::Map::new(),
        }
    }
}
