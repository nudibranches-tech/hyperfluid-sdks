// this file is @generated
use super::{
    decide_sensitivity::DecideSensitivity, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata, system_one_question::SystemOneQuestion,
};

/// A `DecisionScan` pipeline: one self-contained columns-mode decide step over
/// an Iceberg table, writing column labels and raising the table's sensitivity.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateDecisionScanPipelineRequest {
    pub pipeline: PipelineMetadata,

    /// System One questions keyed by question id `[a-z0-9_]{1,32}`.
    pub questions: std::collections::HashMap<String, SystemOneQuestion>,

    /// Sampled values per column (absent means 20, at most 200).
    pub sample_rows: Option<i32>,

    pub sensitivity: Option<DecideSensitivity>,

    pub source: MetadataStorageConfig,

    /// Per-model gateway URL, as in [`DecideStepConfig::url`].
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDecisionScanPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        pipeline: PipelineMetadata,
        questions: std::collections::HashMap<String, SystemOneQuestion>,
        source: MetadataStorageConfig,
        url: impl Into<String>,
    ) -> Self {
        Self {
            pipeline,
            questions,
            sample_rows: None,
            sensitivity: None,
            source,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateDecisionScanPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pipeline")?;
        let field_1 = fields.required("questions")?;
        let field_2 = fields.optional("sample_rows")?;
        let field_3 = fields.optional("sensitivity")?;
        let field_4 = fields.required("source")?;
        let field_5 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            pipeline: field_0,
            questions: field_1,
            sample_rows: field_2,
            sensitivity: field_3,
            source: field_4,
            url: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDecisionScanPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pipeline", &self.pipeline)?;
        out.put("questions", &self.questions)?;
        crate::models::codec::put_some(out, "sample_rows", &self.sample_rows)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        out.put("source", &self.source)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDecisionScanPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDecisionScanPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
