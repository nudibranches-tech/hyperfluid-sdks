// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the map can be trusted to be complete.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CollectorState {
    Healthy,
    Disabled,
    Pending,
    Unavailable,
    Stale,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CollectorState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Healthy => "healthy",
            Self::Disabled => "disabled",
            Self::Pending => "pending",
            Self::Unavailable => "unavailable",
            Self::Stale => "stale",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CollectorState {
    fn from(value: &str) -> Self {
        match value {
            "healthy" => Self::Healthy,
            "disabled" => Self::Disabled,
            "pending" => Self::Pending,
            "unavailable" => Self::Unavailable,
            "stale" => Self::Stale,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CollectorState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CollectorState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CollectorState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CollectorState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CollectorState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CollectorState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
