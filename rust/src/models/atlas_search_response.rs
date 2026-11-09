// this file is @generated
use super::atlas_search_result::AtlasSearchResult;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasSearchResponse {
    /// False when organization procedures could not be loaded; official results remain usable.
    pub organization_content_available: bool,

    pub query: String,

    pub results: Vec<AtlasSearchResult>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_content_available: bool,
        query: impl Into<String>,
        results: Vec<AtlasSearchResult>,
        total: i64,
    ) -> Self {
        Self {
            organization_content_available,
            query: query.into(),
            results,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasSearchResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_content_available")?;
        let field_1 = fields.required("query")?;
        let field_2 = fields.required("results")?;
        let field_3 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_content_available: field_0,
            query: field_1,
            results: field_2,
            total: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasSearchResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put(
            "organization_content_available",
            &self.organization_content_available,
        )?;
        out.put("query", &self.query)?;
        out.put("results", &self.results)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasSearchResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasSearchResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
