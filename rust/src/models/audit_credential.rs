// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    audit_credential_api_key_variant::AuditCredentialApiKeyVariant,
    audit_credential_service_account_variant::AuditCredentialServiceAccountVariant,
};
use crate::models::codec;

/// Whose credential made the call. The console resolves the organization and
/// the actor from it.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum AuditCredential {
    ApiKey(AuditCredentialApiKeyVariant),
    ServiceAccount(AuditCredentialServiceAccountVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl AuditCredential {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::ApiKey(_) => Some("api_key"),
            Self::ServiceAccount(_) => Some("service_account"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<AuditCredentialApiKeyVariant> for AuditCredential {
    fn from(value: AuditCredentialApiKeyVariant) -> Self {
        Self::ApiKey(value)
    }
}

impl From<AuditCredentialServiceAccountVariant> for AuditCredential {
    fn from(value: AuditCredentialServiceAccountVariant) -> Self {
        Self::ServiceAccount(value)
    }
}

impl Serialize for AuditCredential {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::ApiKey(value) => codec::internally_tagged(serializer, "type", "api_key", value),
            Self::ServiceAccount(value) => {
                codec::internally_tagged(serializer, "type", "service_account", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for AuditCredential {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "api_key" => Self::ApiKey(codec::from_value(value)?),
            "service_account" => Self::ServiceAccount(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
