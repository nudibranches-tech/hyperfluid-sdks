// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasSearchResult {
    pub doc_id: String,

    pub excerpt: String,

    pub kind: String,

    pub locale: String,

    pub score: i32,

    pub section_id: String,

    pub summary: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        doc_id: impl Into<String>,
        excerpt: impl Into<String>,
        kind: impl Into<String>,
        locale: impl Into<String>,
        score: i32,
        section_id: impl Into<String>,
        summary: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            doc_id: doc_id.into(),
            excerpt: excerpt.into(),
            kind: kind.into(),
            locale: locale.into(),
            score,
            section_id: section_id.into(),
            summary: summary.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasSearchResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("doc_id")?;
        let field_1 = fields.required("excerpt")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("locale")?;
        let field_4 = fields.required("score")?;
        let field_5 = fields.required("section_id")?;
        let field_6 = fields.required("summary")?;
        let field_7 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            doc_id: field_0,
            excerpt: field_1,
            kind: field_2,
            locale: field_3,
            score: field_4,
            section_id: field_5,
            summary: field_6,
            title: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasSearchResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("doc_id", &self.doc_id)?;
        out.put("excerpt", &self.excerpt)?;
        out.put("kind", &self.kind)?;
        out.put("locale", &self.locale)?;
        out.put("score", &self.score)?;
        out.put("section_id", &self.section_id)?;
        out.put("summary", &self.summary)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasSearchResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasSearchResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
