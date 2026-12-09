// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// An item the Builder drafted for a person's instruction (ADR-0060 D13.3): still `proposed` (it
/// waits for the person in the Change's proposal and is not in the branch yet), or `kept` (the
/// person kept it as the Builder wrote it; the mark goes once anyone rewrites the item).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiDrafted {
    Proposed,
    Kept,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AiDrafted {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Proposed => "proposed",
            Self::Kept => "kept",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AiDrafted {
    fn from(value: &str) -> Self {
        match value {
            "proposed" => Self::Proposed,
            "kept" => Self::Kept,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AiDrafted {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiDrafted {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiDrafted {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiDrafted {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiDrafted {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiDrafted {
    fn encode(&self) -> String {
        self.to_string()
    }
}
