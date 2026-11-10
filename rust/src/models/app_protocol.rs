// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// L7 protocol of a `ContainerApp` port, mapping to `ServicePort.appProtocol`
/// using the values gateways recognise.
///
/// Only HTTP for now: the platform ingress terminates HTTP(S) and there is no
/// listener for anything else. `TCPRoute`/`UDPRoute` exposure arrives with the
/// Cilium 1.20 upgrade (#3769), which is when this enum grows.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AppProtocol {
    Http,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AppProtocol {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Http => "http",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AppProtocol {
    fn from(value: &str) -> Self {
        match value {
            "http" => Self::Http,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AppProtocol {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AppProtocol {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AppProtocol {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AppProtocol {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AppProtocol {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AppProtocol {
    fn encode(&self) -> String {
        self.to_string()
    }
}
