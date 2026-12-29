// this file is @generated
use super::channel_state::ChannelState;

/// File transfer part of the summary.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileChannelSummary {
    /// Allowed extensions; absent: any.
    pub extensions: Option<Vec<String>>,

    pub from_desktop: ChannelState,

    /// Largest file the token allows a file transfer, bytes (with a file
    /// grant). The shared folder has no size or type limit.
    pub max_bytes: Option<i64>,

    pub to_desktop: ChannelState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileChannelSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(from_desktop: impl Into<ChannelState>, to_desktop: impl Into<ChannelState>) -> Self {
        Self {
            extensions: None,
            from_desktop: from_desktop.into(),
            max_bytes: None,
            to_desktop: to_desktop.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileChannelSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("extensions")?;
        let field_1 = fields.required("from_desktop")?;
        let field_2 = fields.optional("max_bytes")?;
        let field_3 = fields.required("to_desktop")?;
        let rest = fields.rest()?;
        Ok(Self {
            extensions: field_0,
            from_desktop: field_1,
            max_bytes: field_2,
            to_desktop: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileChannelSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "extensions", &self.extensions)?;
        out.put("from_desktop", &self.from_desktop)?;
        crate::models::codec::put_some(out, "max_bytes", &self.max_bytes)?;
        out.put("to_desktop", &self.to_desktop)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileChannelSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileChannelSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
