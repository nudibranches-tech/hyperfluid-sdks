// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Lifecycle phase of an import. `Downloading` / `Restoring` are read off the
/// Job pod's init (`fetch`) vs main (`restore`) container state.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ManagedPostgresqlImportPhase {
    Pending,
    Downloading,
    Restoring,
    Completed,
    Failed,
    Deleting,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ManagedPostgresqlImportPhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "Pending",
            Self::Downloading => "Downloading",
            Self::Restoring => "Restoring",
            Self::Completed => "Completed",
            Self::Failed => "Failed",
            Self::Deleting => "Deleting",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ManagedPostgresqlImportPhase {
    fn from(value: &str) -> Self {
        match value {
            "Pending" => Self::Pending,
            "Downloading" => Self::Downloading,
            "Restoring" => Self::Restoring,
            "Completed" => Self::Completed,
            "Failed" => Self::Failed,
            "Deleting" => Self::Deleting,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ManagedPostgresqlImportPhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ManagedPostgresqlImportPhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ManagedPostgresqlImportPhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ManagedPostgresqlImportPhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ManagedPostgresqlImportPhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ManagedPostgresqlImportPhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
