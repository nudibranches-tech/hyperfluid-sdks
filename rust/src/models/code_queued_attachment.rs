// this file is @generated

/// An attachment of a queued message: its type and name, never its bytes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeQueuedAttachment {
    pub filename: Option<String>,

    pub mime: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeQueuedAttachment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mime: impl Into<String>) -> Self {
        Self {
            filename: None,
            mime: mime.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeQueuedAttachment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("filename")?;
        let field_1 = fields.required("mime")?;
        let rest = fields.rest()?;
        Ok(Self {
            filename: field_0,
            mime: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeQueuedAttachment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "filename", &self.filename)?;
        out.put("mime", &self.mime)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeQueuedAttachment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeQueuedAttachment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
