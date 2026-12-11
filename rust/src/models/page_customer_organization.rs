// this file is @generated
use super::page_customer_organization_items_item::PageCustomerOrganizationItemsItem;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PageCustomerOrganization {
    pub items: Vec<PageCustomerOrganizationItemsItem>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PageCustomerOrganization {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<PageCustomerOrganizationItemsItem>, total: i64) -> Self {
        Self {
            items,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PageCustomerOrganization {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            total: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PageCustomerOrganization {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PageCustomerOrganization {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PageCustomerOrganization {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
