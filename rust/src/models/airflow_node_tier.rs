// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
/// triggerer pods. Memory request and limit are always equal. Kept as its own
/// type rather than shared with `handlers::managed_postgresqls::tier::NodeTier`
/// because it is independently user-facing API surface for a different
/// resource family.
///
/// The catalogue starts at `Micro`: there is no `Nano`. 512Mi cannot hold an Airflow 3 triggerer, which pairs an asyncio
/// loop with its own uvicorn log server and settles at ~620Mi *idle, with zero
/// DAGs loaded* (measured against a 1Gi limit; under a 512Mi one it was simply
/// OOMKilled on the way there, at ~490Mi). Every environment created at Nano
/// with `triggerer_enabled` (the default) therefore crash-looped from birth —
/// the tier could never schedule, so it was removed rather than documented as
/// a trap. Keep the smallest tier clear of the triggerer's idle floor when
/// revising these numbers.
///
/// Published as `AirflowNodeTier`, not `NodeTier`: ManagedPostgreSQL
/// (`handlers::managed_postgresqls::tier`) declares an enum of that same
/// name, and utoipa keys `components.schemas` by the type's short name — so
/// the two silently collapsed into one schema and the other's won. That was
/// invisible while both listed the same variants; dropping `Nano` here
/// makes it load-bearing, because the shared schema would otherwise keep
/// advertising a tier this endpoint now rejects with a 422.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AirflowNodeTier {
    Micro,
    Small,
    Medium,
    Large,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AirflowNodeTier {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Micro => "micro",
            Self::Small => "small",
            Self::Medium => "medium",
            Self::Large => "large",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AirflowNodeTier {
    fn from(value: &str) -> Self {
        match value {
            "micro" => Self::Micro,
            "small" => Self::Small,
            "medium" => Self::Medium,
            "large" => Self::Large,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AirflowNodeTier {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AirflowNodeTier {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AirflowNodeTier {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AirflowNodeTier {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AirflowNodeTier {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AirflowNodeTier {
    fn encode(&self) -> String {
        self.to_string()
    }
}
