// this file is @generated
use super::vm_image_kind::VmImageKind;

/// One image a tenant may boot.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalogImage {
    /// What the platform team wrote about the image.
    pub description: String,

    /// Object key. Sent back as `image_key` when creating the VM.
    pub key: String,

    pub kind: Option<VmImageKind>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalogImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, key: impl Into<String>) -> Self {
        Self {
            description: description.into(),
            key: key.into(),
            kind: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineImageCatalogImage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.optional("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            key: field_1,
            kind: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineImageCatalogImage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineImageCatalogImage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineImageCatalogImage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
