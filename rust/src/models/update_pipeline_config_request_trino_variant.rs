// this file is @generated
use super::{
    classification_config::ClassificationConfig, decide_step_config::DecideStepConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, ocr_provider_config::OcrProviderConfig,
    pipeline_type::PipelineType,
};

/// Trino pipelines: Markitdown, HephaistosPdfeed, Labelizer, Omnifeed.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestTrinoVariant {
    pub classification: Option<ClassificationConfig>,

    pub decision: Option<DecideStepConfig>,

    /// Run budget in minutes; absent means "derive it from the schedule".
    pub max_duration_minutes: Option<i32>,

    pub metadata_storage: MetadataStorageConfig,

    pub ocr_provider: Option<OcrProviderConfig>,

    pub pipeline_type: PipelineType,

    /// New cron expression or `"one_off"`; omit to keep the schedule.
    pub schedule: Option<String>,

    pub source: FileSorterSourceConfig,

    pub split_by_page: Option<bool>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestTrinoVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        metadata_storage: MetadataStorageConfig,
        pipeline_type: impl Into<PipelineType>,
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            classification: None,
            decision: None,
            max_duration_minutes: None,
            metadata_storage,
            ocr_provider: None,
            pipeline_type: pipeline_type.into(),
            schedule: None,
            source: source.into(),
            split_by_page: None,
            r#type: "trino".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `classification`.
    #[must_use]
    pub fn classification(mut self, classification: impl Into<ClassificationConfig>) -> Self {
        self.classification = Some(classification.into());
        self
    }

    /// Sets `decision`.
    #[must_use]
    pub fn decision(mut self, decision: impl Into<DecideStepConfig>) -> Self {
        self.decision = Some(decision.into());
        self
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(max_duration_minutes.into());
        self
    }

    /// Sets `ocr_provider`.
    #[must_use]
    pub fn ocr_provider(mut self, ocr_provider: impl Into<OcrProviderConfig>) -> Self {
        self.ocr_provider = Some(ocr_provider.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }

    /// Sets `split_by_page`.
    #[must_use]
    pub fn split_by_page(mut self, split_by_page: impl Into<bool>) -> Self {
        self.split_by_page = Some(split_by_page.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestTrinoVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("classification")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.optional("max_duration_minutes")?;
        let field_3 = fields.required("metadata_storage")?;
        let field_4 = fields.optional("ocr_provider")?;
        let field_5 = fields.required("pipeline_type")?;
        let field_6 = fields.optional("schedule")?;
        let field_7 = fields.required("source")?;
        let field_8 = fields.optional("split_by_page")?;
        let field_9 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            decision: field_1,
            max_duration_minutes: field_2,
            metadata_storage: field_3,
            ocr_provider: field_4,
            pipeline_type: field_5,
            schedule: field_6,
            source: field_7,
            split_by_page: field_8,
            r#type: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestTrinoVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "classification", &self.classification)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("metadata_storage", &self.metadata_storage)?;
        crate::models::codec::put_some(out, "ocr_provider", &self.ocr_provider)?;
        out.put("pipeline_type", &self.pipeline_type)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "split_by_page", &self.split_by_page)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestTrinoVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestTrinoVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
