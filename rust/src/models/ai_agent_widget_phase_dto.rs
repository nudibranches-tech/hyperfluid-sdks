// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiAgentWidgetPhaseDto {
    NotConfigured,
    Active,
    Disabled,
    AgentStopped,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiAgentWidgetPhaseDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotConfigured => "NotConfigured",
            Self::Active => "Active",
            Self::Disabled => "Disabled",
            Self::AgentStopped => "AgentStopped",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiAgentWidgetPhaseDto {
    fn from(value: &str) -> Self {
        match value {
            "NotConfigured" => Self::NotConfigured,
            "Active" => Self::Active,
            "Disabled" => Self::Disabled,
            "AgentStopped" => Self::AgentStopped,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiAgentWidgetPhaseDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiAgentWidgetPhaseDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiAgentWidgetPhaseDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiAgentWidgetPhaseDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiAgentWidgetPhaseDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiAgentWidgetPhaseDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
