// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How far a Plan reaches (ADR-0060 D13.3). A contained Plan is made and run in one action ("Build
/// it") by the author; a cross-boundary one is made by the product's architect first, then built.
/// Neither is approved: approvals are the catalog's rules', on the version.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlanScope {
    Contained,
    CrossBoundary,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlanScope {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Contained => "contained",
            Self::CrossBoundary => "cross_boundary",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlanScope {
    fn from(value: &str) -> Self {
        match value {
            "contained" => Self::Contained,
            "cross_boundary" => Self::CrossBoundary,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlanScope {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlanScope {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlanScope {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlanScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlanScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlanScope {
    fn encode(&self) -> String {
        self.to_string()
    }
}
