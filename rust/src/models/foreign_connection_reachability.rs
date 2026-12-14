// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the environment's task pods have a network path to a foreign row's
/// host and port, read from what the operator renders (C26). Advisory only
/// (D11): never a control.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ForeignConnectionReachability {
    Open,
    NoPath,
    DisabledByRule,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl ForeignConnectionReachability {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Open => "open",
            Self::NoPath => "no_path",
            Self::DisabledByRule => "disabled_by_rule",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for ForeignConnectionReachability {
    fn from(value: &str) -> Self {
        match value {
            "open" => Self::Open,
            "no_path" => Self::NoPath,
            "disabled_by_rule" => Self::DisabledByRule,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for ForeignConnectionReachability {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ForeignConnectionReachability {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ForeignConnectionReachability {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ForeignConnectionReachability {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ForeignConnectionReachability {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ForeignConnectionReachability {
    fn encode(&self) -> String {
        self.to_string()
    }
}
