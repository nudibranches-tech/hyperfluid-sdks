// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What to do with an object that already exists at the destination.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TransferConflict {
    Fail,
    Skip,
    Overwrite,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TransferConflict {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Fail => "fail",
            Self::Skip => "skip",
            Self::Overwrite => "overwrite",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TransferConflict {
    fn from(value: &str) -> Self {
        match value {
            "fail" => Self::Fail,
            "skip" => Self::Skip,
            "overwrite" => Self::Overwrite,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TransferConflict {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TransferConflict {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TransferConflict {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TransferConflict {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TransferConflict {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TransferConflict {
    fn encode(&self) -> String {
        self.to_string()
    }
}
