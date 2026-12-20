// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A batch or one async request.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum LlmAsyncJobKind {
    Batch,
    Request,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl LlmAsyncJobKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Batch => "batch",
            Self::Request => "request",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for LlmAsyncJobKind {
    fn from(value: &str) -> Self {
        match value {
            "batch" => Self::Batch,
            "request" => Self::Request,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for LlmAsyncJobKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for LlmAsyncJobKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for LlmAsyncJobKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for LlmAsyncJobKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for LlmAsyncJobKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for LlmAsyncJobKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
