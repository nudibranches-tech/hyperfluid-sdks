// this file is @generated
use serde::{Deserialize, Serialize};

use super::test_image_pull_failure_reason::TestImagePullFailureReason;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TestImagePullFailure {
    /// Stable identifier the frontend can branch on.
    pub code: String,

    /// Human-readable detail, mostly for surfacing in the UI.
    pub message: String,

    pub reason: TestImagePullFailureReason,

    /// Registry host the request was made against.
    pub registry: String,

    /// Repository portion of the reference.
    pub repository: String,

    /// Tag (or digest) portion of the reference.
    pub tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        code: impl Into<String>,
        message: impl Into<String>,
        reason: TestImagePullFailureReason,
        registry: impl Into<String>,
        repository: impl Into<String>,
        tag: impl Into<String>,
    ) -> Self {
        Self {
            code: code.into(),
            message: message.into(),
            reason,
            registry: registry.into(),
            repository: repository.into(),
            tag: tag.into(),
            extra: serde_json::Map::new(),
        }
    }
}
