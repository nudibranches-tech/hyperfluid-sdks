// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    g_drive_extraction_config::GDriveExtractionConfig, pipeline_metadata::PipelineMetadata,
    share_point_source_config::SharePointSourceConfig,
};

/// Create a SharePoint connector: copy files from a SharePoint document library
/// into an S3 bucket, optionally extracting their text into an Iceberg table.
///
/// The extraction block is [`GDriveExtractionConfig`], reused rather than
/// copied. Nothing in it is specific to Google Drive — it is "the extraction
/// step a file connector appends", with the same two variants and the same OCR
/// configuration — and the name lags for the reason [`api_key::ApiKey`]'s does:
/// renaming it would churn the OpenAPI schema, the generated console client and
/// the CLI's progenitor types for no behavioural gain.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateSharePointPipelineRequest {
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

    pub source: SharePointSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSharePointPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        harbor_id: uuid::Uuid,
        pipeline: PipelineMetadata,
        source: SharePointSourceConfig,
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
