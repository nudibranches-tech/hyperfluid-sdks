// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// One step of a long action, in the order the work takes them.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ProgressStep {
    Checking,
    Team,
    Repository,
    StartingFiles,
    FirstVersion,
    Plan,
    Builder,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ProgressStep {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Checking => "checking",
            Self::Team => "team",
            Self::Repository => "repository",
            Self::StartingFiles => "starting_files",
            Self::FirstVersion => "first_version",
            Self::Plan => "plan",
            Self::Builder => "builder",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ProgressStep {
    fn from(value: &str) -> Self {
        match value {
            "checking" => Self::Checking,
            "team" => Self::Team,
            "repository" => Self::Repository,
            "starting_files" => Self::StartingFiles,
            "first_version" => Self::FirstVersion,
            "plan" => Self::Plan,
            "builder" => Self::Builder,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ProgressStep {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ProgressStep {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ProgressStep {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ProgressStep {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ProgressStep {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ProgressStep {
    fn encode(&self) -> String {
        self.to_string()
    }
}
