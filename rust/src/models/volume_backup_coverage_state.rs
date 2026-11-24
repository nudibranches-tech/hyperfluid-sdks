// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VolumeBackupCoverageState {
    Covered,
    Uncovered,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VolumeBackupCoverageState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Covered => "Covered",
            Self::Uncovered => "Uncovered",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VolumeBackupCoverageState {
    fn from(value: &str) -> Self {
        match value {
            "Covered" => Self::Covered,
            "Uncovered" => Self::Uncovered,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VolumeBackupCoverageState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VolumeBackupCoverageState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VolumeBackupCoverageState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VolumeBackupCoverageState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VolumeBackupCoverageState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VolumeBackupCoverageState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
