// this file is @generated
use serde::{Deserialize, Serialize};

use super::object_instance::ObjectInstance;

/// A page of instances plus the cursor echoed back and whether more rows exist.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct InstancePage {
    /// `true` when the backing table has at least one more row past this page
    /// (computed by over-fetching one row, so it needs no `COUNT(*)`).
    pub has_more: bool,

    pub instances: Vec<ObjectInstance>,

    pub limit: i64,

    pub object_type_id: uuid::Uuid,

    pub offset: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstancePage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        has_more: bool,
        instances: Vec<ObjectInstance>,
        limit: i64,
        object_type_id: uuid::Uuid,
        offset: i64,
    ) -> Self {
        Self {
            has_more,
            instances,
            limit,
            object_type_id,
            offset,
            extra: serde_json::Map::new(),
        }
    }
}
