// this file is @generated
use super::{
    classification_config::ClassificationConfig, decide_step_config::DecideStepConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, ocr_provider_config::OcrProviderConfig,
    pipeline_metadata::PipelineMetadata, pipeline_type::PipelineType,
};

/// Trino-based pipeline request (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed)
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateTrinoPipelineRequest {
    pub classification: Option<ClassificationConfig>,

    pub decision: Option<DecideStepConfig>,

    pub metadata_storage: MetadataStorageConfig,

    pub ocr_provider: Option<OcrProviderConfig>,

    pub pipeline: PipelineMetadata,

    pub pipeline_type: PipelineType,

    pub source: FileSorterSourceConfig,

    /// When true, adds a PageSplitter step after OCR to split documents by page markers.
    /// The split pages are written to a table named `{table_name}_split_pages` in the same schema.
    pub split_by_page: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateTrinoPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        metadata_storage: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        pipeline_type: impl Into<PipelineType>,
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            classification: None,
            decision: None,
            metadata_storage,
            ocr_provider: None,
            pipeline,
            pipeline_type: pipeline_type.into(),
            source: source.into(),
            split_by_page: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateTrinoPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("classification")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.required("metadata_storage")?;
        let field_3 = fields.optional("ocr_provider")?;
        let field_4 = fields.required("pipeline")?;
        let field_5 = fields.required("pipeline_type")?;
        let field_6 = fields.required("source")?;
        let field_7 = fields.optional("split_by_page")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            decision: field_1,
            metadata_storage: field_2,
            ocr_provider: field_3,
            pipeline: field_4,
            pipeline_type: field_5,
            source: field_6,
            split_by_page: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateTrinoPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "classification", &self.classification)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        out.put("metadata_storage", &self.metadata_storage)?;
        crate::models::codec::put_some(out, "ocr_provider", &self.ocr_provider)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("pipeline_type", &self.pipeline_type)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "split_by_page", &self.split_by_page)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateTrinoPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateTrinoPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
