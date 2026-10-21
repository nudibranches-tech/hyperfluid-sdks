// this file is @generated
use serde::{Deserialize, Serialize};

use super::update_g_drive_source_config::UpdateGDriveSourceConfig;

/// Update a GDrive connector's settings. Same contract as
/// [`UpdateSharePointPipelineRequest`] - see it for what is and is not
/// editable and why; the two connectors share one pipeline shape
/// ([`Self`]'s sibling `create_gdrive_pipeline_crd`/`create_sharepoint_pipeline_crd`
/// are deliberately identical, differing only in `source`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UpdateGDrivePipelineRequest {
    /// HFBucket CRD name (must be Ready). The destination is resolved in the
    /// harbor that owns the bucket, which may differ from the pipeline's.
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

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateGDrivePipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, source: UpdateGDriveSourceConfig) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            schedule: None,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
