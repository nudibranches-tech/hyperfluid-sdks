// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The detector that produced a verdict. The wire names are the `rule` column
/// and what OPA reports in `agent_verdicts[<subject>].rule`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VerdictRule {
    LoopingAgent,
    CatalogueSweep,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VerdictRule {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::LoopingAgent => "looping_agent",
            Self::CatalogueSweep => "catalogue_sweep",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VerdictRule {
    fn from(value: &str) -> Self {
        match value {
            "looping_agent" => Self::LoopingAgent,
            "catalogue_sweep" => Self::CatalogueSweep,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VerdictRule {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VerdictRule {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VerdictRule {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VerdictRule {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VerdictRule {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VerdictRule {
    fn encode(&self) -> String {
        self.to_string()
    }
}
