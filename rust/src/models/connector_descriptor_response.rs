// this file is @generated

/// Static description of one opendata connector: slug, human title, a one-line
/// summary, catalog facets (category + region), and the JSON Schema of the
/// connector's params used to drive the dynamic UI form.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConnectorDescriptorResponse {
    /// Broad subject area (snake_case), e.g. `health`, `finance`, `transport`.
    pub category: String,

    /// One-line, human description of what the source provides.
    pub description: String,

    /// JSON Schema object describing the connector's `params` shape.
    pub params_schema: std::collections::HashMap<String, serde_json::Value>,

    /// Geographic coverage (snake_case), e.g. `global`, `france`, `united_kingdom`.
    pub region: String,

    pub slug: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConnectorDescriptorResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        category: impl Into<String>,
        description: impl Into<String>,
        params_schema: std::collections::HashMap<String, serde_json::Value>,
        region: impl Into<String>,
        slug: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            category: category.into(),
            description: description.into(),
            params_schema,
            region: region.into(),
            slug: slug.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConnectorDescriptorResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("category")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("params_schema")?;
        let field_3 = fields.required("region")?;
        let field_4 = fields.required("slug")?;
        let field_5 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            category: field_0,
            description: field_1,
            params_schema: field_2,
            region: field_3,
            slug: field_4,
            title: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConnectorDescriptorResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("category", &self.category)?;
        out.put("description", &self.description)?;
        out.put("params_schema", &self.params_schema)?;
        out.put("region", &self.region)?;
        out.put("slug", &self.slug)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConnectorDescriptorResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConnectorDescriptorResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
