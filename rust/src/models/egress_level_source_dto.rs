// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressLevelSourceDto {
    Platform,
    PlatformRuleReference,
    OrganizationEntry,
    Environment,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressLevelSourceDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Platform => "platform",
            Self::PlatformRuleReference => "platform_rule_reference",
            Self::OrganizationEntry => "organization_entry",
            Self::Environment => "environment",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressLevelSourceDto {
    fn from(value: &str) -> Self {
        match value {
            "platform" => Self::Platform,
            "platform_rule_reference" => Self::PlatformRuleReference,
            "organization_entry" => Self::OrganizationEntry,
            "environment" => Self::Environment,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EgressLevelSourceDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EgressLevelSourceDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EgressLevelSourceDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressLevelSourceDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressLevelSourceDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressLevelSourceDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
