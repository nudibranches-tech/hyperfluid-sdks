// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaResourceTypeDto {
    Topic,
    Group,
    TransactionalId,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaResourceTypeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Topic => "topic",
            Self::Group => "group",
            Self::TransactionalId => "transactional_id",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaResourceTypeDto {
    fn from(value: &str) -> Self {
        match value {
            "topic" => Self::Topic,
            "group" => Self::Group,
            "transactional_id" => Self::TransactionalId,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaResourceTypeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaResourceTypeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaResourceTypeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaResourceTypeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaResourceTypeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaResourceTypeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
