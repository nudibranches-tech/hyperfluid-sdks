// this file is @generated
use super::{
    decide_step_config::DecideStepConfig, g_drive_extraction_config::GDriveExtractionConfig,
    g_drive_source_config::GDriveSourceConfig, pipeline_metadata::PipelineMetadata,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateGDrivePipelineRequest {
    /// HFBucket CRD name (must be Ready)
    pub bucket_name: String,

    pub decision: Option<DecideStepConfig>,

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<String>,

    pub extraction: Option<GDriveExtractionConfig>,

    /// Harbor UUID that owns the destination bucket
    pub harbor_id: uuid::Uuid,

    pub pipeline: PipelineMetadata,

    pub source: GDriveSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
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
            decision: None,
            destination_prefix: None,
            extraction: None,
            harbor_id,
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateGDrivePipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.optional("destination_prefix")?;
        let field_3 = fields.optional("extraction")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("pipeline")?;
        let field_6 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            decision: field_1,
            destination_prefix: field_2,
            extraction: field_3,
            harbor_id: field_4,
            pipeline: field_5,
            source: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateGDrivePipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        crate::models::codec::put_some(out, "extraction", &self.extraction)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateGDrivePipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateGDrivePipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
