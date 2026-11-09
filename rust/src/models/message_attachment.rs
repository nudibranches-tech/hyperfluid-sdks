// this file is @generated

/// One image attached to a user turn. The BFF re-encodes it as the `data:`
/// URL `file` part opencode expects — verified on opencode 1.18.18: a
/// `{ type: "file", mime, filename, url: "data:<mime>;base64,…" }` part is
/// accepted on `/session/{id}/message`, stored verbatim in the message list,
/// and handed to the model as an image.
#[derive(Clone, Debug, PartialEq)]
pub struct MessageAttachment {
    /// Raw bytes, standard base64 (NO `data:` prefix). Decoded size ≤ 5 MiB.
    pub data: String,

    /// Original file name, shown in the transcript. Sanitized before forwarding.
    pub filename: Option<Option<String>>,

    /// Image MIME type; one of `image/png`, `image/jpeg`, `image/gif`,
    /// `image/webp`.
    pub mime: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessageAttachment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: impl Into<String>, mime: impl Into<String>) -> Self {
        Self {
            data: data.into(),
            filename: None,
            mime: mime.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `filename`.
    #[must_use]
    pub fn filename(mut self, filename: impl Into<String>) -> Self {
        self.filename = Some(Some(filename.into()));
        self
    }

    /// Sends `filename` as `null`, clearing it.
    #[must_use]
    pub fn clear_filename(mut self) -> Self {
        self.filename = Some(None);
        self
    }
}

impl crate::models::codec::Decode for MessageAttachment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.nullable("filename")?;
        let field_2 = fields.required("mime")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            filename: field_1,
            mime: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessageAttachment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        crate::models::codec::put_some(out, "filename", &self.filename)?;
        out.put("mime", &self.mime)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessageAttachment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessageAttachment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
