// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AssigneeKind {
    User,
    Group,
    ProductRole,
    Ai,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AssigneeKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::User => "user",
            Self::Group => "group",
            Self::ProductRole => "product_role",
            Self::Ai => "ai",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AssigneeKind {
    fn from(value: &str) -> Self {
        match value {
            "user" => Self::User,
            "group" => Self::Group,
            "product_role" => Self::ProductRole,
            "ai" => Self::Ai,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AssigneeKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AssigneeKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AssigneeKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AssigneeKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AssigneeKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AssigneeKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
