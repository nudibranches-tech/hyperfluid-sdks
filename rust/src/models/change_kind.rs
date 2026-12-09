// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a Change does (ADR-0060 D13.1): it sorts the release notes and the board; the gates are the
/// same for every kind.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChangeKind {
    Feature,
    Fix,
    Chore,
    Revert,
    Convention,
    Describe,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChangeKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Feature => "feature",
            Self::Fix => "fix",
            Self::Chore => "chore",
            Self::Revert => "revert",
            Self::Convention => "convention",
            Self::Describe => "describe",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChangeKind {
    fn from(value: &str) -> Self {
        match value {
            "feature" => Self::Feature,
            "fix" => Self::Fix,
            "chore" => Self::Chore,
            "revert" => Self::Revert,
            "convention" => Self::Convention,
            "describe" => Self::Describe,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChangeKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChangeKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChangeKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChangeKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChangeKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChangeKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
