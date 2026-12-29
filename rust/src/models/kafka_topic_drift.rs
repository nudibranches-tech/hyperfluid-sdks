// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaTopicDrift {
    InSync,
    Unmanaged,
    MissingOnBroker,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl KafkaTopicDrift {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::InSync => "in_sync",
            Self::Unmanaged => "unmanaged",
            Self::MissingOnBroker => "missing_on_broker",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for KafkaTopicDrift {
    fn from(value: &str) -> Self {
        match value {
            "in_sync" => Self::InSync,
            "unmanaged" => Self::Unmanaged,
            "missing_on_broker" => Self::MissingOnBroker,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for KafkaTopicDrift {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaTopicDrift {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaTopicDrift {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaTopicDrift {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaTopicDrift {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaTopicDrift {
    fn encode(&self) -> String {
        self.to_string()
    }
}
