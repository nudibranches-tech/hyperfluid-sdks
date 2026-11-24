// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamTriageState {
    Open,
    AcceptedRisk,
    Fixed,
    FalsePositive,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamTriageState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Open => "open",
            Self::AcceptedRisk => "accepted_risk",
            Self::Fixed => "fixed",
            Self::FalsePositive => "false_positive",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamTriageState {
    fn from(value: &str) -> Self {
        match value {
            "open" => Self::Open,
            "accepted_risk" => Self::AcceptedRisk,
            "fixed" => Self::Fixed,
            "false_positive" => Self::FalsePositive,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamTriageState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamTriageState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamTriageState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamTriageState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamTriageState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamTriageState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
