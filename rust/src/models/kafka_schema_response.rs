// this file is @generated
use super::{kafka_schema_reference::KafkaSchemaReference, kafka_schema_type::KafkaSchemaType};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaSchemaResponse {
    pub id: i32,

    pub references: Vec<KafkaSchemaReference>,

    pub schema: String,

    pub schema_type: KafkaSchemaType,

    pub subject: String,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaSchemaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: i32,
        references: Vec<KafkaSchemaReference>,
        schema: impl Into<String>,
        schema_type: impl Into<KafkaSchemaType>,
        subject: impl Into<String>,
        version: i32,
    ) -> Self {
        Self {
            id,
            references,
            schema: schema.into(),
            schema_type: schema_type.into(),
            subject: subject.into(),
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaSchemaResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("references")?;
        let field_2 = fields.required("schema")?;
        let field_3 = fields.required("schema_type")?;
        let field_4 = fields.required("subject")?;
        let field_5 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            references: field_1,
            schema: field_2,
            schema_type: field_3,
            subject: field_4,
            version: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaSchemaResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("references", &self.references)?;
        out.put("schema", &self.schema)?;
        out.put("schema_type", &self.schema_type)?;
        out.put("subject", &self.subject)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaSchemaResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaSchemaResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
