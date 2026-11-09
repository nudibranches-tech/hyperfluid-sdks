// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What requested a scan (DB `registry_scan_trigger` ENUM). Mirrors the
/// `ScanTrigger` carried on the `RegistryScan` CRD (`hf_lib_domain_core`); kept
/// as a separate console-DB enum so the domain crate takes no console dep.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScanTrigger {
    Push,
    Scheduled,
    Manual,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ScanTrigger {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Push => "push",
            Self::Scheduled => "scheduled",
            Self::Manual => "manual",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ScanTrigger {
    fn from(value: &str) -> Self {
        match value {
            "push" => Self::Push,
            "scheduled" => Self::Scheduled,
            "manual" => Self::Manual,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ScanTrigger {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScanTrigger {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScanTrigger {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScanTrigger {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScanTrigger {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScanTrigger {
    fn encode(&self) -> String {
        self.to_string()
    }
}
