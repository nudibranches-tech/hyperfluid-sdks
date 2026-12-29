// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum McpServerState {
    Ready,
    Suspended,
    CredentialMissing,
    AddressChanged,
    NoToolEnabled,
    PlatformNotReady,
    NoLongerOffered,
    Pending,
    Deleting,
    Invalid,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl McpServerState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ready => "ready",
            Self::Suspended => "suspended",
            Self::CredentialMissing => "credential_missing",
            Self::AddressChanged => "address_changed",
            Self::NoToolEnabled => "no_tool_enabled",
            Self::PlatformNotReady => "platform_not_ready",
            Self::NoLongerOffered => "no_longer_offered",
            Self::Pending => "pending",
            Self::Deleting => "deleting",
            Self::Invalid => "invalid",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for McpServerState {
    fn from(value: &str) -> Self {
        match value {
            "ready" => Self::Ready,
            "suspended" => Self::Suspended,
            "credential_missing" => Self::CredentialMissing,
            "address_changed" => Self::AddressChanged,
            "no_tool_enabled" => Self::NoToolEnabled,
            "platform_not_ready" => Self::PlatformNotReady,
            "no_longer_offered" => Self::NoLongerOffered,
            "pending" => Self::Pending,
            "deleting" => Self::Deleting,
            "invalid" => Self::Invalid,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for McpServerState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for McpServerState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for McpServerState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for McpServerState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for McpServerState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for McpServerState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
