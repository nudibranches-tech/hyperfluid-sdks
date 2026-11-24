// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConditionKind {
    AuthenticationLevel,
    AuthorizationRole,
    UserInteraction,
    SystemConfiguration,
    NetworkRouting,
    EnvironmentalDependency,
    DataState,
    TimingDependency,
    ThirdPartyDependency,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConditionKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::AuthenticationLevel => "authentication_level",
            Self::AuthorizationRole => "authorization_role",
            Self::UserInteraction => "user_interaction",
            Self::SystemConfiguration => "system_configuration",
            Self::NetworkRouting => "network_routing",
            Self::EnvironmentalDependency => "environmental_dependency",
            Self::DataState => "data_state",
            Self::TimingDependency => "timing_dependency",
            Self::ThirdPartyDependency => "third_party_dependency",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConditionKind {
    fn from(value: &str) -> Self {
        match value {
            "authentication_level" => Self::AuthenticationLevel,
            "authorization_role" => Self::AuthorizationRole,
            "user_interaction" => Self::UserInteraction,
            "system_configuration" => Self::SystemConfiguration,
            "network_routing" => Self::NetworkRouting,
            "environmental_dependency" => Self::EnvironmentalDependency,
            "data_state" => Self::DataState,
            "timing_dependency" => Self::TimingDependency,
            "third_party_dependency" => Self::ThirdPartyDependency,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ConditionKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ConditionKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ConditionKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ConditionKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ConditionKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ConditionKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
