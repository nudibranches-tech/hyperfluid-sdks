// this file is @generated
use super::data_dock_search_result_item::DataDockSearchResultItem;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockSearchResponse {
    /// Whether the full-text half of the search ran. When false, the results
    /// come from the vector half alone. Absent when the search backend is a
    /// version that does not report it.
    pub fts_succeeded: Option<bool>,

    pub results: Vec<DataDockSearchResultItem>,

    pub took_ms: i64,

    pub total: i64,

    /// Whether the query was matched on its spelling (character n-grams) instead
    /// of its meaning, because no embedding model is configured. Absent when the
    /// search backend is a version that does not report it.
    pub vector_fallback: Option<bool>,

    /// Whether the vector half of the search ran. When false, the results come
    /// from the full-text half alone: nothing was matched by meaning. Absent
    /// when the search backend is a version that does not report it.
    pub vector_succeeded: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(results: Vec<DataDockSearchResultItem>, took_ms: i64, total: i64) -> Self {
        Self {
            fts_succeeded: None,
            results,
            took_ms,
            total,
            vector_fallback: None,
            vector_succeeded: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockSearchResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("fts_succeeded")?;
        let field_1 = fields.required("results")?;
        let field_2 = fields.required("took_ms")?;
        let field_3 = fields.required("total")?;
        let field_4 = fields.optional("vector_fallback")?;
        let field_5 = fields.optional("vector_succeeded")?;
        let rest = fields.rest()?;
        Ok(Self {
            fts_succeeded: field_0,
            results: field_1,
            took_ms: field_2,
            total: field_3,
            vector_fallback: field_4,
            vector_succeeded: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockSearchResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "fts_succeeded", &self.fts_succeeded)?;
        out.put("results", &self.results)?;
        out.put("took_ms", &self.took_ms)?;
        out.put("total", &self.total)?;
        crate::models::codec::put_some(out, "vector_fallback", &self.vector_fallback)?;
        crate::models::codec::put_some(out, "vector_succeeded", &self.vector_succeeded)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockSearchResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockSearchResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
