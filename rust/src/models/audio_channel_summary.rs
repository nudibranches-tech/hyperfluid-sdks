// this file is @generated
use super::channel_state::ChannelState;

/// Sound part of the summary.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AudioChannelSummary {
    pub r#in: ChannelState,

    pub out: ChannelState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AudioChannelSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(r#in: impl Into<ChannelState>, out: impl Into<ChannelState>) -> Self {
        Self {
            r#in: r#in.into(),
            out: out.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AudioChannelSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("in")?;
        let field_1 = fields.required("out")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#in: field_0,
            out: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AudioChannelSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("in", &self.r#in)?;
        out.put("out", &self.out)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AudioChannelSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AudioChannelSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
