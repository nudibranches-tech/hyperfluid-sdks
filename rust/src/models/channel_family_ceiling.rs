// this file is @generated
use super::{ceiling_layer::CeilingLayer, channel_family::ChannelFamily};

/// One family under the ceiling of the installation and the platform.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChannelFamilyCeiling {
    /// Both layers offer it: the organization may allow it.
    pub allowed: bool,

    pub closed_by: Option<CeilingLayer>,

    pub family: ChannelFamily,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelFamilyCeiling {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allowed: bool, family: impl Into<ChannelFamily>) -> Self {
        Self {
            allowed,
            closed_by: None,
            family: family.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChannelFamilyCeiling {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowed")?;
        let field_1 = fields.optional("closed_by")?;
        let field_2 = fields.required("family")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed: field_0,
            closed_by: field_1,
            family: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelFamilyCeiling {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowed", &self.allowed)?;
        crate::models::codec::put_some(out, "closed_by", &self.closed_by)?;
        out.put("family", &self.family)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelFamilyCeiling {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelFamilyCeiling {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
