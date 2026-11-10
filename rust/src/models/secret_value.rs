// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    secret_value_json_variant::SecretValueJsonVariant,
    secret_value_oci_registry_config_variant::SecretValueOciRegistryConfigVariant,
    secret_value_plaintext_variant::SecretValuePlaintextVariant,
};
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum SecretValue {
    Plaintext(SecretValuePlaintextVariant),
    Json(SecretValueJsonVariant),
    OciRegistryConfig(SecretValueOciRegistryConfigVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl SecretValue {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Plaintext(_) => Some("plaintext"),
            Self::Json(_) => Some("json"),
            Self::OciRegistryConfig(_) => Some("oci_registry_config"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<SecretValuePlaintextVariant> for SecretValue {
    fn from(value: SecretValuePlaintextVariant) -> Self {
        Self::Plaintext(value)
    }
}

impl From<SecretValueJsonVariant> for SecretValue {
    fn from(value: SecretValueJsonVariant) -> Self {
        Self::Json(value)
    }
}

impl From<SecretValueOciRegistryConfigVariant> for SecretValue {
    fn from(value: SecretValueOciRegistryConfigVariant) -> Self {
        Self::OciRegistryConfig(value)
    }
}

impl Serialize for SecretValue {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Plaintext(value) => {
                codec::internally_tagged(serializer, "type", "plaintext", value)
            }
            Self::Json(value) => codec::internally_tagged(serializer, "type", "json", value),
            Self::OciRegistryConfig(value) => {
                codec::internally_tagged(serializer, "type", "oci_registry_config", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for SecretValue {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "plaintext" => Self::Plaintext(codec::from_value(value)?),
            "json" => Self::Json(codec::from_value(value)?),
            "oci_registry_config" => Self::OciRegistryConfig(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
