// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What an organization-scoped rescan may target. Every scope is bounded by
/// the caller's organization.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RescanScope {
    Digest,
    Workload,
    Organization,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RescanScope {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Digest => "digest",
            Self::Workload => "workload",
            Self::Organization => "organization",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RescanScope {
    fn from(value: &str) -> Self {
        match value {
            "digest" => Self::Digest,
            "workload" => Self::Workload,
            "organization" => Self::Organization,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RescanScope {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RescanScope {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RescanScope {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RescanScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RescanScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RescanScope {
    fn encode(&self) -> String {
        self.to_string()
    }
}
