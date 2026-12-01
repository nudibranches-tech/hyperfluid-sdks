// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a session without a console id stands.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CodeUnregisteredState {
    Pending,
    Blocked,
    Refused,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CodeUnregisteredState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "pending",
            Self::Blocked => "blocked",
            Self::Refused => "refused",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CodeUnregisteredState {
    fn from(value: &str) -> Self {
        match value {
            "pending" => Self::Pending,
            "blocked" => Self::Blocked,
            "refused" => Self::Refused,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CodeUnregisteredState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CodeUnregisteredState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CodeUnregisteredState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CodeUnregisteredState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CodeUnregisteredState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CodeUnregisteredState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
