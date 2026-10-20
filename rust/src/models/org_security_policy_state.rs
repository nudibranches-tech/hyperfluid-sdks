// this file is @generated
use serde::{Deserialize, Serialize};

use super::{security_policy::SecurityPolicy, security_policy_value::SecurityPolicyValue};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgSecurityPolicyState {
    pub policy: SecurityPolicy,

    pub value: SecurityPolicyValue,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgSecurityPolicyState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(policy: SecurityPolicy, value: SecurityPolicyValue) -> Self {
        Self {
            policy,
            value,
            extra: serde_json::Map::new(),
        }
    }
}
