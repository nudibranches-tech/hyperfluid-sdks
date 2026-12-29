// this file is @generated
use super::{
    decide_step_config::DecideStepConfig, external_s3_bucket::ExternalS3Bucket,
    g_drive_extraction_config::GDriveExtractionConfig, pipeline_metadata::PipelineMetadata,
    share_point_source_config::SharePointSourceConfig,
};

/// SharePoint: download files from a SharePoint document library into S3
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2SharePointVariant {
    /// Name of the destination bucket (must be Ready). Exactly one of `bucket_name` and
    /// `external_destination` is required.
    pub bucket_name: Option<Option<String>>,

    pub decision: Option<Option<DecideStepConfig>>,

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<Option<String>>,

    pub external_destination: Option<Option<ExternalS3Bucket>>,

    pub extraction: Option<Option<GDriveExtractionConfig>>,

    /// Harbor UUID that owns the destination bucket
    pub harbor_id: uuid::Uuid,

    pub pipeline: PipelineMetadata,

    pub source: SharePointSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2SharePointVariant {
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
            r#type: "share_point".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(Some(bucket_name.into()));
        self
    }

    /// Sends `bucket_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_name(mut self) -> Self {
        self.bucket_name = Some(None);
        self
    }

    /// Sets `decision`.
    #[must_use]
    pub fn decision(mut self, decision: impl Into<DecideStepConfig>) -> Self {
        self.decision = Some(Some(decision.into()));
        self
    }

    /// Sends `decision` as `null`, clearing it.
    #[must_use]
    pub fn clear_decision(mut self) -> Self {
        self.decision = Some(None);
        self
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(Some(destination_prefix.into()));
        self
    }

    /// Sends `destination_prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_prefix(mut self) -> Self {
        self.destination_prefix = Some(None);
        self
    }

    /// Sets `external_destination`.
    #[must_use]
    pub fn external_destination(
        mut self,
        external_destination: impl Into<ExternalS3Bucket>,
    ) -> Self {
        self.external_destination = Some(Some(external_destination.into()));
        self
    }

    /// Sends `external_destination` as `null`, clearing it.
    #[must_use]
    pub fn clear_external_destination(mut self) -> Self {
        self.external_destination = Some(None);
        self
    }

    /// Sets `extraction`.
    #[must_use]
    pub fn extraction(mut self, extraction: impl Into<GDriveExtractionConfig>) -> Self {
        self.extraction = Some(Some(extraction.into()));
        self
    }

    /// Sends `extraction` as `null`, clearing it.
    #[must_use]
    pub fn clear_extraction(mut self) -> Self {
        self.extraction = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreatePipelineRequestV2SharePointVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket_name")?;
        let field_1 = fields.nullable("decision")?;
        let field_2 = fields.nullable("destination_prefix")?;
        let field_3 = fields.nullable("external_destination")?;
        let field_4 = fields.nullable("extraction")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("pipeline")?;
        let field_7 = fields.required("source")?;
        let field_8 = fields.required("type")?;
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
            r#type: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2SharePointVariant {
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
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2SharePointVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2SharePointVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
