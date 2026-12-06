// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a step failed, as far as the model and the UI may know.
///
/// There is no `not_found`, `out_of_scope` or `forbidden`: they are one code,
/// `unavailable`, so the agent cannot tell a missing id from a denied one
/// (ADR-0080 H5). The detail stays in the server logs and the audit trail.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ToolErrorCode {
    Unavailable,
    InvalidArgs,
    BackendBusy,
    Timeout,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ToolErrorCode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Unavailable => "unavailable",
            Self::InvalidArgs => "invalid_args",
            Self::BackendBusy => "backend_busy",
            Self::Timeout => "timeout",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ToolErrorCode {
    fn from(value: &str) -> Self {
        match value {
            "unavailable" => Self::Unavailable,
            "invalid_args" => Self::InvalidArgs,
            "backend_busy" => Self::BackendBusy,
            "timeout" => Self::Timeout,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ToolErrorCode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ToolErrorCode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ToolErrorCode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ToolErrorCode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ToolErrorCode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ToolErrorCode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
