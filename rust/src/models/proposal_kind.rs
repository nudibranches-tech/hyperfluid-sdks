// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a proposal is about: the Spec's behaviour, or how its Screens look, are laid out, flow and
/// read (UX revision 9.6, W4-7).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ProposalKind {
    Spec,
    Screen,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ProposalKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Spec => "spec",
            Self::Screen => "screen",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ProposalKind {
    fn from(value: &str) -> Self {
        match value {
            "spec" => Self::Spec,
            "screen" => Self::Screen,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ProposalKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ProposalKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ProposalKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ProposalKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ProposalKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ProposalKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
