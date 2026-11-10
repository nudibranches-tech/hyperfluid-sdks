// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which kind of principal an audited `oauth_id` resolved to. `Platform` is a
/// client the operator provisioned for the platform's own components in the
/// org's realm (Bifrost, the dock's Trino OAuth client, object-storage STS —
/// see `platform_identities`). `Unknown` covers both a human with no
/// `user_identities` row yet and a subject nobody owns.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AuditActorKind {
    User,
    ServiceAccount,
    Platform,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl AuditActorKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::User => "user",
            Self::ServiceAccount => "service_account",
            Self::Platform => "platform",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for AuditActorKind {
    fn from(value: &str) -> Self {
        match value {
            "user" => Self::User,
            "service_account" => Self::ServiceAccount,
            "platform" => Self::Platform,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for AuditActorKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AuditActorKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AuditActorKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AuditActorKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AuditActorKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AuditActorKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
