// this file is @generated
use super::kafka_schema_subject_ref::KafkaSchemaSubjectRef;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaSchemaSubjectsResponse {
    pub subjects: Vec<KafkaSchemaSubjectRef>,

    /// The registry holds more subjects than one list answers: these are the first ones in
    /// name order.
    pub truncated: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaSchemaSubjectsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(subjects: Vec<KafkaSchemaSubjectRef>) -> Self {
        Self {
            subjects,
            truncated: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaSchemaSubjectsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("subjects")?;
        let field_1 = fields.optional("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            subjects: field_0,
            truncated: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaSchemaSubjectsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("subjects", &self.subjects)?;
        crate::models::codec::put_some(out, "truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaSchemaSubjectsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaSchemaSubjectsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
