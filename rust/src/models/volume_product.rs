// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A product whose volumes the catalogue places. The wire form is the variant
/// name (PascalCase, no `rename_all`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeProduct {
    ContainerApp,
    ContainerAppShared,
    ManagedPostgreSql,
    Kafka,
    Trino,
    ComputeDockHome,
    NextflowWork,
    VirtualMachine,
    DevWorkstation,
    DevWorkstationOci,
    CiRunner,
    VirtualMachineVolume,
    CodeSession,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeProduct {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "ContainerApp",
            Self::ContainerAppShared => "ContainerAppShared",
            Self::ManagedPostgreSql => "ManagedPostgreSQL",
            Self::Kafka => "Kafka",
            Self::Trino => "Trino",
            Self::ComputeDockHome => "ComputeDockHome",
            Self::NextflowWork => "NextflowWork",
            Self::VirtualMachine => "VirtualMachine",
            Self::DevWorkstation => "DevWorkstation",
            Self::DevWorkstationOci => "DevWorkstationOci",
            Self::CiRunner => "CiRunner",
            Self::VirtualMachineVolume => "VirtualMachineVolume",
            Self::CodeSession => "CodeSession",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeProduct {
    fn from(value: &str) -> Self {
        match value {
            "ContainerApp" => Self::ContainerApp,
            "ContainerAppShared" => Self::ContainerAppShared,
            "ManagedPostgreSQL" => Self::ManagedPostgreSql,
            "Kafka" => Self::Kafka,
            "Trino" => Self::Trino,
            "ComputeDockHome" => Self::ComputeDockHome,
            "NextflowWork" => Self::NextflowWork,
            "VirtualMachine" => Self::VirtualMachine,
            "DevWorkstation" => Self::DevWorkstation,
            "DevWorkstationOci" => Self::DevWorkstationOci,
            "CiRunner" => Self::CiRunner,
            "VirtualMachineVolume" => Self::VirtualMachineVolume,
            "CodeSession" => Self::CodeSession,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeProduct {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeProduct {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeProduct {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeProduct {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeProduct {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeProduct {
    fn encode(&self) -> String {
        self.to_string()
    }
}
