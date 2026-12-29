// this file is @generated
use super::{channel_limits::ChannelLimits, channel_right::ChannelRight};

/// An organization's stored rule.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChannelRuleView {
    pub limits: ChannelLimits,

    pub rights: Vec<ChannelRight>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelRuleView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(limits: ChannelLimits, rights: Vec<ChannelRight>) -> Self {
        Self {
            limits,
            rights,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChannelRuleView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("limits")?;
        let field_1 = fields.required("rights")?;
        let rest = fields.rest()?;
        Ok(Self {
            limits: field_0,
            rights: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelRuleView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("limits", &self.limits)?;
        out.put("rights", &self.rights)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelRuleView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelRuleView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
