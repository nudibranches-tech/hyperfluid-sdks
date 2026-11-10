// this file is @generated
use super::{
    custom_flavor_bounds_dto::CustomFlavorBoundsDto,
    runner_flavor_catalog_entry::RunnerFlavorCatalogEntry, runner_flavor_name::RunnerFlavorName,
};

/// The platform's runner sizing catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunnerFlavorCatalogResponse {
    pub custom_bounds: CustomFlavorBoundsDto,

    pub default_flavor: RunnerFlavorName,

    pub flavors: Vec<RunnerFlavorCatalogEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        custom_bounds: CustomFlavorBoundsDto,
        default_flavor: impl Into<RunnerFlavorName>,
        flavors: Vec<RunnerFlavorCatalogEntry>,
    ) -> Self {
        Self {
            custom_bounds,
            default_flavor: default_flavor.into(),
            flavors,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunnerFlavorCatalogResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("custom_bounds")?;
        let field_1 = fields.required("default_flavor")?;
        let field_2 = fields.required("flavors")?;
        let rest = fields.rest()?;
        Ok(Self {
            custom_bounds: field_0,
            default_flavor: field_1,
            flavors: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunnerFlavorCatalogResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("custom_bounds", &self.custom_bounds)?;
        out.put("default_flavor", &self.default_flavor)?;
        out.put("flavors", &self.flavors)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunnerFlavorCatalogResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunnerFlavorCatalogResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
