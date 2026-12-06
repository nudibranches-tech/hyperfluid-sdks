// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The approval rule a request resolves to: how many distinct approvers it
/// needs. One key per family of request, so an organization can ask more of
/// the sensitive ones.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ApprovalRuleKey {
    Permission,
    PermissionSensitive,
    Feature,
    Quota,
    LlmKeyLimit,
    ServiceAccount,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ApprovalRuleKey {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Permission => "permission",
            Self::PermissionSensitive => "permission_sensitive",
            Self::Feature => "feature",
            Self::Quota => "quota",
            Self::LlmKeyLimit => "llm_key_limit",
            Self::ServiceAccount => "service_account",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ApprovalRuleKey {
    fn from(value: &str) -> Self {
        match value {
            "permission" => Self::Permission,
            "permission_sensitive" => Self::PermissionSensitive,
            "feature" => Self::Feature,
            "quota" => Self::Quota,
            "llm_key_limit" => Self::LlmKeyLimit,
            "service_account" => Self::ServiceAccount,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ApprovalRuleKey {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ApprovalRuleKey {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ApprovalRuleKey {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ApprovalRuleKey {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ApprovalRuleKey {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ApprovalRuleKey {
    fn encode(&self) -> String {
        self.to_string()
    }
}
