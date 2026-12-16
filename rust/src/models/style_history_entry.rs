// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleHistoryEntry {
    pub action: String,

    pub after: Option<serde_json::Value>,

    pub before: Option<serde_json::Value>,

    pub change_id: Option<uuid::Uuid>,

    pub changed_at: chrono::DateTime<chrono::Utc>,

    /// Absent for what the platform did (`editors_cleared`).
    pub changed_by: Option<uuid::Uuid>,

    pub changed_by_name: Option<String>,

    pub id: uuid::Uuid,

    pub product_id: Option<uuid::Uuid>,

    pub version: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        changed_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            after: None,
            before: None,
            change_id: None,
            changed_at,
            changed_by: None,
            changed_by_name: None,
            id,
            product_id: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleHistoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("after")?;
        let field_2 = fields.optional("before")?;
        let field_3 = fields.optional("change_id")?;
        let field_4 = fields.required("changed_at")?;
        let field_5 = fields.optional("changed_by")?;
        let field_6 = fields.optional("changed_by_name")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.optional("product_id")?;
        let field_9 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            after: field_1,
            before: field_2,
            change_id: field_3,
            changed_at: field_4,
            changed_by: field_5,
            changed_by_name: field_6,
            id: field_7,
            product_id: field_8,
            version: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleHistoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "after", &self.after)?;
        crate::models::codec::put_some(out, "before", &self.before)?;
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        out.put("changed_at", &self.changed_at)?;
        crate::models::codec::put_some(out, "changed_by", &self.changed_by)?;
        crate::models::codec::put_some(out, "changed_by_name", &self.changed_by_name)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "product_id", &self.product_id)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleHistoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleHistoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
