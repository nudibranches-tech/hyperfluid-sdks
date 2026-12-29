// this file is @generated

/// The channel limits of a virtual desktop session, as its
/// token carries them. The host may enforce lower ones (its own ceiling).
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopChannelLimits {
    /// Largest clipboard transfer, bytes. Present with a clipboard grant.
    pub clipboard_max_bytes: Option<i64>,

    /// Allowed file extensions (lowercase, without the dot). Absent: any.
    pub file_extensions: Option<Vec<String>>,

    /// Largest file of a file transfer, bytes. Present with a file grant. The
    /// shared folder has no size or type limit.
    pub file_max_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopChannelLimits {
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
}

impl crate::models::codec::Decode for VirtualDesktopChannelLimits {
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

impl crate::models::codec::Encode for VirtualDesktopChannelLimits {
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

impl serde::Serialize for VirtualDesktopChannelLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopChannelLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
