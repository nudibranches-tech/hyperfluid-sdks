// this file is @generated
use super::{extension_catalog_item::ExtensionCatalogItem, extension_status::ExtensionStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlExtensionsResponse {
    /// The instance's engine: `postgresql`, `postgis` or `timescaledb`.
    pub engine: String,

    /// The whole catalog, in a stable order, each entry joined with this
    /// instance's declaration and observed state.
    pub extensions: Vec<ExtensionCatalogItem>,

    /// Observed entries that are not in the catalog (a manifest applied to the
    /// cluster named something the platform does not offer). Always `failed`.
    pub uncatalogued: Vec<ExtensionStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlExtensionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        engine: impl Into<String>,
        extensions: Vec<ExtensionCatalogItem>,
        uncatalogued: Vec<ExtensionStatus>,
    ) -> Self {
        Self {
            engine: engine.into(),
            extensions,
            uncatalogued,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlExtensionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("engine")?;
        let field_1 = fields.required("extensions")?;
        let field_2 = fields.required("uncatalogued")?;
        let rest = fields.rest()?;
        Ok(Self {
            engine: field_0,
            extensions: field_1,
            uncatalogued: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlExtensionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("engine", &self.engine)?;
        out.put("extensions", &self.extensions)?;
        out.put("uncatalogued", &self.uncatalogued)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlExtensionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlExtensionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
