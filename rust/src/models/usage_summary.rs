// this file is @generated
use super::usage_source::UsageSource;

/// Aggregate token totals for a query window.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UsageSummary {
    /// Seconds of audio transcribed in the window.
    pub audio_seconds: i64,

    /// Decisions answered in the window: one per question of a successful
    /// decision request.
    pub decisions: i64,

    pub input_tokens: i64,

    pub output_tokens: i64,

    pub request_count: i64,

    pub source: UsageSource,

    pub total_tokens: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UsageSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audio_seconds: i64,
        decisions: i64,
        input_tokens: i64,
        output_tokens: i64,
        request_count: i64,
        source: impl Into<UsageSource>,
        total_tokens: i64,
    ) -> Self {
        Self {
            audio_seconds,
            decisions,
            input_tokens,
            output_tokens,
            request_count,
            source: source.into(),
            total_tokens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UsageSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audio_seconds")?;
        let field_1 = fields.required("decisions")?;
        let field_2 = fields.required("input_tokens")?;
        let field_3 = fields.required("output_tokens")?;
        let field_4 = fields.required("request_count")?;
        let field_5 = fields.required("source")?;
        let field_6 = fields.required("total_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            audio_seconds: field_0,
            decisions: field_1,
            input_tokens: field_2,
            output_tokens: field_3,
            request_count: field_4,
            source: field_5,
            total_tokens: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UsageSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audio_seconds", &self.audio_seconds)?;
        out.put("decisions", &self.decisions)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("request_count", &self.request_count)?;
        out.put("source", &self.source)?;
        out.put("total_tokens", &self.total_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UsageSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UsageSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
