// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{git_ref_branch_variant::GitRefBranchVariant, git_ref_tag_variant::GitRefTagVariant};
use crate::models::codec;

/// Which revision of the repository the file is read at.
///
/// Serialized with a `type` discriminator (`{type: Branch, name}` /
/// `{type: Tag, pattern}`). Its CRD schema is written by hand: the one schemars
/// derives for a multi-variant tagged enum is a `oneOf` that kube cannot make
/// structural.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum GitRef {
    Branch(GitRefBranchVariant),
    Tag(GitRefTagVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl GitRef {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Branch(_) => Some("Branch"),
            Self::Tag(_) => Some("Tag"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<GitRefBranchVariant> for GitRef {
    fn from(value: GitRefBranchVariant) -> Self {
        Self::Branch(value)
    }
}

impl From<GitRefTagVariant> for GitRef {
    fn from(value: GitRefTagVariant) -> Self {
        Self::Tag(value)
    }
}

impl Serialize for GitRef {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Branch(value) => codec::internally_tagged(serializer, "type", "Branch", value),
            Self::Tag(value) => codec::internally_tagged(serializer, "type", "Tag", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for GitRef {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "Branch" => Self::Branch(codec::from_value(value)?),
            "Tag" => Self::Tag(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
