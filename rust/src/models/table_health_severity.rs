// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How much a table's layout is costing, worst finding first.
///
/// `Unknown` is not a middle ground and not a failure — it is the honest answer
/// for a table whose metadata could not be read. It must never be collapsed
/// into `Healthy`: "we could not measure this" and "this is fine" are different
/// claims, and only one of them is safe to act on.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TableHealthSeverity {
    Unknown,
    Healthy,
    Warning,
    Critical,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl TableHealthSeverity {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Unknown => "unknown",
            Self::Healthy => "healthy",
            Self::Warning => "warning",
            Self::Critical => "critical",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for TableHealthSeverity {
    fn from(value: &str) -> Self {
        match value {
            "unknown" => Self::Unknown,
            "healthy" => Self::Healthy,
            "warning" => Self::Warning,
            "critical" => Self::Critical,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for TableHealthSeverity {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TableHealthSeverity {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TableHealthSeverity {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TableHealthSeverity {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TableHealthSeverity {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TableHealthSeverity {
    fn encode(&self) -> String {
        self.to_string()
    }
}
