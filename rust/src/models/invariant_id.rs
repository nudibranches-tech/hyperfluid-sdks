// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The invariants of the Plan: what a machine checks, and nothing else.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InvariantId {
    I1,
    I2,
    I3,
    I5,
    I6,
    I7,
    I8,
    I9,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InvariantId {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::I1 => "I1",
            Self::I2 => "I2",
            Self::I3 => "I3",
            Self::I5 => "I5",
            Self::I6 => "I6",
            Self::I7 => "I7",
            Self::I8 => "I8",
            Self::I9 => "I9",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InvariantId {
    fn from(value: &str) -> Self {
        match value {
            "I1" => Self::I1,
            "I2" => Self::I2,
            "I3" => Self::I3,
            "I5" => Self::I5,
            "I6" => Self::I6,
            "I7" => Self::I7,
            "I8" => Self::I8,
            "I9" => Self::I9,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InvariantId {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InvariantId {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InvariantId {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InvariantId {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InvariantId {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InvariantId {
    fn encode(&self) -> String {
        self.to_string()
    }
}
