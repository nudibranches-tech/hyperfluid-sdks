// this file is @generated
use serde::{Deserialize, Serialize};

use super::platform::Platform;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VersionEntry {
    pub platforms: Vec<Platform>,

    pub protocols: Vec<String>,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VersionEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        platforms: Vec<Platform>,
        protocols: Vec<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            platforms,
            protocols,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
