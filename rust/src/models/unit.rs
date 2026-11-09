// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum Unit {
    Cores,
    Bytes,
    BytesPerSecond,
    Percent,
    Seconds,
    RequestsPerSecond,
    TokensPerSecond,
    Count,
    OpsPerSecond,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl Unit {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Cores => "cores",
            Self::Bytes => "bytes",
            Self::BytesPerSecond => "bytes_per_second",
            Self::Percent => "percent",
            Self::Seconds => "seconds",
            Self::RequestsPerSecond => "requests_per_second",
            Self::TokensPerSecond => "tokens_per_second",
            Self::Count => "count",
            Self::OpsPerSecond => "ops_per_second",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for Unit {
    fn from(value: &str) -> Self {
        match value {
            "cores" => Self::Cores,
            "bytes" => Self::Bytes,
            "bytes_per_second" => Self::BytesPerSecond,
            "percent" => Self::Percent,
            "seconds" => Self::Seconds,
            "requests_per_second" => Self::RequestsPerSecond,
            "tokens_per_second" => Self::TokensPerSecond,
            "count" => Self::Count,
            "ops_per_second" => Self::OpsPerSecond,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for Unit {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for Unit {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for Unit {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for Unit {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for Unit {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for Unit {
    fn encode(&self) -> String {
        self.to_string()
    }
}
