// this file is @generated
use super::{security_policy::SecurityPolicy, security_policy_value::SecurityPolicyValue};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgSecurityPolicyState {
    pub policy: SecurityPolicy,

    pub value: SecurityPolicyValue,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgSecurityPolicyState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(policy: impl Into<SecurityPolicy>, value: impl Into<SecurityPolicyValue>) -> Self {
        Self {
            policy: policy.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgSecurityPolicyState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("policy")?;
        let field_1 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            policy: field_0,
            value: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgSecurityPolicyState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("policy", &self.policy)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgSecurityPolicyState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgSecurityPolicyState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
