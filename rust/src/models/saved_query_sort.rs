// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the saved-queries list. A closed vocabulary rather
/// than a free-text column name: the repository maps each variant to a fixed
/// `ORDER BY` fragment, so caller input never reaches the SQL string.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SavedQuerySort {
    NextRun,
    LastRun,
    Title,
    Failures,
    UpdatedAt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SavedQuerySort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NextRun => "next_run",
            Self::LastRun => "last_run",
            Self::Title => "title",
            Self::Failures => "failures",
            Self::UpdatedAt => "updated_at",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SavedQuerySort {
    fn from(value: &str) -> Self {
        match value {
            "next_run" => Self::NextRun,
            "last_run" => Self::LastRun,
            "title" => Self::Title,
            "failures" => Self::Failures,
            "updated_at" => Self::UpdatedAt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SavedQuerySort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SavedQuerySort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SavedQuerySort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SavedQuerySort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SavedQuerySort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SavedQuerySort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
