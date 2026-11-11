// this file is @generated
use super::{
    decide_sensitivity::DecideSensitivity, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata, system_one_question::SystemOneQuestion,
};

/// DecisionScan: label an Iceberg table's columns with a decision model and
/// raise its sensitivity level (#5186)
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2DecisionScanVariant {
    pub pipeline: PipelineMetadata,

    /// System One questions keyed by question id `[a-z0-9_]{1,32}`.
    pub questions: std::collections::HashMap<String, SystemOneQuestion>,

    /// Sampled values per column (absent means 20, at most 200).
    pub sample_rows: Option<Option<i32>>,

    pub sensitivity: Option<Option<DecideSensitivity>>,

    pub source: MetadataStorageConfig,

    /// Per-model gateway URL, as in [`DecideStepConfig::url`].
    pub url: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2DecisionScanVariant {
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
            r#type: "decision_scan".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `sample_rows`.
    #[must_use]
    pub fn sample_rows(mut self, sample_rows: impl Into<i32>) -> Self {
        self.sample_rows = Some(Some(sample_rows.into()));
        self
    }

    /// Sends `sample_rows` as `null`, clearing it.
    #[must_use]
    pub fn clear_sample_rows(mut self) -> Self {
        self.sample_rows = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<DecideSensitivity>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreatePipelineRequestV2DecisionScanVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pipeline")?;
        let field_1 = fields.required("questions")?;
        let field_2 = fields.nullable("sample_rows")?;
        let field_3 = fields.nullable("sensitivity")?;
        let field_4 = fields.required("source")?;
        let field_5 = fields.required("url")?;
        let field_6 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            pipeline: field_0,
            questions: field_1,
            sample_rows: field_2,
            sensitivity: field_3,
            source: field_4,
            url: field_5,
            r#type: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2DecisionScanVariant {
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
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2DecisionScanVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2DecisionScanVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
