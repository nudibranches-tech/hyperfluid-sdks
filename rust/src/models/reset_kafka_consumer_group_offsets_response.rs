// this file is @generated
use super::kafka_consumer_group_offset_change::KafkaConsumerGroupOffsetChange;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResetKafkaConsumerGroupOffsetsResponse {
    pub dry_run: bool,

    pub offsets: Vec<KafkaConsumerGroupOffsetChange>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResetKafkaConsumerGroupOffsetsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dry_run: bool, offsets: Vec<KafkaConsumerGroupOffsetChange>) -> Self {
        Self {
            dry_run,
            offsets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResetKafkaConsumerGroupOffsetsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dry_run")?;
        let field_1 = fields.required("offsets")?;
        let rest = fields.rest()?;
        Ok(Self {
            dry_run: field_0,
            offsets: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResetKafkaConsumerGroupOffsetsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dry_run", &self.dry_run)?;
        out.put("offsets", &self.offsets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResetKafkaConsumerGroupOffsetsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResetKafkaConsumerGroupOffsetsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
