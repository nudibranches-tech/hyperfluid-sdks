// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a run ended `incomplete`, as served. The runner's own reasons are
/// named; any other value the bundle carried (it matches
/// `^[a-z0-9_]{1,64}$`, S1) is served as `other`, so the run response carries
/// no text chosen inside the pod.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamIncompleteReason {
    BudgetExhausted,
    AgentDeadline,
    EngineExited,
    ParentEndedWithoutTerminalState,
    CoverageInvalid,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamIncompleteReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::BudgetExhausted => "budget_exhausted",
            Self::AgentDeadline => "agent_deadline",
            Self::EngineExited => "engine_exited",
            Self::ParentEndedWithoutTerminalState => "parent_ended_without_terminal_state",
            Self::CoverageInvalid => "coverage_invalid",
            Self::Other => "other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamIncompleteReason {
    fn from(value: &str) -> Self {
        match value {
            "budget_exhausted" => Self::BudgetExhausted,
            "agent_deadline" => Self::AgentDeadline,
            "engine_exited" => Self::EngineExited,
            "parent_ended_without_terminal_state" => Self::ParentEndedWithoutTerminalState,
            "coverage_invalid" => Self::CoverageInvalid,
            "other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamIncompleteReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamIncompleteReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamIncompleteReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamIncompleteReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamIncompleteReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamIncompleteReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
