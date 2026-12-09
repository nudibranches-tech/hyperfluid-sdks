// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kinds an in-place edit writes: the functional items the drafted Spec carries, and on the
/// technical half the entities (with their fields) and the decisions (UX revision W3-E).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EditKind {
    Need,
    Rule,
    Example,
    Access,
    Entity,
    Decision,
    Screen,
    Role,
    Journey,
    Term,
    Resource,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EditKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Need => "need",
            Self::Rule => "rule",
            Self::Example => "example",
            Self::Access => "access",
            Self::Entity => "entity",
            Self::Decision => "decision",
            Self::Screen => "screen",
            Self::Role => "role",
            Self::Journey => "journey",
            Self::Term => "term",
            Self::Resource => "resource",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EditKind {
    fn from(value: &str) -> Self {
        match value {
            "need" => Self::Need,
            "rule" => Self::Rule,
            "example" => Self::Example,
            "access" => Self::Access,
            "entity" => Self::Entity,
            "decision" => Self::Decision,
            "screen" => Self::Screen,
            "role" => Self::Role,
            "journey" => Self::Journey,
            "term" => Self::Term,
            "resource" => Self::Resource,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EditKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EditKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EditKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EditKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EditKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EditKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
