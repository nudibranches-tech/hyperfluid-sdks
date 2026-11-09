// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Managed-mode mailbox phase (PRD-006 FR7), mirroring the owned
/// `MailAccount`'s status.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiAgentMailboxPhaseDto {
    Provisioning,
    Ready,
    Error,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiAgentMailboxPhaseDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Provisioning => "provisioning",
            Self::Ready => "ready",
            Self::Error => "error",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiAgentMailboxPhaseDto {
    fn from(value: &str) -> Self {
        match value {
            "provisioning" => Self::Provisioning,
            "ready" => Self::Ready,
            "error" => Self::Error,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiAgentMailboxPhaseDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiAgentMailboxPhaseDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiAgentMailboxPhaseDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiAgentMailboxPhaseDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiAgentMailboxPhaseDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiAgentMailboxPhaseDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
