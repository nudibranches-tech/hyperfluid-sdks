// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a virtual desktop session ended.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualDesktopEndReason {
    GatewayEnded,
    GatewayLost,
    NeverStarted,
    ConcurrentStart,
    Revoked,
    HostEnded,
    HostLost,
    TakenOver,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualDesktopEndReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::GatewayEnded => "gateway_ended",
            Self::GatewayLost => "gateway_lost",
            Self::NeverStarted => "never_started",
            Self::ConcurrentStart => "concurrent_start",
            Self::Revoked => "revoked",
            Self::HostEnded => "host_ended",
            Self::HostLost => "host_lost",
            Self::TakenOver => "taken_over",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualDesktopEndReason {
    fn from(value: &str) -> Self {
        match value {
            "gateway_ended" => Self::GatewayEnded,
            "gateway_lost" => Self::GatewayLost,
            "never_started" => Self::NeverStarted,
            "concurrent_start" => Self::ConcurrentStart,
            "revoked" => Self::Revoked,
            "host_ended" => Self::HostEnded,
            "host_lost" => Self::HostLost,
            "taken_over" => Self::TakenOver,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualDesktopEndReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualDesktopEndReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualDesktopEndReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualDesktopEndReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualDesktopEndReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualDesktopEndReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
