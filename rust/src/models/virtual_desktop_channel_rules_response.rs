// this file is @generated
use super::{
    channel_ceiling_view::ChannelCeilingView, channel_rule_view::ChannelRuleView,
    effective_channels_view::EffectiveChannelsView,
};

/// The answer of `GET` and `PUT …/virtual-desktops/channel-rules`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopChannelRulesResponse {
    pub ceiling: ChannelCeilingView,

    pub effective: EffectiveChannelsView,

    /// The stored rule's revision, which grows with every change: a `PUT`
    /// sends back the one its form was loaded from. 0 when the organization
    /// has no stored rule.
    pub revision: i64,

    pub rule: ChannelRuleView,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `user:<uuid>` or `service_account:<uuid>`. Only for a caller with
    /// `organization:update`.
    pub updated_by: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopChannelRulesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ceiling: ChannelCeilingView,
        effective: EffectiveChannelsView,
        revision: i64,
        rule: ChannelRuleView,
    ) -> Self {
        Self {
            ceiling,
            effective,
            revision,
            rule,
            updated_at: None,
            updated_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopChannelRulesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ceiling")?;
        let field_1 = fields.required("effective")?;
        let field_2 = fields.required("revision")?;
        let field_3 = fields.required("rule")?;
        let field_4 = fields.optional("updated_at")?;
        let field_5 = fields.optional("updated_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            ceiling: field_0,
            effective: field_1,
            revision: field_2,
            rule: field_3,
            updated_at: field_4,
            updated_by: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopChannelRulesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ceiling", &self.ceiling)?;
        out.put("effective", &self.effective)?;
        out.put("revision", &self.revision)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopChannelRulesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopChannelRulesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
