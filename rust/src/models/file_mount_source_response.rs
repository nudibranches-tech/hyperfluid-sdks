// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    file_mount_source_response_inline_variant::FileMountSourceResponseInlineVariant,
    file_mount_source_response_secret_manager_variant::FileMountSourceResponseSecretManagerVariant,
};
use crate::models::codec;

/// Source for a file mount entry in the GET response.
///
/// Mirrors `FileMountSource` in the CRD model but uses a strongly-typed
/// discriminated-union shape so the UI can branch on `type` without string
/// matching on optional fields.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum FileMountSourceResponse {
    Inline(FileMountSourceResponseInlineVariant),
    SecretManager(FileMountSourceResponseSecretManagerVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl FileMountSourceResponse {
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

impl From<FileMountSourceResponseInlineVariant> for FileMountSourceResponse {
    fn from(value: FileMountSourceResponseInlineVariant) -> Self {
        Self::Inline(value)
    }
}

impl From<FileMountSourceResponseSecretManagerVariant> for FileMountSourceResponse {
    fn from(value: FileMountSourceResponseSecretManagerVariant) -> Self {
        Self::SecretManager(value)
    }
}

impl Serialize for FileMountSourceResponse {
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

impl<'de> Deserialize<'de> for FileMountSourceResponse {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "Inline" => Self::Inline(codec::from_value(value)?),
            "SecretManager" => Self::SecretManager(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
