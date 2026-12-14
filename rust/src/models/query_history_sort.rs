// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the query history list (a scheduled query's runs, or a
/// user's own history). A closed vocabulary: the repository maps each variant
/// to a fixed `ORDER BY` fragment, so caller input never reaches the SQL.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum QueryHistorySort {
    CreatedAt,
    Status,
    ExecutionTimeMs,
    RowsReturned,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl QueryHistorySort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::CreatedAt => "created_at",
            Self::Status => "status",
            Self::ExecutionTimeMs => "execution_time_ms",
            Self::RowsReturned => "rows_returned",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for QueryHistorySort {
    fn from(value: &str) -> Self {
        match value {
            "created_at" => Self::CreatedAt,
            "status" => Self::Status,
            "execution_time_ms" => Self::ExecutionTimeMs,
            "rows_returned" => Self::RowsReturned,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for QueryHistorySort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for QueryHistorySort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for QueryHistorySort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for QueryHistorySort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for QueryHistorySort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for QueryHistorySort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
