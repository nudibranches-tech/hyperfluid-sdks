// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the credit statement (`sort` on `GET .../credits/ledger`).
/// A closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
/// fragment, so caller input never reaches the SQL.
///
/// Only the two orders a statement reads sensibly in. Each line carries the
/// balance it left behind (`balance_after_micro_credits`, stored when the line
/// was written), so the value stays right in any order, but a running balance
/// only reads as one in time order.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CreditLedgerSort {
    CreatedAt,
    Amount,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CreditLedgerSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::CreatedAt => "created_at",
            Self::Amount => "amount",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CreditLedgerSort {
    fn from(value: &str) -> Self {
        match value {
            "created_at" => Self::CreatedAt,
            "amount" => Self::Amount,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CreditLedgerSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CreditLedgerSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CreditLedgerSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CreditLedgerSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CreditLedgerSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CreditLedgerSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
