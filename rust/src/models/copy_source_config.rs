// this file is @generated
use serde::{Deserialize, Serialize};

use super::import_api_extra_filter::ImportApiExtraFilter;

/// Copy pipeline source configuration (Import API)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopySourceConfig {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub extra_filter: Option<ImportApiExtraFilter>,

    /// Import API Key for authentication
    pub import_api_key: String,

    /// Import API URL (source endpoint)
    pub import_api_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopySourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(import_api_key: impl Into<String>, import_api_url: impl Into<String>) -> Self {
        Self {
            extra_filter: None,
            import_api_key: import_api_key.into(),
            import_api_url: import_api_url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `extra_filter`.
    #[must_use]
    pub fn extra_filter(mut self, extra_filter: impl Into<ImportApiExtraFilter>) -> Self {
        self.extra_filter = Some(extra_filter.into());
        self
    }
}
