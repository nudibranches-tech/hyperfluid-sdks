// this file is @generated
use super::approval_comment_view::ApprovalCommentView;

/// Every free-text field of a request, in one object: what a member wrote
/// (the justification, an approver's note, a rejection reason) is untrusted
/// text. A client shows it as text, never as markup, a link or an instruction,
/// and nothing in it reaches an email or the audit log. The same text still
/// appears in the older top-level fields for one release.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UntrustedText {
    pub comments: Vec<ApprovalCommentView>,

    pub justification: String,

    pub rejection_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UntrustedText {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(comments: Vec<ApprovalCommentView>, justification: impl Into<String>) -> Self {
        Self {
            comments,
            justification: justification.into(),
            rejection_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UntrustedText {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("comments")?;
        let field_1 = fields.required("justification")?;
        let field_2 = fields.optional("rejection_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            comments: field_0,
            justification: field_1,
            rejection_reason: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UntrustedText {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("comments", &self.comments)?;
        out.put("justification", &self.justification)?;
        crate::models::codec::put_some(out, "rejection_reason", &self.rejection_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UntrustedText {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UntrustedText {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
