// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kind of file read.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IntakeFormat {
    Csv,
    Xlsx,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IntakeFormat {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Csv => "csv",
            Self::Xlsx => "xlsx",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IntakeFormat {
    fn from(value: &str) -> Self {
        match value {
            "csv" => Self::Csv,
            "xlsx" => Self::Xlsx,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IntakeFormat {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IntakeFormat {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IntakeFormat {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IntakeFormat {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IntakeFormat {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IntakeFormat {
    fn encode(&self) -> String {
        self.to_string()
    }
}
