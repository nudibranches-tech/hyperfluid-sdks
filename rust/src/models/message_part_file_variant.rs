// this file is @generated

/// A file attached to the turn — today the images a user pastes or drops
/// in the composer. The BYTES stay out of the message list: opencode stores
/// them as a `data:` URL on the part, and a thread with a few screenshots
/// would re-download megabytes on every refetch during a turn. When
/// `embedded` is true they are served by
/// `GET …/messages/{mid}/parts/{pid}/content` instead.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartFileVariant {
    /// True when opencode holds the bytes with the message (`data:` URL) —
    /// i.e. the part-content endpoint can serve them. False for parts that
    /// only reference a path (`file://` @-mentions from other clients).
    pub embedded: bool,

    pub filename: Option<String>,

    /// opencode part id (`prt_...`); also the `{pid}` of the content endpoint.
    pub id: Option<String>,

    pub kind: String,

    /// MIME type as opencode recorded it (e.g. `image/png`).
    pub mime: String,

    /// Where the console wrote the file in the sandbox, for a file the
    /// turn's model could not read natively. Its content is then served
    /// from the sandbox while it runs.
    pub path: Option<String>,

    /// Decoded size in bytes, when the content is embedded.
    pub size: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartFileVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(embedded: bool, mime: impl Into<String>) -> Self {
        Self {
            embedded,
            filename: None,
            id: None,
            kind: "file".into(),
            mime: mime.into(),
            path: None,
            size: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartFileVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("embedded")?;
        let field_1 = fields.optional("filename")?;
        let field_2 = fields.optional("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("mime")?;
        let field_5 = fields.optional("path")?;
        let field_6 = fields.optional("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            embedded: field_0,
            filename: field_1,
            id: field_2,
            kind: field_3,
            mime: field_4,
            path: field_5,
            size: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartFileVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("embedded", &self.embedded)?;
        crate::models::codec::put_some(out, "filename", &self.filename)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("mime", &self.mime)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartFileVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartFileVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
