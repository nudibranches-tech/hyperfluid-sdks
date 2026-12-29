// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The MCP operation.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum McpOperation {
    McpCall,
    McpList,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl McpOperation {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::McpCall => "mcp.call",
            Self::McpList => "mcp.list",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for McpOperation {
    fn from(value: &str) -> Self {
        match value {
            "mcp.call" => Self::McpCall,
            "mcp.list" => Self::McpList,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for McpOperation {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for McpOperation {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for McpOperation {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for McpOperation {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for McpOperation {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for McpOperation {
    fn encode(&self) -> String {
        self.to_string()
    }
}
