// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// `client` of the mint body.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BluewarpClientKind {
    Web,
    Native,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BluewarpClientKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Web => "web",
            Self::Native => "native",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BluewarpClientKind {
    fn from(value: &str) -> Self {
        match value {
            "web" => Self::Web,
            "native" => Self::Native,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BluewarpClientKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BluewarpClientKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BluewarpClientKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BluewarpClientKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BluewarpClientKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BluewarpClientKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
