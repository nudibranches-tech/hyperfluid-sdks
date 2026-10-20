// this file is @generated
use serde::{Deserialize, Serialize};

use super::object_delete_failure::ObjectDeleteFailure;

/// What a folder delete actually did. A partial delete is reported, never
/// rounded up to success.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeletePrefixResult {
    /// Objects removed under the prefix, nested folders included.
    pub deleted: i64,

    /// Objects the store refused to delete (object lock, policy, …), at most
    /// the first 1000 of them.
    pub failed: Vec<ObjectDeleteFailure>,

    /// How many objects the store refused in total, listed or not.
    pub failed_count: i64,

    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePrefixResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        deleted: i64,
        failed: Vec<ObjectDeleteFailure>,
        failed_count: i64,
        prefix: impl Into<String>,
    ) -> Self {
        Self {
            deleted,
            failed,
            failed_count,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}
