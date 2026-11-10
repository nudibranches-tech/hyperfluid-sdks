// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Bounded chart vocabulary, kept close to Vega-Lite mark semantics so the
/// renderer can be swapped without respecifying every dashboard.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChartType {
    Bar,
    Line,
    Area,
    Pie,
    Scatter,
    Table,
    Stat,
    Text,
    Combo,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChartType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Bar => "bar",
            Self::Line => "line",
            Self::Area => "area",
            Self::Pie => "pie",
            Self::Scatter => "scatter",
            Self::Table => "table",
            Self::Stat => "stat",
            Self::Text => "text",
            Self::Combo => "combo",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChartType {
    fn from(value: &str) -> Self {
        match value {
            "bar" => Self::Bar,
            "line" => Self::Line,
            "area" => Self::Area,
            "pie" => Self::Pie,
            "scatter" => Self::Scatter,
            "table" => Self::Table,
            "stat" => Self::Stat,
            "text" => Self::Text,
            "combo" => Self::Combo,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChartType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChartType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChartType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChartType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChartType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChartType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
