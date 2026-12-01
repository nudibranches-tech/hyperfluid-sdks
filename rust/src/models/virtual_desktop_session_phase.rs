// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which step of a virtual desktop session a [`VirtualDesktopSessionLog`]
/// records.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualDesktopSessionPhase {
    Authorized,
    Started,
    Ended,
    BreakGlass,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualDesktopSessionPhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Authorized => "authorized",
            Self::Started => "started",
            Self::Ended => "ended",
            Self::BreakGlass => "break_glass",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualDesktopSessionPhase {
    fn from(value: &str) -> Self {
        match value {
            "authorized" => Self::Authorized,
            "started" => Self::Started,
            "ended" => Self::Ended,
            "break_glass" => Self::BreakGlass,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualDesktopSessionPhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualDesktopSessionPhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualDesktopSessionPhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualDesktopSessionPhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualDesktopSessionPhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualDesktopSessionPhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
