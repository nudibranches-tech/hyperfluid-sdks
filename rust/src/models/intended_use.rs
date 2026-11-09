// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the requester intends to use the trial for.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IntendedUse {
    Production,
    Evaluation,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IntendedUse {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Production => "production",
            Self::Evaluation => "evaluation",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IntendedUse {
    fn from(value: &str) -> Self {
        match value {
            "production" => Self::Production,
            "evaluation" => Self::Evaluation,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IntendedUse {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IntendedUse {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IntendedUse {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IntendedUse {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IntendedUse {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IntendedUse {
    fn encode(&self) -> String {
        self.to_string()
    }
}
