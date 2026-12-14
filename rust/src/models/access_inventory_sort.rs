// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the access inventory. No `sort` keeps the default
/// order: by principal, then each principal's lines as they are read. That
/// default compares names case-sensitively, while `principal` compares them
/// case-insensitively, so the two can differ where only the case of a name's
/// first letters tells principals apart.
///
/// The server does not know the screen's translated labels, so the columns
/// whose cell is a sentence sort on what the sentence is built from: `what` on
/// the role's name or the permission key, `through` and `origin` on their
/// kind. Empty values (an organization-wide line under `where`, access without
/// an end under `until`, an unrecorded date or origin) come last in both
/// directions.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AccessInventorySort {
    Principal,
    What,
    Where,
    Through,
    Origin,
    Until,
    Created,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AccessInventorySort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Principal => "principal",
            Self::What => "what",
            Self::Where => "where",
            Self::Through => "through",
            Self::Origin => "origin",
            Self::Until => "until",
            Self::Created => "created",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AccessInventorySort {
    fn from(value: &str) -> Self {
        match value {
            "principal" => Self::Principal,
            "what" => Self::What,
            "where" => Self::Where,
            "through" => Self::Through,
            "origin" => Self::Origin,
            "until" => Self::Until,
            "created" => Self::Created,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AccessInventorySort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AccessInventorySort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AccessInventorySort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AccessInventorySort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AccessInventorySort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AccessInventorySort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
