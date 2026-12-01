// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostOverviewResponse {
    pub distinct_principals: i64,

    pub distinct_tables: i64,

    pub end: i64,

    pub error_rate: f64,

    pub p50_duration_ms: Option<f64>,

    pub p95_duration_ms: Option<f64>,

    pub p99_duration_ms: Option<f64>,

    /// The preset read (`1h`…), or `custom` for an explicit `from`/`to`.
    pub range: String,

    pub start: i64,

    /// `None` under the same empty-window rule as `total_rows`; also honestly
    /// PARTIAL by construction — `bytes_scanned` is Trino-only (ADR-0022:
    /// null on graphql/fts/vector paths), so a non-`None` value still
    /// undercounts non-Trino consumption.
    pub total_bytes: Option<i64>,

    pub total_queries: i64,

    /// `None` when the window has zero matching events.
    pub total_rows: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostOverviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        distinct_principals: i64,
        distinct_tables: i64,
        end: i64,
        error_rate: f64,
        range: impl Into<String>,
        start: i64,
        total_queries: i64,
    ) -> Self {
        Self {
            distinct_principals,
            distinct_tables,
            end,
            error_rate,
            p50_duration_ms: None,
            p95_duration_ms: None,
            p99_duration_ms: None,
            range: range.into(),
            start,
            total_bytes: None,
            total_queries,
            total_rows: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostOverviewResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("distinct_principals")?;
        let field_1 = fields.required("distinct_tables")?;
        let field_2 = fields.required("end")?;
        let field_3 = fields.required("error_rate")?;
        let field_4 = fields.optional("p50_duration_ms")?;
        let field_5 = fields.optional("p95_duration_ms")?;
        let field_6 = fields.optional("p99_duration_ms")?;
        let field_7 = fields.required("range")?;
        let field_8 = fields.required("start")?;
        let field_9 = fields.optional("total_bytes")?;
        let field_10 = fields.required("total_queries")?;
        let field_11 = fields.optional("total_rows")?;
        let rest = fields.rest()?;
        Ok(Self {
            distinct_principals: field_0,
            distinct_tables: field_1,
            end: field_2,
            error_rate: field_3,
            p50_duration_ms: field_4,
            p95_duration_ms: field_5,
            p99_duration_ms: field_6,
            range: field_7,
            start: field_8,
            total_bytes: field_9,
            total_queries: field_10,
            total_rows: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostOverviewResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("distinct_principals", &self.distinct_principals)?;
        out.put("distinct_tables", &self.distinct_tables)?;
        out.put("end", &self.end)?;
        out.put("error_rate", &self.error_rate)?;
        crate::models::codec::put_some(out, "p50_duration_ms", &self.p50_duration_ms)?;
        crate::models::codec::put_some(out, "p95_duration_ms", &self.p95_duration_ms)?;
        crate::models::codec::put_some(out, "p99_duration_ms", &self.p99_duration_ms)?;
        out.put("range", &self.range)?;
        out.put("start", &self.start)?;
        crate::models::codec::put_some(out, "total_bytes", &self.total_bytes)?;
        out.put("total_queries", &self.total_queries)?;
        crate::models::codec::put_some(out, "total_rows", &self.total_rows)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostOverviewResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostOverviewResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
