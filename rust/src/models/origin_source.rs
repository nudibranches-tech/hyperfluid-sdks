// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a proposal was read.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum OriginSource {
    File,
    Template,
    Access,
    Crawl,
    Assistant,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl OriginSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::File => "file",
            Self::Template => "template",
            Self::Access => "access",
            Self::Crawl => "crawl",
            Self::Assistant => "assistant",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for OriginSource {
    fn from(value: &str) -> Self {
        match value {
            "file" => Self::File,
            "template" => Self::Template,
            "access" => Self::Access,
            "crawl" => Self::Crawl,
            "assistant" => Self::Assistant,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for OriginSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for OriginSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for OriginSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for OriginSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for OriginSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for OriginSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
