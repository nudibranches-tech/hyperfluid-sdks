// this file is @generated
use super::catalog_model::CatalogModel;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelCatalogResponse {
    pub models: Vec<CatalogModel>,

    pub total: i64,

    pub vendors: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(models: Vec<CatalogModel>, total: i64, vendors: Vec<String>) -> Self {
        Self {
            models,
            total,
            vendors,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelCatalogResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("models")?;
        let field_1 = fields.required("total")?;
        let field_2 = fields.required("vendors")?;
        let rest = fields.rest()?;
        Ok(Self {
            models: field_0,
            total: field_1,
            vendors: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelCatalogResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("models", &self.models)?;
        out.put("total", &self.total)?;
        out.put("vendors", &self.vendors)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelCatalogResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelCatalogResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
