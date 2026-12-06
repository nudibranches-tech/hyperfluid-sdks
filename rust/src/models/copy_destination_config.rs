// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    copy_destination_config_data_container_variant::CopyDestinationConfigDataContainerVariant,
    copy_destination_config_external_s3_variant::CopyDestinationConfigExternalS3Variant,
    copy_destination_config_harbor_bucket_variant::CopyDestinationConfigHarborBucketVariant,
};
use crate::models::codec;

/// Copy pipeline destination configuration (S3 bucket).
///
/// Symmetric with [`CopyS3SourceConfig`]. Two variants are accepted:
///
/// * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
///   The DataDock that owns the container is resolved automatically, and the
///   shared-RGW path is attempted first with a fallback to the legacy per-DataDock
///   Vault credentials.
///
/// * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
///   The bucket must exist and be Ready. **No legacy fallback** — if the Harbor
///   has no `HarborStorageBinding` pointing at a Ready `OrgStorage`, the request
///   fails immediately with a clear error.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum CopyDestinationConfig {
    DataContainer(CopyDestinationConfigDataContainerVariant),
    HarborBucket(CopyDestinationConfigHarborBucketVariant),
    ExternalS3(CopyDestinationConfigExternalS3Variant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl CopyDestinationConfig {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::DataContainer(_) => Some("data_container"),
            Self::HarborBucket(_) => Some("harbor_bucket"),
            Self::ExternalS3(_) => Some("external_s3"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<CopyDestinationConfigDataContainerVariant> for CopyDestinationConfig {
    fn from(value: CopyDestinationConfigDataContainerVariant) -> Self {
        Self::DataContainer(value)
    }
}

impl From<CopyDestinationConfigHarborBucketVariant> for CopyDestinationConfig {
    fn from(value: CopyDestinationConfigHarborBucketVariant) -> Self {
        Self::HarborBucket(value)
    }
}

impl From<CopyDestinationConfigExternalS3Variant> for CopyDestinationConfig {
    fn from(value: CopyDestinationConfigExternalS3Variant) -> Self {
        Self::ExternalS3(value)
    }
}

impl Serialize for CopyDestinationConfig {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::DataContainer(value) => {
                codec::internally_tagged(serializer, "type", "data_container", value)
            }
            Self::HarborBucket(value) => {
                codec::internally_tagged(serializer, "type", "harbor_bucket", value)
            }
            Self::ExternalS3(value) => {
                codec::internally_tagged(serializer, "type", "external_s3", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for CopyDestinationConfig {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "data_container" => Self::DataContainer(codec::from_value(value)?),
            "harbor_bucket" => Self::HarborBucket(codec::from_value(value)?),
            "external_s3" => Self::ExternalS3(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
