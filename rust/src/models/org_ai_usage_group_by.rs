// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What an organization's usage is split on.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum OrgAiUsageGroupBy {
    Model,
    Principal,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl OrgAiUsageGroupBy {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Model => "model",
            Self::Principal => "principal",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for OrgAiUsageGroupBy {
    fn from(value: &str) -> Self {
        match value {
            "model" => Self::Model,
            "principal" => Self::Principal,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for OrgAiUsageGroupBy {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for OrgAiUsageGroupBy {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for OrgAiUsageGroupBy {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for OrgAiUsageGroupBy {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for OrgAiUsageGroupBy {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for OrgAiUsageGroupBy {
    fn encode(&self) -> String {
        self.to_string()
    }
}
