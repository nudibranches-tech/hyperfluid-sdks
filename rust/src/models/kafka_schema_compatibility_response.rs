// this file is @generated
use super::kafka_schema_compatibility_level::KafkaSchemaCompatibilityLevel;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaSchemaCompatibilityResponse {
    pub level: KafkaSchemaCompatibilityLevel,

    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaSchemaCompatibilityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        level: impl Into<KafkaSchemaCompatibilityLevel>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            level: level.into(),
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaSchemaCompatibilityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("level")?;
        let field_1 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            level: field_0,
            subject: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaSchemaCompatibilityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("level", &self.level)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaSchemaCompatibilityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaSchemaCompatibilityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
