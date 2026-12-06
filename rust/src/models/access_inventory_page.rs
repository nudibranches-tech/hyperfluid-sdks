// this file is @generated
use super::{access_line::AccessLine, inventory_counts::InventoryCounts};

/// One page of the inventory.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessInventoryPage {
    pub counts: InventoryCounts,

    pub lines: Vec<AccessLine>,

    /// Pass it back as `cursor` for the next page; absent on the last.
    pub next_cursor: Option<String>,

    /// Distinct people among those lines.
    pub people: i32,

    /// Distinct service accounts among those lines.
    pub service_accounts: i32,

    /// Lines that answer the filter, over every page.
    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessInventoryPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: InventoryCounts,
        lines: Vec<AccessLine>,
        people: i32,
        service_accounts: i32,
        total: i32,
    ) -> Self {
        Self {
            counts,
            lines,
            next_cursor: None,
            people,
            service_accounts,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessInventoryPage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.required("lines")?;
        let field_2 = fields.optional("next_cursor")?;
        let field_3 = fields.required("people")?;
        let field_4 = fields.required("service_accounts")?;
        let field_5 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            lines: field_1,
            next_cursor: field_2,
            people: field_3,
            service_accounts: field_4,
            total: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessInventoryPage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        out.put("lines", &self.lines)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        out.put("people", &self.people)?;
        out.put("service_accounts", &self.service_accounts)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessInventoryPage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessInventoryPage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
