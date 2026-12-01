// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the sandbox reaches whatever its profile says.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CodeAlwaysAllowedDto {
    AiGateway,
    PlatformApi,
    GitHost,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CodeAlwaysAllowedDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::AiGateway => "ai_gateway",
            Self::PlatformApi => "platform_api",
            Self::GitHost => "git_host",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CodeAlwaysAllowedDto {
    fn from(value: &str) -> Self {
        match value {
            "ai_gateway" => Self::AiGateway,
            "platform_api" => Self::PlatformApi,
            "git_host" => Self::GitHost,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CodeAlwaysAllowedDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CodeAlwaysAllowedDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CodeAlwaysAllowedDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CodeAlwaysAllowedDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CodeAlwaysAllowedDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CodeAlwaysAllowedDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
