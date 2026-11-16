// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A channel's phase, as its gateway reports it.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiAgentChannelPhaseDto {
    Connecting,
    Connected,
    NeedsLogin,
    Degraded,
    Disabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiAgentChannelPhaseDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Connecting => "Connecting",
            Self::Connected => "Connected",
            Self::NeedsLogin => "NeedsLogin",
            Self::Degraded => "Degraded",
            Self::Disabled => "Disabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiAgentChannelPhaseDto {
    fn from(value: &str) -> Self {
        match value {
            "Connecting" => Self::Connecting,
            "Connected" => Self::Connected,
            "NeedsLogin" => Self::NeedsLogin,
            "Degraded" => Self::Degraded,
            "Disabled" => Self::Disabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiAgentChannelPhaseDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiAgentChannelPhaseDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiAgentChannelPhaseDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiAgentChannelPhaseDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiAgentChannelPhaseDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiAgentChannelPhaseDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
