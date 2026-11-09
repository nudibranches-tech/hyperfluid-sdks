// this file is @generated

/// Timeout range the execute endpoint accepts, in seconds.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TinyQueryLimitsResponse {
    pub default_timeout_seconds: i64,

    pub max_timeout_seconds: i64,

    pub min_timeout_seconds: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TinyQueryLimitsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_timeout_seconds: i64,
        max_timeout_seconds: i64,
        min_timeout_seconds: i64,
    ) -> Self {
        Self {
            default_timeout_seconds,
            max_timeout_seconds,
            min_timeout_seconds,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TinyQueryLimitsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("default_timeout_seconds")?;
        let field_1 = fields.required("max_timeout_seconds")?;
        let field_2 = fields.required("min_timeout_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_timeout_seconds: field_0,
            max_timeout_seconds: field_1,
            min_timeout_seconds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TinyQueryLimitsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("default_timeout_seconds", &self.default_timeout_seconds)?;
        out.put("max_timeout_seconds", &self.max_timeout_seconds)?;
        out.put("min_timeout_seconds", &self.min_timeout_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TinyQueryLimitsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TinyQueryLimitsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
