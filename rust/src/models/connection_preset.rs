// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConnectionPreset {
    Google,
    Microsoft,
    Apple,
    GitHub,
    HyperfluidOrganization,
    Oidc,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConnectionPreset {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Google => "Google",
            Self::Microsoft => "Microsoft",
            Self::Apple => "Apple",
            Self::GitHub => "GitHub",
            Self::HyperfluidOrganization => "HyperfluidOrganization",
            Self::Oidc => "Oidc",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConnectionPreset {
    fn from(value: &str) -> Self {
        match value {
            "Google" => Self::Google,
            "Microsoft" => Self::Microsoft,
            "Apple" => Self::Apple,
            "GitHub" => Self::GitHub,
            "HyperfluidOrganization" => Self::HyperfluidOrganization,
            "Oidc" => Self::Oidc,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ConnectionPreset {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ConnectionPreset {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ConnectionPreset {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ConnectionPreset {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ConnectionPreset {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ConnectionPreset {
    fn encode(&self) -> String {
        self.to_string()
    }
}
