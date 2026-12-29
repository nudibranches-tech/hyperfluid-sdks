// this file is @generated
use super::kafka_message::KafkaMessage;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaMessagesPage {
    pub messages: Vec<KafkaMessage>,

    /// Per partition read: where the next read starts.
    pub next_offsets: std::collections::HashMap<String, i64>,

    /// A cap or the 10 s read timeout stopped the read before the partitions were exhausted.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaMessagesPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        messages: Vec<KafkaMessage>,
        next_offsets: std::collections::HashMap<String, i64>,
        truncated: bool,
    ) -> Self {
        Self {
            messages,
            next_offsets,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaMessagesPage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("messages")?;
        let field_1 = fields.required("next_offsets")?;
        let field_2 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            messages: field_0,
            next_offsets: field_1,
            truncated: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaMessagesPage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("messages", &self.messages)?;
        out.put("next_offsets", &self.next_offsets)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaMessagesPage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaMessagesPage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
