// this file is @generated
use serde::{Deserialize, Serialize};

use super::update_g_drive_source_config::UpdateGDriveSourceConfig;

/// GDrive: update the service account, shared drive, folder or
/// destination of an existing connector.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdatePipelineConfigRequestGDriveVariant {
    /// HFBucket CRD name (must be Ready), within the pipeline's existing Harbor
    pub bucket_name: String,

    /// Optional prefix path within the destination bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_prefix: Option<String>,

    /// New cron expression or `"one_off"`. Omit to leave the schedule
    /// unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    /// one-off/recurring switch is refused.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    pub source: UpdateGDriveSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestGDriveVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, source: UpdateGDriveSourceConfig) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            schedule: None,
            source,
            r#type: "g_drive".into(),
            extra: serde_json::Map::new(),
        }
    }
}
