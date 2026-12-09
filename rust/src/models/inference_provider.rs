// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The inference providers a model can come from, as the dev workstation and every other
/// surface that picks a model (a Yggdrasil catalog, ADR-0060 D11) name them on the wire.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InferenceProvider {
    Sapience,
    Openrouter,
    Claude,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InferenceProvider {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Sapience => "sapience",
            Self::Openrouter => "openrouter",
            Self::Claude => "claude",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InferenceProvider {
    fn from(value: &str) -> Self {
        match value {
            "sapience" => Self::Sapience,
            "openrouter" => Self::Openrouter,
            "claude" => Self::Claude,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InferenceProvider {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InferenceProvider {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InferenceProvider {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InferenceProvider {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InferenceProvider {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InferenceProvider {
    fn encode(&self) -> String {
        self.to_string()
    }
}
