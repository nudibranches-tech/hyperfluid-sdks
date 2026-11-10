// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataDockStatus {
    Offline,
    Online,
    Pending,
    Sleeping,
    Deleting,
    Checking,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DataDockStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Offline => "Offline",
            Self::Online => "Online",
            Self::Pending => "Pending",
            Self::Sleeping => "Sleeping",
            Self::Deleting => "Deleting",
            Self::Checking => "Checking",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DataDockStatus {
    fn from(value: &str) -> Self {
        match value {
            "Offline" => Self::Offline,
            "Online" => Self::Online,
            "Pending" => Self::Pending,
            "Sleeping" => Self::Sleeping,
            "Deleting" => Self::Deleting,
            "Checking" => Self::Checking,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DataDockStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DataDockStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DataDockStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DataDockStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DataDockStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DataDockStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
