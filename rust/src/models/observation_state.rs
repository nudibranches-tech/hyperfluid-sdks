// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ObservationState {
    None,
    Matches,
    Drift,
    Missing,
    Unreadable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ObservationState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::Matches => "matches",
            Self::Drift => "drift",
            Self::Missing => "missing",
            Self::Unreadable => "unreadable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ObservationState {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "matches" => Self::Matches,
            "drift" => Self::Drift,
            "missing" => Self::Missing,
            "unreadable" => Self::Unreadable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ObservationState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ObservationState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ObservationState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ObservationState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ObservationState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ObservationState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
