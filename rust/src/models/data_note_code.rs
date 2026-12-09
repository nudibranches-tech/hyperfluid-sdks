// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataNoteCode {
    FieldAdded,
    FieldAddedRequired,
    FieldRemoved,
    EntityAdded,
    EntityRemoved,
    StateRemoved,
    AppMissing,
    WillReset,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DataNoteCode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::FieldAdded => "field_added",
            Self::FieldAddedRequired => "field_added_required",
            Self::FieldRemoved => "field_removed",
            Self::EntityAdded => "entity_added",
            Self::EntityRemoved => "entity_removed",
            Self::StateRemoved => "state_removed",
            Self::AppMissing => "app_missing",
            Self::WillReset => "will_reset",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DataNoteCode {
    fn from(value: &str) -> Self {
        match value {
            "field_added" => Self::FieldAdded,
            "field_added_required" => Self::FieldAddedRequired,
            "field_removed" => Self::FieldRemoved,
            "entity_added" => Self::EntityAdded,
            "entity_removed" => Self::EntityRemoved,
            "state_removed" => Self::StateRemoved,
            "app_missing" => Self::AppMissing,
            "will_reset" => Self::WillReset,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DataNoteCode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DataNoteCode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DataNoteCode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DataNoteCode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DataNoteCode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DataNoteCode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
