// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why an app is not awake yet.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum WakeWait {
    ServerError,
    NoAnswer,
    Unreachable,
    NoAddress,
    Unreadable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl WakeWait {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ServerError => "server_error",
            Self::NoAnswer => "no_answer",
            Self::Unreachable => "unreachable",
            Self::NoAddress => "no_address",
            Self::Unreadable => "unreadable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for WakeWait {
    fn from(value: &str) -> Self {
        match value {
            "server_error" => Self::ServerError,
            "no_answer" => Self::NoAnswer,
            "unreachable" => Self::Unreachable,
            "no_address" => Self::NoAddress,
            "unreadable" => Self::Unreadable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for WakeWait {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for WakeWait {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for WakeWait {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for WakeWait {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for WakeWait {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for WakeWait {
    fn encode(&self) -> String {
        self.to_string()
    }
}
