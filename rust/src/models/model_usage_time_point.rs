// this file is @generated

/// One point of the consumption-over-time series, for a single model.
///
/// `ts` is the bucket timestamp (unix secs): the bucket start for History, the
/// step end for Realtime. The bucket width is in the `x-usage-step-seconds`
/// response header. A bucket carries one point per model that
/// saw traffic, so the chart can draw a series per model; a model with no usage
/// in a bucket is simply absent from it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelUsageTimePoint {
    pub input_tokens: i64,

    pub model: String,

    pub output_tokens: i64,

    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelUsageTimePoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(input_tokens: i64, model: impl Into<String>, output_tokens: i64, ts: i64) -> Self {
        Self {
            input_tokens,
            model: model.into(),
            output_tokens,
            ts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelUsageTimePoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("input_tokens")?;
        let field_1 = fields.required("model")?;
        let field_2 = fields.required("output_tokens")?;
        let field_3 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            input_tokens: field_0,
            model: field_1,
            output_tokens: field_2,
            ts: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelUsageTimePoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("input_tokens", &self.input_tokens)?;
        out.put("model", &self.model)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelUsageTimePoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelUsageTimePoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
