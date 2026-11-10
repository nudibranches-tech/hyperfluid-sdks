// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the catalogue drives placement (ADR-0056 D8). One switch, from the
/// Helm value `volumeStorage.catalogue`, read by the operator, the console
/// and the cockpit.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CatalogueMode {
    Off,
    Enforced,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CatalogueMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Off => "Off",
            Self::Enforced => "Enforced",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CatalogueMode {
    fn from(value: &str) -> Self {
        match value {
            "Off" => Self::Off,
            "Enforced" => Self::Enforced,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CatalogueMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CatalogueMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CatalogueMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CatalogueMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CatalogueMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CatalogueMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
