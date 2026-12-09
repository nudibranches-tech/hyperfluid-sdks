// this file is @generated
use super::{approver::Approver, ygg_rule_condition::YggRuleCondition};

/// A rule to create, or what an existing rule becomes.
#[derive(Clone, Debug, PartialEq)]
pub struct RuleDraft {
    pub approver: Approver,

    pub enabled: Option<bool>,

    pub reason: String,

    pub when: YggRuleCondition,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleDraft {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: impl Into<Approver>,
        reason: impl Into<String>,
        when: impl Into<YggRuleCondition>,
    ) -> Self {
        Self {
            approver: approver.into(),
            enabled: None,
            reason: reason.into(),
            when: when.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }
}

impl crate::models::codec::Decode for RuleDraft {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.optional("enabled")?;
        let field_2 = fields.required("reason")?;
        let field_3 = fields.required("when")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            enabled: field_1,
            reason: field_2,
            when: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleDraft {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("reason", &self.reason)?;
        out.put("when", &self.when)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleDraft {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleDraft {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
