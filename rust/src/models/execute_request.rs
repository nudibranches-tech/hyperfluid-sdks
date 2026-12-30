// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ExecuteRequest {
    pub data_dock_id: uuid::Uuid,

    /// Rows a `SELECT` without a `LIMIT` of its own may return, at least 1.
    /// Omitted, the server default applies. No statement returns more than
    /// 10,000 rows, whatever its limit.
    pub limit: Option<Option<i64>>,

    /// Id for the run's history entry, chosen by the caller so it can cancel
    /// the run while it executes. Generated server-side when absent.
    pub query_id: Option<Option<uuid::Uuid>>,

    /// Refuse the statement with a 400 unless it only reads (`SELECT`, `WITH`,
    /// `VALUES`, `TABLE`, `SHOW`, `DESCRIBE`, `EXPLAIN`). Nothing runs then.
    pub read_only: Option<bool>,

    pub sql: String,

    /// Seconds before the statement is cancelled. Must sit inside the range
    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
    /// the server default applies.
    pub timeout_seconds: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, sql: impl Into<String>) -> Self {
        Self {
            data_dock_id,
            limit: None,
            query_id: None,
            read_only: None,
            sql: sql.into(),
            timeout_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `limit`.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(Some(limit.into()));
        self
    }

    /// Sends `limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_limit(mut self) -> Self {
        self.limit = Some(None);
        self
    }

    /// Sets `query_id`.
    #[must_use]
    pub fn query_id(mut self, query_id: impl Into<uuid::Uuid>) -> Self {
        self.query_id = Some(Some(query_id.into()));
        self
    }

    /// Sends `query_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_query_id(mut self) -> Self {
        self.query_id = Some(None);
        self
    }

    /// Sets `read_only`.
    #[must_use]
    pub fn read_only(mut self, read_only: impl Into<bool>) -> Self {
        self.read_only = Some(read_only.into());
        self
    }

    /// Sets `timeout_seconds`.
    #[must_use]
    pub fn timeout_seconds(mut self, timeout_seconds: impl Into<i64>) -> Self {
        self.timeout_seconds = Some(Some(timeout_seconds.into()));
        self
    }

    /// Sends `timeout_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_timeout_seconds(mut self) -> Self {
        self.timeout_seconds = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ExecuteRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.nullable("limit")?;
        let field_2 = fields.nullable("query_id")?;
        let field_3 = fields.optional("read_only")?;
        let field_4 = fields.required("sql")?;
        let field_5 = fields.nullable("timeout_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            limit: field_1,
            query_id: field_2,
            read_only: field_3,
            sql: field_4,
            timeout_seconds: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExecuteRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "limit", &self.limit)?;
        crate::models::codec::put_some(out, "query_id", &self.query_id)?;
        crate::models::codec::put_some(out, "read_only", &self.read_only)?;
        out.put("sql", &self.sql)?;
        crate::models::codec::put_some(out, "timeout_seconds", &self.timeout_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExecuteRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExecuteRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
