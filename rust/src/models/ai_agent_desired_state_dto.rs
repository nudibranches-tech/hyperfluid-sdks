// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the agent should be running. Stopping and starting is user-driven,
/// exactly like a container app: there is no autoscaler and no wake-on-request,
/// so a stopped agent answers nothing until someone starts it.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiAgentDesiredStateDto {
    Running,
    Stopped,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiAgentDesiredStateDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Running => "Running",
            Self::Stopped => "Stopped",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiAgentDesiredStateDto {
    fn from(value: &str) -> Self {
        match value {
            "Running" => Self::Running,
            "Stopped" => Self::Stopped,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiAgentDesiredStateDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiAgentDesiredStateDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiAgentDesiredStateDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiAgentDesiredStateDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiAgentDesiredStateDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiAgentDesiredStateDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
