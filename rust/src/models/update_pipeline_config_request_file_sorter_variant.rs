// this file is @generated
use super::{
    classification_config::ClassificationConfig,
    file_sorter_destination_config::FileSorterDestinationConfig,
    file_sorter_routing_config::FileSorterRoutingConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig,
};

#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestFileSorterVariant {
    pub classification: ClassificationConfig,

    pub destination: FileSorterDestinationConfig,

    pub max_duration_minutes: Option<i32>,

    pub metadata_storage: MetadataStorageConfig,

    pub routing: FileSorterRoutingConfig,

    pub schedule: Option<String>,

    pub source: FileSorterSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestFileSorterVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classification: ClassificationConfig,
        destination: FileSorterDestinationConfig,
        metadata_storage: MetadataStorageConfig,
        routing: FileSorterRoutingConfig,
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            classification,
            destination,
            max_duration_minutes: None,
            metadata_storage,
            routing,
            schedule: None,
            source: source.into(),
            r#type: "file_sorter".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(max_duration_minutes.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestFileSorterVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.optional("max_duration_minutes")?;
        let field_3 = fields.required("metadata_storage")?;
        let field_4 = fields.required("routing")?;
        let field_5 = fields.optional("schedule")?;
        let field_6 = fields.required("source")?;
        let field_7 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            destination: field_1,
            max_duration_minutes: field_2,
            metadata_storage: field_3,
            routing: field_4,
            schedule: field_5,
            source: field_6,
            r#type: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestFileSorterVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classification", &self.classification)?;
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("metadata_storage", &self.metadata_storage)?;
        out.put("routing", &self.routing)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestFileSorterVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestFileSorterVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
