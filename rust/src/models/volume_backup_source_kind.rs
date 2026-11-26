// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a volume belongs to.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeBackupSourceKind {
    ContainerApp,
    DevWorkstation,
    ComputeDock,
    HfVirtualMachine,
    HfVolume,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeBackupSourceKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "ContainerApp",
            Self::DevWorkstation => "DevWorkstation",
            Self::ComputeDock => "ComputeDock",
            Self::HfVirtualMachine => "HfVirtualMachine",
            Self::HfVolume => "HfVolume",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeBackupSourceKind {
    fn from(value: &str) -> Self {
        match value {
            "ContainerApp" => Self::ContainerApp,
            "DevWorkstation" => Self::DevWorkstation,
            "ComputeDock" => Self::ComputeDock,
            "HfVirtualMachine" => Self::HfVirtualMachine,
            "HfVolume" => Self::HfVolume,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeBackupSourceKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeBackupSourceKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeBackupSourceKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeBackupSourceKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeBackupSourceKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeBackupSourceKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
