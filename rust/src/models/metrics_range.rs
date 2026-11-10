// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Time range selector for metrics and logs queries.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MetricsRange {
    Value5m,
    Value15m,
    Value30m,
    Value1h,
    Value6h,
    Value24h,
    Value7d,
    Value30d,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl MetricsRange {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Value5m => "5m",
            Self::Value15m => "15m",
            Self::Value30m => "30m",
            Self::Value1h => "1h",
            Self::Value6h => "6h",
            Self::Value24h => "24h",
            Self::Value7d => "7d",
            Self::Value30d => "30d",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for MetricsRange {
    fn from(value: &str) -> Self {
        match value {
            "5m" => Self::Value5m,
            "15m" => Self::Value15m,
            "30m" => Self::Value30m,
            "1h" => Self::Value1h,
            "6h" => Self::Value6h,
            "24h" => Self::Value24h,
            "7d" => Self::Value7d,
            "30d" => Self::Value30d,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for MetricsRange {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MetricsRange {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MetricsRange {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MetricsRange {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MetricsRange {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MetricsRange {
    fn encode(&self) -> String {
        self.to_string()
    }
}
