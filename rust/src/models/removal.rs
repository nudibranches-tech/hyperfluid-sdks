// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What removing a resource from the Spec does to what the platform made of it, by its kind's
/// decommission semantics: an attached resource is only detached (never deleted, it is the
/// organization's), a key is revoked, anything else is kept, detached, until "Delete data".
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum Removal {
    Detach,
    Revoke,
    Retain,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl Removal {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Detach => "detach",
            Self::Revoke => "revoke",
            Self::Retain => "retain",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for Removal {
    fn from(value: &str) -> Self {
        match value {
            "detach" => Self::Detach,
            "revoke" => Self::Revoke,
            "retain" => Self::Retain,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for Removal {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for Removal {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for Removal {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for Removal {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for Removal {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for Removal {
    fn encode(&self) -> String {
        self.to_string()
    }
}
