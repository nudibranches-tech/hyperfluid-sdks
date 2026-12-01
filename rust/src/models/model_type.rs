// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The type of model being served.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelType {
    Generation,
    Embedding,
    Ocr,
    Decision,
    Transcription,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ModelType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Generation => "generation",
            Self::Embedding => "embedding",
            Self::Ocr => "ocr",
            Self::Decision => "decision",
            Self::Transcription => "transcription",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ModelType {
    fn from(value: &str) -> Self {
        match value {
            "generation" => Self::Generation,
            "embedding" => Self::Embedding,
            "ocr" => Self::Ocr,
            "decision" => Self::Decision,
            "transcription" => Self::Transcription,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ModelType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
