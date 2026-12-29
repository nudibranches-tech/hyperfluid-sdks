// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum StreamConnectorActionDto {
    Pause,
    Resume,
    Stop,
    Restart,
    Resnapshot,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl StreamConnectorActionDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pause => "pause",
            Self::Resume => "resume",
            Self::Stop => "stop",
            Self::Restart => "restart",
            Self::Resnapshot => "resnapshot",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for StreamConnectorActionDto {
    fn from(value: &str) -> Self {
        match value {
            "pause" => Self::Pause,
            "resume" => Self::Resume,
            "stop" => Self::Stop,
            "restart" => Self::Restart,
            "resnapshot" => Self::Resnapshot,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for StreamConnectorActionDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for StreamConnectorActionDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for StreamConnectorActionDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for StreamConnectorActionDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for StreamConnectorActionDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for StreamConnectorActionDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
