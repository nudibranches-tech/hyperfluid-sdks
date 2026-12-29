// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConfigEntry {
    pub name: String,

    pub read_only: bool,

    pub sensitive: bool,

    pub source: String,

    /// Absent for a sensitive entry.
    pub value: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConfigEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        read_only: bool,
        sensitive: bool,
        source: impl Into<String>,
    ) -> Self {
        Self {
            name: name.into(),
            read_only,
            sensitive,
            source: source.into(),
            value: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConfigEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("read_only")?;
        let field_2 = fields.required("sensitive")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.optional("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            read_only: field_1,
            sensitive: field_2,
            source: field_3,
            value: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConfigEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("read_only", &self.read_only)?;
        out.put("sensitive", &self.sensitive)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConfigEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConfigEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
