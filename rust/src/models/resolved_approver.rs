// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    resolved_approver_catalog_admins_variant::ResolvedApproverCatalogAdminsVariant,
    resolved_approver_nobody_variant::ResolvedApproverNobodyVariant,
    resolved_approver_team_variant::ResolvedApproverTeamVariant,
};
use crate::models::codec;

/// Who may give an approval, concretely.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum ResolvedApprover {
    Team(ResolvedApproverTeamVariant),
    CatalogAdmins(ResolvedApproverCatalogAdminsVariant),
    Nobody(ResolvedApproverNobodyVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl ResolvedApprover {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Team(_) => Some("team"),
            Self::CatalogAdmins(_) => Some("catalog_admins"),
            Self::Nobody(_) => Some("nobody"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<ResolvedApproverTeamVariant> for ResolvedApprover {
    fn from(value: ResolvedApproverTeamVariant) -> Self {
        Self::Team(value)
    }
}

impl From<ResolvedApproverCatalogAdminsVariant> for ResolvedApprover {
    fn from(value: ResolvedApproverCatalogAdminsVariant) -> Self {
        Self::CatalogAdmins(value)
    }
}

impl From<ResolvedApproverNobodyVariant> for ResolvedApprover {
    fn from(value: ResolvedApproverNobodyVariant) -> Self {
        Self::Nobody(value)
    }
}

impl Serialize for ResolvedApprover {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Team(value) => codec::internally_tagged(serializer, "type", "team", value),
            Self::CatalogAdmins(value) => {
                codec::internally_tagged(serializer, "type", "catalog_admins", value)
            }
            Self::Nobody(value) => codec::internally_tagged(serializer, "type", "nobody", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for ResolvedApprover {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "team" => Self::Team(codec::from_value(value)?),
            "catalog_admins" => Self::CatalogAdmins(codec::from_value(value)?),
            "nobody" => Self::Nobody(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
