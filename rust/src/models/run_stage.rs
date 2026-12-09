// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a run is, in the words the Change shows: Preparing workspace, Starting assistant, Writing
/// code, then pushing what it wrote.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RunStage {
    PreparingWorkspace,
    StartingAssistant,
    WritingCode,
    Pushing,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RunStage {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::PreparingWorkspace => "preparing_workspace",
            Self::StartingAssistant => "starting_assistant",
            Self::WritingCode => "writing_code",
            Self::Pushing => "pushing",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RunStage {
    fn from(value: &str) -> Self {
        match value {
            "preparing_workspace" => Self::PreparingWorkspace,
            "starting_assistant" => Self::StartingAssistant,
            "writing_code" => Self::WritingCode,
            "pushing" => Self::Pushing,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RunStage {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RunStage {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RunStage {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RunStage {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RunStage {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RunStage {
    fn encode(&self) -> String {
        self.to_string()
    }
}
