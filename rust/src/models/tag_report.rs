// this file is @generated
use serde::{Deserialize, Serialize};

use super::matching_tag::MatchingTag;

/// How a tag pattern read the repository's tags.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TagReport {
    /// Tags the pattern does not read (at most 50).
    pub ignored: Vec<String>,

    pub ignored_count: i64,

    /// Matching tags, highest version first (at most 50).
    pub matching: Vec<MatchingTag>,

    pub matching_count: i64,

    /// The tag that would be deployed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub selected: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ignored: Vec<String>,
        ignored_count: i64,
        matching: Vec<MatchingTag>,
        matching_count: i64,
    ) -> Self {
        Self {
            ignored,
            ignored_count,
            matching,
            matching_count,
            selected: None,
            extra: serde_json::Map::new(),
        }
    }
}
