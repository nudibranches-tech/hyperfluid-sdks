// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which period a budget covers: one 2h slot, or the calendar month (D1).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BudgetWindow {
    Slot,
    Month,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BudgetWindow {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Slot => "slot",
            Self::Month => "month",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BudgetWindow {
    fn from(value: &str) -> Self {
        match value {
            "slot" => Self::Slot,
            "month" => Self::Month,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BudgetWindow {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BudgetWindow {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BudgetWindow {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BudgetWindow {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BudgetWindow {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BudgetWindow {
    fn encode(&self) -> String {
        self.to_string()
    }
}
