// this file is @generated
use super::metadata_storage_config::MetadataStorageConfig;

/// Edit a PageSplitter pipeline.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdatePageSplitterPipelineRequest {
    pub destination: MetadataStorageConfig,

    pub max_duration_minutes: Option<i32>,

    pub schedule: Option<String>,

    pub source: MetadataStorageConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePageSplitterPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination: MetadataStorageConfig, source: MetadataStorageConfig) -> Self {
        Self {
            destination,
            max_duration_minutes: None,
            schedule: None,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdatePageSplitterPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.optional("max_duration_minutes")?;
        let field_2 = fields.optional("schedule")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            max_duration_minutes: field_1,
            schedule: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePageSplitterPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePageSplitterPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePageSplitterPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
