// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whose rule gives the organization its class on a model.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ClassSource {
    Policy,
    Default,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ClassSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Policy => "policy",
            Self::Default => "default",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ClassSource {
    fn from(value: &str) -> Self {
        match value {
            "policy" => Self::Policy,
            "default" => Self::Default,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ClassSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ClassSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ClassSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ClassSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ClassSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ClassSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
