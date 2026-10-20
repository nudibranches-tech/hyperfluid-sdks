// this file is @generated
use serde::{Deserialize, Serialize};

use super::git_image_source::GitImageSource;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PreviewImageSourceRequest {
    /// Name of the app being created: the container key when
    /// `source.container` is not set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub app_name: Option<String>,

    pub source: GitImageSource,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewImageSourceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: GitImageSource) -> Self {
        Self {
            app_name: None,
            source,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `app_name`.
    #[must_use]
    pub fn app_name(mut self, app_name: impl Into<String>) -> Self {
        self.app_name = Some(app_name.into());
        self
    }
}
