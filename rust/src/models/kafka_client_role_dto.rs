// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The role of a Kafka client (snake_case on the wire).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaClientRoleDto {
    Application,
    Console,
    Ops,
    Registry,
    Connect,
    Mirror,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaClientRoleDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Application => "application",
            Self::Console => "console",
            Self::Ops => "ops",
            Self::Registry => "registry",
            Self::Connect => "connect",
            Self::Mirror => "mirror",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaClientRoleDto {
    fn from(value: &str) -> Self {
        match value {
            "application" => Self::Application,
            "console" => Self::Console,
            "ops" => Self::Ops,
            "registry" => Self::Registry,
            "connect" => Self::Connect,
            "mirror" => Self::Mirror,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaClientRoleDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaClientRoleDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaClientRoleDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaClientRoleDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaClientRoleDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaClientRoleDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
