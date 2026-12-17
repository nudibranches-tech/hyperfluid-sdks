// this file is @generated
use super::{
    copy_destination_config::CopyDestinationConfig, copy_s3_source_config::CopyS3SourceConfig,
};

#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestS3CopyVariant {
    pub destination: CopyDestinationConfig,

    pub max_duration_minutes: Option<i32>,

    pub schedule: Option<String>,

    pub source: CopyS3SourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestS3CopyVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<CopyDestinationConfig>,
        source: impl Into<CopyS3SourceConfig>,
    ) -> Self {
        Self {
            destination: destination.into(),
            max_duration_minutes: None,
            schedule: None,
            source: source.into(),
            r#type: "s3_copy".into(),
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

impl crate::models::codec::Decode for UpdatePipelineConfigRequestS3CopyVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.optional("max_duration_minutes")?;
        let field_2 = fields.optional("schedule")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            max_duration_minutes: field_1,
            schedule: field_2,
            source: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestS3CopyVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestS3CopyVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestS3CopyVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
