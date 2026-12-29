// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum FlinkSavepointTriggerDto {
    Manual,
    Periodic,
    Upgrade,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl FlinkSavepointTriggerDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Manual => "manual",
            Self::Periodic => "periodic",
            Self::Upgrade => "upgrade",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for FlinkSavepointTriggerDto {
    fn from(value: &str) -> Self {
        match value {
            "manual" => Self::Manual,
            "periodic" => Self::Periodic,
            "upgrade" => Self::Upgrade,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for FlinkSavepointTriggerDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for FlinkSavepointTriggerDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for FlinkSavepointTriggerDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for FlinkSavepointTriggerDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for FlinkSavepointTriggerDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for FlinkSavepointTriggerDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
