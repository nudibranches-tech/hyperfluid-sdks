// this file is @generated
use super::metrics_range::MetricsRange;

/// Body of a custom-metrics query.
#[derive(Clone, Debug, PartialEq)]
pub struct CustomMetricsQueryRequest {
    /// A PromQL expression, at most 2000 characters. Every series selector in
    /// it is confined, server-side, to this app's own series.
    pub query: String,

    pub range: MetricsRange,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricsQueryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query: impl Into<String>, range: impl Into<MetricsRange>) -> Self {
        Self {
            query: query.into(),
            range: range.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomMetricsQueryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("query")?;
        let field_1 = fields.required("range")?;
        let rest = fields.rest()?;
        Ok(Self {
            query: field_0,
            range: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomMetricsQueryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("query", &self.query)?;
        out.put("range", &self.range)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomMetricsQueryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomMetricsQueryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
