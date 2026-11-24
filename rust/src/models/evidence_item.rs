// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EvidenceItem {
    pub description: String,

    pub file: String,

    pub line: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EvidenceItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, file: impl Into<String>, line: i64) -> Self {
        Self {
            description: description.into(),
            file: file.into(),
            line,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EvidenceItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("file")?;
        let field_2 = fields.required("line")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            file: field_1,
            line: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EvidenceItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("file", &self.file)?;
        out.put("line", &self.line)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EvidenceItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EvidenceItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
