// this file is @generated
use serde::{Deserialize, Serialize};

use super::container_app_image_synced_log::ContainerAppImageSyncedLog;

/// A ContainerApp's Git source resolved a new image and rolled it out
/// (ADR-0052 §7): pushing to the tracked branch or tag is deploy access, so
/// every such change is attributed to the commit and its author.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventContainerAppImageSyncedVariant {
    pub data: ContainerAppImageSyncedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventContainerAppImageSyncedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ContainerAppImageSyncedLog) -> Self {
        Self {
            data,
            r#type: "container_app_image_synced".into(),
            extra: serde_json::Map::new(),
        }
    }
}
