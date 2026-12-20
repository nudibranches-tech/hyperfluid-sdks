// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// When a job's items may run: any time, or only inside the off-peak windows (ADR-0084).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum LlmAsyncRunWindow {
    Any,
    OffPeak,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl LlmAsyncRunWindow {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Any => "any",
            Self::OffPeak => "off_peak",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for LlmAsyncRunWindow {
    fn from(value: &str) -> Self {
        match value {
            "any" => Self::Any,
            "off_peak" => Self::OffPeak,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for LlmAsyncRunWindow {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for LlmAsyncRunWindow {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for LlmAsyncRunWindow {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for LlmAsyncRunWindow {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for LlmAsyncRunWindow {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for LlmAsyncRunWindow {
    fn encode(&self) -> String {
        self.to_string()
    }
}
