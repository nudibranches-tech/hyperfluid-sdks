// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A question put to the inventory. A line answers it or does not.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InventoryFilter {
    DirectOutsideGroups,
    SensitiveHolders,
    EndingIn7Days,
    ChangedWithoutRequest,
    RolesChangedSinceRequest,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InventoryFilter {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::DirectOutsideGroups => "direct_outside_groups",
            Self::SensitiveHolders => "sensitive_holders",
            Self::EndingIn7Days => "ending_in_7_days",
            Self::ChangedWithoutRequest => "changed_without_request",
            Self::RolesChangedSinceRequest => "roles_changed_since_request",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InventoryFilter {
    fn from(value: &str) -> Self {
        match value {
            "direct_outside_groups" => Self::DirectOutsideGroups,
            "sensitive_holders" => Self::SensitiveHolders,
            "ending_in_7_days" => Self::EndingIn7Days,
            "changed_without_request" => Self::ChangedWithoutRequest,
            "roles_changed_since_request" => Self::RolesChangedSinceRequest,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InventoryFilter {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InventoryFilter {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InventoryFilter {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InventoryFilter {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InventoryFilter {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InventoryFilter {
    fn encode(&self) -> String {
        self.to_string()
    }
}
