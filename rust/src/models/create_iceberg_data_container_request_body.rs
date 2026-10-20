// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateIcebergDataContainerRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Becomes the `metadata.name` of the `TrinoCatalog` CR and the Trino
    /// catalog name: lowercase letters, digits and `-`, starting and ending
    /// with a letter or digit (e.g. `open-data-catalog`).
    pub name: String,

    pub s3_bucket: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIcebergDataContainerRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        name: impl Into<String>,
        s3_bucket: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            name: name.into(),
            s3_bucket: s3_bucket.into(),
            extra: serde_json::Map::new(),
        }
    }
}
