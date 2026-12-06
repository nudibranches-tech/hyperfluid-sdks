// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    file_sorter_source_config_data_container_variant::FileSorterSourceConfigDataContainerVariant,
    file_sorter_source_config_external_s3_variant::FileSorterSourceConfigExternalS3Variant,
    file_sorter_source_config_harbor_bucket_variant::FileSorterSourceConfigHarborBucketVariant,
};
use crate::models::codec;

/// FileSorter source configuration (S3 bucket for unsorted files).
///
/// Two variants are accepted:
///
/// * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
///   The DataDock that owns the container is resolved automatically, and the
///   shared-RGW path is attempted first with a fallback to the legacy per-DataDock
///   Vault credentials.
///
/// * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
///   The bucket must exist and be Ready in the cluster. **No legacy fallback** —
///   if the Harbor has no `HarborStorageBinding` pointing at a Ready `OrgStorage`,
///   the request fails immediately with a clear error.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum FileSorterSourceConfig {
    DataContainer(FileSorterSourceConfigDataContainerVariant),
    HarborBucket(FileSorterSourceConfigHarborBucketVariant),
    ExternalS3(FileSorterSourceConfigExternalS3Variant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl FileSorterSourceConfig {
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

impl From<FileSorterSourceConfigDataContainerVariant> for FileSorterSourceConfig {
    fn from(value: FileSorterSourceConfigDataContainerVariant) -> Self {
        Self::DataContainer(value)
    }
}

impl From<FileSorterSourceConfigHarborBucketVariant> for FileSorterSourceConfig {
    fn from(value: FileSorterSourceConfigHarborBucketVariant) -> Self {
        Self::HarborBucket(value)
    }
}

impl From<FileSorterSourceConfigExternalS3Variant> for FileSorterSourceConfig {
    fn from(value: FileSorterSourceConfigExternalS3Variant) -> Self {
        Self::ExternalS3(value)
    }
}

impl Serialize for FileSorterSourceConfig {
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

impl<'de> Deserialize<'de> for FileSorterSourceConfig {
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
