// this file is @generated
use serde::{Deserialize, Serialize};

/// A model in the catalog, in our units.
///
/// Token prices are micro-credits per million tokens; unit prices are
/// micro-credits per image / request / search. One credit is one US dollar of
/// upstream cost — see [`price`](super::price) for why none of this is a float.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogModel {
    pub available: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cache_read_micro_credits_per_mtok: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cache_write_micro_credits_per_mtok: Option<i64>,

    pub completion_micro_credits_per_mtok: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub context_length: Option<i32>,

    pub description: String,

    pub display_name: String,

    pub first_seen_at: chrono::DateTime<chrono::Utc>,

    /// The model quotes a different price above some prompt length. The tiers
    /// are in `pricing["overrides"]`.
    pub has_price_tiers: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_micro_credits_per_unit: Option<i64>,

    pub input_modalities: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub internal_reasoning_micro_credits_per_mtok: Option<i64>,

    pub last_seen_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_completion_tokens: Option<i32>,

    pub model_id: String,

    pub output_modalities: Vec<String>,

    pub pricing: std::collections::HashMap<String, serde_json::Value>,

    pub prompt_micro_credits_per_mtok: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub request_micro_credits_per_unit: Option<i64>,

    pub supported_parameters: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tokenizer: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub vendor: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub web_search_micro_credits_per_unit: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogModel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        completion_micro_credits_per_mtok: i64,
        description: impl Into<String>,
        display_name: impl Into<String>,
        first_seen_at: chrono::DateTime<chrono::Utc>,
        has_price_tiers: bool,
        input_modalities: Vec<String>,
        last_seen_at: chrono::DateTime<chrono::Utc>,
        model_id: impl Into<String>,
        output_modalities: Vec<String>,
        pricing: std::collections::HashMap<String, serde_json::Value>,
        prompt_micro_credits_per_mtok: i64,
        supported_parameters: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        vendor: impl Into<String>,
    ) -> Self {
        Self {
            available,
            cache_read_micro_credits_per_mtok: None,
            cache_write_micro_credits_per_mtok: None,
            completion_micro_credits_per_mtok,
            context_length: None,
            description: description.into(),
            display_name: display_name.into(),
            first_seen_at,
            has_price_tiers,
            image_micro_credits_per_unit: None,
            input_modalities,
            internal_reasoning_micro_credits_per_mtok: None,
            last_seen_at,
            max_completion_tokens: None,
            model_id: model_id.into(),
            output_modalities,
            pricing,
            prompt_micro_credits_per_mtok,
            request_micro_credits_per_unit: None,
            supported_parameters,
            tokenizer: None,
            updated_at,
            vendor: vendor.into(),
            web_search_micro_credits_per_unit: None,
            extra: serde_json::Map::new(),
        }
    }
}
