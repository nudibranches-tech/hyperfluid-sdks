// this file is @generated
use super::{label::Label, ocr_provider_config::OcrProviderConfig, secret_ref::SecretRef};

/// Classification configuration for AI processing
#[derive(Clone, Debug, PartialEq)]
pub struct ClassificationConfig {
    /// API key for the AI model (e.g., Mistral), as a literal.
    ///
    /// Optional since #3691: a caller may send `api_key_secret` instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged.
    pub api_key: Option<String>,

    pub api_key_secret: Option<SecretRef>,

    /// Document classification labels (supports both static and dynamic labels)
    pub labels: Vec<Label>,

    /// Hard cap on document content (in chars) sent to the LLM per request.
    /// Oversize content is reduced via map-reduce summarization. Uses the
    /// executor's library default (120_000) when absent.
    ///
    /// The cap is in characters while the model bounds its input in tokens, so
    /// the safe value depends on the corpus: dense text (OCR'd accounting
    /// tables, amounts, dates, accented French) costs more tokens per character
    /// than the default assumes, and the default then overflows the context
    /// window. Lower it for such a corpus; raise it for a wider-context model.
    pub max_content_chars: Option<i64>,

    /// Base URL for the model API. Defaults to Mistral API when not set.
    /// Set to a vLLM/KServe endpoint for self-hosted models (e.g., "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1").
    pub model_base_url: Option<String>,

    /// Model name (e.g., "mistral-large-latest")
    pub model_name: String,

    pub ocr_provider: Option<OcrProviderConfig>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ClassificationConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(labels: Vec<Label>, model_name: impl Into<String>) -> Self {
        Self {
            api_key: None,
            api_key_secret: None,
            labels,
            max_content_chars: None,
            model_base_url: None,
            model_name: model_name.into(),
            ocr_provider: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `api_key`.
    #[must_use]
    pub fn api_key(mut self, api_key: impl Into<String>) -> Self {
        self.api_key = Some(api_key.into());
        self
    }

    /// Sets `api_key_secret`.
    #[must_use]
    pub fn api_key_secret(mut self, api_key_secret: impl Into<SecretRef>) -> Self {
        self.api_key_secret = Some(api_key_secret.into());
        self
    }

    /// Sets `max_content_chars`.
    #[must_use]
    pub fn max_content_chars(mut self, max_content_chars: impl Into<i64>) -> Self {
        self.max_content_chars = Some(max_content_chars.into());
        self
    }

    /// Sets `model_base_url`.
    #[must_use]
    pub fn model_base_url(mut self, model_base_url: impl Into<String>) -> Self {
        self.model_base_url = Some(model_base_url.into());
        self
    }

    /// Sets `ocr_provider`.
    #[must_use]
    pub fn ocr_provider(mut self, ocr_provider: impl Into<OcrProviderConfig>) -> Self {
        self.ocr_provider = Some(ocr_provider.into());
        self
    }
}

impl crate::models::codec::Decode for ClassificationConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key")?;
        let field_1 = fields.optional("api_key_secret")?;
        let field_2 = fields.required("labels")?;
        let field_3 = fields.optional("max_content_chars")?;
        let field_4 = fields.optional("model_base_url")?;
        let field_5 = fields.required("model_name")?;
        let field_6 = fields.optional("ocr_provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key: field_0,
            api_key_secret: field_1,
            labels: field_2,
            max_content_chars: field_3,
            model_base_url: field_4,
            model_name: field_5,
            ocr_provider: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ClassificationConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key", &self.api_key)?;
        crate::models::codec::put_some(out, "api_key_secret", &self.api_key_secret)?;
        out.put("labels", &self.labels)?;
        crate::models::codec::put_some(out, "max_content_chars", &self.max_content_chars)?;
        crate::models::codec::put_some(out, "model_base_url", &self.model_base_url)?;
        out.put("model_name", &self.model_name)?;
        crate::models::codec::put_some(out, "ocr_provider", &self.ocr_provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ClassificationConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ClassificationConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
