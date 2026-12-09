// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ItemKind {
    Purpose,
    Need,
    Example,
    Rule,
    Access,
    Screen,
    Entity,
    StateMachine,
    Hook,
    Interface,
    Decision,
    Provides,
    Uses,
    Resource,
    StoresIn,
    Role,
    Journey,
    Term,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ItemKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Purpose => "purpose",
            Self::Need => "need",
            Self::Example => "example",
            Self::Rule => "rule",
            Self::Access => "access",
            Self::Screen => "screen",
            Self::Entity => "entity",
            Self::StateMachine => "state_machine",
            Self::Hook => "hook",
            Self::Interface => "interface",
            Self::Decision => "decision",
            Self::Provides => "provides",
            Self::Uses => "uses",
            Self::Resource => "resource",
            Self::StoresIn => "stores_in",
            Self::Role => "role",
            Self::Journey => "journey",
            Self::Term => "term",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ItemKind {
    fn from(value: &str) -> Self {
        match value {
            "purpose" => Self::Purpose,
            "need" => Self::Need,
            "example" => Self::Example,
            "rule" => Self::Rule,
            "access" => Self::Access,
            "screen" => Self::Screen,
            "entity" => Self::Entity,
            "state_machine" => Self::StateMachine,
            "hook" => Self::Hook,
            "interface" => Self::Interface,
            "decision" => Self::Decision,
            "provides" => Self::Provides,
            "uses" => Self::Uses,
            "resource" => Self::Resource,
            "stores_in" => Self::StoresIn,
            "role" => Self::Role,
            "journey" => Self::Journey,
            "term" => Self::Term,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ItemKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ItemKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ItemKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ItemKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ItemKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ItemKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
