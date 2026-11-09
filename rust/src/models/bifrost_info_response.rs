// this file is @generated

/// Bifrost connection endpoints, resolved from the console's configured Bifrost
/// addresses (the external REST URL and pgwire endpoint).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostInfoResponse {
    /// GraphQL URL template — substitute a DataDock id for `{data_dock_id}`.
    pub graphql_url_template: String,

    /// PostgreSQL wire-protocol endpoint as `host:port`.
    pub pgwire_endpoint: String,

    /// REST / OpenAPI base URL (e.g. `https://bifrost.example.com`).
    pub rest_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostInfoResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        graphql_url_template: impl Into<String>,
        pgwire_endpoint: impl Into<String>,
        rest_url: impl Into<String>,
    ) -> Self {
        Self {
            graphql_url_template: graphql_url_template.into(),
            pgwire_endpoint: pgwire_endpoint.into(),
            rest_url: rest_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostInfoResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("graphql_url_template")?;
        let field_1 = fields.required("pgwire_endpoint")?;
        let field_2 = fields.required("rest_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            graphql_url_template: field_0,
            pgwire_endpoint: field_1,
            rest_url: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostInfoResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("graphql_url_template", &self.graphql_url_template)?;
        out.put("pgwire_endpoint", &self.pgwire_endpoint)?;
        out.put("rest_url", &self.rest_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostInfoResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostInfoResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
