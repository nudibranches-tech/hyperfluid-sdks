// this file is @generated
use super::placement_product::PlacementProduct;

/// Body of `PUT .../placement-groups/defaults`: one product at one level.
#[derive(Clone, Debug, PartialEq)]
pub struct SetPlacementDefaultRequest {
    /// The group, or `shared-pool`. Null clears the default: the next level
    /// (organization, then platform) applies.
    pub group: Option<Option<String>>,

    /// Harbor id: a harbor-level default. Absent: organization level.
    pub harbor: Option<Option<uuid::Uuid>>,

    pub product: PlacementProduct,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetPlacementDefaultRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(product: impl Into<PlacementProduct>) -> Self {
        Self {
            group: None,
            harbor: None,
            product: product.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `group`.
    #[must_use]
    pub fn group(mut self, group: impl Into<String>) -> Self {
        self.group = Some(Some(group.into()));
        self
    }

    /// Sends `group` as `null`, clearing it.
    #[must_use]
    pub fn clear_group(mut self) -> Self {
        self.group = Some(None);
        self
    }

    /// Sets `harbor`.
    #[must_use]
    pub fn harbor(mut self, harbor: impl Into<uuid::Uuid>) -> Self {
        self.harbor = Some(Some(harbor.into()));
        self
    }

    /// Sends `harbor` as `null`, clearing it.
    #[must_use]
    pub fn clear_harbor(mut self) -> Self {
        self.harbor = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetPlacementDefaultRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("group")?;
        let field_1 = fields.nullable("harbor")?;
        let field_2 = fields.required("product")?;
        let rest = fields.rest()?;
        Ok(Self {
            group: field_0,
            harbor: field_1,
            product: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetPlacementDefaultRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "group", &self.group)?;
        crate::models::codec::put_some(out, "harbor", &self.harbor)?;
        out.put("product", &self.product)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetPlacementDefaultRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetPlacementDefaultRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
