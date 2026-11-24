// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a port-forward session ended.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PortForwardEndReason {
    Client,
    Upstream,
    TokenExpired,
    AccessRevoked,
    Quarantined,
    TargetGone,
    Idle,
    MaxDuration,
    Shutdown,
    DialFailed,
    Lost,
    Error,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PortForwardEndReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Client => "client",
            Self::Upstream => "upstream",
            Self::TokenExpired => "token_expired",
            Self::AccessRevoked => "access_revoked",
            Self::Quarantined => "quarantined",
            Self::TargetGone => "target_gone",
            Self::Idle => "idle",
            Self::MaxDuration => "max_duration",
            Self::Shutdown => "shutdown",
            Self::DialFailed => "dial_failed",
            Self::Lost => "lost",
            Self::Error => "error",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PortForwardEndReason {
    fn from(value: &str) -> Self {
        match value {
            "client" => Self::Client,
            "upstream" => Self::Upstream,
            "token_expired" => Self::TokenExpired,
            "access_revoked" => Self::AccessRevoked,
            "quarantined" => Self::Quarantined,
            "target_gone" => Self::TargetGone,
            "idle" => Self::Idle,
            "max_duration" => Self::MaxDuration,
            "shutdown" => Self::Shutdown,
            "dial_failed" => Self::DialFailed,
            "lost" => Self::Lost,
            "error" => Self::Error,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PortForwardEndReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PortForwardEndReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PortForwardEndReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PortForwardEndReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PortForwardEndReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PortForwardEndReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
