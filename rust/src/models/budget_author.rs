// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who set a ceiling, and therefore who may change it.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BudgetAuthor {
    Platform,
    Organization,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BudgetAuthor {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Platform => "platform",
            Self::Organization => "organization",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BudgetAuthor {
    fn from(value: &str) -> Self {
        match value {
            "platform" => Self::Platform,
            "organization" => Self::Organization,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BudgetAuthor {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BudgetAuthor {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BudgetAuthor {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BudgetAuthor {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BudgetAuthor {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BudgetAuthor {
    fn encode(&self) -> String {
        self.to_string()
    }
}
