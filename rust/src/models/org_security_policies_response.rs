// this file is @generated
use super::org_security_policy_state::OrgSecurityPolicyState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgSecurityPoliciesResponse {
    pub policies: Vec<OrgSecurityPolicyState>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgSecurityPoliciesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(policies: Vec<OrgSecurityPolicyState>) -> Self {
        Self {
            policies,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgSecurityPoliciesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("policies")?;
        let rest = fields.rest()?;
        Ok(Self {
            policies: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgSecurityPoliciesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("policies", &self.policies)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgSecurityPoliciesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgSecurityPoliciesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
