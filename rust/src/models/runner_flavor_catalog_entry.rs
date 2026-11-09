// this file is @generated
use super::{runner_flavor_name::RunnerFlavorName, runner_resources_dto::RunnerResourcesDto};

/// One rung of the catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunnerFlavorCatalogEntry {
    pub flavor: RunnerFlavorName,

    pub resources: RunnerResourcesDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flavor: impl Into<RunnerFlavorName>, resources: RunnerResourcesDto) -> Self {
        Self {
            flavor: flavor.into(),
            resources,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunnerFlavorCatalogEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("flavor")?;
        let field_1 = fields.required("resources")?;
        let rest = fields.rest()?;
        Ok(Self {
            flavor: field_0,
            resources: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunnerFlavorCatalogEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("flavor", &self.flavor)?;
        out.put("resources", &self.resources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunnerFlavorCatalogEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunnerFlavorCatalogEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
