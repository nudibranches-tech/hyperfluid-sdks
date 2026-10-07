// this file is @generated
use serde::{Deserialize, Serialize};

/// A listening port the daemon deliberately did not offer. Diagnostics for the
/// UI ("bound to 127.0.0.1 only" / "does not speak HTTP"); never previewable.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SkippedPreviewPort {
    pub port: i32,

    /// `loopback_only` | `not_http` today, free-form by contract: render an
    /// unrecognised value with a default branch rather than assuming a closed
    /// set (a pod keeps the daemon image it was created with).
    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkippedPreviewPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, reason: impl Into<String>) -> Self {
        Self {
            port,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}
