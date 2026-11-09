// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Grouping dimension for `GET .../bifrost/top` (ADR-0022).
///
/// `Tier` is NOT a LogsQL grouping field — Bifrost events carry no
/// `sensitivity_tier` (classification lives in Console/Vauban, not Bifrost).
/// The inbound handler serves it by running the `Table` grouping and joining
/// each table's tier from `table_classifications_service` at read time (see
/// `handlers::monitoring::bifrost::get_bifrost_top`), which is why the
/// domain-level [`super::ports::BifrostConsumptionService::top`] method takes
/// the narrower [`TopGroupBy`] instead of this wire enum.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TopDimension {
    Table,
    Principal,
    Protocol,
    Tier,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TopDimension {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Table => "table",
            Self::Principal => "principal",
            Self::Protocol => "protocol",
            Self::Tier => "tier",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TopDimension {
    fn from(value: &str) -> Self {
        match value {
            "table" => Self::Table,
            "principal" => Self::Principal,
            "protocol" => Self::Protocol,
            "tier" => Self::Tier,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TopDimension {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TopDimension {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TopDimension {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TopDimension {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TopDimension {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TopDimension {
    fn encode(&self) -> String {
        self.to_string()
    }
}
