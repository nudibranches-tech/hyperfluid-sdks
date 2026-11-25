// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a [`PlatformUplinkEventLog`] records. Closed: each writer accepts
/// one subset ([`Self::subset`]) and refuses the others.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlatformUplinkAction {
    UplinkRead,
    Created,
    Updated,
    Paused,
    Resumed,
    Deleted,
    KeyRotationRequested,
    KeyPromotionRequested,
    SpecObserved,
    KeyCreated,
    KeyStaged,
    KeyRotationIgnoredPending,
    KeyPromoted,
    KeyPromotionRolledBack,
    KeyPromotionIgnored,
    KeyDeleted,
    Connected,
    Disconnected,
    Rejected,
    Paired,
    ClassesAccepted,
    ResyncReceived,
    ProtocolViolation,
    DaySent,
    QuotasSent,
    OrganizationsSent,
    CapacitySent,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlatformUplinkAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::UplinkRead => "uplink_read",
            Self::Created => "created",
            Self::Updated => "updated",
            Self::Paused => "paused",
            Self::Resumed => "resumed",
            Self::Deleted => "deleted",
            Self::KeyRotationRequested => "key_rotation_requested",
            Self::KeyPromotionRequested => "key_promotion_requested",
            Self::SpecObserved => "spec_observed",
            Self::KeyCreated => "key_created",
            Self::KeyStaged => "key_staged",
            Self::KeyRotationIgnoredPending => "key_rotation_ignored_pending",
            Self::KeyPromoted => "key_promoted",
            Self::KeyPromotionRolledBack => "key_promotion_rolled_back",
            Self::KeyPromotionIgnored => "key_promotion_ignored",
            Self::KeyDeleted => "key_deleted",
            Self::Connected => "connected",
            Self::Disconnected => "disconnected",
            Self::Rejected => "rejected",
            Self::Paired => "paired",
            Self::ClassesAccepted => "classes_accepted",
            Self::ResyncReceived => "resync_received",
            Self::ProtocolViolation => "protocol_violation",
            Self::DaySent => "day_sent",
            Self::QuotasSent => "quotas_sent",
            Self::OrganizationsSent => "organizations_sent",
            Self::CapacitySent => "capacity_sent",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlatformUplinkAction {
    fn from(value: &str) -> Self {
        match value {
            "uplink_read" => Self::UplinkRead,
            "created" => Self::Created,
            "updated" => Self::Updated,
            "paused" => Self::Paused,
            "resumed" => Self::Resumed,
            "deleted" => Self::Deleted,
            "key_rotation_requested" => Self::KeyRotationRequested,
            "key_promotion_requested" => Self::KeyPromotionRequested,
            "spec_observed" => Self::SpecObserved,
            "key_created" => Self::KeyCreated,
            "key_staged" => Self::KeyStaged,
            "key_rotation_ignored_pending" => Self::KeyRotationIgnoredPending,
            "key_promoted" => Self::KeyPromoted,
            "key_promotion_rolled_back" => Self::KeyPromotionRolledBack,
            "key_promotion_ignored" => Self::KeyPromotionIgnored,
            "key_deleted" => Self::KeyDeleted,
            "connected" => Self::Connected,
            "disconnected" => Self::Disconnected,
            "rejected" => Self::Rejected,
            "paired" => Self::Paired,
            "classes_accepted" => Self::ClassesAccepted,
            "resync_received" => Self::ResyncReceived,
            "protocol_violation" => Self::ProtocolViolation,
            "day_sent" => Self::DaySent,
            "quotas_sent" => Self::QuotasSent,
            "organizations_sent" => Self::OrganizationsSent,
            "capacity_sent" => Self::CapacitySent,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlatformUplinkAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlatformUplinkAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlatformUplinkAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlatformUplinkAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlatformUplinkAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlatformUplinkAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
