// this file is @generated
use super::{ai_usage_model_kind::AiUsageModelKind, ai_usage_principal_type::AiUsagePrincipalType};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsageBreakdownRow {
    /// Prompt tokens served from cache. `null` when nothing
    /// reported in the window, and on the hourly source.
    pub cached_input_tokens: Option<i64>,

    /// 4xx answers, guardrail blocks included. `null` on the hourly source.
    pub client_error_count: Option<i64>,

    pub decisions: i64,

    /// `null` on the hourly source.
    pub error_count: Option<i64>,

    pub input_tokens: i64,

    pub key: String,

    pub kind: Option<AiUsageModelKind>,

    pub label: String,

    /// `null` on the hourly source.
    pub latency_p95_ms: Option<f64>,

    pub organization_id: Option<uuid::Uuid>,

    pub organization_name: Option<String>,

    pub output_tokens: i64,

    pub principal_id: Option<String>,

    pub principal_type: Option<AiUsagePrincipalType>,

    pub request_count: i64,

    /// 5xx answers and upstream failures. `null` on the hourly source.
    pub server_error_count: Option<i64>,

    /// Organization slug, or the key prefix of an API key.
    pub sublabel: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsageBreakdownRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decisions: i64,
        input_tokens: i64,
        key: impl Into<String>,
        label: impl Into<String>,
        output_tokens: i64,
        request_count: i64,
    ) -> Self {
        Self {
            cached_input_tokens: None,
            client_error_count: None,
            decisions,
            error_count: None,
            input_tokens,
            key: key.into(),
            kind: None,
            label: label.into(),
            latency_p95_ms: None,
            organization_id: None,
            organization_name: None,
            output_tokens,
            principal_id: None,
            principal_type: None,
            request_count,
            server_error_count: None,
            sublabel: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsageBreakdownRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cached_input_tokens")?;
        let field_1 = fields.optional("client_error_count")?;
        let field_2 = fields.required("decisions")?;
        let field_3 = fields.optional("error_count")?;
        let field_4 = fields.required("input_tokens")?;
        let field_5 = fields.required("key")?;
        let field_6 = fields.optional("kind")?;
        let field_7 = fields.required("label")?;
        let field_8 = fields.optional("latency_p95_ms")?;
        let field_9 = fields.optional("organization_id")?;
        let field_10 = fields.optional("organization_name")?;
        let field_11 = fields.required("output_tokens")?;
        let field_12 = fields.optional("principal_id")?;
        let field_13 = fields.optional("principal_type")?;
        let field_14 = fields.required("request_count")?;
        let field_15 = fields.optional("server_error_count")?;
        let field_16 = fields.optional("sublabel")?;
        let rest = fields.rest()?;
        Ok(Self {
            cached_input_tokens: field_0,
            client_error_count: field_1,
            decisions: field_2,
            error_count: field_3,
            input_tokens: field_4,
            key: field_5,
            kind: field_6,
            label: field_7,
            latency_p95_ms: field_8,
            organization_id: field_9,
            organization_name: field_10,
            output_tokens: field_11,
            principal_id: field_12,
            principal_type: field_13,
            request_count: field_14,
            server_error_count: field_15,
            sublabel: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsageBreakdownRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cached_input_tokens", &self.cached_input_tokens)?;
        crate::models::codec::put_some(out, "client_error_count", &self.client_error_count)?;
        out.put("decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "error_count", &self.error_count)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "latency_p95_ms", &self.latency_p95_ms)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "organization_name", &self.organization_name)?;
        out.put("output_tokens", &self.output_tokens)?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        crate::models::codec::put_some(out, "principal_type", &self.principal_type)?;
        out.put("request_count", &self.request_count)?;
        crate::models::codec::put_some(out, "server_error_count", &self.server_error_count)?;
        crate::models::codec::put_some(out, "sublabel", &self.sublabel)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsageBreakdownRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsageBreakdownRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
