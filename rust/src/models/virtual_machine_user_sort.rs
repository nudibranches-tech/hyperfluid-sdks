// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of a virtual machine's guest user list. A closed
/// vocabulary: the repository maps each variant to a fixed `ORDER BY`
/// fragment, so caller input never reaches the SQL.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualMachineUserSort {
    Username,
    Phase,
    HasPassword,
    CreatedAt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualMachineUserSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Username => "username",
            Self::Phase => "phase",
            Self::HasPassword => "has_password",
            Self::CreatedAt => "created_at",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualMachineUserSort {
    fn from(value: &str) -> Self {
        match value {
            "username" => Self::Username,
            "phase" => Self::Phase,
            "has_password" => Self::HasPassword,
            "created_at" => Self::CreatedAt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualMachineUserSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualMachineUserSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualMachineUserSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualMachineUserSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualMachineUserSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualMachineUserSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
