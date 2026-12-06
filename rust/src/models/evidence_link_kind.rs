// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EvidenceLinkKind {
    Logs,
    Metrics,
    Deploys,
    Status,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EvidenceLinkKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Logs => "logs",
            Self::Metrics => "metrics",
            Self::Deploys => "deploys",
            Self::Status => "status",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EvidenceLinkKind {
    fn from(value: &str) -> Self {
        match value {
            "logs" => Self::Logs,
            "metrics" => Self::Metrics,
            "deploys" => Self::Deploys,
            "status" => Self::Status,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EvidenceLinkKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EvidenceLinkKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EvidenceLinkKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EvidenceLinkKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EvidenceLinkKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EvidenceLinkKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
