// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsagePoint {
    pub input_tokens: i64,

    pub output_tokens: i64,

    pub request_count: i64,

    pub ts: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsagePoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        output_tokens: i64,
        request_count: i64,
        ts: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            input_tokens,
            output_tokens,
            request_count,
            ts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsagePoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("input_tokens")?;
        let field_1 = fields.required("output_tokens")?;
        let field_2 = fields.required("request_count")?;
        let field_3 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            input_tokens: field_0,
            output_tokens: field_1,
            request_count: field_2,
            ts: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsagePoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("input_tokens", &self.input_tokens)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("request_count", &self.request_count)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsagePoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsagePoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
