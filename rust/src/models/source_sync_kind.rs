// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What happened to a Git source. Only events are recorded, never every check.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SourceSyncKind {
    Applied,
    NoChange,
    Failed,
    Recovered,
    Warning,
    Available,
    Attached,
    Edited,
    Detached,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SourceSyncKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Applied => "applied",
            Self::NoChange => "no_change",
            Self::Failed => "failed",
            Self::Recovered => "recovered",
            Self::Warning => "warning",
            Self::Available => "available",
            Self::Attached => "attached",
            Self::Edited => "edited",
            Self::Detached => "detached",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SourceSyncKind {
    fn from(value: &str) -> Self {
        match value {
            "applied" => Self::Applied,
            "no_change" => Self::NoChange,
            "failed" => Self::Failed,
            "recovered" => Self::Recovered,
            "warning" => Self::Warning,
            "available" => Self::Available,
            "attached" => Self::Attached,
            "edited" => Self::Edited,
            "detached" => Self::Detached,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SourceSyncKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SourceSyncKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SourceSyncKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SourceSyncKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SourceSyncKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SourceSyncKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
