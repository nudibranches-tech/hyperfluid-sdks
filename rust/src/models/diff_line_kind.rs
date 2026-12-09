// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DiffLineKind {
    Context,
    Added,
    Removed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DiffLineKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Context => "context",
            Self::Added => "added",
            Self::Removed => "removed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DiffLineKind {
    fn from(value: &str) -> Self {
        match value {
            "context" => Self::Context,
            "added" => Self::Added,
            "removed" => Self::Removed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DiffLineKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DiffLineKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DiffLineKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DiffLineKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DiffLineKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DiffLineKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
