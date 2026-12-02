// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    argocd_origin_app_of_apps_variant::ArgocdOriginAppOfAppsVariant,
    argocd_origin_application_set_variant::ArgocdOriginApplicationSetVariant,
    argocd_origin_standalone_variant::ArgocdOriginStandaloneVariant,
};
use crate::models::codec;

/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum ArgocdOrigin {
    Standalone(ArgocdOriginStandaloneVariant),
    ApplicationSet(ArgocdOriginApplicationSetVariant),
    AppOfApps(ArgocdOriginAppOfAppsVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl ArgocdOrigin {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Standalone(_) => Some("standalone"),
            Self::ApplicationSet(_) => Some("application_set"),
            Self::AppOfApps(_) => Some("app_of_apps"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<ArgocdOriginStandaloneVariant> for ArgocdOrigin {
    fn from(value: ArgocdOriginStandaloneVariant) -> Self {
        Self::Standalone(value)
    }
}

impl From<ArgocdOriginApplicationSetVariant> for ArgocdOrigin {
    fn from(value: ArgocdOriginApplicationSetVariant) -> Self {
        Self::ApplicationSet(value)
    }
}

impl From<ArgocdOriginAppOfAppsVariant> for ArgocdOrigin {
    fn from(value: ArgocdOriginAppOfAppsVariant) -> Self {
        Self::AppOfApps(value)
    }
}

impl Serialize for ArgocdOrigin {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Standalone(value) => {
                codec::internally_tagged(serializer, "kind", "standalone", value)
            }
            Self::ApplicationSet(value) => {
                codec::internally_tagged(serializer, "kind", "application_set", value)
            }
            Self::AppOfApps(value) => {
                codec::internally_tagged(serializer, "kind", "app_of_apps", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for ArgocdOrigin {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "standalone" => Self::Standalone(codec::from_value(value)?),
            "application_set" => Self::ApplicationSet(codec::from_value(value)?),
            "app_of_apps" => Self::AppOfApps(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
