// this file is @generated
use super::{
    inference_rule_source::InferenceRuleSource, security_policy::SecurityPolicy,
    security_policy_value::SecurityPolicyValue,
};

/// One inference routing rule of the organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InferenceRuleView {
    pub default_value: SecurityPolicyValue,

    pub own_value: SecurityPolicyValue,

    /// Set for every organization by the platform operator: the organization cannot change it.
    pub platform_scoped: bool,

    pub policy: SecurityPolicy,

    /// Rules that must be on for this one to apply.
    pub requires: Vec<SecurityPolicy>,

    pub source: InferenceRuleSource,

    /// When the organization's value was last set.
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who set the organization's value (an email, or a service account's client id).
    pub updated_by: Option<String>,

    pub value: SecurityPolicyValue,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InferenceRuleView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_value: impl Into<SecurityPolicyValue>,
        own_value: impl Into<SecurityPolicyValue>,
        platform_scoped: bool,
        policy: impl Into<SecurityPolicy>,
        requires: Vec<SecurityPolicy>,
        source: impl Into<InferenceRuleSource>,
        value: impl Into<SecurityPolicyValue>,
    ) -> Self {
        Self {
            default_value: default_value.into(),
            own_value: own_value.into(),
            platform_scoped,
            policy: policy.into(),
            requires,
            source: source.into(),
            updated_at: None,
            updated_by: None,
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InferenceRuleView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("default_value")?;
        let field_1 = fields.required("own_value")?;
        let field_2 = fields.required("platform_scoped")?;
        let field_3 = fields.required("policy")?;
        let field_4 = fields.required("requires")?;
        let field_5 = fields.required("source")?;
        let field_6 = fields.optional("updated_at")?;
        let field_7 = fields.optional("updated_by")?;
        let field_8 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_value: field_0,
            own_value: field_1,
            platform_scoped: field_2,
            policy: field_3,
            requires: field_4,
            source: field_5,
            updated_at: field_6,
            updated_by: field_7,
            value: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InferenceRuleView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("default_value", &self.default_value)?;
        out.put("own_value", &self.own_value)?;
        out.put("platform_scoped", &self.platform_scoped)?;
        out.put("policy", &self.policy)?;
        out.put("requires", &self.requires)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InferenceRuleView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InferenceRuleView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
