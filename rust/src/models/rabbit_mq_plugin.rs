// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Optional RabbitMQ plugins a user can opt into. The management, Prometheus
/// and Kubernetes peer-discovery plugins are always on and are not listed here.
/// This is an allowlist: anything else could break the cluster or escape the
/// tenant.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RabbitMqPlugin {
    Stream,
    Shovel,
    Federation,
    Mqtt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RabbitMqPlugin {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Stream => "stream",
            Self::Shovel => "shovel",
            Self::Federation => "federation",
            Self::Mqtt => "mqtt",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RabbitMqPlugin {
    fn from(value: &str) -> Self {
        match value {
            "stream" => Self::Stream,
            "shovel" => Self::Shovel,
            "federation" => Self::Federation,
            "mqtt" => Self::Mqtt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RabbitMqPlugin {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RabbitMqPlugin {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RabbitMqPlugin {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RabbitMqPlugin {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RabbitMqPlugin {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RabbitMqPlugin {
    fn encode(&self) -> String {
        self.to_string()
    }
}
