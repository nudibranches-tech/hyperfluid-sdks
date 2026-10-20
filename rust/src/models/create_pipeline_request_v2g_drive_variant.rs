// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    g_drive_extraction_config::GDriveExtractionConfig, g_drive_source_config::GDriveSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// GDrive: download files from GDrive and load into S3
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2gDriveVariant {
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

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2gDriveVariant {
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
            r#type: "g_drive".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }

    /// Sets `extraction`.
    #[must_use]
    pub fn extraction(mut self, extraction: impl Into<GDriveExtractionConfig>) -> Self {
        self.extraction = Some(extraction.into());
        self
    }
}
