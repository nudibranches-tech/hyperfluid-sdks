// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The lifecycle of a scanned digest as the UI should read it — derived, not
/// stored (see [`crate::hf_console::domain::workload_security::risk::scan_state`]).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScanState {
    NeverScanned,
    Queued,
    Scanning,
    Fresh,
    Stale,
    Failed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ScanState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NeverScanned => "never_scanned",
            Self::Queued => "queued",
            Self::Scanning => "scanning",
            Self::Fresh => "fresh",
            Self::Stale => "stale",
            Self::Failed => "failed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ScanState {
    fn from(value: &str) -> Self {
        match value {
            "never_scanned" => Self::NeverScanned,
            "queued" => Self::Queued,
            "scanning" => Self::Scanning,
            "fresh" => Self::Fresh,
            "stale" => Self::Stale,
            "failed" => Self::Failed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ScanState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScanState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScanState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScanState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScanState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScanState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
