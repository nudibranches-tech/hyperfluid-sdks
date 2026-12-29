// this file is @generated

/// The limits of an organization's rule, as stored (`limits` JSONB). Each
/// absent member is Bluewarp's default (1 MiB, 100 MiB, any extension).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ChannelLimits {
    /// Largest clipboard transfer, bytes.
    pub clipboard_max_bytes: Option<i64>,

    /// Allowed file extensions, lowercase, without the dot (1 to 32 entries of
    /// 1 to 8 characters of `[a-z0-9]`). Absent: any extension. File transfer
    /// only: not applied to the shared folder.
    pub file_extensions: Option<Vec<String>>,

    /// Largest file of a file transfer, bytes. Not applied to the shared folder.
    pub file_max_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelLimits {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            clipboard_max_bytes: None,
            file_extensions: None,
            file_max_bytes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `clipboard_max_bytes`.
    #[must_use]
    pub fn clipboard_max_bytes(mut self, clipboard_max_bytes: impl Into<i64>) -> Self {
        self.clipboard_max_bytes = Some(clipboard_max_bytes.into());
        self
    }

    /// Sets `file_extensions`.
    #[must_use]
    pub fn file_extensions(mut self, file_extensions: impl Into<Vec<String>>) -> Self {
        self.file_extensions = Some(file_extensions.into());
        self
    }

    /// Sets `file_max_bytes`.
    #[must_use]
    pub fn file_max_bytes(mut self, file_max_bytes: impl Into<i64>) -> Self {
        self.file_max_bytes = Some(file_max_bytes.into());
        self
    }
}

impl crate::models::codec::Decode for ChannelLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clipboard_max_bytes")?;
        let field_1 = fields.optional("file_extensions")?;
        let field_2 = fields.optional("file_max_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard_max_bytes: field_0,
            file_extensions: field_1,
            file_max_bytes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clipboard_max_bytes", &self.clipboard_max_bytes)?;
        crate::models::codec::put_some(out, "file_extensions", &self.file_extensions)?;
        crate::models::codec::put_some(out, "file_max_bytes", &self.file_max_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
