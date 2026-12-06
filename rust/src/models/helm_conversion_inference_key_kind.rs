// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a run's model comes from: an OpenRouter key, sent as a bearer token
/// by the key proxy, or a model the organization serves on Hyperfluid, reached
/// through its LLM gateway with a key minted for the run. The kind is
/// declared, never sniffed from the value.
///
/// The two Anthropic kinds served the retired `claudeCode` engine. Like it,
/// they are read and never written: settings naming one are refused, and a
/// CR or a row an earlier release stored still parses.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum HelmConversionInferenceKeyKind {
    OpenRouterKey,
    HyperfluidModel,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl HelmConversionInferenceKeyKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::OpenRouterKey => "openRouterKey",
            Self::HyperfluidModel => "hyperfluidModel",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for HelmConversionInferenceKeyKind {
    fn from(value: &str) -> Self {
        match value {
            "openRouterKey" => Self::OpenRouterKey,
            "hyperfluidModel" => Self::HyperfluidModel,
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
