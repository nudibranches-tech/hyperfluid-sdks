// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A table verb; declaration order is the order verb lists are emitted in.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataVerb {
    Describe,
    Select,
    Insert,
    Update,
    Delete,
    Annotate,
    Alter,
    Create,
    Drop,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DataVerb {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Describe => "describe",
            Self::Select => "select",
            Self::Insert => "insert",
            Self::Update => "update",
            Self::Delete => "delete",
            Self::Annotate => "annotate",
            Self::Alter => "alter",
            Self::Create => "create",
            Self::Drop => "drop",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DataVerb {
    fn from(value: &str) -> Self {
        match value {
            "describe" => Self::Describe,
            "select" => Self::Select,
            "insert" => Self::Insert,
            "update" => Self::Update,
            "delete" => Self::Delete,
            "annotate" => Self::Annotate,
            "alter" => Self::Alter,
            "create" => Self::Create,
            "drop" => Self::Drop,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DataVerb {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DataVerb {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DataVerb {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DataVerb {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DataVerb {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DataVerb {
    fn encode(&self) -> String {
        self.to_string()
    }
}
