// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    backup_target_source_request_external_variant::BackupTargetSourceRequestExternalVariant,
    backup_target_source_request_internal_variant::BackupTargetSourceRequestInternalVariant,
};
use crate::models::codec;

/// Where the backup target writes to.
///
/// Variants are told apart by `mode`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum BackupTargetSourceRequest {
    Internal(BackupTargetSourceRequestInternalVariant),
    External(BackupTargetSourceRequestExternalVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl BackupTargetSourceRequest {
    /// The `mode` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Internal(_) => Some("internal"),
            Self::External(_) => Some("external"),
            Self::Unknown(value) => value.get("mode")?.as_str(),
        }
    }
}

impl From<BackupTargetSourceRequestInternalVariant> for BackupTargetSourceRequest {
    fn from(value: BackupTargetSourceRequestInternalVariant) -> Self {
        Self::Internal(value)
    }
}

impl From<BackupTargetSourceRequestExternalVariant> for BackupTargetSourceRequest {
    fn from(value: BackupTargetSourceRequestExternalVariant) -> Self {
        Self::External(value)
    }
}

impl Serialize for BackupTargetSourceRequest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Internal(value) => {
                codec::internally_tagged(serializer, "mode", "internal", value)
            }
            Self::External(value) => {
                codec::internally_tagged(serializer, "mode", "external", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for BackupTargetSourceRequest {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "mode")?;
        Ok(match tag.as_str() {
            "internal" => Self::Internal(codec::from_value(value)?),
            "external" => Self::External(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
