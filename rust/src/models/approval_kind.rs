// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How an approval counts. A kind that escalates collects `Endorse` rows: the
/// organization vouches for the request and the platform decides.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ApprovalKind {
    Approve,
    Endorse,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ApprovalKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Approve => "approve",
            Self::Endorse => "endorse",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ApprovalKind {
    fn from(value: &str) -> Self {
        match value {
            "approve" => Self::Approve,
            "endorse" => Self::Endorse,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ApprovalKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ApprovalKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ApprovalKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ApprovalKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ApprovalKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ApprovalKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
