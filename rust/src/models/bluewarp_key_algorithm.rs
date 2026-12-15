// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// `key_algorithm` of the mint body: the algorithm of the key the client
/// generated (WebCrypto, non-extractable).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BluewarpKeyAlgorithm {
    Ed25519,
    Es256,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BluewarpKeyAlgorithm {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ed25519 => "Ed25519",
            Self::Es256 => "ES256",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BluewarpKeyAlgorithm {
    fn from(value: &str) -> Self {
        match value {
            "Ed25519" => Self::Ed25519,
            "ES256" => Self::Es256,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BluewarpKeyAlgorithm {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BluewarpKeyAlgorithm {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BluewarpKeyAlgorithm {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BluewarpKeyAlgorithm {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BluewarpKeyAlgorithm {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BluewarpKeyAlgorithm {
    fn encode(&self) -> String {
        self.to_string()
    }
}
