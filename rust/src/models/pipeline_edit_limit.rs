// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a pipeline can only be rescheduled.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PipelineEditLimit {
    FileRouter,
    ImportApiCopy,
    UnrecognizedDefinition,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PipelineEditLimit {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::FileRouter => "file_router",
            Self::ImportApiCopy => "import_api_copy",
            Self::UnrecognizedDefinition => "unrecognized_definition",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PipelineEditLimit {
    fn from(value: &str) -> Self {
        match value {
            "file_router" => Self::FileRouter,
            "import_api_copy" => Self::ImportApiCopy,
            "unrecognized_definition" => Self::UnrecognizedDefinition,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PipelineEditLimit {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PipelineEditLimit {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PipelineEditLimit {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PipelineEditLimit {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PipelineEditLimit {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PipelineEditLimit {
    fn encode(&self) -> String {
        self.to_string()
    }
}
