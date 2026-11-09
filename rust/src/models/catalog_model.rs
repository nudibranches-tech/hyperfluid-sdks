// this file is @generated

/// A model in the catalog, in our units.
///
/// Token prices are micro-credits per million tokens; unit prices are
/// micro-credits per image / request / search. One credit is one US dollar of
/// upstream cost — see [`price`](super::price) for why none of this is a float.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogModel {
    pub available: bool,

    pub cache_read_micro_credits_per_mtok: Option<i64>,

    pub cache_write_micro_credits_per_mtok: Option<i64>,

    pub completion_micro_credits_per_mtok: i64,

    pub context_length: Option<i32>,

    pub description: String,

    pub display_name: String,

    pub first_seen_at: chrono::DateTime<chrono::Utc>,

    /// The model quotes a different price above some prompt length. The tiers
    /// are in `pricing["overrides"]`.
    pub has_price_tiers: bool,

    pub image_micro_credits_per_unit: Option<i64>,

    pub input_modalities: Vec<String>,

    pub internal_reasoning_micro_credits_per_mtok: Option<i64>,

    pub last_seen_at: chrono::DateTime<chrono::Utc>,

    pub max_completion_tokens: Option<i32>,

    pub model_id: String,

    pub output_modalities: Vec<String>,

    pub pricing: std::collections::HashMap<String, serde_json::Value>,

    pub prompt_micro_credits_per_mtok: i64,

    pub request_micro_credits_per_unit: Option<i64>,

    pub supported_parameters: Vec<String>,

    pub tokenizer: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub vendor: String,

    pub web_search_micro_credits_per_unit: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for CatalogModel {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("cache_read_micro_credits_per_mtok")?;
        let field_2 = fields.optional("cache_write_micro_credits_per_mtok")?;
        let field_3 = fields.required("completion_micro_credits_per_mtok")?;
        let field_4 = fields.optional("context_length")?;
        let field_5 = fields.required("description")?;
        let field_6 = fields.required("display_name")?;
        let field_7 = fields.required("first_seen_at")?;
        let field_8 = fields.required("has_price_tiers")?;
        let field_9 = fields.optional("image_micro_credits_per_unit")?;
        let field_10 = fields.required("input_modalities")?;
        let field_11 = fields.optional("internal_reasoning_micro_credits_per_mtok")?;
        let field_12 = fields.required("last_seen_at")?;
        let field_13 = fields.optional("max_completion_tokens")?;
        let field_14 = fields.required("model_id")?;
        let field_15 = fields.required("output_modalities")?;
        let field_16 = fields.required("pricing")?;
        let field_17 = fields.required("prompt_micro_credits_per_mtok")?;
        let field_18 = fields.optional("request_micro_credits_per_unit")?;
        let field_19 = fields.required("supported_parameters")?;
        let field_20 = fields.optional("tokenizer")?;
        let field_21 = fields.required("updated_at")?;
        let field_22 = fields.required("vendor")?;
        let field_23 = fields.optional("web_search_micro_credits_per_unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            cache_read_micro_credits_per_mtok: field_1,
            cache_write_micro_credits_per_mtok: field_2,
            completion_micro_credits_per_mtok: field_3,
            context_length: field_4,
            description: field_5,
            display_name: field_6,
            first_seen_at: field_7,
            has_price_tiers: field_8,
            image_micro_credits_per_unit: field_9,
            input_modalities: field_10,
            internal_reasoning_micro_credits_per_mtok: field_11,
            last_seen_at: field_12,
            max_completion_tokens: field_13,
            model_id: field_14,
            output_modalities: field_15,
            pricing: field_16,
            prompt_micro_credits_per_mtok: field_17,
            request_micro_credits_per_unit: field_18,
            supported_parameters: field_19,
            tokenizer: field_20,
            updated_at: field_21,
            vendor: field_22,
            web_search_micro_credits_per_unit: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogModel {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(
            out,
            "cache_read_micro_credits_per_mtok",
            &self.cache_read_micro_credits_per_mtok,
        )?;
        crate::models::codec::put_some(
            out,
            "cache_write_micro_credits_per_mtok",
            &self.cache_write_micro_credits_per_mtok,
        )?;
        out.put(
            "completion_micro_credits_per_mtok",
            &self.completion_micro_credits_per_mtok,
        )?;
        crate::models::codec::put_some(out, "context_length", &self.context_length)?;
        out.put("description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("first_seen_at", &self.first_seen_at)?;
        out.put("has_price_tiers", &self.has_price_tiers)?;
        crate::models::codec::put_some(
            out,
            "image_micro_credits_per_unit",
            &self.image_micro_credits_per_unit,
        )?;
        out.put("input_modalities", &self.input_modalities)?;
        crate::models::codec::put_some(
            out,
            "internal_reasoning_micro_credits_per_mtok",
            &self.internal_reasoning_micro_credits_per_mtok,
        )?;
        out.put("last_seen_at", &self.last_seen_at)?;
        crate::models::codec::put_some(out, "max_completion_tokens", &self.max_completion_tokens)?;
        out.put("model_id", &self.model_id)?;
        out.put("output_modalities", &self.output_modalities)?;
        out.put("pricing", &self.pricing)?;
        out.put(
            "prompt_micro_credits_per_mtok",
            &self.prompt_micro_credits_per_mtok,
        )?;
        crate::models::codec::put_some(
            out,
            "request_micro_credits_per_unit",
            &self.request_micro_credits_per_unit,
        )?;
        out.put("supported_parameters", &self.supported_parameters)?;
        crate::models::codec::put_some(out, "tokenizer", &self.tokenizer)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("vendor", &self.vendor)?;
        crate::models::codec::put_some(
            out,
            "web_search_micro_credits_per_unit",
            &self.web_search_micro_credits_per_unit,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogModel {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogModel {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
