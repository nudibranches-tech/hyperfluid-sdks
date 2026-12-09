// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The AI that took a step for a person (UX revision 9.9 F4). The step stays the person's (D13.6):
/// this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
/// rather than the person's own click.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EventAgent {
    Builder,
    Assistant,
    Planner,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EventAgent {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Builder => "builder",
            Self::Assistant => "assistant",
            Self::Planner => "planner",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EventAgent {
    fn from(value: &str) -> Self {
        match value {
            "builder" => Self::Builder,
            "assistant" => Self::Assistant,
            "planner" => Self::Planner,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EventAgent {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EventAgent {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EventAgent {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EventAgent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EventAgent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EventAgent {
    fn encode(&self) -> String {
        self.to_string()
    }
}
