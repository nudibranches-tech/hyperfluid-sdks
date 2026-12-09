// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a proposal describes, as the Change's Spec tab filters it (`?describe=<area>`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DescribeArea {
    Parts,
    Data,
    Interfaces,
    Decisions,
    Screens,
    Roles,
    Terms,
    Rules,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DescribeArea {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Parts => "parts",
            Self::Data => "data",
            Self::Interfaces => "interfaces",
            Self::Decisions => "decisions",
            Self::Screens => "screens",
            Self::Roles => "roles",
            Self::Terms => "terms",
            Self::Rules => "rules",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DescribeArea {
    fn from(value: &str) -> Self {
        match value {
            "parts" => Self::Parts,
            "data" => Self::Data,
            "interfaces" => Self::Interfaces,
            "decisions" => Self::Decisions,
            "screens" => Self::Screens,
            "roles" => Self::Roles,
            "terms" => Self::Terms,
            "rules" => Self::Rules,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DescribeArea {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DescribeArea {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DescribeArea {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DescribeArea {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DescribeArea {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DescribeArea {
    fn encode(&self) -> String {
        self.to_string()
    }
}
