// this file is @generated
use super::{
    metadata_storage_config::MetadataStorageConfig, open_data_source_config::OpenDataSourceConfig,
};

/// An open data import of a catalog dataset.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestOpenDataVariant {
    pub destination: MetadataStorageConfig,

    pub schedule: Option<String>,

    pub source: OpenDataSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestOpenDataVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination: MetadataStorageConfig, source: OpenDataSourceConfig) -> Self {
        Self {
            destination,
            schedule: None,
            source,
            r#type: "open_data".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestOpenDataVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.optional("schedule")?;
        let field_2 = fields.required("source")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            schedule: field_1,
            source: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestOpenDataVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestOpenDataVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestOpenDataVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
