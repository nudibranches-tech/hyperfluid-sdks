// this file is @generated
use super::virtual_machine_image_catalog_source::VirtualMachineImageCatalogSource;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalog {
    /// Only sources with at least one enabled image.
    pub sources: Vec<VirtualMachineImageCatalogSource>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sources: Vec<VirtualMachineImageCatalogSource>) -> Self {
        Self {
            sources,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineImageCatalog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("sources")?;
        let rest = fields.rest()?;
        Ok(Self {
            sources: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineImageCatalog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("sources", &self.sources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineImageCatalog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineImageCatalog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
