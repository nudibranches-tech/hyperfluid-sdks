// this file is @generated
use serde::{Deserialize, Serialize};

/// FileSorter routing configuration
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct FileSorterRoutingConfig {
    /// Default category if no label matches
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default_category: Option<String>,

    /// Regex to extract prefix from source path (single capture group)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_prefix_regex: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterRoutingConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_category: None,
            source_prefix_regex: None,
            extra: serde_json::Map::new(),
        }
    }
}
