// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How a model's effort choices are best presented: a ladder of `levels`, or an
/// on/off `toggle` (every effort maps to a boolean at the reasoning key).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ReasoningKind {
    Levels,
    Toggle,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ReasoningKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Levels => "levels",
            Self::Toggle => "toggle",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ReasoningKind {
    fn from(value: &str) -> Self {
        match value {
            "levels" => Self::Levels,
            "toggle" => Self::Toggle,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ReasoningKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ReasoningKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ReasoningKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ReasoningKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ReasoningKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ReasoningKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
