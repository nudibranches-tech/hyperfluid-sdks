// this file is @generated
use super::{
    catalog_introspection_failure::CatalogIntrospectionFailure, trino_catalog::TrinoCatalog,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrinoMetadata {
    pub catalogs: Vec<TrinoCatalog>,

    /// The catalogs that could not be introspected, and why.
    ///
    /// Introspection is one query per catalog and one catalog is one external
    /// system, so a single unreachable connector used to fail the entire call
    /// and leave the schema browser with nothing (#4331). Failures land here
    /// instead: every catalog that answered is still returned, and the ones
    /// that did not are *named* rather than silently absent — a catalog missing
    /// from `catalogs` with nothing in this list genuinely has no content.
    pub failed_catalogs: Option<Vec<CatalogIntrospectionFailure>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalogs: Vec<TrinoCatalog>) -> Self {
        Self {
            catalogs,
            failed_catalogs: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TrinoMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalogs")?;
        let field_1 = fields.optional("failed_catalogs")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalogs: field_0,
            failed_catalogs: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalogs", &self.catalogs)?;
        crate::models::codec::put_some(out, "failed_catalogs", &self.failed_catalogs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
