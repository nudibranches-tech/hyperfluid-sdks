// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the availability chart has anything to show.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AvailabilityState {
    Ok,
    NoCapacityData,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AvailabilityState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ok => "ok",
            Self::NoCapacityData => "no_capacity_data",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AvailabilityState {
    fn from(value: &str) -> Self {
        match value {
            "ok" => Self::Ok,
            "no_capacity_data" => Self::NoCapacityData,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AvailabilityState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AvailabilityState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AvailabilityState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AvailabilityState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AvailabilityState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AvailabilityState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
