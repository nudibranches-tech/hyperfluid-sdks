// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Runtime engine for serving the model.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelRuntime {
    Vllm,
    Tgi,
    External,
    Encoder,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ModelRuntime {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Vllm => "vllm",
            Self::Tgi => "tgi",
            Self::External => "external",
            Self::Encoder => "encoder",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ModelRuntime {
    fn from(value: &str) -> Self {
        match value {
            "vllm" => Self::Vllm,
            "tgi" => Self::Tgi,
            "external" => Self::External,
            "encoder" => Self::Encoder,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ModelRuntime {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelRuntime {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelRuntime {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelRuntime {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelRuntime {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelRuntime {
    fn encode(&self) -> String {
        self.to_string()
    }
}
