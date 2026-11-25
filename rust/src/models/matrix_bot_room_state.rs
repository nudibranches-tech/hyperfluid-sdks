// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where the bot stands in one of its rooms.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MatrixBotRoomState {
    Joined,
    Invited,
    Missing,
    CannotPost,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl MatrixBotRoomState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Joined => "joined",
            Self::Invited => "invited",
            Self::Missing => "missing",
            Self::CannotPost => "cannot_post",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for MatrixBotRoomState {
    fn from(value: &str) -> Self {
        match value {
            "joined" => Self::Joined,
            "invited" => Self::Invited,
            "missing" => Self::Missing,
            "cannot_post" => Self::CannotPost,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for MatrixBotRoomState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MatrixBotRoomState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MatrixBotRoomState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MatrixBotRoomState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MatrixBotRoomState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MatrixBotRoomState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
