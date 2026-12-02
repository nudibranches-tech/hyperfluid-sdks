// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdUnresolvedReason {
    NotConnected,
    NotFound,
    OutsideEnvironment,
    Unreachable,
    TokenRejected,
    Busy,
    Timeout,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdUnresolvedReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotConnected => "not_connected",
            Self::NotFound => "not_found",
            Self::OutsideEnvironment => "outside_environment",
            Self::Unreachable => "unreachable",
            Self::TokenRejected => "token_rejected",
            Self::Busy => "busy",
            Self::Timeout => "timeout",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdUnresolvedReason {
    fn from(value: &str) -> Self {
        match value {
            "not_connected" => Self::NotConnected,
            "not_found" => Self::NotFound,
            "outside_environment" => Self::OutsideEnvironment,
            "unreachable" => Self::Unreachable,
            "token_rejected" => Self::TokenRejected,
            "busy" => Self::Busy,
            "timeout" => Self::Timeout,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdUnresolvedReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdUnresolvedReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdUnresolvedReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdUnresolvedReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdUnresolvedReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdUnresolvedReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
