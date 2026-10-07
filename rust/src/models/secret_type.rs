// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The type of value stored in the secret.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SecretType {
    Plaintext,
    Json,
    OciRegistryConfig,
    ScmCredential,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SecretType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Plaintext => "plaintext",
            Self::Json => "json",
            Self::OciRegistryConfig => "oci_registry_config",
            Self::ScmCredential => "scm_credential",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SecretType {
    fn from(value: &str) -> Self {
        match value {
            "plaintext" => Self::Plaintext,
            "json" => Self::Json,
            "oci_registry_config" => Self::OciRegistryConfig,
            "scm_credential" => Self::ScmCredential,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl fmt::Display for SecretType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SecretType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SecretType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SecretType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
