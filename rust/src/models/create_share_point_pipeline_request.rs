// this file is @generated
use super::{
    decide_step_config::DecideStepConfig, external_s3_bucket::ExternalS3Bucket,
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
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateSharePointPipelineRequest {
    /// HFBucket CRD name (must be Ready). Exactly one of `bucket_name` and
    /// `external_destination` is required.
    pub bucket_name: Option<String>,

    pub decision: Option<DecideStepConfig>,

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<String>,

    pub external_destination: Option<ExternalS3Bucket>,

    pub extraction: Option<GDriveExtractionConfig>,

    /// Harbor UUID that owns the destination bucket
    pub harbor_id: uuid::Uuid,

    pub pipeline: PipelineMetadata,

    pub source: SharePointSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSharePointPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        pipeline: PipelineMetadata,
        source: SharePointSourceConfig,
    ) -> Self {
        Self {
            bucket_name: None,
            decision: None,
            destination_prefix: None,
            external_destination: None,
            extraction: None,
            harbor_id,
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateSharePointPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket_name")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.optional("destination_prefix")?;
        let field_3 = fields.optional("external_destination")?;
        let field_4 = fields.optional("extraction")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("pipeline")?;
        let field_7 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            decision: field_1,
            destination_prefix: field_2,
            external_destination: field_3,
            extraction: field_4,
            harbor_id: field_5,
            pipeline: field_6,
            source: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSharePointPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        crate::models::codec::put_some(out, "external_destination", &self.external_destination)?;
        crate::models::codec::put_some(out, "extraction", &self.extraction)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSharePointPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSharePointPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
