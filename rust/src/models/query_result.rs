// this file is @generated
use super::query_result_column::QueryResultColumn;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QueryResult {
    pub columns: Vec<QueryResultColumn>,

    pub execution_time_ms: i64,

    /// Whether the result holds more rows than `rows` does.
    pub has_more: bool,

    pub query_id: uuid::Uuid,

    pub rows: Vec<Vec<serde_json::Value>>,

    /// Rows read from the statement. It is stopped at 10,000 rows, so 10,000
    /// here means that it may have had more.
    pub total_rows: i64,

    pub trino_query_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<QueryResultColumn>,
        execution_time_ms: i64,
        has_more: bool,
        query_id: uuid::Uuid,
        rows: Vec<Vec<serde_json::Value>>,
        total_rows: i64,
    ) -> Self {
        Self {
            columns,
            execution_time_ms,
            has_more,
            query_id,
            rows,
            total_rows,
            trino_query_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QueryResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.required("execution_time_ms")?;
        let field_2 = fields.required("has_more")?;
        let field_3 = fields.required("query_id")?;
        let field_4 = fields.required("rows")?;
        let field_5 = fields.required("total_rows")?;
        let field_6 = fields.optional("trino_query_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            execution_time_ms: field_1,
            has_more: field_2,
            query_id: field_3,
            rows: field_4,
            total_rows: field_5,
            trino_query_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QueryResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        out.put("execution_time_ms", &self.execution_time_ms)?;
        out.put("has_more", &self.has_more)?;
        out.put("query_id", &self.query_id)?;
        out.put("rows", &self.rows)?;
        out.put("total_rows", &self.total_rows)?;
        crate::models::codec::put_some(out, "trino_query_id", &self.trino_query_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QueryResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QueryResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
