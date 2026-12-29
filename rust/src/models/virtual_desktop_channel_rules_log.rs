// this file is @generated
use super::{
    virtual_desktop_channel_rule_state::VirtualDesktopChannelRuleState,
    virtual_desktop_channel_rules_outcome::VirtualDesktopChannelRulesOutcome,
};

/// Audit payload for a change of an organization's virtual desktop channel
/// rule. The actor is the enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopChannelRulesLog {
    /// The caller as `user:<uuid>` or `service_account:<uuid>`.
    pub actor: String,

    pub after: VirtualDesktopChannelRuleState,

    pub before: Option<VirtualDesktopChannelRuleState>,

    pub organization_id: uuid::Uuid,

    pub outcome: Option<VirtualDesktopChannelRulesOutcome>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopChannelRulesLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        after: VirtualDesktopChannelRuleState,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            actor: actor.into(),
            after,
            before: None,
            organization_id,
            outcome: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopChannelRulesLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("after")?;
        let field_2 = fields.optional("before")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.optional("outcome")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            after: field_1,
            before: field_2,
            organization_id: field_3,
            outcome: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopChannelRulesLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("after", &self.after)?;
        crate::models::codec::put_some(out, "before", &self.before)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopChannelRulesLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopChannelRulesLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
