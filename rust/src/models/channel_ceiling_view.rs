// this file is @generated
use super::channel_family_ceiling::ChannelFamilyCeiling;

/// What the organization may allow at most (layers 1 and 2).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChannelCeilingView {
    /// Largest clipboard limit the organization may set, bytes.
    pub clipboard_max_bytes: i64,

    pub families: Vec<ChannelFamilyCeiling>,

    /// Largest file limit the organization may set, bytes. File transfer only:
    /// the shared folder has no size limit.
    pub file_max_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelCeilingView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clipboard_max_bytes: i64,
        families: Vec<ChannelFamilyCeiling>,
        file_max_bytes: i64,
    ) -> Self {
        Self {
            clipboard_max_bytes,
            families,
            file_max_bytes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChannelCeilingView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clipboard_max_bytes")?;
        let field_1 = fields.required("families")?;
        let field_2 = fields.required("file_max_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard_max_bytes: field_0,
            families: field_1,
            file_max_bytes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelCeilingView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clipboard_max_bytes", &self.clipboard_max_bytes)?;
        out.put("families", &self.families)?;
        out.put("file_max_bytes", &self.file_max_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelCeilingView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelCeilingView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
