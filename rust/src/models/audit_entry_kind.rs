// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A compacted SQL query (`query_traces`) or a single audited event (`access_events`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AuditEntryKind {
    Query,
    Event,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AuditEntryKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Query => "query",
            Self::Event => "event",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AuditEntryKind {
    fn from(value: &str) -> Self {
        match value {
            "query" => Self::Query,
            "event" => Self::Event,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AuditEntryKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AuditEntryKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AuditEntryKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AuditEntryKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AuditEntryKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AuditEntryKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
