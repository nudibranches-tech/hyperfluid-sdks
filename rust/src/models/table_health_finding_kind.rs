// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kinds of trouble a layout measurement can reveal.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TableHealthFindingKind {
    SmallFiles,
    DeleteDebt,
    HistoryBloat,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TableHealthFindingKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::SmallFiles => "small_files",
            Self::DeleteDebt => "delete_debt",
            Self::HistoryBloat => "history_bloat",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TableHealthFindingKind {
    fn from(value: &str) -> Self {
        match value {
            "small_files" => Self::SmallFiles,
            "delete_debt" => Self::DeleteDebt,
            "history_bloat" => Self::HistoryBloat,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TableHealthFindingKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TableHealthFindingKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TableHealthFindingKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TableHealthFindingKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TableHealthFindingKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TableHealthFindingKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
