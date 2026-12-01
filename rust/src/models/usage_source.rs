// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which store backs a consumption read.
///
/// `Realtime` computes the window live from VictoriaMetrics (fresh to the last
/// scrape, bounded by its retention). `History` reads the durable Postgres
/// rollup (≤1h latency, survives TSDB eviction), the accounting source the PDF
/// report is pinned to. Unless the caller names one, a read takes the live
/// store when it still holds the whole window.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum UsageSource {
    Realtime,
    History,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl UsageSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Realtime => "realtime",
            Self::History => "history",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for UsageSource {
    fn from(value: &str) -> Self {
        match value {
            "realtime" => Self::Realtime,
            "history" => Self::History,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for UsageSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for UsageSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for UsageSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for UsageSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for UsageSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for UsageSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
