// this file is @generated
use super::{
    kafka_offset_reset_topic::KafkaOffsetResetTopic, kafka_offset_target::KafkaOffsetTarget,
};

#[derive(Clone, Debug, PartialEq)]
pub struct ResetKafkaConsumerGroupOffsetsRequest {
    /// Required: a reset the caller forgot to flag is never run by default.
    pub dry_run: bool,

    pub target: KafkaOffsetTarget,

    pub topics: Vec<KafkaOffsetResetTopic>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResetKafkaConsumerGroupOffsetsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dry_run: bool,
        target: KafkaOffsetTarget,
        topics: Vec<KafkaOffsetResetTopic>,
    ) -> Self {
        Self {
            dry_run,
            target,
            topics,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResetKafkaConsumerGroupOffsetsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dry_run")?;
        let field_1 = fields.required("target")?;
        let field_2 = fields.required("topics")?;
        let rest = fields.rest()?;
        Ok(Self {
            dry_run: field_0,
            target: field_1,
            topics: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResetKafkaConsumerGroupOffsetsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dry_run", &self.dry_run)?;
        out.put("target", &self.target)?;
        out.put("topics", &self.topics)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResetKafkaConsumerGroupOffsetsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResetKafkaConsumerGroupOffsetsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
