// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the version in use runs.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AppHealthState {
    Ok,
    Down,
    Unknown,
    NotRunning,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl AppHealthState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ok => "ok",
            Self::Down => "down",
            Self::Unknown => "unknown",
            Self::NotRunning => "not_running",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for AppHealthState {
    fn from(value: &str) -> Self {
        match value {
            "ok" => Self::Ok,
            "down" => Self::Down,
            "unknown" => Self::Unknown,
            "not_running" => Self::NotRunning,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for AppHealthState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AppHealthState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AppHealthState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AppHealthState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AppHealthState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AppHealthState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
