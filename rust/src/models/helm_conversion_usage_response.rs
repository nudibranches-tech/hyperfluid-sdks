// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionUsageResponse {
    pub cache_creation_input_tokens: i64,

    pub cache_read_input_tokens: i64,

    pub input_tokens: i64,

    pub output_tokens: i64,

    pub requests: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cache_creation_input_tokens: i64,
        cache_read_input_tokens: i64,
        input_tokens: i64,
        output_tokens: i64,
        requests: i64,
    ) -> Self {
        Self {
            cache_creation_input_tokens,
            cache_read_input_tokens,
            input_tokens,
            output_tokens,
            requests,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cache_creation_input_tokens")?;
        let field_1 = fields.required("cache_read_input_tokens")?;
        let field_2 = fields.required("input_tokens")?;
        let field_3 = fields.required("output_tokens")?;
        let field_4 = fields.required("requests")?;
        let rest = fields.rest()?;
        Ok(Self {
            cache_creation_input_tokens: field_0,
            cache_read_input_tokens: field_1,
            input_tokens: field_2,
            output_tokens: field_3,
            requests: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put(
            "cache_creation_input_tokens",
            &self.cache_creation_input_tokens,
        )?;
        out.put("cache_read_input_tokens", &self.cache_read_input_tokens)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("requests", &self.requests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
