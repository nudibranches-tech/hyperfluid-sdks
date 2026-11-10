// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AtlasEntryKind {
    Bookmark,
    Note,
    Progress,
    Collection,
    Procedure,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AtlasEntryKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Bookmark => "bookmark",
            Self::Note => "note",
            Self::Progress => "progress",
            Self::Collection => "collection",
            Self::Procedure => "procedure",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AtlasEntryKind {
    fn from(value: &str) -> Self {
        match value {
            "bookmark" => Self::Bookmark,
            "note" => Self::Note,
            "progress" => Self::Progress,
            "collection" => Self::Collection,
            "procedure" => Self::Procedure,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AtlasEntryKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AtlasEntryKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AtlasEntryKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AtlasEntryKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AtlasEntryKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AtlasEntryKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
