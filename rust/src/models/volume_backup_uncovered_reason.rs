// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a volume is not backed up, in the tenant's terms: every reason the platform has to fix
/// is `PausedByPlatform`, so no operator detail (classes, repositories) leaks.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeBackupUncoveredReason {
    NotEnabled,
    DatabaseVolume,
    BlockVolume,
    PausedByPlatform,
    BackupTargetUnavailable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeBackupUncoveredReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotEnabled => "NotEnabled",
            Self::DatabaseVolume => "DatabaseVolume",
            Self::BlockVolume => "BlockVolume",
            Self::PausedByPlatform => "PausedByPlatform",
            Self::BackupTargetUnavailable => "BackupTargetUnavailable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeBackupUncoveredReason {
    fn from(value: &str) -> Self {
        match value {
            "NotEnabled" => Self::NotEnabled,
            "DatabaseVolume" => Self::DatabaseVolume,
            "BlockVolume" => Self::BlockVolume,
            "PausedByPlatform" => Self::PausedByPlatform,
            "BackupTargetUnavailable" => Self::BackupTargetUnavailable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeBackupUncoveredReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeBackupUncoveredReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeBackupUncoveredReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeBackupUncoveredReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeBackupUncoveredReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeBackupUncoveredReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
