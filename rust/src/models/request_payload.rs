// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    request_payload_approval_rule_change_variant::RequestPayloadApprovalRuleChangeVariant,
    request_payload_feature_variant::RequestPayloadFeatureVariant,
    request_payload_llm_key_limit_variant::RequestPayloadLlmKeyLimitVariant,
    request_payload_permission_variant::RequestPayloadPermissionVariant,
    request_payload_quota_variant::RequestPayloadQuotaVariant,
    request_payload_role_change_variant::RequestPayloadRoleChangeVariant,
    request_payload_service_account_access_variant::RequestPayloadServiceAccountAccessVariant,
};
use crate::models::codec;

/// The typed body of a request.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum RequestPayload {
    Permission(RequestPayloadPermissionVariant),
    ApprovalRuleChange(RequestPayloadApprovalRuleChangeVariant),
    Feature(RequestPayloadFeatureVariant),
    Quota(RequestPayloadQuotaVariant),
    LlmKeyLimit(RequestPayloadLlmKeyLimitVariant),
    RoleChange(RequestPayloadRoleChangeVariant),
    ServiceAccountAccess(RequestPayloadServiceAccountAccessVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl RequestPayload {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Permission(_) => Some("permission"),
            Self::ApprovalRuleChange(_) => Some("approval_rule_change"),
            Self::Feature(_) => Some("feature"),
            Self::Quota(_) => Some("quota"),
            Self::LlmKeyLimit(_) => Some("llm_key_limit"),
            Self::RoleChange(_) => Some("role_change"),
            Self::ServiceAccountAccess(_) => Some("service_account_access"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<RequestPayloadPermissionVariant> for RequestPayload {
    fn from(value: RequestPayloadPermissionVariant) -> Self {
        Self::Permission(value)
    }
}

impl From<RequestPayloadApprovalRuleChangeVariant> for RequestPayload {
    fn from(value: RequestPayloadApprovalRuleChangeVariant) -> Self {
        Self::ApprovalRuleChange(value)
    }
}

impl From<RequestPayloadFeatureVariant> for RequestPayload {
    fn from(value: RequestPayloadFeatureVariant) -> Self {
        Self::Feature(value)
    }
}

impl From<RequestPayloadQuotaVariant> for RequestPayload {
    fn from(value: RequestPayloadQuotaVariant) -> Self {
        Self::Quota(value)
    }
}

impl From<RequestPayloadLlmKeyLimitVariant> for RequestPayload {
    fn from(value: RequestPayloadLlmKeyLimitVariant) -> Self {
        Self::LlmKeyLimit(value)
    }
}

impl From<RequestPayloadRoleChangeVariant> for RequestPayload {
    fn from(value: RequestPayloadRoleChangeVariant) -> Self {
        Self::RoleChange(value)
    }
}

impl From<RequestPayloadServiceAccountAccessVariant> for RequestPayload {
    fn from(value: RequestPayloadServiceAccountAccessVariant) -> Self {
        Self::ServiceAccountAccess(value)
    }
}

impl Serialize for RequestPayload {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Permission(value) => {
                codec::internally_tagged(serializer, "kind", "permission", value)
            }
            Self::ApprovalRuleChange(value) => {
                codec::internally_tagged(serializer, "kind", "approval_rule_change", value)
            }
            Self::Feature(value) => codec::internally_tagged(serializer, "kind", "feature", value),
            Self::Quota(value) => codec::internally_tagged(serializer, "kind", "quota", value),
            Self::LlmKeyLimit(value) => {
                codec::internally_tagged(serializer, "kind", "llm_key_limit", value)
            }
            Self::RoleChange(value) => {
                codec::internally_tagged(serializer, "kind", "role_change", value)
            }
            Self::ServiceAccountAccess(value) => {
                codec::internally_tagged(serializer, "kind", "service_account_access", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for RequestPayload {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "permission" => Self::Permission(codec::from_value(value)?),
            "approval_rule_change" => Self::ApprovalRuleChange(codec::from_value(value)?),
            "feature" => Self::Feature(codec::from_value(value)?),
            "quota" => Self::Quota(codec::from_value(value)?),
            "llm_key_limit" => Self::LlmKeyLimit(codec::from_value(value)?),
            "role_change" => Self::RoleChange(codec::from_value(value)?),
            "service_account_access" => Self::ServiceAccountAccess(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
