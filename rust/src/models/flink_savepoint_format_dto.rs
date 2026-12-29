// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// `canonical` is portable across Flink versions, `native` is faster and version-bound.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum FlinkSavepointFormatDto {
    Canonical,
    Native,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl FlinkSavepointFormatDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Canonical => "canonical",
            Self::Native => "native",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for FlinkSavepointFormatDto {
    fn from(value: &str) -> Self {
        match value {
            "canonical" => Self::Canonical,
            "native" => Self::Native,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for FlinkSavepointFormatDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for FlinkSavepointFormatDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for FlinkSavepointFormatDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for FlinkSavepointFormatDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for FlinkSavepointFormatDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for FlinkSavepointFormatDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
