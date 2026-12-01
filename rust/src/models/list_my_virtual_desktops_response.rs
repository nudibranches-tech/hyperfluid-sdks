// this file is @generated
use super::virtual_desktop_response::VirtualDesktopResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListMyVirtualDesktopsResponse {
    pub items: Vec<VirtualDesktopResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListMyVirtualDesktopsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<VirtualDesktopResponse>) -> Self {
        Self {
            items,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListMyVirtualDesktopsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListMyVirtualDesktopsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListMyVirtualDesktopsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListMyVirtualDesktopsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
