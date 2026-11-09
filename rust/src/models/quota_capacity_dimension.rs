// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The dimensions that can be capacity-constrained.
///
/// Profile limits use integer columns (`max_vcpu` cores, `max_ram_gb` GiB,
/// `max_storage_gb` GiB, `max_gpus` devices). [`QuotaProfile::capacity_limit`]
/// converts them to the canonical units used throughout the enforcement path.
///
/// Not every dimension is measured the same way, and that difference is
/// load-bearing — see [`QuotaCapacityDimension::COMPUTE`].
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum QuotaCapacityDimension {
    Vcpu,
    Ram,
    Storage,
    Gpu,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl QuotaCapacityDimension {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Vcpu => "vcpu",
            Self::Ram => "ram",
            Self::Storage => "storage",
            Self::Gpu => "gpu",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for QuotaCapacityDimension {
    fn from(value: &str) -> Self {
        match value {
            "vcpu" => Self::Vcpu,
            "ram" => Self::Ram,
            "storage" => Self::Storage,
            "gpu" => Self::Gpu,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for QuotaCapacityDimension {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for QuotaCapacityDimension {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for QuotaCapacityDimension {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for QuotaCapacityDimension {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for QuotaCapacityDimension {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for QuotaCapacityDimension {
    fn encode(&self) -> String {
        self.to_string()
    }
}
