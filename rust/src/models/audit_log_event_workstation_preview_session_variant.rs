// this file is @generated
use serde::{Deserialize, Serialize};

use super::workstation_preview_session_log::WorkstationPreviewSessionLog;

/// A preview session was opened into a workstation while the organization
/// was in audit mode with `PreviewPosture::Record`. Records that an
/// unrecorded interactive channel was available, and for how long, which
/// is the fact a reviewer needs even without its contents.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationPreviewSessionVariant {
    pub data: WorkstationPreviewSessionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventWorkstationPreviewSessionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: WorkstationPreviewSessionLog) -> Self {
        Self {
            data,
            r#type: "workstation_preview_session".into(),
            extra: serde_json::Map::new(),
        }
    }
}
