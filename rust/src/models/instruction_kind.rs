// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the model read the instruction as.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InstructionKind {
    Code,
    Spec,
    Screen,
    Question,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InstructionKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Code => "code",
            Self::Spec => "spec",
            Self::Screen => "screen",
            Self::Question => "question",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InstructionKind {
    fn from(value: &str) -> Self {
        match value {
            "code" => Self::Code,
            "spec" => Self::Spec,
            "screen" => Self::Screen,
            "question" => Self::Question,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InstructionKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InstructionKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InstructionKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InstructionKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InstructionKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InstructionKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
