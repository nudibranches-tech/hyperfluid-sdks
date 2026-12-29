// this file is @generated
use super::kafka_config_entry::KafkaConfigEntry;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaTopicConfigsResponse {
    pub configs: Vec<KafkaConfigEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaTopicConfigsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(configs: Vec<KafkaConfigEntry>) -> Self {
        Self {
            configs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaTopicConfigsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("configs")?;
        let rest = fields.rest()?;
        Ok(Self {
            configs: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaTopicConfigsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("configs", &self.configs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaTopicConfigsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaTopicConfigsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
