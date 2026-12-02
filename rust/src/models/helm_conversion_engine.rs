// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who converts (plan README, V6). `claudeCode` is the Claude Code CLI behind
/// the key proxy, `openCode` the opencode runner with an OpenRouter key.
/// `local` is reserved: the console and the operator both refuse it in v1
/// (`engine_not_available`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum HelmConversionEngine {
    ClaudeCode,
    OpenCode,
    Local,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl HelmConversionEngine {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ClaudeCode => "claudeCode",
            Self::OpenCode => "openCode",
            Self::Local => "local",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for HelmConversionEngine {
    fn from(value: &str) -> Self {
        match value {
            "claudeCode" => Self::ClaudeCode,
            "openCode" => Self::OpenCode,
            "local" => Self::Local,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for HelmConversionEngine {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for HelmConversionEngine {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for HelmConversionEngine {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for HelmConversionEngine {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for HelmConversionEngine {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for HelmConversionEngine {
    fn encode(&self) -> String {
        self.to_string()
    }
}
