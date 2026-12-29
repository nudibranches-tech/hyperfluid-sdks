// this file is @generated

/// One side of a change of an organization's channel rule: the rights (grant names) and the limits it allows.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopChannelRuleState {
    /// Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB).
    pub clipboard_max_bytes: Option<i64>,

    /// Allowed file extensions; absent = any.
    pub file_extensions: Option<Vec<String>>,

    /// Largest file, bytes; absent = Bluewarp's default (100 MiB).
    pub file_max_bytes: Option<i64>,

    /// Grant names the organization allows (`clipboard_to_host`,
    /// `file_from_host`, `audio_out`, `drive_to_host`…).
    pub rights: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopChannelRuleState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rights: Vec<String>) -> Self {
        Self {
            clipboard_max_bytes: None,
            file_extensions: None,
            file_max_bytes: None,
            rights,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopChannelRuleState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clipboard_max_bytes")?;
        let field_1 = fields.optional("file_extensions")?;
        let field_2 = fields.optional("file_max_bytes")?;
        let field_3 = fields.required("rights")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard_max_bytes: field_0,
            file_extensions: field_1,
            file_max_bytes: field_2,
            rights: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopChannelRuleState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clipboard_max_bytes", &self.clipboard_max_bytes)?;
        crate::models::codec::put_some(out, "file_extensions", &self.file_extensions)?;
        crate::models::codec::put_some(out, "file_max_bytes", &self.file_max_bytes)?;
        out.put("rights", &self.rights)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopChannelRuleState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopChannelRuleState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
