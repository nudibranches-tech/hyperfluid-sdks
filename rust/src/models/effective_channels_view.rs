// this file is @generated
use super::channel_right::ChannelRight;

/// What a session of the organization can get from layers 1 to 3 (each
/// desktop and its host may narrow it further).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EffectiveChannelsView {
    /// Largest clipboard transfer, bytes.
    pub clipboard_max_bytes: i64,

    /// The extensions a file transfer accepts; absent: any. The shared folder
    /// has no type limit.
    pub file_extensions: Option<Vec<String>>,

    /// Largest file of a file transfer, bytes. The shared folder has no size
    /// limit.
    pub file_max_bytes: i64,

    pub rights: Vec<ChannelRight>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EffectiveChannelsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(clipboard_max_bytes: i64, file_max_bytes: i64, rights: Vec<ChannelRight>) -> Self {
        Self {
            clipboard_max_bytes,
            file_extensions: None,
            file_max_bytes,
            rights,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EffectiveChannelsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clipboard_max_bytes")?;
        let field_1 = fields.optional("file_extensions")?;
        let field_2 = fields.required("file_max_bytes")?;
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

impl crate::models::codec::Encode for EffectiveChannelsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clipboard_max_bytes", &self.clipboard_max_bytes)?;
        crate::models::codec::put_some(out, "file_extensions", &self.file_extensions)?;
        out.put("file_max_bytes", &self.file_max_bytes)?;
        out.put("rights", &self.rights)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EffectiveChannelsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EffectiveChannelsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
