// this file is @generated
use super::tag_rewrite_action::TagRewriteAction;

/// A rename, merge or delete of tags on every resource the caller may edit.
#[derive(Clone, Debug, PartialEq)]
pub struct TagRewriteRequest {
    pub action: TagRewriteAction,

    /// Count what would change without writing anything.
    pub dry_run: Option<bool>,

    /// The tags to replace: one for a rename or a delete, 2 to 20 for a merge.
    /// Any stored tag, whatever the tag rule says of it.
    pub from: Vec<String>,

    /// The tag put in their place: required for a rename (different from
    /// `from`) and a merge (it may be one of `from`), absent for a delete. It
    /// must pass the tag rule, reserved forms included.
    pub to: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagRewriteRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<TagRewriteAction>, from: Vec<String>) -> Self {
        Self {
            action: action.into(),
            dry_run: None,
            from,
            to: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `dry_run`.
    #[must_use]
    pub fn dry_run(mut self, dry_run: impl Into<bool>) -> Self {
        self.dry_run = Some(dry_run.into());
        self
    }

    /// Sets `to`.
    #[must_use]
    pub fn to(mut self, to: impl Into<String>) -> Self {
        self.to = Some(Some(to.into()));
        self
    }

    /// Sends `to` as `null`, clearing it.
    #[must_use]
    pub fn clear_to(mut self) -> Self {
        self.to = Some(None);
        self
    }
}

impl crate::models::codec::Decode for TagRewriteRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("dry_run")?;
        let field_2 = fields.required("from")?;
        let field_3 = fields.nullable("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            dry_run: field_1,
            from: field_2,
            to: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagRewriteRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "dry_run", &self.dry_run)?;
        out.put("from", &self.from)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagRewriteRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagRewriteRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
