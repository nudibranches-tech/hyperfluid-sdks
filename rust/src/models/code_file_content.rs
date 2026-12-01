// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeFileContent {
    /// The text, or base64 for a binary file.
    pub content: String,

    /// `text`, `binary`, or `too_large` (over 4 MiB: no content).
    pub kind: String,

    pub mime_type: Option<String>,

    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeFileContent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: impl Into<String>,
        kind: impl Into<String>,
        path: impl Into<String>,
    ) -> Self {
        Self {
            content: content.into(),
            kind: kind.into(),
            mime_type: None,
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeFileContent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("mime_type")?;
        let field_3 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            kind: field_1,
            mime_type: field_2,
            path: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeFileContent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "mime_type", &self.mime_type)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeFileContent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeFileContent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
