// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CoverageStatus {
    Planned,
    NotApplicable,
    OutOfScope,
    InProgress,
    Covered,
    Candidate,
    Blocked,
    Deferred,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CoverageStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Planned => "planned",
            Self::NotApplicable => "not_applicable",
            Self::OutOfScope => "out_of_scope",
            Self::InProgress => "in_progress",
            Self::Covered => "covered",
            Self::Candidate => "candidate",
            Self::Blocked => "blocked",
            Self::Deferred => "deferred",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CoverageStatus {
    fn from(value: &str) -> Self {
        match value {
            "planned" => Self::Planned,
            "not_applicable" => Self::NotApplicable,
            "out_of_scope" => Self::OutOfScope,
            "in_progress" => Self::InProgress,
            "covered" => Self::Covered,
            "candidate" => Self::Candidate,
            "blocked" => Self::Blocked,
            "deferred" => Self::Deferred,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CoverageStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CoverageStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CoverageStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CoverageStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CoverageStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CoverageStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
