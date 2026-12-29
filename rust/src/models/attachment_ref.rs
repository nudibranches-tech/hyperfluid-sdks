// this file is @generated

/// A file already in the sandbox, as a prompt refers to it, as the upload
/// answers with it and as a message's metadata records it. Never its bytes.
#[derive(Clone, Debug, PartialEq)]
pub struct AttachmentRef {
    /// MIME type, normalized (lower case, no parameters).
    pub mime: String,

    /// File name in the upload's directory.
    pub name: String,

    /// Absolute path in the sandbox: `/workspace/.attachments/<upload id>/<name>`.
    pub path: String,

    /// Size in bytes.
    pub size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AttachmentRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        mime: impl Into<String>,
        name: impl Into<String>,
        path: impl Into<String>,
        size: i64,
    ) -> Self {
        Self {
            mime: mime.into(),
            name: name.into(),
            path: path.into(),
            size,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AttachmentRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("mime")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            mime: field_0,
            name: field_1,
            path: field_2,
            size: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AttachmentRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("mime", &self.mime)?;
        out.put("name", &self.name)?;
        out.put("path", &self.path)?;
        out.put("size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AttachmentRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AttachmentRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
