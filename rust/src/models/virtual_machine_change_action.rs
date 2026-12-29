// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a principal did to a virtual machine's configuration.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualMachineChangeAction {
    HardwareStaged,
    LayoutStaged,
    RestartRequested,
    PendingChangesDiscarded,
    RootDiskReleased,
    DesktopChannelsOptedOut,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualMachineChangeAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::HardwareStaged => "hardware_staged",
            Self::LayoutStaged => "layout_staged",
            Self::RestartRequested => "restart_requested",
            Self::PendingChangesDiscarded => "pending_changes_discarded",
            Self::RootDiskReleased => "root_disk_released",
            Self::DesktopChannelsOptedOut => "desktop_channels_opted_out",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualMachineChangeAction {
    fn from(value: &str) -> Self {
        match value {
            "hardware_staged" => Self::HardwareStaged,
            "layout_staged" => Self::LayoutStaged,
            "restart_requested" => Self::RestartRequested,
            "pending_changes_discarded" => Self::PendingChangesDiscarded,
            "root_disk_released" => Self::RootDiskReleased,
            "desktop_channels_opted_out" => Self::DesktopChannelsOptedOut,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualMachineChangeAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualMachineChangeAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualMachineChangeAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualMachineChangeAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualMachineChangeAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualMachineChangeAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
