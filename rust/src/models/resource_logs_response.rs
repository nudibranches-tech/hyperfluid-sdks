// this file is @generated
use super::{
    histogram_bucket_dto::HistogramBucketDto, log_entry_dto::LogEntryDto,
    log_source_dto::LogSourceDto, logs_parts_dto::LogsPartsDto, metrics_range::MetricsRange,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceLogsResponse {
    pub end: i64,

    /// Log entries, newest first.
    pub entries: Vec<LogEntryDto>,

    /// Volume-over-time histogram buckets, ascending by time — for the bar
    /// chart above the entries. Reflects the active search/level/pod/container
    /// filters and the query window. Best-effort: empty when the facet query
    /// returned nothing or failed.
    pub histogram: Vec<HistogramBucketDto>,

    /// Effective (clamped) entry cap applied to this query.
    pub limit: i32,

    pub parts: Option<LogsPartsDto>,

    pub range: MetricsRange,

    pub resource_id: String,

    pub resource_type: String,

    /// Distinct (pod, container) sources present in scope, most active first —
    /// for the UI source filter. Best-effort: empty when the facet query
    /// returned nothing or failed.
    pub sources: Vec<LogSourceDto>,

    pub start: i64,

    /// True when the backend returned `limit` entries — older matching
    /// entries likely exist beyond the cap.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceLogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        entries: Vec<LogEntryDto>,
        histogram: Vec<HistogramBucketDto>,
        limit: i32,
        range: impl Into<MetricsRange>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
        sources: Vec<LogSourceDto>,
        start: i64,
        truncated: bool,
    ) -> Self {
        Self {
            end,
            entries,
            histogram,
            limit,
            parts: None,
            range: range.into(),
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            sources,
            start,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceLogsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("entries")?;
        let field_2 = fields.required("histogram")?;
        let field_3 = fields.required("limit")?;
        let field_4 = fields.optional("parts")?;
        let field_5 = fields.required("range")?;
        let field_6 = fields.required("resource_id")?;
        let field_7 = fields.required("resource_type")?;
        let field_8 = fields.required("sources")?;
        let field_9 = fields.required("start")?;
        let field_10 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            entries: field_1,
            histogram: field_2,
            limit: field_3,
            parts: field_4,
            range: field_5,
            resource_id: field_6,
            resource_type: field_7,
            sources: field_8,
            start: field_9,
            truncated: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceLogsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("entries", &self.entries)?;
        out.put("histogram", &self.histogram)?;
        out.put("limit", &self.limit)?;
        crate::models::codec::put_some(out, "parts", &self.parts)?;
        out.put("range", &self.range)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("resource_type", &self.resource_type)?;
        out.put("sources", &self.sources)?;
        out.put("start", &self.start)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceLogsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceLogsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
