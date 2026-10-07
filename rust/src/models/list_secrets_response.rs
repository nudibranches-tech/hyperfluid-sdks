// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_metadata_response::SecretMetadataResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListSecretsResponse {
    /// Immediate sub-directory names under `current_path` (single-level listings only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub common_prefixes: Option<Vec<String>>,

    /// The prefix the server used to compute this listing (echoed back for the UI).
    pub current_path: String,

    pub secrets: Vec<SecretMetadataResponse>,

    /// Total number of secrets matching the filter, ignoring pagination.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListSecretsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current_path: impl Into<String>,
        secrets: Vec<SecretMetadataResponse>,
        total: i64,
    ) -> Self {
        Self {
            common_prefixes: None,
            current_path: current_path.into(),
            secrets,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
