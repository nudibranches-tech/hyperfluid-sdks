// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether a virtual machine's address is published and enforced.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualMachineServiceState {
    NotRequired,
    Pending,
    Ready,
    NameConflict,
    InvalidName,
    ApplyFailed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualMachineServiceState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotRequired => "NotRequired",
            Self::Pending => "Pending",
            Self::Ready => "Ready",
            Self::NameConflict => "NameConflict",
            Self::InvalidName => "InvalidName",
            Self::ApplyFailed => "ApplyFailed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualMachineServiceState {
    fn from(value: &str) -> Self {
        match value {
            "NotRequired" => Self::NotRequired,
            "Pending" => Self::Pending,
            "Ready" => Self::Ready,
            "NameConflict" => Self::NameConflict,
            "InvalidName" => Self::InvalidName,
            "ApplyFailed" => Self::ApplyFailed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualMachineServiceState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualMachineServiceState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualMachineServiceState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualMachineServiceState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualMachineServiceState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualMachineServiceState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
