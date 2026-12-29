// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a reset moves the offsets to.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaOffsetTargetKind {
    Earliest,
    Latest,
    Timestamp,
    Offset,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaOffsetTargetKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Earliest => "earliest",
            Self::Latest => "latest",
            Self::Timestamp => "timestamp",
            Self::Offset => "offset",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaOffsetTargetKind {
    fn from(value: &str) -> Self {
        match value {
            "earliest" => Self::Earliest,
            "latest" => Self::Latest,
            "timestamp" => Self::Timestamp,
            "offset" => Self::Offset,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaOffsetTargetKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaOffsetTargetKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaOffsetTargetKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaOffsetTargetKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaOffsetTargetKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaOffsetTargetKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
