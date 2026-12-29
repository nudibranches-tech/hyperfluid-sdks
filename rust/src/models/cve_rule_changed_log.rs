// this file is @generated
use super::cve_rule_action::CveRuleAction;

/// Audit payload for a change of one of the organization's own CVE policy rules.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CveRuleChangedLog {
    pub action: CveRuleAction,

    /// The rule's id, named `resource_id` so the audit-log API's
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    /// The rule's name after the change; for a deletion, the name it had.
    pub rule_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CveRuleChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<CveRuleAction>,
        resource_id: impl Into<String>,
        rule_name: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            resource_id: resource_id.into(),
            rule_name: rule_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CveRuleChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("resource_id")?;
        let field_2 = fields.required("rule_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            resource_id: field_1,
            rule_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CveRuleChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("rule_name", &self.rule_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CveRuleChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CveRuleChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
