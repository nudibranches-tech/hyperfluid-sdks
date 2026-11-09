// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    ocr_provider_config_local_variant::OcrProviderConfigLocalVariant,
    ocr_provider_config_mistral_variant::OcrProviderConfigMistralVariant,
};
use crate::models::codec;

/// OCR provider configuration for PDF processing
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum OcrProviderConfig {
    Mistral(OcrProviderConfigMistralVariant),
    Local(OcrProviderConfigLocalVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl OcrProviderConfig {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Mistral(_) => Some("mistral"),
            Self::Local(_) => Some("local"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<OcrProviderConfigMistralVariant> for OcrProviderConfig {
    fn from(value: OcrProviderConfigMistralVariant) -> Self {
        Self::Mistral(value)
    }
}

impl From<OcrProviderConfigLocalVariant> for OcrProviderConfig {
    fn from(value: OcrProviderConfigLocalVariant) -> Self {
        Self::Local(value)
    }
}

impl Serialize for OcrProviderConfig {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Mistral(value) => codec::internally_tagged(serializer, "type", "mistral", value),
            Self::Local(value) => codec::internally_tagged(serializer, "type", "local", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for OcrProviderConfig {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "mistral" => Self::Mistral(codec::from_value(value)?),
            "local" => Self::Local(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
