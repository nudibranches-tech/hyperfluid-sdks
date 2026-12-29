// this file is @generated
use super::flink_sql_column_dto::FlinkSqlColumnDto;

/// One page of an operation's results.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkSqlResultsResponse {
    pub columns: Vec<FlinkSqlColumnDto>,

    pub end_of_stream: bool,

    /// Pass it as `token` to fetch the next page; absent when there is no next page.
    pub next_token: Option<String>,

    /// One array per row, one JSON value per column. At most 1000 rows per operation.
    pub rows: Vec<Vec<std::collections::HashMap<String, serde_json::Value>>>,

    /// Rows were dropped to stay within the 1000-row cap. No page follows.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkSqlResultsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<FlinkSqlColumnDto>,
        end_of_stream: bool,
        rows: Vec<Vec<std::collections::HashMap<String, serde_json::Value>>>,
        truncated: bool,
    ) -> Self {
        Self {
            columns,
            end_of_stream,
            next_token: None,
            rows,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkSqlResultsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.required("end_of_stream")?;
        let field_2 = fields.optional("next_token")?;
        let field_3 = fields.required("rows")?;
        let field_4 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            end_of_stream: field_1,
            next_token: field_2,
            rows: field_3,
            truncated: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkSqlResultsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        out.put("end_of_stream", &self.end_of_stream)?;
        crate::models::codec::put_some(out, "next_token", &self.next_token)?;
        out.put("rows", &self.rows)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkSqlResultsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkSqlResultsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
