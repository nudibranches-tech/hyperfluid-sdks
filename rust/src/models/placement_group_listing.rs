// this file is @generated
use super::{
    placement_group_default::PlacementGroupDefault, placement_group_option::PlacementGroupOption,
    placement_product::PlacementProduct, spread_level::SpreadLevel,
};

/// The placements an organization may choose, for one harbor and product.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlacementGroupListing {
    /// The asked product takes a tenant choice (D8: virtual machines do,
    /// dev workstations take their defaults only). `false` without a
    /// product. The console shows its picker only when this is `true` and
    /// there is more than one option (D5).
    pub choice_allowed: bool,

    pub default: Option<PlacementGroupDefault>,

    /// The shared pool first, then the groups by id.
    pub items: Vec<PlacementGroupOption>,

    pub product: Option<PlacementProduct>,

    pub spread: SpreadLevel,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementGroupListing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        choice_allowed: bool,
        items: Vec<PlacementGroupOption>,
        spread: impl Into<SpreadLevel>,
    ) -> Self {
        Self {
            choice_allowed,
            default: None,
            items,
            product: None,
            spread: spread.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlacementGroupListing {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("choice_allowed")?;
        let field_1 = fields.optional("default")?;
        let field_2 = fields.required("items")?;
        let field_3 = fields.optional("product")?;
        let field_4 = fields.required("spread")?;
        let rest = fields.rest()?;
        Ok(Self {
            choice_allowed: field_0,
            default: field_1,
            items: field_2,
            product: field_3,
            spread: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlacementGroupListing {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("choice_allowed", &self.choice_allowed)?;
        crate::models::codec::put_some(out, "default", &self.default)?;
        out.put("items", &self.items)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        out.put("spread", &self.spread)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementGroupListing {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementGroupListing {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
