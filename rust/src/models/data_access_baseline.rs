// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Table verbs every authenticated principal holds on a data dock without a grant. Only `all` is accepted on update; unset means `all`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataAccessBaseline {
    None,
    Describe,
    Select,
    All,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DataAccessBaseline {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::Describe => "describe",
            Self::Select => "select",
            Self::All => "all",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DataAccessBaseline {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "describe" => Self::Describe,
            "select" => Self::Select,
            "all" => Self::All,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DataAccessBaseline {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DataAccessBaseline {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DataAccessBaseline {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DataAccessBaseline {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DataAccessBaseline {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DataAccessBaseline {
    fn encode(&self) -> String {
        self.to_string()
    }
}
