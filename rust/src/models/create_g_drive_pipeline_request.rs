// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    g_drive_extraction_config::GDriveExtractionConfig, g_drive_source_config::GDriveSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateGDrivePipelineRequest {
    /// HFBucket CRD name (must be Ready)
    pub bucket_name: String,

    /// Optional prefix path within the destination bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_prefix: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub extraction: Option<GDriveExtractionConfig>,

    /// Harbor UUID that owns the destination bucket
    pub harbor_id: uuid::Uuid,

    pub pipeline: PipelineMetadata,

    pub source: GDriveSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGDrivePipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        harbor_id: uuid::Uuid,
        pipeline: PipelineMetadata,
        source: GDriveSourceConfig,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            extraction: None,
            harbor_id,
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
