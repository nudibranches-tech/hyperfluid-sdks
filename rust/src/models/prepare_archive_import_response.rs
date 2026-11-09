// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    prepare_archive_import_response_multipart_variant::PrepareArchiveImportResponseMultipartVariant,
    prepare_archive_import_response_simple_variant::PrepareArchiveImportResponseSimpleVariant,
};
use crate::models::codec;

/// Variants are told apart by `upload_type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum PrepareArchiveImportResponse {
    Simple(PrepareArchiveImportResponseSimpleVariant),
    Multipart(PrepareArchiveImportResponseMultipartVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl PrepareArchiveImportResponse {
    /// The `upload_type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Simple(_) => Some("simple"),
            Self::Multipart(_) => Some("multipart"),
            Self::Unknown(value) => value.get("upload_type")?.as_str(),
        }
    }
}

impl From<PrepareArchiveImportResponseSimpleVariant> for PrepareArchiveImportResponse {
    fn from(value: PrepareArchiveImportResponseSimpleVariant) -> Self {
        Self::Simple(value)
    }
}

impl From<PrepareArchiveImportResponseMultipartVariant> for PrepareArchiveImportResponse {
    fn from(value: PrepareArchiveImportResponseMultipartVariant) -> Self {
        Self::Multipart(value)
    }
}

impl Serialize for PrepareArchiveImportResponse {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Simple(value) => {
                codec::internally_tagged(serializer, "upload_type", "simple", value)
            }
            Self::Multipart(value) => {
                codec::internally_tagged(serializer, "upload_type", "multipart", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for PrepareArchiveImportResponse {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "upload_type")?;
        Ok(match tag.as_str() {
            "simple" => Self::Simple(codec::from_value(value)?),
            "multipart" => Self::Multipart(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
