// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where the release that carries an applied Change stands.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ReleaseStage {
    Building,
    Built,
    OnStaging,
    SignedOff,
    InProduction,
    Replaced,
    Failed,
    Superseded,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ReleaseStage {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Building => "building",
            Self::Built => "built",
            Self::OnStaging => "on_staging",
            Self::SignedOff => "signed_off",
            Self::InProduction => "in_production",
            Self::Replaced => "replaced",
            Self::Failed => "failed",
            Self::Superseded => "superseded",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ReleaseStage {
    fn from(value: &str) -> Self {
        match value {
            "building" => Self::Building,
            "built" => Self::Built,
            "on_staging" => Self::OnStaging,
            "signed_off" => Self::SignedOff,
            "in_production" => Self::InProduction,
            "replaced" => Self::Replaced,
            "failed" => Self::Failed,
            "superseded" => Self::Superseded,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ReleaseStage {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ReleaseStage {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ReleaseStage {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ReleaseStage {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ReleaseStage {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ReleaseStage {
    fn encode(&self) -> String {
        self.to_string()
    }
}
