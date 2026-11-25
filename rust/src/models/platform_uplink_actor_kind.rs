// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who wrote a [`PlatformUplinkEventLog`].
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlatformUplinkActorKind {
    PlatformAdmin,
    Uplink,
    Console,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlatformUplinkActorKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::PlatformAdmin => "platform_admin",
            Self::Uplink => "uplink",
            Self::Console => "console",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlatformUplinkActorKind {
    fn from(value: &str) -> Self {
        match value {
            "platform_admin" => Self::PlatformAdmin,
            "uplink" => Self::Uplink,
            "console" => Self::Console,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlatformUplinkActorKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlatformUplinkActorKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlatformUplinkActorKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlatformUplinkActorKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlatformUplinkActorKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlatformUplinkActorKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
