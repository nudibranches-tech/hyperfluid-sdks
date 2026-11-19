// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Security rules the platform sets for an organization.
///
/// Unlike an [`OrgFeature`](crate::domain::feature_flags::models::OrgFeature)
/// (a sellable entitlement under a Helm kill switch, with plan defaults), a
/// security policy is posture: it tightens or relaxes how a product behaves,
/// is set by platform admins only, and resolves as
/// `org override ?? platform default ?? built-in default`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SecurityPolicy {
    ContainerAppsGitAutoSync,
    ContainerAppsCommandOverride,
    InvitationLinks,
    DevWorkstationsServiceLinkConsumer,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SecurityPolicy {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerAppsGitAutoSync => "container_apps_git_auto_sync",
            Self::ContainerAppsCommandOverride => "container_apps_command_override",
            Self::InvitationLinks => "invitation_links",
            Self::DevWorkstationsServiceLinkConsumer => "dev_workstations_service_link_consumer",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SecurityPolicy {
    fn from(value: &str) -> Self {
        match value {
            "container_apps_git_auto_sync" => Self::ContainerAppsGitAutoSync,
            "container_apps_command_override" => Self::ContainerAppsCommandOverride,
            "invitation_links" => Self::InvitationLinks,
            "dev_workstations_service_link_consumer" => Self::DevWorkstationsServiceLinkConsumer,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SecurityPolicy {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SecurityPolicy {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SecurityPolicy {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SecurityPolicy {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SecurityPolicy {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SecurityPolicy {
    fn encode(&self) -> String {
        self.to_string()
    }
}
