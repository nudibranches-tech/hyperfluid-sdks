// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a ticket stands, from the point of view of who owes the next move.
///
/// Not settable by a tenant and not settable by an admin except through the
/// explicit transitions: the value is otherwise derived from who wrote last
/// (see [`super::service`]). A hand-maintained status column stops describing
/// anything within a month.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TicketStatus {
    Open,
    PendingSupport,
    PendingCustomer,
    Resolved,
    Closed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TicketStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Open => "open",
            Self::PendingSupport => "pending_support",
            Self::PendingCustomer => "pending_customer",
            Self::Resolved => "resolved",
            Self::Closed => "closed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TicketStatus {
    fn from(value: &str) -> Self {
        match value {
            "open" => Self::Open,
            "pending_support" => Self::PendingSupport,
            "pending_customer" => Self::PendingCustomer,
            "resolved" => Self::Resolved,
            "closed" => Self::Closed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TicketStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TicketStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TicketStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TicketStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TicketStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TicketStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
