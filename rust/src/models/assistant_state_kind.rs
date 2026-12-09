// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AssistantStateKind {
    NotAsked,
    WaitingCrawl,
    Reading,
    Done,
    Failed,
    Stopped,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AssistantStateKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotAsked => "not_asked",
            Self::WaitingCrawl => "waiting_crawl",
            Self::Reading => "reading",
            Self::Done => "done",
            Self::Failed => "failed",
            Self::Stopped => "stopped",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AssistantStateKind {
    fn from(value: &str) -> Self {
        match value {
            "not_asked" => Self::NotAsked,
            "waiting_crawl" => Self::WaitingCrawl,
            "reading" => Self::Reading,
            "done" => Self::Done,
            "failed" => Self::Failed,
            "stopped" => Self::Stopped,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AssistantStateKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AssistantStateKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AssistantStateKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AssistantStateKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AssistantStateKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AssistantStateKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
