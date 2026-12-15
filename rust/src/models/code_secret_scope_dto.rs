// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CodeSecretScopeDto {
    Organization,
    Owner,
    Console,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CodeSecretScopeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Organization => "organization",
            Self::Owner => "owner",
            Self::Console => "console",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CodeSecretScopeDto {
    fn from(value: &str) -> Self {
        match value {
            "organization" => Self::Organization,
            "owner" => Self::Owner,
            "console" => Self::Console,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CodeSecretScopeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CodeSecretScopeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CodeSecretScopeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CodeSecretScopeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CodeSecretScopeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CodeSecretScopeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
