// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkSqlCatalogsResponse {
    pub catalogs: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkSqlCatalogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalogs: Vec<String>) -> Self {
        Self {
            catalogs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkSqlCatalogsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalogs")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalogs: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkSqlCatalogsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalogs", &self.catalogs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkSqlCatalogsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkSqlCatalogsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
