// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    pipeline_field_reference_bucket_variant::PipelineFieldReferenceBucketVariant,
    pipeline_field_reference_credential_variant::PipelineFieldReferenceCredentialVariant,
    pipeline_field_reference_shared_model_variant::PipelineFieldReferenceSharedModelVariant,
    pipeline_field_reference_table_variant::PipelineFieldReferenceTableVariant,
};
use crate::models::codec;

/// The Hyperfluid resource a detail field's value refers to, so the console can
/// link to it instead of printing a dead string.
///
/// Resolved on this side rather than by sniffing the rendered value: the console
/// would otherwise have to re-derive from a display string (`s3://bucket/prefix`,
/// `catalog.schema.table`) what is known exactly here, and would follow the
/// wrong link the first time a rendering changed.
///
/// Every variant carries what the console's route needs, already resolved — a
/// table names its data container by id, because that is what the catalog page
/// is addressed by, even though the executor spec only ever names its catalog.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum PipelineFieldReference {
    Bucket(PipelineFieldReferenceBucketVariant),
    SharedModel(PipelineFieldReferenceSharedModelVariant),
    Table(PipelineFieldReferenceTableVariant),
    Credential(PipelineFieldReferenceCredentialVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl PipelineFieldReference {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Bucket(_) => Some("bucket"),
            Self::SharedModel(_) => Some("shared_model"),
            Self::Table(_) => Some("table"),
            Self::Credential(_) => Some("credential"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<PipelineFieldReferenceBucketVariant> for PipelineFieldReference {
    fn from(value: PipelineFieldReferenceBucketVariant) -> Self {
        Self::Bucket(value)
    }
}

impl From<PipelineFieldReferenceSharedModelVariant> for PipelineFieldReference {
    fn from(value: PipelineFieldReferenceSharedModelVariant) -> Self {
        Self::SharedModel(value)
    }
}

impl From<PipelineFieldReferenceTableVariant> for PipelineFieldReference {
    fn from(value: PipelineFieldReferenceTableVariant) -> Self {
        Self::Table(value)
    }
}

impl From<PipelineFieldReferenceCredentialVariant> for PipelineFieldReference {
    fn from(value: PipelineFieldReferenceCredentialVariant) -> Self {
        Self::Credential(value)
    }
}

impl Serialize for PipelineFieldReference {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Bucket(value) => codec::internally_tagged(serializer, "kind", "bucket", value),
            Self::SharedModel(value) => {
                codec::internally_tagged(serializer, "kind", "shared_model", value)
            }
            Self::Table(value) => codec::internally_tagged(serializer, "kind", "table", value),
            Self::Credential(value) => {
                codec::internally_tagged(serializer, "kind", "credential", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for PipelineFieldReference {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "bucket" => Self::Bucket(codec::from_value(value)?),
            "shared_model" => Self::SharedModel(codec::from_value(value)?),
            "table" => Self::Table(codec::from_value(value)?),
            "credential" => Self::Credential(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
