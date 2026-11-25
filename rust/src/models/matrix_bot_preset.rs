// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The Matrix account kind: which homeserver rules apply to the bot.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MatrixBotPreset {
    Tchap,
    Generic,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl MatrixBotPreset {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Tchap => "tchap",
            Self::Generic => "generic",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for MatrixBotPreset {
    fn from(value: &str) -> Self {
        match value {
            "tchap" => Self::Tchap,
            "generic" => Self::Generic,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for MatrixBotPreset {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MatrixBotPreset {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MatrixBotPreset {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MatrixBotPreset {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MatrixBotPreset {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MatrixBotPreset {
    fn encode(&self) -> String {
        self.to_string()
    }
}
