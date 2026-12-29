// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A sizing preset: brokers, replication, storage and resources chosen together.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaSizePresetDto {
    Dev,
    Standard,
    Ha,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaSizePresetDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Dev => "dev",
            Self::Standard => "standard",
            Self::Ha => "ha",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaSizePresetDto {
    fn from(value: &str) -> Self {
        match value {
            "dev" => Self::Dev,
            "standard" => Self::Standard,
            "ha" => Self::Ha,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaSizePresetDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaSizePresetDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaSizePresetDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaSizePresetDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaSizePresetDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaSizePresetDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
