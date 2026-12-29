// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressWaitingForDto {
    OrganizationReviewers,
    Cockpit,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressWaitingForDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::OrganizationReviewers => "organization_reviewers",
            Self::Cockpit => "cockpit",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressWaitingForDto {
    fn from(value: &str) -> Self {
        match value {
            "organization_reviewers" => Self::OrganizationReviewers,
            "cockpit" => Self::Cockpit,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EgressWaitingForDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EgressWaitingForDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EgressWaitingForDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressWaitingForDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressWaitingForDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressWaitingForDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
