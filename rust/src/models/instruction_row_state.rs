// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where an instruction stands, as its row says.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InstructionRowState {
    Reading,
    Building,
    Proposed,
    NeedsChoice,
    Failed,
    Answered,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InstructionRowState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Reading => "reading",
            Self::Building => "building",
            Self::Proposed => "proposed",
            Self::NeedsChoice => "needs_choice",
            Self::Failed => "failed",
            Self::Answered => "answered",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InstructionRowState {
    fn from(value: &str) -> Self {
        match value {
            "reading" => Self::Reading,
            "building" => Self::Building,
            "proposed" => Self::Proposed,
            "needs_choice" => Self::NeedsChoice,
            "failed" => Self::Failed,
            "answered" => Self::Answered,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InstructionRowState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InstructionRowState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InstructionRowState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InstructionRowState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InstructionRowState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InstructionRowState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
