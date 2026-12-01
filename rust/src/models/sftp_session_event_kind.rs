// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The connection-level event kinds of the SFTP front (s0 ADR-014 D13).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SftpSessionEventKind {
    PreauthRejected,
    AuthFailed,
    Banned,
    AuthSucceeded,
    Disconnected,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SftpSessionEventKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::PreauthRejected => "preauth_rejected",
            Self::AuthFailed => "auth_failed",
            Self::Banned => "banned",
            Self::AuthSucceeded => "auth_succeeded",
            Self::Disconnected => "disconnected",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SftpSessionEventKind {
    fn from(value: &str) -> Self {
        match value {
            "preauth_rejected" => Self::PreauthRejected,
            "auth_failed" => Self::AuthFailed,
            "banned" => Self::Banned,
            "auth_succeeded" => Self::AuthSucceeded,
            "disconnected" => Self::Disconnected,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SftpSessionEventKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SftpSessionEventKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SftpSessionEventKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SftpSessionEventKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SftpSessionEventKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SftpSessionEventKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
