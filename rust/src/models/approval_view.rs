// this file is @generated
use super::{approval_kind::ApprovalKind, person_view::PersonView};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalView {
    pub approver: PersonView,

    pub comment: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub kind: ApprovalKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: PersonView,
        created_at: chrono::DateTime<chrono::Utc>,
        kind: impl Into<ApprovalKind>,
    ) -> Self {
        Self {
            approver,
            comment: None,
            created_at,
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.optional("comment")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            comment: field_1,
            created_at: field_2,
            kind: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        out.put("created_at", &self.created_at)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
