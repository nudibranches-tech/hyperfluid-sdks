// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// An Example's state over all its evidence (tests and Staging checks) at a Spec version:
/// Passing when the latest evidence passed and none failed, Failing when any failed, Not tested
/// when nothing ran it.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ExampleEvidence {
    Passing,
    Failing,
    NotTested,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ExampleEvidence {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Passing => "passing",
            Self::Failing => "failing",
            Self::NotTested => "not_tested",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ExampleEvidence {
    fn from(value: &str) -> Self {
        match value {
            "passing" => Self::Passing,
            "failing" => Self::Failing,
            "not_tested" => Self::NotTested,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ExampleEvidence {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ExampleEvidence {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ExampleEvidence {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ExampleEvidence {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ExampleEvidence {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ExampleEvidence {
    fn encode(&self) -> String {
        self.to_string()
    }
}
