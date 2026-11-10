// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the mailbox is provisioned (ADR-0027 / PRD-006). `External` is the
/// default: the create-agent payload predating this field (or one that omits
/// `mode`) keeps today's bring-your-own behaviour.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiAgentMailModeDto {
    External,
    Managed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiAgentMailModeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::External => "external",
            Self::Managed => "managed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiAgentMailModeDto {
    fn from(value: &str) -> Self {
        match value {
            "external" => Self::External,
            "managed" => Self::Managed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiAgentMailModeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiAgentMailModeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiAgentMailModeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiAgentMailModeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiAgentMailModeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiAgentMailModeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
