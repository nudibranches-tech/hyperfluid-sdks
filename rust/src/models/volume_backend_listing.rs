// this file is @generated
use super::{
    catalogue_mode::CatalogueMode, volume_backend_default::VolumeBackendDefault,
    volume_backend_view::VolumeBackendView,
};

/// What `GET …/volume-backends` answers.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackendListing {
    pub catalogue: CatalogueMode,

    pub default: Option<VolumeBackendDefault>,

    /// The backends granted to the organization (in the harbor, when one is
    /// named) that fit the product (any product when none is named), by id.
    pub items: Vec<VolumeBackendView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackendListing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalogue: impl Into<CatalogueMode>, items: Vec<VolumeBackendView>) -> Self {
        Self {
            catalogue: catalogue.into(),
            default: None,
            items,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackendListing {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalogue")?;
        let field_1 = fields.optional("default")?;
        let field_2 = fields.required("items")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalogue: field_0,
            default: field_1,
            items: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackendListing {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalogue", &self.catalogue)?;
        crate::models::codec::put_some(out, "default", &self.default)?;
        out.put("items", &self.items)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackendListing {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackendListing {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
