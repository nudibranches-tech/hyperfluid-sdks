// this file is @generated
use super::metrics_range::MetricsRange;

/// Body of a custom-metrics query.
#[derive(Clone, Debug, PartialEq)]
pub struct CustomMetricsQueryRequest {
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// A PromQL expression, at most 2000 characters. Every series selector in
    /// it is confined, server-side, to this app's own series.
    pub query: String,

    pub range: Option<Option<MetricsRange>>,

    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricsQueryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query: impl Into<String>) -> Self {
        Self {
            from: None,
            query: query.into(),
            range: None,
            to: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `from`.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(Some(from.into()));
        self
    }

    /// Sends `from` as `null`, clearing it.
    #[must_use]
    pub fn clear_from(mut self) -> Self {
        self.from = Some(None);
        self
    }

    /// Sets `range`.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(Some(range.into()));
        self
    }

    /// Sends `range` as `null`, clearing it.
    #[must_use]
    pub fn clear_range(mut self) -> Self {
        self.range = Some(None);
        self
    }

    /// Sets `to`.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(Some(to.into()));
        self
    }

    /// Sends `to` as `null`, clearing it.
    #[must_use]
    pub fn clear_to(mut self) -> Self {
        self.to = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CustomMetricsQueryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("from")?;
        let field_1 = fields.required("query")?;
        let field_2 = fields.nullable("range")?;
        let field_3 = fields.nullable("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            query: field_1,
            range: field_2,
            to: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomMetricsQueryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "from", &self.from)?;
        out.put("query", &self.query)?;
        crate::models::codec::put_some(out, "range", &self.range)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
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
