// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the client address reaches the zone's SFTP front, as the operator
/// published it (`OrgStorage.status.sftpClientAddress`). Source restrictions
/// are checked under `preserved` and `proxy_protocol`; under `untrusted` s0
/// refuses every login of a source-restricted account.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SftpClientAddress {
    Preserved,
    ProxyProtocol,
    Untrusted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SftpClientAddress {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Preserved => "preserved",
            Self::ProxyProtocol => "proxy_protocol",
            Self::Untrusted => "untrusted",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SftpClientAddress {
    fn from(value: &str) -> Self {
        match value {
            "preserved" => Self::Preserved,
            "proxy_protocol" => Self::ProxyProtocol,
            "untrusted" => Self::Untrusted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SftpClientAddress {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SftpClientAddress {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SftpClientAddress {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SftpClientAddress {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SftpClientAddress {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SftpClientAddress {
    fn encode(&self) -> String {
        self.to_string()
    }
}
