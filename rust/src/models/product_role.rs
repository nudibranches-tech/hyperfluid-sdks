// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A responsibility on a node (ADR-0060 D13.6). The defaults keep who answers today: the owner
/// team holds every role but architect, which the steward team holds when there is one.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ProductRole {
    Analyst,
    Architect,
    Developer,
    Tester,
    Reviewer,
    ReleaseManager,
    Ops,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ProductRole {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Analyst => "analyst",
            Self::Architect => "architect",
            Self::Developer => "developer",
            Self::Tester => "tester",
            Self::Reviewer => "reviewer",
            Self::ReleaseManager => "release_manager",
            Self::Ops => "ops",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ProductRole {
    fn from(value: &str) -> Self {
        match value {
            "analyst" => Self::Analyst,
            "architect" => Self::Architect,
            "developer" => Self::Developer,
            "tester" => Self::Tester,
            "reviewer" => Self::Reviewer,
            "release_manager" => Self::ReleaseManager,
            "ops" => Self::Ops,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ProductRole {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ProductRole {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ProductRole {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ProductRole {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ProductRole {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ProductRole {
    fn encode(&self) -> String {
        self.to_string()
    }
}
