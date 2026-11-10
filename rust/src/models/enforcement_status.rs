// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EnforcementStatus {
    PendingGrace,
    Active,
    DryRun,
    Suppressed,
    Released,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EnforcementStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::PendingGrace => "pending_grace",
            Self::Active => "active",
            Self::DryRun => "dry_run",
            Self::Suppressed => "suppressed",
            Self::Released => "released",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EnforcementStatus {
    fn from(value: &str) -> Self {
        match value {
            "pending_grace" => Self::PendingGrace,
            "active" => Self::Active,
            "dry_run" => Self::DryRun,
            "suppressed" => Self::Suppressed,
            "released" => Self::Released,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EnforcementStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EnforcementStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EnforcementStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EnforcementStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EnforcementStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EnforcementStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
