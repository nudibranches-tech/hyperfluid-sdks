// this file is @generated
use serde::{Deserialize, Serialize};

/// A tag the pattern matched, with the version it read.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MatchingTag {
    pub name: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatchingTag {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, version: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
