// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a registry comes from. Same two values as the CRD's
/// `WorkstationSkillRegistryScope`, re-declared here because the CRD type is a
/// `schemars` type and the API surface is a `utoipa` one.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SkillRegistryScopeDto {
    Platform,
    Harbor,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SkillRegistryScopeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Platform => "platform",
            Self::Harbor => "harbor",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SkillRegistryScopeDto {
    fn from(value: &str) -> Self {
        match value {
            "platform" => Self::Platform,
            "harbor" => Self::Harbor,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SkillRegistryScopeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SkillRegistryScopeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SkillRegistryScopeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SkillRegistryScopeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SkillRegistryScopeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SkillRegistryScopeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
