// this file is @generated
use super::{inventory_kind::InventoryKind, resource_item::ResourceItem};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgResourcesResponse {
    pub items: Vec<ResourceItem>,

    /// The kinds the caller may see some of, whatever the filters: the
    /// products the organization has and the caller's list pages would show.
    pub kinds: Vec<InventoryKind>,

    pub page: i64,

    pub per_page: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgResourcesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        items: Vec<ResourceItem>,
        kinds: Vec<InventoryKind>,
        page: i64,
        per_page: i64,
        total: i64,
    ) -> Self {
        Self {
            items,
            kinds,
            page,
            per_page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgResourcesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("kinds")?;
        let field_2 = fields.required("page")?;
        let field_3 = fields.required("per_page")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            kinds: field_1,
            page: field_2,
            per_page: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgResourcesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("kinds", &self.kinds)?;
        out.put("page", &self.page)?;
        out.put("per_page", &self.per_page)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgResourcesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgResourcesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
