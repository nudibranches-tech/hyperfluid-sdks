// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    argocd_project_warning_cluster_resources_allowed_variant::ArgocdProjectWarningClusterResourcesAllowedVariant,
    argocd_project_warning_destination_outside_environments_variant::ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
    argocd_project_warning_project_unreadable_variant::ArgocdProjectWarningProjectUnreadableVariant,
};
use crate::models::codec;

/// What the AppProject check found beyond the org's environments.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum ArgocdProjectWarning {
    DestinationOutsideEnvironments(ArgocdProjectWarningDestinationOutsideEnvironmentsVariant),
    ClusterResourcesAllowed(ArgocdProjectWarningClusterResourcesAllowedVariant),
    ProjectUnreadable(ArgocdProjectWarningProjectUnreadableVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl ArgocdProjectWarning {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::DestinationOutsideEnvironments(_) => Some("destination_outside_environments"),
            Self::ClusterResourcesAllowed(_) => Some("cluster_resources_allowed"),
            Self::ProjectUnreadable(_) => Some("project_unreadable"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<ArgocdProjectWarningDestinationOutsideEnvironmentsVariant> for ArgocdProjectWarning {
    fn from(value: ArgocdProjectWarningDestinationOutsideEnvironmentsVariant) -> Self {
        Self::DestinationOutsideEnvironments(value)
    }
}

impl From<ArgocdProjectWarningClusterResourcesAllowedVariant> for ArgocdProjectWarning {
    fn from(value: ArgocdProjectWarningClusterResourcesAllowedVariant) -> Self {
        Self::ClusterResourcesAllowed(value)
    }
}

impl From<ArgocdProjectWarningProjectUnreadableVariant> for ArgocdProjectWarning {
    fn from(value: ArgocdProjectWarningProjectUnreadableVariant) -> Self {
        Self::ProjectUnreadable(value)
    }
}

impl Serialize for ArgocdProjectWarning {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::DestinationOutsideEnvironments(value) => codec::internally_tagged(
                serializer,
                "kind",
                "destination_outside_environments",
                value,
            ),
            Self::ClusterResourcesAllowed(value) => {
                codec::internally_tagged(serializer, "kind", "cluster_resources_allowed", value)
            }
            Self::ProjectUnreadable(value) => {
                codec::internally_tagged(serializer, "kind", "project_unreadable", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for ArgocdProjectWarning {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "destination_outside_environments" => {
                Self::DestinationOutsideEnvironments(codec::from_value(value)?)
            }
            "cluster_resources_allowed" => Self::ClusterResourcesAllowed(codec::from_value(value)?),
            "project_unreadable" => Self::ProjectUnreadable(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
