// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// When a manual run of a pipeline starts (ADR-0084 D17).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TriggerAt {
    Now,
    Offpeak,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TriggerAt {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Now => "now",
            Self::Offpeak => "offpeak",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TriggerAt {
    fn from(value: &str) -> Self {
        match value {
            "now" => Self::Now,
            "offpeak" => Self::Offpeak,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TriggerAt {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TriggerAt {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TriggerAt {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TriggerAt {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TriggerAt {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TriggerAt {
    fn encode(&self) -> String {
        self.to_string()
    }
}
