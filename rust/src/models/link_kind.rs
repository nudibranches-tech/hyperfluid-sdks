// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum LinkKind {
    Serves,
    StoresIn,
    Uses,
    Provides,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl LinkKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Serves => "serves",
            Self::StoresIn => "stores_in",
            Self::Uses => "uses",
            Self::Provides => "provides",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for LinkKind {
    fn from(value: &str) -> Self {
        match value {
            "serves" => Self::Serves,
            "stores_in" => Self::StoresIn,
            "uses" => Self::Uses,
            "provides" => Self::Provides,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for LinkKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for LinkKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for LinkKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for LinkKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for LinkKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for LinkKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
