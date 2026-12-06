// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What approving would do to one grant slot of the requester.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlannedEffect {
    NewGrant,
    ExtendsGrant,
    MakesPermanent,
    AlreadyHeld,
    NewRoleBinding,
    ExtendsRoleBinding,
    OrgWideRole,
    ExtendsWiderGrant,
    SlotHeldWider,
    RoleChange,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlannedEffect {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NewGrant => "new_grant",
            Self::ExtendsGrant => "extends_grant",
            Self::MakesPermanent => "makes_permanent",
            Self::AlreadyHeld => "already_held",
            Self::NewRoleBinding => "new_role_binding",
            Self::ExtendsRoleBinding => "extends_role_binding",
            Self::OrgWideRole => "org_wide_role",
            Self::ExtendsWiderGrant => "extends_wider_grant",
            Self::SlotHeldWider => "slot_held_wider",
            Self::RoleChange => "role_change",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlannedEffect {
    fn from(value: &str) -> Self {
        match value {
            "new_grant" => Self::NewGrant,
            "extends_grant" => Self::ExtendsGrant,
            "makes_permanent" => Self::MakesPermanent,
            "already_held" => Self::AlreadyHeld,
            "new_role_binding" => Self::NewRoleBinding,
            "extends_role_binding" => Self::ExtendsRoleBinding,
            "org_wide_role" => Self::OrgWideRole,
            "extends_wider_grant" => Self::ExtendsWiderGrant,
            "slot_held_wider" => Self::SlotHeldWider,
            "role_change" => Self::RoleChange,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlannedEffect {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlannedEffect {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlannedEffect {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlannedEffect {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlannedEffect {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlannedEffect {
    fn encode(&self) -> String {
        self.to_string()
    }
}
