// this file is @generated

/// Use Mistral OCR API (api_key from ClassificationConfig.api_key)
#[derive(Clone, Debug, PartialEq)]
pub struct OcrProviderConfigMistralVariant {
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OcrProviderConfigMistralVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            r#type: "mistral".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OcrProviderConfigMistralVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#type: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OcrProviderConfigMistralVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OcrProviderConfigMistralVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OcrProviderConfigMistralVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `type` to `mistral`.
impl Default for OcrProviderConfigMistralVariant {
    fn default() -> Self {
        Self {
            r#type: "mistral".into(),
            extra: serde_json::Map::new(),
        }
    }
}
