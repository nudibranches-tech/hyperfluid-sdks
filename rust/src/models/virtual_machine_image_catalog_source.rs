// this file is @generated
use super::virtual_machine_image_catalog_image::VirtualMachineImageCatalogImage;

/// An image source and the images it offers.
///
/// Carries no endpoint, bucket or credential: where the platform keeps its
/// images is not a tenant's business.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalogSource {
    pub images: Vec<VirtualMachineImageCatalogImage>,

    /// Sent back as `image_source_ref` when creating the VM.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalogSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(images: Vec<VirtualMachineImageCatalogImage>, name: impl Into<String>) -> Self {
        Self {
            images,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineImageCatalogSource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("images")?;
        let field_1 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            images: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineImageCatalogSource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("images", &self.images)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineImageCatalogSource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineImageCatalogSource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
