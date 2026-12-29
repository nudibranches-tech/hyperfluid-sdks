// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IncompleteReason {
    Outdated,
    LastScanFailed,
    Truncated,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IncompleteReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Outdated => "outdated",
            Self::LastScanFailed => "last_scan_failed",
            Self::Truncated => "truncated",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IncompleteReason {
    fn from(value: &str) -> Self {
        match value {
            "outdated" => Self::Outdated,
            "last_scan_failed" => Self::LastScanFailed,
            "truncated" => Self::Truncated,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IncompleteReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IncompleteReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IncompleteReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IncompleteReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IncompleteReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IncompleteReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
