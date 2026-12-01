// this file is @generated

/// Totals of one window.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsageTotals {
    /// Organizations with at least one request in the window.
    pub active_organizations: i64,

    /// The part of `error_count` the caller caused: a 4xx, a guardrail block
    /// included. `null` on the hourly source.
    pub client_error_count: Option<i64>,

    /// Decisions answered on the public decision route.
    pub decisions: i64,

    /// Requests that did not succeed: any `status` other than 2xx and
    /// `client_disconnect`. `null` on the hourly source, which keeps no status.
    pub error_count: Option<i64>,

    pub input_tokens: i64,

    /// `null` on the hourly source.
    pub latency_p50_ms: Option<f64>,

    /// `null` on the hourly source.
    pub latency_p95_ms: Option<f64>,

    pub output_tokens: i64,

    pub request_count: i64,

    /// The part of `error_count` the platform or the model caused: a 5xx, an
    /// upstream timeout or failure. `null` on the hourly source.
    pub server_error_count: Option<i64>,

    pub total_tokens: i64,

    /// Time to first token. `null` on the hourly source.
    pub ttft_p95_ms: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsageTotals {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active_organizations: i64,
        decisions: i64,
        input_tokens: i64,
        output_tokens: i64,
        request_count: i64,
        total_tokens: i64,
    ) -> Self {
        Self {
            active_organizations,
            client_error_count: None,
            decisions,
            error_count: None,
            input_tokens,
            latency_p50_ms: None,
            latency_p95_ms: None,
            output_tokens,
            request_count,
            server_error_count: None,
            total_tokens,
            ttft_p95_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsageTotals {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active_organizations")?;
        let field_1 = fields.optional("client_error_count")?;
        let field_2 = fields.required("decisions")?;
        let field_3 = fields.optional("error_count")?;
        let field_4 = fields.required("input_tokens")?;
        let field_5 = fields.optional("latency_p50_ms")?;
        let field_6 = fields.optional("latency_p95_ms")?;
        let field_7 = fields.required("output_tokens")?;
        let field_8 = fields.required("request_count")?;
        let field_9 = fields.optional("server_error_count")?;
        let field_10 = fields.required("total_tokens")?;
        let field_11 = fields.optional("ttft_p95_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_organizations: field_0,
            client_error_count: field_1,
            decisions: field_2,
            error_count: field_3,
            input_tokens: field_4,
            latency_p50_ms: field_5,
            latency_p95_ms: field_6,
            output_tokens: field_7,
            request_count: field_8,
            server_error_count: field_9,
            total_tokens: field_10,
            ttft_p95_ms: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsageTotals {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active_organizations", &self.active_organizations)?;
        crate::models::codec::put_some(out, "client_error_count", &self.client_error_count)?;
        out.put("decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "error_count", &self.error_count)?;
        out.put("input_tokens", &self.input_tokens)?;
        crate::models::codec::put_some(out, "latency_p50_ms", &self.latency_p50_ms)?;
        crate::models::codec::put_some(out, "latency_p95_ms", &self.latency_p95_ms)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("request_count", &self.request_count)?;
        crate::models::codec::put_some(out, "server_error_count", &self.server_error_count)?;
        out.put("total_tokens", &self.total_tokens)?;
        crate::models::codec::put_some(out, "ttft_p95_ms", &self.ttft_p95_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsageTotals {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsageTotals {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
