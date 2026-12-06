// this file is @generated
use super::{approval_rule_key::ApprovalRuleKey, risk_tag::RiskTag};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleSummary {
    /// Members other than the viewer, and than the requester, who could also
    /// decide: 0, 1, 2, or 3 for "3 or more". Absent for a requester who
    /// cannot read the environment.
    pub other_eligible: Option<i32>,

    /// The platform's floor for the rule, when it has one.
    pub platform_floor: Option<i32>,

    /// Approvers needed today: the stricter of the count taken when the request
    /// was opened and the organization's rule now.
    pub required_now: i32,

    pub rule_key: ApprovalRuleKey,

    /// Why the request counts as sensitive.
    pub sensitive_reasons: Vec<RiskTag>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        required_now: i32,
        rule_key: impl Into<ApprovalRuleKey>,
        sensitive_reasons: Vec<RiskTag>,
    ) -> Self {
        Self {
            other_eligible: None,
            platform_floor: None,
            required_now,
            rule_key: rule_key.into(),
            sensitive_reasons,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("other_eligible")?;
        let field_1 = fields.optional("platform_floor")?;
        let field_2 = fields.required("required_now")?;
        let field_3 = fields.required("rule_key")?;
        let field_4 = fields.required("sensitive_reasons")?;
        let rest = fields.rest()?;
        Ok(Self {
            other_eligible: field_0,
            platform_floor: field_1,
            required_now: field_2,
            rule_key: field_3,
            sensitive_reasons: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "other_eligible", &self.other_eligible)?;
        crate::models::codec::put_some(out, "platform_floor", &self.platform_floor)?;
        out.put("required_now", &self.required_now)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("sensitive_reasons", &self.sensitive_reasons)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
