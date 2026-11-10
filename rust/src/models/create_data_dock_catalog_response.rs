// this file is @generated

/// Response for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
///
/// Returned immediately after the `TrinoCatalog` CRD is applied.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateDataDockCatalogResponse {
    /// Name of the `TrinoCatalog` CR that was created.
    pub catalog_name: String,

    /// Slug of the DataDock that owns the catalog.
    pub data_dock_slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_name: impl Into<String>, data_dock_slug: impl Into<String>) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            data_dock_slug: data_dock_slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateDataDockCatalogResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("data_dock_slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            data_dock_slug: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDataDockCatalogResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("data_dock_slug", &self.data_dock_slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDataDockCatalogResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDataDockCatalogResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
