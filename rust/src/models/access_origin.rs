// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    access_origin_direct_variant::AccessOriginDirectVariant,
    access_origin_invitation_variant::AccessOriginInvitationVariant,
    access_origin_request_variant::AccessOriginRequestVariant,
    access_origin_system_variant::AccessOriginSystemVariant,
    access_origin_unknown_variant::AccessOriginUnknownVariant,
};
use crate::models::codec;

/// Who wrote the access, and how.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum AccessOrigin {
    Request(AccessOriginRequestVariant),
    Direct(AccessOriginDirectVariant),
    Invitation(AccessOriginInvitationVariant),
    System(AccessOriginSystemVariant),
    Unknown(AccessOriginUnknownVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Other(serde_json::Value),
}

impl AccessOrigin {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Request(_) => Some("request"),
            Self::Direct(_) => Some("direct"),
            Self::Invitation(_) => Some("invitation"),
            Self::System(_) => Some("system"),
            Self::Unknown(_) => Some("unknown"),
            Self::Other(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<AccessOriginRequestVariant> for AccessOrigin {
    fn from(value: AccessOriginRequestVariant) -> Self {
        Self::Request(value)
    }
}

impl From<AccessOriginDirectVariant> for AccessOrigin {
    fn from(value: AccessOriginDirectVariant) -> Self {
        Self::Direct(value)
    }
}

impl From<AccessOriginInvitationVariant> for AccessOrigin {
    fn from(value: AccessOriginInvitationVariant) -> Self {
        Self::Invitation(value)
    }
}

impl From<AccessOriginSystemVariant> for AccessOrigin {
    fn from(value: AccessOriginSystemVariant) -> Self {
        Self::System(value)
    }
}

impl From<AccessOriginUnknownVariant> for AccessOrigin {
    fn from(value: AccessOriginUnknownVariant) -> Self {
        Self::Unknown(value)
    }
}

impl Serialize for AccessOrigin {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Request(value) => codec::internally_tagged(serializer, "kind", "request", value),
            Self::Direct(value) => codec::internally_tagged(serializer, "kind", "direct", value),
            Self::Invitation(value) => {
                codec::internally_tagged(serializer, "kind", "invitation", value)
            }
            Self::System(value) => codec::internally_tagged(serializer, "kind", "system", value),
            Self::Unknown(value) => codec::internally_tagged(serializer, "kind", "unknown", value),
            Self::Other(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for AccessOrigin {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "request" => Self::Request(codec::from_value(value)?),
            "direct" => Self::Direct(codec::from_value(value)?),
            "invitation" => Self::Invitation(codec::from_value(value)?),
            "system" => Self::System(codec::from_value(value)?),
            "unknown" => Self::Unknown(codec::from_value(value)?),
            _ => Self::Other(value),
        })
    }
}
