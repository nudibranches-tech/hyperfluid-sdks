// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    member_role_scope_environment_variant::MemberRoleScopeEnvironmentVariant,
    member_role_scope_organization_variant::MemberRoleScopeOrganizationVariant,
    member_role_scope_other_variant::MemberRoleScopeOtherVariant,
};
use crate::models::codec;

/// Where a role binding of a member applies.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum MemberRoleScope {
    Organization(MemberRoleScopeOrganizationVariant),
    Environment(MemberRoleScopeEnvironmentVariant),
    Other(MemberRoleScopeOtherVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl MemberRoleScope {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Organization(_) => Some("organization"),
            Self::Environment(_) => Some("environment"),
            Self::Other(_) => Some("other"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<MemberRoleScopeOrganizationVariant> for MemberRoleScope {
    fn from(value: MemberRoleScopeOrganizationVariant) -> Self {
        Self::Organization(value)
    }
}

impl From<MemberRoleScopeEnvironmentVariant> for MemberRoleScope {
    fn from(value: MemberRoleScopeEnvironmentVariant) -> Self {
        Self::Environment(value)
    }
}

impl From<MemberRoleScopeOtherVariant> for MemberRoleScope {
    fn from(value: MemberRoleScopeOtherVariant) -> Self {
        Self::Other(value)
    }
}

impl Serialize for MemberRoleScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Organization(value) => {
                codec::internally_tagged(serializer, "type", "organization", value)
            }
            Self::Environment(value) => {
                codec::internally_tagged(serializer, "type", "environment", value)
            }
            Self::Other(value) => codec::internally_tagged(serializer, "type", "other", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for MemberRoleScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "organization" => Self::Organization(codec::from_value(value)?),
            "environment" => Self::Environment(codec::from_value(value)?),
            "other" => Self::Other(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
