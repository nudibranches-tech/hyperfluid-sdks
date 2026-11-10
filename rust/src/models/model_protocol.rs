// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The wire protocol a serving actually speaks.
///
/// The platform's whole inference surface — the LLM gateway's OpenAI routes,
/// the console playground, agents and workstations — talks OpenAI. A model
/// that only speaks KServe's native v2 predict protocol (Triton, most
/// notably) is a running, GPU-holding serving that none of that can call, and
/// before this type existed nothing in the catalog said so: the model was
/// listed as `Ready`, offered in every picker, and every call to it failed
/// somewhere downstream.
///
/// [`Default`] is [`ModelProtocol::OpenAi`] on purpose. The vast majority of
/// servings are OpenAI-capable, and the absence of Triton evidence must not
/// black-hole a working model — a wrong `Unknown` would refuse traffic that
/// works today, which is strictly worse than a wrong `OpenAi` that fails the
/// same way it does now.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelProtocol {
    Openai,
    KserveV2,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl ModelProtocol {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Openai => "openai",
            Self::KserveV2 => "kserve-v2",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for ModelProtocol {
    fn from(value: &str) -> Self {
        match value {
            "openai" => Self::Openai,
            "kserve-v2" => Self::KserveV2,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for ModelProtocol {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelProtocol {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelProtocol {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelProtocol {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelProtocol {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelProtocol {
    fn encode(&self) -> String {
        self.to_string()
    }
}
