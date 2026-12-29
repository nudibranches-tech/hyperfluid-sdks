// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArchiveOperationType {
    Import,
    Export,
    Copy,
    Move,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArchiveOperationType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Import => "import",
            Self::Export => "export",
            Self::Copy => "copy",
            Self::Move => "move",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArchiveOperationType {
    fn from(value: &str) -> Self {
        match value {
            "import" => Self::Import,
            "export" => Self::Export,
            "copy" => Self::Copy,
            "move" => Self::Move,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArchiveOperationType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArchiveOperationType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArchiveOperationType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArchiveOperationType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArchiveOperationType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArchiveOperationType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
