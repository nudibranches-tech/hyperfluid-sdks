// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupOffsetChange {
    pub current: Option<i64>,

    pub new_offset: i64,

    pub partition: i32,

    pub topic: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupOffsetChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(new_offset: i64, partition: i32, topic: impl Into<String>) -> Self {
        Self {
            current: None,
            new_offset,
            partition,
            topic: topic.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupOffsetChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("current")?;
        let field_1 = fields.required("new_offset")?;
        let field_2 = fields.required("partition")?;
        let field_3 = fields.required("topic")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            new_offset: field_1,
            partition: field_2,
            topic: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupOffsetChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "current", &self.current)?;
        out.put("new_offset", &self.new_offset)?;
        out.put("partition", &self.partition)?;
        out.put("topic", &self.topic)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupOffsetChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupOffsetChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
