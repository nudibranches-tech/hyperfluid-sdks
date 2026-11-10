// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Published as `CvePolicyPreset`: the dev-workstation agent permissions
/// already own the `PolicyPreset` schema name in the external document.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CvePolicyPreset {
    Observer,
    Standard,
    Strict,
    Sovereign,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CvePolicyPreset {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Observer => "observer",
            Self::Standard => "standard",
            Self::Strict => "strict",
            Self::Sovereign => "sovereign",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CvePolicyPreset {
    fn from(value: &str) -> Self {
        match value {
            "observer" => Self::Observer,
            "standard" => Self::Standard,
            "strict" => Self::Strict,
            "sovereign" => Self::Sovereign,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CvePolicyPreset {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CvePolicyPreset {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CvePolicyPreset {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CvePolicyPreset {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CvePolicyPreset {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CvePolicyPreset {
    fn encode(&self) -> String {
        self.to_string()
    }
}
