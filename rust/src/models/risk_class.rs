// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a finding lets an attacker do, derived from its CWE, CVSS vector and
/// text — never stored, so a better classifier applies to every stored finding.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RiskClass {
    Rce,
    NetworkReachable,
    KnownExploited,
    PrivilegeEscalation,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RiskClass {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Rce => "rce",
            Self::NetworkReachable => "network_reachable",
            Self::KnownExploited => "known_exploited",
            Self::PrivilegeEscalation => "privilege_escalation",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RiskClass {
    fn from(value: &str) -> Self {
        match value {
            "rce" => Self::Rce,
            "network_reachable" => Self::NetworkReachable,
            "known_exploited" => Self::KnownExploited,
            "privilege_escalation" => Self::PrivilegeEscalation,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RiskClass {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RiskClass {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RiskClass {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RiskClass {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RiskClass {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RiskClass {
    fn encode(&self) -> String {
        self.to_string()
    }
}
