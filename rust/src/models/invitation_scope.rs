// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    invitation_scope_environments_variant::InvitationScopeEnvironmentsVariant,
    invitation_scope_organization_variant::InvitationScopeOrganizationVariant,
};
use crate::models::codec;

/// Where a role applies. The client names environments by id only: the server reads the
/// slug it binds to from the environment itself.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum InvitationScope {
    Organization(InvitationScopeOrganizationVariant),
    Environments(InvitationScopeEnvironmentsVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl InvitationScope {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Organization(_) => Some("organization"),
            Self::Environments(_) => Some("environments"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<InvitationScopeOrganizationVariant> for InvitationScope {
    fn from(value: InvitationScopeOrganizationVariant) -> Self {
        Self::Organization(value)
    }
}

impl From<InvitationScopeEnvironmentsVariant> for InvitationScope {
    fn from(value: InvitationScopeEnvironmentsVariant) -> Self {
        Self::Environments(value)
    }
}

impl Serialize for InvitationScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Organization(value) => {
                codec::internally_tagged(serializer, "type", "organization", value)
            }
            Self::Environments(value) => {
                codec::internally_tagged(serializer, "type", "environments", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for InvitationScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "organization" => Self::Organization(codec::from_value(value)?),
            "environments" => Self::Environments(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
