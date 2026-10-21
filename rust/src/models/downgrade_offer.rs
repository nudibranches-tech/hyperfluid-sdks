// this file is @generated
use serde::{Deserialize, Serialize};

/// A lower tag than the running one, deployed only on an explicit request.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DowngradeOffer {
    /// The tag the app runs, no longer the highest match.
    pub running: String,

    /// The highest tag that still matches.
    pub tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DowngradeOffer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(running: impl Into<String>, tag: impl Into<String>) -> Self {
        Self {
            running: running.into(),
            tag: tag.into(),
            extra: serde_json::Map::new(),
        }
    }
}
