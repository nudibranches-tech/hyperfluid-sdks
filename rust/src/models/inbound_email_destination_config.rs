// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    inbound_email_destination_config_data_container_variant::InboundEmailDestinationConfigDataContainerVariant,
    inbound_email_destination_config_external_s3_variant::InboundEmailDestinationConfigExternalS3Variant,
    inbound_email_destination_config_harbor_bucket_variant::InboundEmailDestinationConfigHarborBucketVariant,
};
use crate::models::codec;

/// S3 destination for an inbound email pipeline.
///
/// Two variants are accepted:
///
/// * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
///
/// * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
///   The bucket must exist and be Ready. No legacy fallback.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum InboundEmailDestinationConfig {
    DataContainer(InboundEmailDestinationConfigDataContainerVariant),
    HarborBucket(InboundEmailDestinationConfigHarborBucketVariant),
    ExternalS3(InboundEmailDestinationConfigExternalS3Variant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl InboundEmailDestinationConfig {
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

impl From<InboundEmailDestinationConfigDataContainerVariant> for InboundEmailDestinationConfig {
    fn from(value: InboundEmailDestinationConfigDataContainerVariant) -> Self {
        Self::DataContainer(value)
    }
}

impl From<InboundEmailDestinationConfigHarborBucketVariant> for InboundEmailDestinationConfig {
    fn from(value: InboundEmailDestinationConfigHarborBucketVariant) -> Self {
        Self::HarborBucket(value)
    }
}

impl From<InboundEmailDestinationConfigExternalS3Variant> for InboundEmailDestinationConfig {
    fn from(value: InboundEmailDestinationConfigExternalS3Variant) -> Self {
        Self::ExternalS3(value)
    }
}

impl Serialize for InboundEmailDestinationConfig {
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

impl<'de> Deserialize<'de> for InboundEmailDestinationConfig {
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
