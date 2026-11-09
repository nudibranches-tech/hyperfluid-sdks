// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    file_mount_source_input_inline_variant::FileMountSourceInputInlineVariant,
    file_mount_source_input_secret_manager_variant::FileMountSourceInputSecretManagerVariant,
};
use crate::models::codec;

/// Source for a file mount, as accepted by the public API. Discriminated by
/// `type`. Maps to `FileMountSource` on the CRD side (which is flat with
/// optional per-variant fields, since the CRD schema generator can't yet
/// express tagged enums).
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum FileMountSourceInput {
    Inline(FileMountSourceInputInlineVariant),
    SecretManager(FileMountSourceInputSecretManagerVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl FileMountSourceInput {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Inline(_) => Some("Inline"),
            Self::SecretManager(_) => Some("SecretManager"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<FileMountSourceInputInlineVariant> for FileMountSourceInput {
    fn from(value: FileMountSourceInputInlineVariant) -> Self {
        Self::Inline(value)
    }
}

impl From<FileMountSourceInputSecretManagerVariant> for FileMountSourceInput {
    fn from(value: FileMountSourceInputSecretManagerVariant) -> Self {
        Self::SecretManager(value)
    }
}

impl Serialize for FileMountSourceInput {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Inline(value) => codec::internally_tagged(serializer, "type", "Inline", value),
            Self::SecretManager(value) => {
                codec::internally_tagged(serializer, "type", "SecretManager", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for FileMountSourceInput {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "Inline" => Self::Inline(codec::from_value(value)?),
            "SecretManager" => Self::SecretManager(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
