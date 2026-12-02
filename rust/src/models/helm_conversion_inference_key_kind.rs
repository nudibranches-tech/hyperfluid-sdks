// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What an inference-key secret holds. The key proxy picks the upstream
/// header from it (`x-api-key` for an Anthropic API key, `Authorization:
/// Bearer` plus the OAuth beta header for a Claude subscription token, bearer
/// for OpenRouter), so the kind is declared, never sniffed from the value.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum HelmConversionInferenceKeyKind {
    AnthropicApiKey,
    ClaudeOauthToken,
    OpenRouterKey,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl HelmConversionInferenceKeyKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::AnthropicApiKey => "anthropicApiKey",
            Self::ClaudeOauthToken => "claudeOauthToken",
            Self::OpenRouterKey => "openRouterKey",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for HelmConversionInferenceKeyKind {
    fn from(value: &str) -> Self {
        match value {
            "anthropicApiKey" => Self::AnthropicApiKey,
            "claudeOauthToken" => Self::ClaudeOauthToken,
            "openRouterKey" => Self::OpenRouterKey,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for HelmConversionInferenceKeyKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for HelmConversionInferenceKeyKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for HelmConversionInferenceKeyKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for HelmConversionInferenceKeyKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for HelmConversionInferenceKeyKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for HelmConversionInferenceKeyKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
