// this file is @generated
use super::data_dock_search_result_item::DataDockSearchResultItem;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockSearchResponse {
    pub results: Vec<DataDockSearchResultItem>,

    pub took_ms: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(results: Vec<DataDockSearchResultItem>, took_ms: i64, total: i64) -> Self {
        Self {
            results,
            took_ms,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockSearchResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("results")?;
        let field_1 = fields.required("took_ms")?;
        let field_2 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            results: field_0,
            took_ms: field_1,
            total: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockSearchResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("results", &self.results)?;
        out.put("took_ms", &self.took_ms)?;
        out.put("total", &self.total)?;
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
