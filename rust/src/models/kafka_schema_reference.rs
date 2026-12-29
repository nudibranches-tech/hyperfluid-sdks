// this file is @generated

/// A schema this one is built on.
#[derive(Clone, Debug, PartialEq)]
pub struct KafkaSchemaReference {
    pub name: String,

    pub subject: String,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaSchemaReference {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, subject: impl Into<String>, version: i32) -> Self {
        Self {
            name: name.into(),
            subject: subject.into(),
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaSchemaReference {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("subject")?;
        let field_2 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            subject: field_1,
            version: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaSchemaReference {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("subject", &self.subject)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaSchemaReference {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaSchemaReference {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
