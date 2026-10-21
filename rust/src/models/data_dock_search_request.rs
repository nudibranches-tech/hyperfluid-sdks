// this file is @generated
use serde::{Deserialize, Serialize};

/// Curated request: the Bifrost hybrid-search knobs (fusion strategy,
/// per-leg candidate limits, precomputed vectors, column weights) stay behind
/// server-side defaults; callers say what to search, where, and how much.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DataDockSearchRequest {
    /// Catalog containing the table.
    pub catalog: String,

    /// Text columns the index is built over.
    pub columns: Vec<String>,

    /// Final number of results (default 20, max 100).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub limit: Option<i32>,

    /// Optional byte budget for the returned records. Whole records are dropped from
    /// the tail of the ranking until the set fits, while `total` keeps reporting how
    /// many matched — so a caller can tell a bounded set from an exhausted one.
    ///
    /// Why a byte budget as well as `limit`: rows have no fixed size, so a count
    /// cannot express "fit in what I can read". A dozen hits are a few kilobytes on a
    /// corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the
    /// consumer — how much context it has — rather than to the data (#3234).
    ///
    /// Omit it for the previous behaviour: unbounded, however large the documents are.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_bytes: Option<i64>,

    /// Text to search for; used for both keyword (BM25) and semantic legs.
    pub query: String,

    /// Schema containing the table.
    pub schema: String,

    /// Table to search.
    pub table: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            limit: None,
            max_bytes: None,
            query: query.into(),
            schema: schema.into(),
            table: table.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `limit`.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets `max_bytes`.
    #[must_use]
    pub fn max_bytes(mut self, max_bytes: impl Into<i64>) -> Self {
        self.max_bytes = Some(max_bytes.into());
        self
    }
}
