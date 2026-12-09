// this file is @generated
use super::{approver::Approver, ygg_rule_condition::YggRuleCondition};

/// A rule as one history row keeps it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleSnapshot {
    pub approver: Approver,

    pub enabled: bool,

    pub reason: String,

    pub version: i32,

    pub when: YggRuleCondition,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleSnapshot {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: impl Into<Approver>,
        enabled: bool,
        reason: impl Into<String>,
        version: i32,
        when: impl Into<YggRuleCondition>,
    ) -> Self {
        Self {
            approver: approver.into(),
            enabled,
            reason: reason.into(),
            version,
            when: when.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleSnapshot {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("reason")?;
        let field_3 = fields.required("version")?;
        let field_4 = fields.required("when")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            enabled: field_1,
            reason: field_2,
            version: field_3,
            when: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleSnapshot {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        out.put("enabled", &self.enabled)?;
        out.put("reason", &self.reason)?;
        out.put("version", &self.version)?;
        out.put("when", &self.when)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleSnapshot {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleSnapshot {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
