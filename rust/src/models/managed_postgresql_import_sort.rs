// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of an instance's import history. A closed vocabulary:
/// the repository maps each variant to a fixed `ORDER BY` fragment, so caller
/// input never reaches the SQL. No `sort` keeps the default, newest import
/// first (`created_at` descending).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ManagedPostgresqlImportSort {
    FileName,
    Format,
    DbUsername,
    Phase,
    StartedAt,
    Duration,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ManagedPostgresqlImportSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::FileName => "file_name",
            Self::Format => "format",
            Self::DbUsername => "db_username",
            Self::Phase => "phase",
            Self::StartedAt => "started_at",
            Self::Duration => "duration",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ManagedPostgresqlImportSort {
    fn from(value: &str) -> Self {
        match value {
            "file_name" => Self::FileName,
            "format" => Self::Format,
            "db_username" => Self::DbUsername,
            "phase" => Self::Phase,
            "started_at" => Self::StartedAt,
            "duration" => Self::Duration,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ManagedPostgresqlImportSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ManagedPostgresqlImportSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ManagedPostgresqlImportSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ManagedPostgresqlImportSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ManagedPostgresqlImportSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ManagedPostgresqlImportSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
