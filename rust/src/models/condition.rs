// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    condition_principal_attribute_equals_variant::ConditionPrincipalAttributeEqualsVariant,
    condition_request_attribute_equals_variant::ConditionRequestAttributeEqualsVariant,
};
use crate::models::codec;

/// An optional predicate that gates whether a grant applies, evaluated at
/// decision time against the principal's attributes (ABAC) or the request
/// context derived from the call's payload.
///
/// The tagged representation lets new context sources be added without
/// reshaping stored grants. Matching is membership-based: a key may carry
/// multiple values (a user holding `region::occitanie` and `region::paris`, or
/// a create request tagging several labels), and the condition holds when
/// `value` is among them.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum Condition {
    PrincipalAttributeEquals(ConditionPrincipalAttributeEqualsVariant),
    RequestAttributeEquals(ConditionRequestAttributeEqualsVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl Condition {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::PrincipalAttributeEquals(_) => Some("principal_attribute_equals"),
            Self::RequestAttributeEquals(_) => Some("request_attribute_equals"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<ConditionPrincipalAttributeEqualsVariant> for Condition {
    fn from(value: ConditionPrincipalAttributeEqualsVariant) -> Self {
        Self::PrincipalAttributeEquals(value)
    }
}

impl From<ConditionRequestAttributeEqualsVariant> for Condition {
    fn from(value: ConditionRequestAttributeEqualsVariant) -> Self {
        Self::RequestAttributeEquals(value)
    }
}

impl Serialize for Condition {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::PrincipalAttributeEquals(value) => {
                codec::internally_tagged(serializer, "kind", "principal_attribute_equals", value)
            }
            Self::RequestAttributeEquals(value) => {
                codec::internally_tagged(serializer, "kind", "request_attribute_equals", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for Condition {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "principal_attribute_equals" => {
                Self::PrincipalAttributeEquals(codec::from_value(value)?)
            }
            "request_attribute_equals" => Self::RequestAttributeEquals(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
