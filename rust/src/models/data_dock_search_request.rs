// this file is @generated
use super::data_dock_search_filter::DataDockSearchFilter;

/// Curated request: the Bifrost hybrid-search knobs (fusion strategy,
/// per-leg candidate limits, precomputed vectors, column weights) stay behind
/// server-side defaults; callers say what to search, where, and how much.
#[derive(Clone, Debug, PartialEq)]
pub struct DataDockSearchRequest {
    /// Catalog containing the table.
    pub catalog: String,

    /// Text columns the index is built over.
    pub columns: Vec<String>,

    /// Optional conditions on columns of the table, at most 20. A result meets
    /// all of them.
    pub filters: Option<Option<Vec<DataDockSearchFilter>>>,

    /// Final number of results (default 20, max 100).
    pub limit: Option<Option<i32>>,

    /// Optional byte budget for the returned records. Whole records are dropped from
    /// the tail of the ranking until the set fits, while `total` keeps reporting how
    /// many matched — so a caller can tell a bounded set from an exhausted one.
    pub max_bytes: Option<Option<i64>>,

    /// Text to search for; used for both keyword (BM25) and semantic legs.
    pub query: String,

    /// Columns each returned record carries; defaults to `columns`. List what a
    /// reader needs beside the searched text, such as a document name or an id.
    /// A row's `rls_labels` are never returned.
    pub return_columns: Option<Option<Vec<String>>>,

    /// Schema containing the table.
    pub schema: String,

    /// Table to search.
    pub table: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        columns: Vec<String>,
        query: impl Into<String>,
        schema: impl Into<String>,
        table: impl Into<String>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            columns,
            filters: None,
            limit: None,
            max_bytes: None,
            query: query.into(),
            return_columns: None,
            schema: schema.into(),
            table: table.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `filters`.
    #[must_use]
    pub fn filters(mut self, filters: impl Into<Vec<DataDockSearchFilter>>) -> Self {
        self.filters = Some(Some(filters.into()));
        self
    }

    /// Sends `filters` as `null`, clearing it.
    #[must_use]
    pub fn clear_filters(mut self) -> Self {
        self.filters = Some(None);
        self
    }

    /// Sets `limit`.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(Some(limit.into()));
        self
    }

    /// Sends `limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_limit(mut self) -> Self {
        self.limit = Some(None);
        self
    }

    /// Sets `max_bytes`.
    #[must_use]
    pub fn max_bytes(mut self, max_bytes: impl Into<i64>) -> Self {
        self.max_bytes = Some(Some(max_bytes.into()));
        self
    }

    /// Sends `max_bytes` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_bytes(mut self) -> Self {
        self.max_bytes = Some(None);
        self
    }

    /// Sets `return_columns`.
    #[must_use]
    pub fn return_columns(mut self, return_columns: impl Into<Vec<String>>) -> Self {
        self.return_columns = Some(Some(return_columns.into()));
        self
    }

    /// Sends `return_columns` as `null`, clearing it.
    #[must_use]
    pub fn clear_return_columns(mut self) -> Self {
        self.return_columns = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DataDockSearchRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog")?;
        let field_1 = fields.required("columns")?;
        let field_2 = fields.nullable("filters")?;
        let field_3 = fields.nullable("limit")?;
        let field_4 = fields.nullable("max_bytes")?;
        let field_5 = fields.required("query")?;
        let field_6 = fields.nullable("return_columns")?;
        let field_7 = fields.required("schema")?;
        let field_8 = fields.required("table")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog: field_0,
            columns: field_1,
            filters: field_2,
            limit: field_3,
            max_bytes: field_4,
            query: field_5,
            return_columns: field_6,
            schema: field_7,
            table: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockSearchRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog", &self.catalog)?;
        out.put("columns", &self.columns)?;
        crate::models::codec::put_some(out, "filters", &self.filters)?;
        crate::models::codec::put_some(out, "limit", &self.limit)?;
        crate::models::codec::put_some(out, "max_bytes", &self.max_bytes)?;
        out.put("query", &self.query)?;
        crate::models::codec::put_some(out, "return_columns", &self.return_columns)?;
        out.put("schema", &self.schema)?;
        out.put("table", &self.table)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockSearchRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockSearchRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
