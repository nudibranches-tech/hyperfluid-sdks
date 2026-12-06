// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    investigation_subject_container_app_variant::InvestigationSubjectContainerAppVariant,
    investigation_subject_managed_postgresql_variant::InvestigationSubjectManagedPostgresqlVariant,
    investigation_subject_organization_variant::InvestigationSubjectOrganizationVariant,
};
use crate::models::codec;

/// Where the selected lines come from.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum InvestigationSubject {
    ContainerApp(InvestigationSubjectContainerAppVariant),
    ManagedPostgresql(InvestigationSubjectManagedPostgresqlVariant),
    Organization(InvestigationSubjectOrganizationVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl InvestigationSubject {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::ContainerApp(_) => Some("container_app"),
            Self::ManagedPostgresql(_) => Some("managed_postgresql"),
            Self::Organization(_) => Some("organization"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<InvestigationSubjectContainerAppVariant> for InvestigationSubject {
    fn from(value: InvestigationSubjectContainerAppVariant) -> Self {
        Self::ContainerApp(value)
    }
}

impl From<InvestigationSubjectManagedPostgresqlVariant> for InvestigationSubject {
    fn from(value: InvestigationSubjectManagedPostgresqlVariant) -> Self {
        Self::ManagedPostgresql(value)
    }
}

impl From<InvestigationSubjectOrganizationVariant> for InvestigationSubject {
    fn from(value: InvestigationSubjectOrganizationVariant) -> Self {
        Self::Organization(value)
    }
}

impl Serialize for InvestigationSubject {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::ContainerApp(value) => {
                codec::internally_tagged(serializer, "kind", "container_app", value)
            }
            Self::ManagedPostgresql(value) => {
                codec::internally_tagged(serializer, "kind", "managed_postgresql", value)
            }
            Self::Organization(value) => {
                codec::internally_tagged(serializer, "kind", "organization", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for InvestigationSubject {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "container_app" => Self::ContainerApp(codec::from_value(value)?),
            "managed_postgresql" => Self::ManagedPostgresql(codec::from_value(value)?),
            "organization" => Self::Organization(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
