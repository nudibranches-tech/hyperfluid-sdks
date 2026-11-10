// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostFeatureStatusResponse {
    pub full_text_search_enabled: bool,

    pub graphql_enabled: bool,

    pub mcp_enabled: bool,

    pub openapi_enabled: bool,

    pub postgresql_enabled: bool,

    pub vector_search_enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostFeatureStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        full_text_search_enabled: bool,
        graphql_enabled: bool,
        mcp_enabled: bool,
        openapi_enabled: bool,
        postgresql_enabled: bool,
        vector_search_enabled: bool,
    ) -> Self {
        Self {
            full_text_search_enabled,
            graphql_enabled,
            mcp_enabled,
            openapi_enabled,
            postgresql_enabled,
            vector_search_enabled,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostFeatureStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("full_text_search_enabled")?;
        let field_1 = fields.required("graphql_enabled")?;
        let field_2 = fields.required("mcp_enabled")?;
        let field_3 = fields.required("openapi_enabled")?;
        let field_4 = fields.required("postgresql_enabled")?;
        let field_5 = fields.required("vector_search_enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            full_text_search_enabled: field_0,
            graphql_enabled: field_1,
            mcp_enabled: field_2,
            openapi_enabled: field_3,
            postgresql_enabled: field_4,
            vector_search_enabled: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostFeatureStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("full_text_search_enabled", &self.full_text_search_enabled)?;
        out.put("graphql_enabled", &self.graphql_enabled)?;
        out.put("mcp_enabled", &self.mcp_enabled)?;
        out.put("openapi_enabled", &self.openapi_enabled)?;
        out.put("postgresql_enabled", &self.postgresql_enabled)?;
        out.put("vector_search_enabled", &self.vector_search_enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostFeatureStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostFeatureStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
