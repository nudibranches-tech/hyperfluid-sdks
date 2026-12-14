// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the organization's model catalog (`sort` on
/// `GET .../sapience/model-catalog`). The cockpit's listing also sorts by the
/// platform's decision; a tenant only ever sees models that are sold, so that
/// column is not offered here.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelCatalogSort {
    Model,
    ContextLength,
    PromptPrice,
    CompletionPrice,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ModelCatalogSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Model => "model",
            Self::ContextLength => "context_length",
            Self::PromptPrice => "prompt_price",
            Self::CompletionPrice => "completion_price",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ModelCatalogSort {
    fn from(value: &str) -> Self {
        match value {
            "model" => Self::Model,
            "context_length" => Self::ContextLength,
            "prompt_price" => Self::PromptPrice,
            "completion_price" => Self::CompletionPrice,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ModelCatalogSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelCatalogSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelCatalogSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelCatalogSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelCatalogSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelCatalogSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
