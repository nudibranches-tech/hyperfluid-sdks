// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How releases are cut for a product (ADR-0060 D13.5).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ReleaseMode {
    Continuous,
    Train,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ReleaseMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Continuous => "continuous",
            Self::Train => "train",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ReleaseMode {
    fn from(value: &str) -> Self {
        match value {
            "continuous" => Self::Continuous,
            "train" => Self::Train,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ReleaseMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ReleaseMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ReleaseMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ReleaseMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ReleaseMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ReleaseMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
