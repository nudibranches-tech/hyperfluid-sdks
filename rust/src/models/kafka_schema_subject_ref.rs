// this file is @generated
use super::{
    kafka_schema_compatibility_level::KafkaSchemaCompatibilityLevel,
    kafka_schema_type::KafkaSchemaType,
};

/// A subject with the facts the list shows: its latest version, language and compatibility.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaSchemaSubjectRef {
    pub compatibility: KafkaSchemaCompatibilityLevel,

    pub latest_version: i32,

    pub schema_type: KafkaSchemaType,

    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaSchemaSubjectRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        compatibility: impl Into<KafkaSchemaCompatibilityLevel>,
        latest_version: i32,
        schema_type: impl Into<KafkaSchemaType>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            compatibility: compatibility.into(),
            latest_version,
            schema_type: schema_type.into(),
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaSchemaSubjectRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("compatibility")?;
        let field_1 = fields.required("latest_version")?;
        let field_2 = fields.required("schema_type")?;
        let field_3 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            compatibility: field_0,
            latest_version: field_1,
            schema_type: field_2,
            subject: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaSchemaSubjectRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("compatibility", &self.compatibility)?;
        out.put("latest_version", &self.latest_version)?;
        out.put("schema_type", &self.schema_type)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaSchemaSubjectRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaSchemaSubjectRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
