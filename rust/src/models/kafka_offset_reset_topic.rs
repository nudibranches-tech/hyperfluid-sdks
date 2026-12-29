// this file is @generated

/// A topic to reset. Without `partitions`, every partition of the topic.
#[derive(Clone, Debug, PartialEq)]
pub struct KafkaOffsetResetTopic {
    pub partitions: Option<Option<Vec<i32>>>,

    pub topic: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaOffsetResetTopic {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(topic: impl Into<String>) -> Self {
        Self {
            partitions: None,
            topic: topic.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<Vec<i32>>) -> Self {
        self.partitions = Some(Some(partitions.into()));
        self
    }

    /// Sends `partitions` as `null`, clearing it.
    #[must_use]
    pub fn clear_partitions(mut self) -> Self {
        self.partitions = Some(None);
        self
    }
}

impl crate::models::codec::Decode for KafkaOffsetResetTopic {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("partitions")?;
        let field_1 = fields.required("topic")?;
        let rest = fields.rest()?;
        Ok(Self {
            partitions: field_0,
            topic: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaOffsetResetTopic {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "partitions", &self.partitions)?;
        out.put("topic", &self.topic)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaOffsetResetTopic {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaOffsetResetTopic {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
