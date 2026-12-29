// this file is @generated
use super::{channel_limits::ChannelLimits, channel_right::ChannelRight};

/// The body of `PUT …/virtual-desktops/channel-rules`: the rights the
/// organization allows (grant names) and its limits. Replaces the rule.
#[derive(Clone, Debug, PartialEq)]
pub struct PutVirtualDesktopChannelRulesBody {
    pub limits: Option<ChannelLimits>,

    /// The `revision` of the answer the administrator's form was loaded from.
    /// When the stored rule is no longer that one, nothing is written (`409`
    /// `CHANNEL_RULE_CHANGED`).
    pub revision: i64,

    /// Rights to allow; read as names so an unknown one answers
    /// `CHANNEL_RULE_INVALID`.
    pub rights: Vec<ChannelRight>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PutVirtualDesktopChannelRulesBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revision: i64, rights: Vec<ChannelRight>) -> Self {
        Self {
            limits: None,
            revision,
            rights,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `limits`.
    #[must_use]
    pub fn limits(mut self, limits: impl Into<ChannelLimits>) -> Self {
        self.limits = Some(limits.into());
        self
    }
}

impl crate::models::codec::Decode for PutVirtualDesktopChannelRulesBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("limits")?;
        let field_1 = fields.required("revision")?;
        let field_2 = fields.required("rights")?;
        let rest = fields.rest()?;
        Ok(Self {
            limits: field_0,
            revision: field_1,
            rights: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PutVirtualDesktopChannelRulesBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "limits", &self.limits)?;
        out.put("revision", &self.revision)?;
        out.put("rights", &self.rights)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PutVirtualDesktopChannelRulesBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PutVirtualDesktopChannelRulesBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
