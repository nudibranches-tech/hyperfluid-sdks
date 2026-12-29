// this file is @generated

/// The global id the registry gave the schema (an existing id when the text was registered
/// before).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegisterKafkaSchemaResponse {
    pub id: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterKafkaSchemaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: i32) -> Self {
        Self {
            id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegisterKafkaSchemaResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterKafkaSchemaResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterKafkaSchemaResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterKafkaSchemaResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
