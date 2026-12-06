// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum UserMessageKind {
    Question,
    Steer,
    FollowUp,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl UserMessageKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Question => "question",
            Self::Steer => "steer",
            Self::FollowUp => "follow_up",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for UserMessageKind {
    fn from(value: &str) -> Self {
        match value {
            "question" => Self::Question,
            "steer" => Self::Steer,
            "follow_up" => Self::FollowUp,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for UserMessageKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for UserMessageKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for UserMessageKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for UserMessageKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for UserMessageKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for UserMessageKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
