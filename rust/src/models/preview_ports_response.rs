// this file is @generated
use serde::{Deserialize, Serialize};

use super::{preview_port::PreviewPort, skipped_preview_port::SkippedPreviewPort};

/// Declared ports first, in their configured order, then detected-only ports
/// ascending. The picker defaults to the first entry, so this ordering is part
/// of the contract.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PreviewPortsResponse {
    pub ports: Vec<PreviewPort>,

    pub skipped: Vec<SkippedPreviewPort>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewPortsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ports: Vec<PreviewPort>, skipped: Vec<SkippedPreviewPort>) -> Self {
        Self {
            ports,
            skipped,
            extra: serde_json::Map::new(),
        }
    }
}
