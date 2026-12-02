// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdAutoSyncState {
    Enabled,
    Paused,
    Manual,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdAutoSyncState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Enabled => "enabled",
            Self::Paused => "paused",
            Self::Manual => "manual",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdAutoSyncState {
    fn from(value: &str) -> Self {
        match value {
            "enabled" => Self::Enabled,
            "paused" => Self::Paused,
            "manual" => Self::Manual,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdAutoSyncState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdAutoSyncState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdAutoSyncState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdAutoSyncState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdAutoSyncState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdAutoSyncState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
