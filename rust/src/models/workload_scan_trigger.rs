// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Wire form is snake_case (`first_sight`), matching every other API enum in
/// this module (`Attribution`, `ScanState`, `FlowDirection`, `FlowVerdict`,
/// `RescanScope`) — camelCase stays confined to the CRD's OWN
/// `WorkloadScanTrigger` (`hf_lib_domain_core::workload_security::scan_crd`),
/// a genuinely different type this crate never derives `Serialize` for on
/// the API surface (see `crd_trigger()` in `workload_scan_sweeper_job.rs`,
/// the one place the two meet).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum WorkloadScanTrigger {
    FirstSight,
    Scheduled,
    Manual,
    DbUpdate,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl WorkloadScanTrigger {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::FirstSight => "first_sight",
            Self::Scheduled => "scheduled",
            Self::Manual => "manual",
            Self::DbUpdate => "db_update",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for WorkloadScanTrigger {
    fn from(value: &str) -> Self {
        match value {
            "first_sight" => Self::FirstSight,
            "scheduled" => Self::Scheduled,
            "manual" => Self::Manual,
            "db_update" => Self::DbUpdate,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for WorkloadScanTrigger {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for WorkloadScanTrigger {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for WorkloadScanTrigger {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for WorkloadScanTrigger {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for WorkloadScanTrigger {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for WorkloadScanTrigger {
    fn encode(&self) -> String {
        self.to_string()
    }
}
