// this file is @generated
use super::assignment_scope_view::AssignmentScopeView;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AssignmentView {
    /// Who put the role there (the earliest author when the rows of its environments differ).
    pub added_by: Option<uuid::Uuid>,

    /// A platform administrator put it there.
    pub by_platform: bool,

    /// Converted from a legacy `role_id` by an edit.
    pub from_legacy: bool,

    pub role_id: uuid::Uuid,

    pub role_name: String,

    pub scope: AssignmentScopeView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssignmentView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        by_platform: bool,
        from_legacy: bool,
        role_id: uuid::Uuid,
        role_name: impl Into<String>,
        scope: AssignmentScopeView,
    ) -> Self {
        Self {
            added_by: None,
            by_platform,
            from_legacy,
            role_id,
            role_name: role_name.into(),
            scope,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AssignmentView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("added_by")?;
        let field_1 = fields.required("by_platform")?;
        let field_2 = fields.required("from_legacy")?;
        let field_3 = fields.required("role_id")?;
        let field_4 = fields.required("role_name")?;
        let field_5 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            added_by: field_0,
            by_platform: field_1,
            from_legacy: field_2,
            role_id: field_3,
            role_name: field_4,
            scope: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AssignmentView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "added_by", &self.added_by)?;
        out.put("by_platform", &self.by_platform)?;
        out.put("from_legacy", &self.from_legacy)?;
        out.put("role_id", &self.role_id)?;
        out.put("role_name", &self.role_name)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AssignmentView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AssignmentView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
