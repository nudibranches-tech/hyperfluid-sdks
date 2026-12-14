// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of an environment's virtual machine list. A closed
/// vocabulary: the repository maps each variant to a fixed `ORDER BY`
/// fragment, so caller input never reaches the SQL.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualMachineSort {
    Name,
    Phase,
    Cpu,
    Memory,
    ImageKey,
    IpAddress,
    CreatedAt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualMachineSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Name => "name",
            Self::Phase => "phase",
            Self::Cpu => "cpu",
            Self::Memory => "memory",
            Self::ImageKey => "image_key",
            Self::IpAddress => "ip_address",
            Self::CreatedAt => "created_at",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualMachineSort {
    fn from(value: &str) -> Self {
        match value {
            "name" => Self::Name,
            "phase" => Self::Phase,
            "cpu" => Self::Cpu,
            "memory" => Self::Memory,
            "image_key" => Self::ImageKey,
            "ip_address" => Self::IpAddress,
            "created_at" => Self::CreatedAt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualMachineSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualMachineSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualMachineSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualMachineSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualMachineSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualMachineSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
