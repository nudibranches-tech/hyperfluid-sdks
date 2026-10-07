// this file is @generated
use serde::{Deserialize, Serialize};

use super::oci_registry_config_value::OciRegistryConfigValue;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecretValueOciRegistryConfigVariant {
    pub r#type: String,

    pub value: OciRegistryConfigValue,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretValueOciRegistryConfigVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(value: OciRegistryConfigValue) -> Self {
        Self {
            r#type: "oci_registry_config".into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}
