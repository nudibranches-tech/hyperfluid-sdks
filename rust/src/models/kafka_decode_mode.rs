// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the payloads of a read are decoded.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaDecodeMode {
    Auto,
    Utf8,
    Json,
    SchemaRegistry,
    Base64,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaDecodeMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Auto => "auto",
            Self::Utf8 => "utf8",
            Self::Json => "json",
            Self::SchemaRegistry => "schema_registry",
            Self::Base64 => "base64",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaDecodeMode {
    fn from(value: &str) -> Self {
        match value {
            "auto" => Self::Auto,
            "utf8" => Self::Utf8,
            "json" => Self::Json,
            "schema_registry" => Self::SchemaRegistry,
            "base64" => Self::Base64,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaDecodeMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaDecodeMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaDecodeMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaDecodeMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaDecodeMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaDecodeMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
