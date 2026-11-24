// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where one attachment stands. Closed on the wire: the operator's status
/// carries an open state, and a state this console does not know reads as
/// `Waiting` (not settled) rather than failing the decode of the VM.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualMachineDiskState {
    Waiting,
    Refused,
    Failed,
    PendingStart,
    Attaching,
    Attached,
    PendingRestart,
    Detaching,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualMachineDiskState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Waiting => "Waiting",
            Self::Refused => "Refused",
            Self::Failed => "Failed",
            Self::PendingStart => "PendingStart",
            Self::Attaching => "Attaching",
            Self::Attached => "Attached",
            Self::PendingRestart => "PendingRestart",
            Self::Detaching => "Detaching",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualMachineDiskState {
    fn from(value: &str) -> Self {
        match value {
            "Waiting" => Self::Waiting,
            "Refused" => Self::Refused,
            "Failed" => Self::Failed,
            "PendingStart" => Self::PendingStart,
            "Attaching" => Self::Attaching,
            "Attached" => Self::Attached,
            "PendingRestart" => Self::PendingRestart,
            "Detaching" => Self::Detaching,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualMachineDiskState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualMachineDiskState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualMachineDiskState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualMachineDiskState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualMachineDiskState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualMachineDiskState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
