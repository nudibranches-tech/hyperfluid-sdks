// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How a Trino catalog is surfaced through Bifrost and the unified catalog.
///
/// No `catalog_exposures` row for a catalog is equivalent to [`ExposureMode::All`]
/// — the historical "everything is visible" behavior — so only catalogs that
/// opt into curation pay the lookup.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ExposureMode {
    All,
    Selected,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ExposureMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::All => "all",
            Self::Selected => "selected",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ExposureMode {
    fn from(value: &str) -> Self {
        match value {
            "all" => Self::All,
            "selected" => Self::Selected,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ExposureMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ExposureMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ExposureMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ExposureMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ExposureMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ExposureMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
