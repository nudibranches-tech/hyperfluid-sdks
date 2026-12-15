// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which stored shape a transcript has.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TranscriptShape {
    Parts,
    Code,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TranscriptShape {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Parts => "parts",
            Self::Code => "code",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TranscriptShape {
    fn from(value: &str) -> Self {
        match value {
            "parts" => Self::Parts,
            "code" => Self::Code,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TranscriptShape {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TranscriptShape {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TranscriptShape {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TranscriptShape {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TranscriptShape {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TranscriptShape {
    fn encode(&self) -> String {
        self.to_string()
    }
}
