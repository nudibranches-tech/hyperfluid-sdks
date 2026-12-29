// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which external listener the platform currently renders for the cluster.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaExternalListenerDto {
    None,
    LegacyNodePort,
    Gateway,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaExternalListenerDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::LegacyNodePort => "legacy_node_port",
            Self::Gateway => "gateway",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaExternalListenerDto {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "legacy_node_port" => Self::LegacyNodePort,
            "gateway" => Self::Gateway,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaExternalListenerDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaExternalListenerDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaExternalListenerDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaExternalListenerDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaExternalListenerDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaExternalListenerDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
