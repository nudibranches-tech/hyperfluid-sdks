// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the backup was user-initiated or produced by a scheduled run that
/// the operator adopted. Mirrored into the DB column `origin` (VARCHAR(16)
/// with a CHECK constraint on the same vocabulary) and into the OpenAPI spec
/// as an `enum`, so every consumer (operator via progenitor, frontend via
/// hey-api, SDK users) sees the same closed set.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BackupOrigin {
    Manual,
    Scheduled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BackupOrigin {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Manual => "manual",
            Self::Scheduled => "scheduled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BackupOrigin {
    fn from(value: &str) -> Self {
        match value {
            "manual" => Self::Manual,
            "scheduled" => Self::Scheduled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BackupOrigin {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BackupOrigin {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BackupOrigin {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BackupOrigin {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BackupOrigin {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BackupOrigin {
    fn encode(&self) -> String {
        self.to_string()
    }
}
