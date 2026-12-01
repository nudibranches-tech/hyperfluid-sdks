// this file is @generated
use super::placement_default_item::PlacementDefaultItem;

/// The defaults an organization has set (D5), per product and level.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlacementDefaults {
    /// Sorted by product, organization level first, then harbor.
    pub items: Vec<PlacementDefaultItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementDefaults {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<PlacementDefaultItem>) -> Self {
        Self {
            items,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlacementDefaults {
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

impl crate::models::codec::Encode for PlacementDefaults {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementDefaults {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementDefaults {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
