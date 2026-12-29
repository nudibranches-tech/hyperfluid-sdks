// this file is @generated
use super::{kafka_schema_reference::KafkaSchemaReference, kafka_schema_type::KafkaSchemaType};

#[derive(Clone, Debug, PartialEq)]
pub struct RegisterKafkaSchemaRequest {
    pub references: Option<Vec<KafkaSchemaReference>>,

    pub schema: String,

    pub schema_type: KafkaSchemaType,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterKafkaSchemaRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schema: impl Into<String>, schema_type: impl Into<KafkaSchemaType>) -> Self {
        Self {
            references: None,
            schema: schema.into(),
            schema_type: schema_type.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `references`.
    #[must_use]
    pub fn references(mut self, references: impl Into<Vec<KafkaSchemaReference>>) -> Self {
        self.references = Some(references.into());
        self
    }
}

impl crate::models::codec::Decode for RegisterKafkaSchemaRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("references")?;
        let field_1 = fields.required("schema")?;
        let field_2 = fields.required("schema_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            references: field_0,
            schema: field_1,
            schema_type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterKafkaSchemaRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "references", &self.references)?;
        out.put("schema", &self.schema)?;
        out.put("schema_type", &self.schema_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterKafkaSchemaRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterKafkaSchemaRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
