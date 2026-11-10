// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What audit mode does to the workstation preview proxy.
///
/// The preview forwards arbitrary HTTP and WebSocket traffic to any
/// non-reserved port a user listens on, so a `ttyd` on :8080 is a terminal the
/// console tap never sees. An audit mode that ignores that is theatre, so the
/// posture is an explicit, recorded decision rather than an oversight.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PreviewPosture {
    Allow,
    Record,
    Block,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PreviewPosture {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Allow => "allow",
            Self::Record => "record",
            Self::Block => "block",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PreviewPosture {
    fn from(value: &str) -> Self {
        match value {
            "allow" => Self::Allow,
            "record" => Self::Record,
            "block" => Self::Block,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PreviewPosture {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PreviewPosture {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PreviewPosture {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PreviewPosture {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PreviewPosture {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PreviewPosture {
    fn encode(&self) -> String {
        self.to_string()
    }
}
