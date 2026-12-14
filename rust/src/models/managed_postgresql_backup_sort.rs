// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of an instance's backup list. A closed vocabulary: the
/// repository maps each variant to a fixed `ORDER BY` fragment, so caller
/// input never reaches the SQL. No `sort` keeps the default, newest backup
/// first (`created_at` descending).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ManagedPostgresqlBackupSort {
    Name,
    Phase,
    StartedAt,
    Duration,
    SizeBytes,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ManagedPostgresqlBackupSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Name => "name",
            Self::Phase => "phase",
            Self::StartedAt => "started_at",
            Self::Duration => "duration",
            Self::SizeBytes => "size_bytes",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ManagedPostgresqlBackupSort {
    fn from(value: &str) -> Self {
        match value {
            "name" => Self::Name,
            "phase" => Self::Phase,
            "started_at" => Self::StartedAt,
            "duration" => Self::Duration,
            "size_bytes" => Self::SizeBytes,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ManagedPostgresqlBackupSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ManagedPostgresqlBackupSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ManagedPostgresqlBackupSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ManagedPostgresqlBackupSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ManagedPostgresqlBackupSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ManagedPostgresqlBackupSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
