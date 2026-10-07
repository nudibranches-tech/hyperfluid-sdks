// this file is @generated
use serde::{Deserialize, Serialize};

/// One previewable port. `declared` and `detected` are independent: a declared
/// port with nothing listening is still offered (the user may be about to start
/// the dev server), and a detected port nobody declared is offered too.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PreviewPort {
    /// In the workstation's `spec.preview.ports`.
    pub declared: bool,

    /// Answering HTTP inside the pod right now, per `hf-ws-daemon`. Always
    /// `false` when the daemon is unreachable — the console cannot tell "not
    /// listening" from "cannot ask".
    pub detected: bool,

    pub port: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(declared: bool, detected: bool, port: i32) -> Self {
        Self {
            declared,
            detected,
            port,
            extra: serde_json::Map::new(),
        }
    }
}
