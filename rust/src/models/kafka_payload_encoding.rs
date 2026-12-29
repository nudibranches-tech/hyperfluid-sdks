// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaPayloadEncoding {
    Utf8,
    Json,
    Avro,
    Protobuf,
    JsonSchema,
    Base64,
    Null,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaPayloadEncoding {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Utf8 => "utf8",
            Self::Json => "json",
            Self::Avro => "avro",
            Self::Protobuf => "protobuf",
            Self::JsonSchema => "json_schema",
            Self::Base64 => "base64",
            Self::Null => "null",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaPayloadEncoding {
    fn from(value: &str) -> Self {
        match value {
            "utf8" => Self::Utf8,
            "json" => Self::Json,
            "avro" => Self::Avro,
            "protobuf" => Self::Protobuf,
            "json_schema" => Self::JsonSchema,
            "base64" => Self::Base64,
            "null" => Self::Null,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaPayloadEncoding {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaPayloadEncoding {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaPayloadEncoding {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaPayloadEncoding {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaPayloadEncoding {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaPayloadEncoding {
    fn encode(&self) -> String {
        self.to_string()
    }
}
