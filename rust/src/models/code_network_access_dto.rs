// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CodeNetworkAccessDto {
    None,
    Limited,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CodeNetworkAccessDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::Limited => "limited",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CodeNetworkAccessDto {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "limited" => Self::Limited,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CodeNetworkAccessDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CodeNetworkAccessDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CodeNetworkAccessDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CodeNetworkAccessDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CodeNetworkAccessDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CodeNetworkAccessDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
