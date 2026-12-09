// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    approver_app_owner_variant::ApproverAppOwnerVariant,
    approver_catalog_admins_variant::ApproverCatalogAdminsVariant,
    approver_group_variant::ApproverGroupVariant,
};
use crate::models::codec;

/// Who agrees when a rule fires.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum Approver {
    Group(ApproverGroupVariant),
    AppOwner(ApproverAppOwnerVariant),
    CatalogAdmins(ApproverCatalogAdminsVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl Approver {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Group(_) => Some("group"),
            Self::AppOwner(_) => Some("app_owner"),
            Self::CatalogAdmins(_) => Some("catalog_admins"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<ApproverGroupVariant> for Approver {
    fn from(value: ApproverGroupVariant) -> Self {
        Self::Group(value)
    }
}

impl From<ApproverAppOwnerVariant> for Approver {
    fn from(value: ApproverAppOwnerVariant) -> Self {
        Self::AppOwner(value)
    }
}

impl From<ApproverCatalogAdminsVariant> for Approver {
    fn from(value: ApproverCatalogAdminsVariant) -> Self {
        Self::CatalogAdmins(value)
    }
}

impl Serialize for Approver {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Group(value) => codec::internally_tagged(serializer, "type", "group", value),
            Self::AppOwner(value) => {
                codec::internally_tagged(serializer, "type", "app_owner", value)
            }
            Self::CatalogAdmins(value) => {
                codec::internally_tagged(serializer, "type", "catalog_admins", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for Approver {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "group" => Self::Group(codec::from_value(value)?),
            "app_owner" => Self::AppOwner(codec::from_value(value)?),
            "catalog_admins" => Self::CatalogAdmins(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
