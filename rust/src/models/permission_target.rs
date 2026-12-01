// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    permission_target_permission_variant::PermissionTargetPermissionVariant,
    permission_target_role_variant::PermissionTargetRoleVariant,
};
use crate::models::codec;

/// What a permission request asks for.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum PermissionTarget {
    Permission(PermissionTargetPermissionVariant),
    Role(PermissionTargetRoleVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl PermissionTarget {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Permission(_) => Some("permission"),
            Self::Role(_) => Some("role"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<PermissionTargetPermissionVariant> for PermissionTarget {
    fn from(value: PermissionTargetPermissionVariant) -> Self {
        Self::Permission(value)
    }
}

impl From<PermissionTargetRoleVariant> for PermissionTarget {
    fn from(value: PermissionTargetRoleVariant) -> Self {
        Self::Role(value)
    }
}

impl Serialize for PermissionTarget {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Permission(value) => {
                codec::internally_tagged(serializer, "type", "permission", value)
            }
            Self::Role(value) => codec::internally_tagged(serializer, "type", "role", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for PermissionTarget {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "permission" => Self::Permission(codec::from_value(value)?),
            "role" => Self::Role(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
