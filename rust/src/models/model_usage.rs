// this file is @generated

/// Token totals grouped by model.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelUsage {
    /// Seconds of audio this model transcribed in the window.
    pub audio_seconds: i64,

    /// Decisions this model answered in the window.
    pub decisions: i64,

    pub input_tokens: i64,

    pub model: String,

    pub output_tokens: i64,

    pub request_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audio_seconds: i64,
        decisions: i64,
        input_tokens: i64,
        model: impl Into<String>,
        output_tokens: i64,
        request_count: i64,
    ) -> Self {
        Self {
            audio_seconds,
            decisions,
            input_tokens,
            model: model.into(),
            output_tokens,
            request_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audio_seconds")?;
        let field_1 = fields.required("decisions")?;
        let field_2 = fields.required("input_tokens")?;
        let field_3 = fields.required("model")?;
        let field_4 = fields.required("output_tokens")?;
        let field_5 = fields.required("request_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            audio_seconds: field_0,
            decisions: field_1,
            input_tokens: field_2,
            model: field_3,
            output_tokens: field_4,
            request_count: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audio_seconds", &self.audio_seconds)?;
        out.put("decisions", &self.decisions)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("model", &self.model)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("request_count", &self.request_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
