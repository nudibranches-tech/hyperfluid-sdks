// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupOffset {
    pub committed_offset: Option<i64>,

    pub end_offset: i64,

    /// `end_offset - committed_offset`, never negative; absent without a commit.
    pub lag: Option<i64>,

    pub partition: i32,

    pub topic: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupOffset {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(end_offset: i64, partition: i32, topic: impl Into<String>) -> Self {
        Self {
            committed_offset: None,
            end_offset,
            lag: None,
            partition,
            topic: topic.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupOffset {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("committed_offset")?;
        let field_1 = fields.required("end_offset")?;
        let field_2 = fields.optional("lag")?;
        let field_3 = fields.required("partition")?;
        let field_4 = fields.required("topic")?;
        let rest = fields.rest()?;
        Ok(Self {
            committed_offset: field_0,
            end_offset: field_1,
            lag: field_2,
            partition: field_3,
            topic: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupOffset {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "committed_offset", &self.committed_offset)?;
        out.put("end_offset", &self.end_offset)?;
        crate::models::codec::put_some(out, "lag", &self.lag)?;
        out.put("partition", &self.partition)?;
        out.put("topic", &self.topic)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupOffset {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupOffset {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
