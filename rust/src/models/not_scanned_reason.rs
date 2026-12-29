// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum NotScannedReason {
    ImageNotPulled,
    NeverScanned,
    ScanPending,
    ScanFailed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl NotScannedReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ImageNotPulled => "image_not_pulled",
            Self::NeverScanned => "never_scanned",
            Self::ScanPending => "scan_pending",
            Self::ScanFailed => "scan_failed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for NotScannedReason {
    fn from(value: &str) -> Self {
        match value {
            "image_not_pulled" => Self::ImageNotPulled,
            "never_scanned" => Self::NeverScanned,
            "scan_pending" => Self::ScanPending,
            "scan_failed" => Self::ScanFailed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for NotScannedReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for NotScannedReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for NotScannedReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for NotScannedReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for NotScannedReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for NotScannedReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
