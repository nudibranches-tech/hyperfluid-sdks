// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergConnectorDataContainer {
    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub s3_bucket: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergConnectorDataContainer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        s3_bucket: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            id,
            name: name.into(),
            s3_bucket: s3_bucket.into(),
            extra: serde_json::Map::new(),
        }
    }
}
