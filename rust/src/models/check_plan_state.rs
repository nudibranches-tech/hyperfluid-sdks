// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether a release carries the check of an Example.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CheckPlanState {
    Written,
    Unwritten,
    Absent,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CheckPlanState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Written => "written",
            Self::Unwritten => "unwritten",
            Self::Absent => "absent",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CheckPlanState {
    fn from(value: &str) -> Self {
        match value {
            "written" => Self::Written,
            "unwritten" => Self::Unwritten,
            "absent" => Self::Absent,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CheckPlanState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CheckPlanState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CheckPlanState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CheckPlanState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CheckPlanState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CheckPlanState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
