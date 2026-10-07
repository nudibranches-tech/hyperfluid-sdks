// this file is @generated
use serde::{Deserialize, Serialize};

/// A summary of a data container
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataContainerOverview {
    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub kind: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataContainerOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        kind: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            id,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
