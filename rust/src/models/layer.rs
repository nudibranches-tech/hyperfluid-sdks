// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What an approval covers (ADR-0060 D7): the Spec layers bind to the hash of the items a Change
/// touches in a node, `code` to the commit, `plan` to the Plan's hash.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum Layer {
    Functional,
    Technical,
    Infra,
    Code,
    Plan,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl Layer {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Functional => "functional",
            Self::Technical => "technical",
            Self::Infra => "infra",
            Self::Code => "code",
            Self::Plan => "plan",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for Layer {
    fn from(value: &str) -> Self {
        match value {
            "functional" => Self::Functional,
            "technical" => Self::Technical,
            "infra" => Self::Infra,
            "code" => Self::Code,
            "plan" => Self::Plan,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for Layer {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for Layer {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for Layer {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for Layer {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for Layer {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for Layer {
    fn encode(&self) -> String {
        self.to_string()
    }
}
