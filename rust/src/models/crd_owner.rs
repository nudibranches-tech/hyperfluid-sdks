// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    crd_owner_gitops_variant::CrdOwnerGitopsVariant,
    crd_owner_pipeline_variant::CrdOwnerPipelineVariant, crd_owner_ui_variant::CrdOwnerUiVariant,
    crd_owner_unknown_variant::CrdOwnerUnknownVariant,
};
use crate::models::codec;

/// Who "owns" a CRD from the console's point of view — derived purely
/// from metadata markers, never from the CRD's spec. Useful to explain to
/// the user what will happen when they delete it.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum CrdOwner {
    Ui(CrdOwnerUiVariant),
    Pipeline(CrdOwnerPipelineVariant),
    Gitops(CrdOwnerGitopsVariant),
    Unknown(CrdOwnerUnknownVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Other(serde_json::Value),
}

impl CrdOwner {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Ui(_) => Some("ui"),
            Self::Pipeline(_) => Some("pipeline"),
            Self::Gitops(_) => Some("gitops"),
            Self::Unknown(_) => Some("unknown"),
            Self::Other(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<CrdOwnerUiVariant> for CrdOwner {
    fn from(value: CrdOwnerUiVariant) -> Self {
        Self::Ui(value)
    }
}

impl From<CrdOwnerPipelineVariant> for CrdOwner {
    fn from(value: CrdOwnerPipelineVariant) -> Self {
        Self::Pipeline(value)
    }
}

impl From<CrdOwnerGitopsVariant> for CrdOwner {
    fn from(value: CrdOwnerGitopsVariant) -> Self {
        Self::Gitops(value)
    }
}

impl From<CrdOwnerUnknownVariant> for CrdOwner {
    fn from(value: CrdOwnerUnknownVariant) -> Self {
        Self::Unknown(value)
    }
}

impl Serialize for CrdOwner {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Ui(value) => codec::internally_tagged(serializer, "kind", "ui", value),
            Self::Pipeline(value) => {
                codec::internally_tagged(serializer, "kind", "pipeline", value)
            }
            Self::Gitops(value) => codec::internally_tagged(serializer, "kind", "gitops", value),
            Self::Unknown(value) => codec::internally_tagged(serializer, "kind", "unknown", value),
            Self::Other(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for CrdOwner {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "ui" => Self::Ui(codec::from_value(value)?),
            "pipeline" => Self::Pipeline(codec::from_value(value)?),
            "gitops" => Self::Gitops(codec::from_value(value)?),
            "unknown" => Self::Unknown(codec::from_value(value)?),
            _ => Self::Other(value),
        })
    }
}
