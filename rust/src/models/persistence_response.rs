// this file is @generated
use serde::{Deserialize, Serialize};

/// One persistent volume attached to the container, as returned to the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PersistenceResponse {
    pub mount_path: String,

    pub name: String,

    pub size: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersistenceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            storage_class: None,
            extra: serde_json::Map::new(),
        }
    }
}
