// this file is @generated
use serde::{Deserialize, Serialize};

/// One init container, as returned to the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct InitContainerResponse {
    pub args: Vec<String>,

    pub command: Vec<String>,

    /// `None` when this init container follows the app's own image.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_repository: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_tag: Option<String>,

    pub inherit_env: bool,

    pub mount_persistence: bool,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InitContainerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        args: Vec<String>,
        command: Vec<String>,
        inherit_env: bool,
        mount_persistence: bool,
        name: impl Into<String>,
    ) -> Self {
        Self {
            args,
            command,
            image_repository: None,
            image_tag: None,
            inherit_env,
            mount_persistence,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
