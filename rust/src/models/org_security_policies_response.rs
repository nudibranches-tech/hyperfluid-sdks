// this file is @generated
use serde::{Deserialize, Serialize};

use super::org_security_policy_state::OrgSecurityPolicyState;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgSecurityPoliciesResponse {
    pub policies: Vec<OrgSecurityPolicyState>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
