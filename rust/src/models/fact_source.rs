// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a fact was read.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum FactSource {
    Settings,
    Spec,
    Dockerfile,
    Migrations,
    Template,
    Release,
    Platform,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl FactSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Settings => "settings",
            Self::Spec => "spec",
            Self::Dockerfile => "dockerfile",
            Self::Migrations => "migrations",
            Self::Template => "template",
            Self::Release => "release",
            Self::Platform => "platform",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for FactSource {
    fn from(value: &str) -> Self {
        match value {
            "settings" => Self::Settings,
            "spec" => Self::Spec,
            "dockerfile" => Self::Dockerfile,
            "migrations" => Self::Migrations,
            "template" => Self::Template,
            "release" => Self::Release,
            "platform" => Self::Platform,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for FactSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for FactSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for FactSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for FactSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for FactSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for FactSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
