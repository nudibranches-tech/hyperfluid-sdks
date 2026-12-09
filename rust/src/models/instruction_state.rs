// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where an instruction stands.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InstructionState {
    Reading,
    NeedsChoice,
    Proposed,
    Kept,
    Dropped,
    Working,
    Done,
    Failed,
    Stopped,
    Answered,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InstructionState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Reading => "reading",
            Self::NeedsChoice => "needs_choice",
            Self::Proposed => "proposed",
            Self::Kept => "kept",
            Self::Dropped => "dropped",
            Self::Working => "working",
            Self::Done => "done",
            Self::Failed => "failed",
            Self::Stopped => "stopped",
            Self::Answered => "answered",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InstructionState {
    fn from(value: &str) -> Self {
        match value {
            "reading" => Self::Reading,
            "needs_choice" => Self::NeedsChoice,
            "proposed" => Self::Proposed,
            "kept" => Self::Kept,
            "dropped" => Self::Dropped,
            "working" => Self::Working,
            "done" => Self::Done,
            "failed" => Self::Failed,
            "stopped" => Self::Stopped,
            "answered" => Self::Answered,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InstructionState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InstructionState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InstructionState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InstructionState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InstructionState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InstructionState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
