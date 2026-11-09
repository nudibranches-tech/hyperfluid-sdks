// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Dump format. Declared by the caller rather than sniffed server-side; the
/// Job's pre-flight still checks the magic bytes and fails fast on a mismatch.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ManagedPostgresqlImportFormat {
    Plain,
    Custom,
    Tar,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ManagedPostgresqlImportFormat {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Plain => "plain",
            Self::Custom => "custom",
            Self::Tar => "tar",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ManagedPostgresqlImportFormat {
    fn from(value: &str) -> Self {
        match value {
            "plain" => Self::Plain,
            "custom" => Self::Custom,
            "tar" => Self::Tar,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ManagedPostgresqlImportFormat {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ManagedPostgresqlImportFormat {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ManagedPostgresqlImportFormat {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ManagedPostgresqlImportFormat {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ManagedPostgresqlImportFormat {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ManagedPostgresqlImportFormat {
    fn encode(&self) -> String {
        self.to_string()
    }
}
