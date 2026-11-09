// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasAssistantSource {
    pub document_id: String,

    pub excerpt: String,

    pub section_id: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        document_id: impl Into<String>,
        excerpt: impl Into<String>,
        section_id: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            document_id: document_id.into(),
            excerpt: excerpt.into(),
            section_id: section_id.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasAssistantSource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("document_id")?;
        let field_1 = fields.required("excerpt")?;
        let field_2 = fields.required("section_id")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            document_id: field_0,
            excerpt: field_1,
            section_id: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasAssistantSource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("document_id", &self.document_id)?;
        out.put("excerpt", &self.excerpt)?;
        out.put("section_id", &self.section_id)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasAssistantSource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasAssistantSource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
