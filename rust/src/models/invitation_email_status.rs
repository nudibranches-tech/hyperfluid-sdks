// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Outcome of the latest attempt to e-mail an invitation.
///
/// Records *our* attempt only: `sent` means the SMTP relay accepted the
/// message, not that it reached the mailbox (bounces are not tracked).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InvitationEmailStatus {
    Pending,
    Sent,
    Failed,
    NotConfigured,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InvitationEmailStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "pending",
            Self::Sent => "sent",
            Self::Failed => "failed",
            Self::NotConfigured => "not_configured",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InvitationEmailStatus {
    fn from(value: &str) -> Self {
        match value {
            "pending" => Self::Pending,
            "sent" => Self::Sent,
            "failed" => Self::Failed,
            "not_configured" => Self::NotConfigured,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InvitationEmailStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InvitationEmailStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InvitationEmailStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InvitationEmailStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InvitationEmailStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InvitationEmailStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
