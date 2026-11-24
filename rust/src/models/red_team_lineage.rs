// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Decided at admission and stored (D9).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamLineage {
    Tracked,
    AdHoc,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamLineage {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Tracked => "tracked",
            Self::AdHoc => "ad_hoc",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamLineage {
    fn from(value: &str) -> Self {
        match value {
            "tracked" => Self::Tracked,
            "ad_hoc" => Self::AdHoc,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamLineage {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamLineage {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamLineage {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamLineage {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamLineage {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamLineage {
    fn encode(&self) -> String {
        self.to_string()
    }
}
