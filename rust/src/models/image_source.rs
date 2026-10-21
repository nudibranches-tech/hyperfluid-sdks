// this file is @generated
use serde::{Deserialize, Serialize};

use super::git_image_source::GitImageSource;

/// Where a `ContainerApp`'s main image comes from when it is not set literally
/// in `spec.image`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ImageSource {
    pub git: GitImageSource,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(git: GitImageSource) -> Self {
        Self {
            git,
            extra: serde_json::Map::new(),
        }
    }
}
