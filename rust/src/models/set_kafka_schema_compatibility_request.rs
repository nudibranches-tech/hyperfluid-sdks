// this file is @generated
use super::kafka_schema_compatibility_level::KafkaSchemaCompatibilityLevel;

#[derive(Clone, Debug, PartialEq)]
pub struct SetKafkaSchemaCompatibilityRequest {
    pub level: KafkaSchemaCompatibilityLevel,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetKafkaSchemaCompatibilityRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(level: impl Into<KafkaSchemaCompatibilityLevel>) -> Self {
        Self {
            level: level.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetKafkaSchemaCompatibilityRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("level")?;
        let rest = fields.rest()?;
        Ok(Self {
            level: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetKafkaSchemaCompatibilityRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("level", &self.level)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetKafkaSchemaCompatibilityRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetKafkaSchemaCompatibilityRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
