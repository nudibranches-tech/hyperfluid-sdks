// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which side of the evidence an entry comes from.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RegisterRoute {
    Request,
    Direct,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RegisterRoute {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Request => "request",
            Self::Direct => "direct",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RegisterRoute {
    fn from(value: &str) -> Self {
        match value {
            "request" => Self::Request,
            "direct" => Self::Direct,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RegisterRoute {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RegisterRoute {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RegisterRoute {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RegisterRoute {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RegisterRoute {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RegisterRoute {
    fn encode(&self) -> String {
        self.to_string()
    }
}
