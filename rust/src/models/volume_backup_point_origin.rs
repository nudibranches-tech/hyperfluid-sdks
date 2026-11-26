// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a restore point exists.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeBackupPointOrigin {
    Scheduled,
    Manual,
    PreRestore,
    Final,
    PreUpdate,
    Stopped,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeBackupPointOrigin {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Scheduled => "Scheduled",
            Self::Manual => "Manual",
            Self::PreRestore => "PreRestore",
            Self::Final => "Final",
            Self::PreUpdate => "PreUpdate",
            Self::Stopped => "Stopped",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeBackupPointOrigin {
    fn from(value: &str) -> Self {
        match value {
            "Scheduled" => Self::Scheduled,
            "Manual" => Self::Manual,
            "PreRestore" => Self::PreRestore,
            "Final" => Self::Final,
            "PreUpdate" => Self::PreUpdate,
            "Stopped" => Self::Stopped,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeBackupPointOrigin {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeBackupPointOrigin {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeBackupPointOrigin {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeBackupPointOrigin {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeBackupPointOrigin {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeBackupPointOrigin {
    fn encode(&self) -> String {
        self.to_string()
    }
}
