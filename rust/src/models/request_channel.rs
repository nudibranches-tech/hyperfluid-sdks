// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How a request reached the API (ADR-0077 cycle 2, B10).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RequestChannel {
    Console,
    Cli,
    Link,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RequestChannel {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Console => "console",
            Self::Cli => "cli",
            Self::Link => "link",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RequestChannel {
    fn from(value: &str) -> Self {
        match value {
            "console" => Self::Console,
            "cli" => Self::Cli,
            "link" => Self::Link,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RequestChannel {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RequestChannel {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RequestChannel {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RequestChannel {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RequestChannel {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RequestChannel {
    fn encode(&self) -> String {
        self.to_string()
    }
}
