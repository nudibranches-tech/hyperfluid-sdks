// this file is @generated
use serde::{Deserialize, Serialize};

use super::test_oci_login_failure_reason::TestOciLoginFailureReason;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TestOciLoginFailure {
    pub code: String,

    pub message: String,

    pub reason: TestOciLoginFailureReason,

    pub registry: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestOciLoginFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        code: impl Into<String>,
        message: impl Into<String>,
        reason: TestOciLoginFailureReason,
        registry: impl Into<String>,
    ) -> Self {
        Self {
            code: code.into(),
            message: message.into(),
            reason,
            registry: registry.into(),
            extra: serde_json::Map::new(),
        }
    }
}
