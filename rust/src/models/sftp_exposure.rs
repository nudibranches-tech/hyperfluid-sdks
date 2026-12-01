// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where an organization's SFTP front is reachable from.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SftpExposure {
    None,
    TcpRoute,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SftpExposure {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::TcpRoute => "tcp_route",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SftpExposure {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "tcp_route" => Self::TcpRoute,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SftpExposure {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SftpExposure {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SftpExposure {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SftpExposure {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SftpExposure {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SftpExposure {
    fn encode(&self) -> String {
        self.to_string()
    }
}
