// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Compression wrapped around the dump. Absent means `none`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ManagedPostgresqlImportCompression {
    None,
    Gzip,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ManagedPostgresqlImportCompression {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::Gzip => "gzip",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ManagedPostgresqlImportCompression {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "gzip" => Self::Gzip,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ManagedPostgresqlImportCompression {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ManagedPostgresqlImportCompression {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ManagedPostgresqlImportCompression {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ManagedPostgresqlImportCompression {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ManagedPostgresqlImportCompression {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ManagedPostgresqlImportCompression {
    fn encode(&self) -> String {
        self.to_string()
    }
}
