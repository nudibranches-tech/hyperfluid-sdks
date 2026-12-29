// this file is @generated
use super::kafka_schema_subject_ref::KafkaSchemaSubjectRef;

/// The subjects TopicNameStrategy gives a topic: `<topic>-key` and `<topic>-value`, each
/// present only when the registry holds it.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct KafkaTopicSchemasResponse {
    pub key_subject: Option<KafkaSchemaSubjectRef>,

    pub value_subject: Option<KafkaSchemaSubjectRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaTopicSchemasResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            key_subject: None,
            value_subject: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaTopicSchemasResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("key_subject")?;
        let field_1 = fields.optional("value_subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            key_subject: field_0,
            value_subject: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaTopicSchemasResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "key_subject", &self.key_subject)?;
        crate::models::codec::put_some(out, "value_subject", &self.value_subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaTopicSchemasResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaTopicSchemasResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
