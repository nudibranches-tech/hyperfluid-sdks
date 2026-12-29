// this file is @generated
use super::tags_rewrite_kind_count::TagsRewriteKindCount;

/// Audit payload for a rename, merge or delete of a tag across the
/// organization. No resource is named: the counts are those
/// the caller's own scope let through.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagsRewriteLog {
    /// `rename`, `merge` or `delete`.
    pub action: String,

    /// The tags removed.
    pub from: Vec<String>,

    /// Resources the caller may read but not edit, left as they were, per kind.
    pub skipped: Vec<TagsRewriteKindCount>,

    /// The tag put in their place; absent for a delete.
    pub to: Option<String>,

    /// Resources changed, per kind.
    pub updated: Vec<TagsRewriteKindCount>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagsRewriteLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        from: Vec<String>,
        skipped: Vec<TagsRewriteKindCount>,
        updated: Vec<TagsRewriteKindCount>,
    ) -> Self {
        Self {
            action: action.into(),
            from,
            skipped,
            to: None,
            updated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagsRewriteLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("from")?;
        let field_2 = fields.required("skipped")?;
        let field_3 = fields.optional("to")?;
        let field_4 = fields.required("updated")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            from: field_1,
            skipped: field_2,
            to: field_3,
            updated: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagsRewriteLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("from", &self.from)?;
        out.put("skipped", &self.skipped)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
        out.put("updated", &self.updated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagsRewriteLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagsRewriteLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
