// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RequestKind {
    Permission,
    Feature,
    Quota,
    LlmKeyLimit,
    ApprovalRuleChange,
    RoleChange,
    ServiceAccountAccess,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RequestKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Permission => "permission",
            Self::Feature => "feature",
            Self::Quota => "quota",
            Self::LlmKeyLimit => "llm_key_limit",
            Self::ApprovalRuleChange => "approval_rule_change",
            Self::RoleChange => "role_change",
            Self::ServiceAccountAccess => "service_account_access",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RequestKind {
    fn from(value: &str) -> Self {
        match value {
            "permission" => Self::Permission,
            "feature" => Self::Feature,
            "quota" => Self::Quota,
            "llm_key_limit" => Self::LlmKeyLimit,
            "approval_rule_change" => Self::ApprovalRuleChange,
            "role_change" => Self::RoleChange,
            "service_account_access" => Self::ServiceAccountAccess,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RequestKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RequestKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RequestKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RequestKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RequestKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RequestKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
