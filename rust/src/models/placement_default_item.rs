// this file is @generated
use super::placement_product::PlacementProduct;

/// One default of the organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlacementDefaultItem {
    /// The group's display name; null for the shared pool or a group that no
    /// longer exists.
    pub display_name: Option<String>,

    /// False when the platform's configuration declares it: only the
    /// platform administrator changes it.
    pub editable: bool,

    /// False when the organization may no longer use the group (revoked,
    /// deleted): the resolver skips it and the next level applies.
    pub effective: bool,

    /// The group (`shared-pool` for the shared pool).
    pub group: String,

    /// Harbor id; absent for the organization-level default.
    pub harbor: Option<uuid::Uuid>,

    pub product: PlacementProduct,

    pub shared_pool: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementDefaultItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        editable: bool,
        effective: bool,
        group: impl Into<String>,
        product: impl Into<PlacementProduct>,
        shared_pool: bool,
    ) -> Self {
        Self {
            display_name: None,
            editable,
            effective,
            group: group.into(),
            harbor: None,
            product: product.into(),
            shared_pool,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlacementDefaultItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("display_name")?;
        let field_1 = fields.required("editable")?;
        let field_2 = fields.required("effective")?;
        let field_3 = fields.required("group")?;
        let field_4 = fields.optional("harbor")?;
        let field_5 = fields.required("product")?;
        let field_6 = fields.required("shared_pool")?;
        let rest = fields.rest()?;
        Ok(Self {
            display_name: field_0,
            editable: field_1,
            effective: field_2,
            group: field_3,
            harbor: field_4,
            product: field_5,
            shared_pool: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlacementDefaultItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("editable", &self.editable)?;
        out.put("effective", &self.effective)?;
        out.put("group", &self.group)?;
        crate::models::codec::put_some(out, "harbor", &self.harbor)?;
        out.put("product", &self.product)?;
        out.put("shared_pool", &self.shared_pool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementDefaultItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementDefaultItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
