// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeRestorePhase {
    Pending,
    SafetyBackup,
    Restoring,
    Database,
    Binding,
    Verifying,
    Completed,
    Failed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeRestorePhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "Pending",
            Self::SafetyBackup => "SafetyBackup",
            Self::Restoring => "Restoring",
            Self::Database => "Database",
            Self::Binding => "Binding",
            Self::Verifying => "Verifying",
            Self::Completed => "Completed",
            Self::Failed => "Failed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeRestorePhase {
    fn from(value: &str) -> Self {
        match value {
            "Pending" => Self::Pending,
            "SafetyBackup" => Self::SafetyBackup,
            "Restoring" => Self::Restoring,
            "Database" => Self::Database,
            "Binding" => Self::Binding,
            "Verifying" => Self::Verifying,
            "Completed" => Self::Completed,
            "Failed" => Self::Failed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeRestorePhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeRestorePhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeRestorePhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeRestorePhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeRestorePhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeRestorePhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
