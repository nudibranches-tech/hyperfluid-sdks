// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The schema languages, lowercase on this API (the registry's own spelling is uppercase).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaSchemaType {
    Avro,
    Protobuf,
    Json,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaSchemaType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Avro => "avro",
            Self::Protobuf => "protobuf",
            Self::Json => "json",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaSchemaType {
    fn from(value: &str) -> Self {
        match value {
            "avro" => Self::Avro,
            "protobuf" => Self::Protobuf,
            "json" => Self::Json,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaSchemaType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaSchemaType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaSchemaType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaSchemaType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaSchemaType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaSchemaType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
