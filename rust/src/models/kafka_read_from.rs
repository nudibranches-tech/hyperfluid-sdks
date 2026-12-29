// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a read starts.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaReadFrom {
    Earliest,
    Latest,
    Offset,
    Timestamp,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaReadFrom {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Earliest => "earliest",
            Self::Latest => "latest",
            Self::Offset => "offset",
            Self::Timestamp => "timestamp",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaReadFrom {
    fn from(value: &str) -> Self {
        match value {
            "earliest" => Self::Earliest,
            "latest" => Self::Latest,
            "offset" => Self::Offset,
            "timestamp" => Self::Timestamp,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaReadFrom {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaReadFrom {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaReadFrom {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaReadFrom {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaReadFrom {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaReadFrom {
    fn encode(&self) -> String {
        self.to_string()
    }
}
