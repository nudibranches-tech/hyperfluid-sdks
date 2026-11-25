// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a bot's notifier stands.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MatrixBotPhase {
    Pending,
    Connecting,
    Connected,
    NeedsLogin,
    Degraded,
    Disabled,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl MatrixBotPhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "pending",
            Self::Connecting => "connecting",
            Self::Connected => "connected",
            Self::NeedsLogin => "needs_login",
            Self::Degraded => "degraded",
            Self::Disabled => "disabled",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for MatrixBotPhase {
    fn from(value: &str) -> Self {
        match value {
            "pending" => Self::Pending,
            "connecting" => Self::Connecting,
            "connected" => Self::Connected,
            "needs_login" => Self::NeedsLogin,
            "degraded" => Self::Degraded,
            "disabled" => Self::Disabled,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for MatrixBotPhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MatrixBotPhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MatrixBotPhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MatrixBotPhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MatrixBotPhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MatrixBotPhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
