// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How a screen-state at one width moved.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DiffStatus {
    Changed,
    Added,
    Removed,
    Unchanged,
    NotCompared,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DiffStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Changed => "changed",
            Self::Added => "added",
            Self::Removed => "removed",
            Self::Unchanged => "unchanged",
            Self::NotCompared => "not_compared",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DiffStatus {
    fn from(value: &str) -> Self {
        match value {
            "changed" => Self::Changed,
            "added" => Self::Added,
            "removed" => Self::Removed,
            "unchanged" => Self::Unchanged,
            "not_compared" => Self::NotCompared,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DiffStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DiffStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DiffStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DiffStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DiffStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DiffStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
