// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which counter `GET .../bifrost/timeseries` buckets over time.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TimeseriesMetric {
    Queries,
    Rows,
    Bytes,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TimeseriesMetric {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Queries => "queries",
            Self::Rows => "rows",
            Self::Bytes => "bytes",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TimeseriesMetric {
    fn from(value: &str) -> Self {
        match value {
            "queries" => Self::Queries,
            "rows" => Self::Rows,
            "bytes" => Self::Bytes,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TimeseriesMetric {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TimeseriesMetric {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TimeseriesMetric {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TimeseriesMetric {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TimeseriesMetric {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TimeseriesMetric {
    fn encode(&self) -> String {
        self.to_string()
    }
}
