// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// An app users sign in to from their own tools, named by its client id.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConnectedAppId {
    Hfctl,
    HfMcp,
    HfMcpHosted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConnectedAppId {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Hfctl => "hfctl",
            Self::HfMcp => "hf-mcp",
            Self::HfMcpHosted => "hf-mcp-hosted",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConnectedAppId {
    fn from(value: &str) -> Self {
        match value {
            "hfctl" => Self::Hfctl,
            "hf-mcp" => Self::HfMcp,
            "hf-mcp-hosted" => Self::HfMcpHosted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ConnectedAppId {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ConnectedAppId {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ConnectedAppId {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ConnectedAppId {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ConnectedAppId {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ConnectedAppId {
    fn encode(&self) -> String {
        self.to_string()
    }
}
