// this file is @generated
use super::{
    metadata_storage_config::MetadataStorageConfig, open_data_source_config::OpenDataSourceConfig,
};

/// Edit an open data import of a catalog dataset.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdateOpenDataPipelineRequest {
    pub destination: MetadataStorageConfig,

    pub schedule: Option<String>,

    pub source: OpenDataSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateOpenDataPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination: MetadataStorageConfig, source: OpenDataSourceConfig) -> Self {
        Self {
            destination,
            schedule: None,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateOpenDataPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.optional("schedule")?;
        let field_2 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            schedule: field_1,
            source: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateOpenDataPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateOpenDataPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateOpenDataPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
