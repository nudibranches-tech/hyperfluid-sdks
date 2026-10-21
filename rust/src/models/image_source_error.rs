// this file is @generated
use serde::{Deserialize, Serialize};

use super::resolve_failure_reason::ResolveFailureReason;

/// Why a check produced no image.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageSourceError {
    pub message: String,

    pub reason: ResolveFailureReason,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSourceError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, reason: ResolveFailureReason) -> Self {
        Self {
            message: message.into(),
            reason,
            extra: serde_json::Map::new(),
        }
    }
}
