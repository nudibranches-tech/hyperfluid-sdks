// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ExplainVerdictDto {
    Allowed,
    NotInEnvironment,
    NotAllowedByOrganization,
    NotOfferedByPlatform,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ExplainVerdictDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Allowed => "allowed",
            Self::NotInEnvironment => "not_in_environment",
            Self::NotAllowedByOrganization => "not_allowed_by_organization",
            Self::NotOfferedByPlatform => "not_offered_by_platform",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ExplainVerdictDto {
    fn from(value: &str) -> Self {
        match value {
            "allowed" => Self::Allowed,
            "not_in_environment" => Self::NotInEnvironment,
            "not_allowed_by_organization" => Self::NotAllowedByOrganization,
            "not_offered_by_platform" => Self::NotOfferedByPlatform,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ExplainVerdictDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ExplainVerdictDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ExplainVerdictDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ExplainVerdictDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ExplainVerdictDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ExplainVerdictDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
