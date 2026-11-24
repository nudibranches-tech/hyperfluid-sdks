// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where points are kept: the environment's own object storage, the platform's external
/// backup target, or the backup target the app or workstation picked.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeBackupLocationKind {
    InCluster,
    External,
    Target,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeBackupLocationKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::InCluster => "InCluster",
            Self::External => "External",
            Self::Target => "Target",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeBackupLocationKind {
    fn from(value: &str) -> Self {
        match value {
            "InCluster" => Self::InCluster,
            "External" => Self::External,
            "Target" => Self::Target,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeBackupLocationKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeBackupLocationKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeBackupLocationKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeBackupLocationKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeBackupLocationKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeBackupLocationKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
