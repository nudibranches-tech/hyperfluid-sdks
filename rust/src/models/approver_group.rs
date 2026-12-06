// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who would decide the request, as a label: never a name.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ApproverGroup {
    EnvironmentAdmins,
    OrganizationAdmins,
    PlatformTeam,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ApproverGroup {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::EnvironmentAdmins => "environment_admins",
            Self::OrganizationAdmins => "organization_admins",
            Self::PlatformTeam => "platform_team",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ApproverGroup {
    fn from(value: &str) -> Self {
        match value {
            "environment_admins" => Self::EnvironmentAdmins,
            "organization_admins" => Self::OrganizationAdmins,
            "platform_team" => Self::PlatformTeam,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ApproverGroup {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ApproverGroup {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ApproverGroup {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ApproverGroup {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ApproverGroup {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ApproverGroup {
    fn encode(&self) -> String {
        self.to_string()
    }
}
