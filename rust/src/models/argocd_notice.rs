// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    argocd_notice_auto_sync_reenabled_outside_variant::ArgocdNoticeAutoSyncReenabledOutsideVariant,
    argocd_notice_paused_outside_hyperfluid_variant::ArgocdNoticePausedOutsideHyperfluidVariant,
    argocd_notice_revision_reverted_variant::ArgocdNoticeRevisionRevertedVariant,
    argocd_notice_sync_deferred_variant::ArgocdNoticeSyncDeferredVariant,
};
use crate::models::codec;

/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum ArgocdNotice {
    AutoSyncReenabledOutside(ArgocdNoticeAutoSyncReenabledOutsideVariant),
    RevisionReverted(ArgocdNoticeRevisionRevertedVariant),
    PausedOutsideHyperfluid(ArgocdNoticePausedOutsideHyperfluidVariant),
    SyncDeferred(ArgocdNoticeSyncDeferredVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl ArgocdNotice {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::AutoSyncReenabledOutside(_) => Some("auto_sync_reenabled_outside"),
            Self::RevisionReverted(_) => Some("revision_reverted"),
            Self::PausedOutsideHyperfluid(_) => Some("paused_outside_hyperfluid"),
            Self::SyncDeferred(_) => Some("sync_deferred"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<ArgocdNoticeAutoSyncReenabledOutsideVariant> for ArgocdNotice {
    fn from(value: ArgocdNoticeAutoSyncReenabledOutsideVariant) -> Self {
        Self::AutoSyncReenabledOutside(value)
    }
}

impl From<ArgocdNoticeRevisionRevertedVariant> for ArgocdNotice {
    fn from(value: ArgocdNoticeRevisionRevertedVariant) -> Self {
        Self::RevisionReverted(value)
    }
}

impl From<ArgocdNoticePausedOutsideHyperfluidVariant> for ArgocdNotice {
    fn from(value: ArgocdNoticePausedOutsideHyperfluidVariant) -> Self {
        Self::PausedOutsideHyperfluid(value)
    }
}

impl From<ArgocdNoticeSyncDeferredVariant> for ArgocdNotice {
    fn from(value: ArgocdNoticeSyncDeferredVariant) -> Self {
        Self::SyncDeferred(value)
    }
}

impl Serialize for ArgocdNotice {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::AutoSyncReenabledOutside(value) => {
                codec::internally_tagged(serializer, "kind", "auto_sync_reenabled_outside", value)
            }
            Self::RevisionReverted(value) => {
                codec::internally_tagged(serializer, "kind", "revision_reverted", value)
            }
            Self::PausedOutsideHyperfluid(value) => {
                codec::internally_tagged(serializer, "kind", "paused_outside_hyperfluid", value)
            }
            Self::SyncDeferred(value) => {
                codec::internally_tagged(serializer, "kind", "sync_deferred", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for ArgocdNotice {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "auto_sync_reenabled_outside" => {
                Self::AutoSyncReenabledOutside(codec::from_value(value)?)
            }
            "revision_reverted" => Self::RevisionReverted(codec::from_value(value)?),
            "paused_outside_hyperfluid" => Self::PausedOutsideHyperfluid(codec::from_value(value)?),
            "sync_deferred" => Self::SyncDeferred(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
