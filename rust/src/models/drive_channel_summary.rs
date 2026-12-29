// this file is @generated
use super::channel_state::ChannelState;

/// Shared folder part of the summary.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DriveChannelSummary {
    pub read: ChannelState,

    pub write: ChannelState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DriveChannelSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(read: impl Into<ChannelState>, write: impl Into<ChannelState>) -> Self {
        Self {
            read: read.into(),
            write: write.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DriveChannelSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("read")?;
        let field_1 = fields.required("write")?;
        let rest = fields.rest()?;
        Ok(Self {
            read: field_0,
            write: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DriveChannelSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("read", &self.read)?;
        out.put("write", &self.write)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DriveChannelSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DriveChannelSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
