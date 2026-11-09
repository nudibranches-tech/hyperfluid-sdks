// this file is @generated
use super::audit_log_page_list_audit_log_item_data_item::AuditLogPageListAuditLogItemDataItem;

/// One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a
/// reader pages forward by `next_cursor` until `has_more` is false.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogPageListAuditLogItem {
    pub data: Vec<AuditLogPageListAuditLogItemDataItem>,

    pub has_more: bool,

    /// Pass back as `cursor` for the next page; `None` on the last page.
    pub next_cursor: Option<String>,

    /// Earliest instant the read covered: the caller's `from`, or the default window's start.
    /// Rows older than this were not searched.
    pub window_start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogPageListAuditLogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data: Vec<AuditLogPageListAuditLogItemDataItem>,
        has_more: bool,
        window_start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            data,
            has_more,
            next_cursor: None,
            window_start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogPageListAuditLogItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("has_more")?;
        let field_2 = fields.optional("next_cursor")?;
        let field_3 = fields.required("window_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            has_more: field_1,
            next_cursor: field_2,
            window_start: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogPageListAuditLogItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("has_more", &self.has_more)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        out.put("window_start", &self.window_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogPageListAuditLogItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogPageListAuditLogItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
