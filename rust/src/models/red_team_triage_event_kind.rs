// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What wrote a triage event.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamTriageEventKind {
    Triage,
    OwnerValidation,
    Expiry,
    Reopen,
    VerdictChange,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamTriageEventKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Triage => "triage",
            Self::OwnerValidation => "owner_validation",
            Self::Expiry => "expiry",
            Self::Reopen => "reopen",
            Self::VerdictChange => "verdict_change",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamTriageEventKind {
    fn from(value: &str) -> Self {
        match value {
            "triage" => Self::Triage,
            "owner_validation" => Self::OwnerValidation,
            "expiry" => Self::Expiry,
            "reopen" => Self::Reopen,
            "verdict_change" => Self::VerdictChange,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamTriageEventKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamTriageEventKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamTriageEventKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamTriageEventKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamTriageEventKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamTriageEventKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
