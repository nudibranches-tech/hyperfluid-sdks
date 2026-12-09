// this file is @generated
use super::{
    assignee::Assignee, inbox_approval::InboxApproval, inbox_change::InboxChange,
    inbox_kind::InboxKind, next_step::NextStep, release_ref::ReleaseRef,
};

/// One thing that waits on a person.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InboxItem {
    pub approval: Option<InboxApproval>,

    pub change: Option<InboxChange>,

    /// The Examples failing, on a `failing` row about the product's Spec.
    pub failing_examples: Option<i32>,

    /// The person whose step asked for it (who submitted, who put it on Staging…); absent when
    /// nothing records one.
    pub from: Option<uuid::Uuid>,

    pub kind: InboxKind,

    /// The caller is among them.
    pub mine: bool,

    pub product_id: uuid::Uuid,

    pub product_name: String,

    pub release: Option<ReleaseRef>,

    /// Since when it waits; absent when nothing records it.
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub step: NextStep,

    /// Who must act.
    pub who: Vec<Assignee>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboxItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<InboxKind>,
        mine: bool,
        product_id: uuid::Uuid,
        product_name: impl Into<String>,
        step: impl Into<NextStep>,
        who: Vec<Assignee>,
    ) -> Self {
        Self {
            approval: None,
            change: None,
            failing_examples: None,
            from: None,
            kind: kind.into(),
            mine,
            product_id,
            product_name: product_name.into(),
            release: None,
            since: None,
            step: step.into(),
            who,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InboxItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("approval")?;
        let field_1 = fields.optional("change")?;
        let field_2 = fields.optional("failing_examples")?;
        let field_3 = fields.optional("from")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.required("mine")?;
        let field_6 = fields.required("product_id")?;
        let field_7 = fields.required("product_name")?;
        let field_8 = fields.optional("release")?;
        let field_9 = fields.optional("since")?;
        let field_10 = fields.required("step")?;
        let field_11 = fields.required("who")?;
        let rest = fields.rest()?;
        Ok(Self {
            approval: field_0,
            change: field_1,
            failing_examples: field_2,
            from: field_3,
            kind: field_4,
            mine: field_5,
            product_id: field_6,
            product_name: field_7,
            release: field_8,
            since: field_9,
            step: field_10,
            who: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboxItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "approval", &self.approval)?;
        crate::models::codec::put_some(out, "change", &self.change)?;
        crate::models::codec::put_some(out, "failing_examples", &self.failing_examples)?;
        crate::models::codec::put_some(out, "from", &self.from)?;
        out.put("kind", &self.kind)?;
        out.put("mine", &self.mine)?;
        out.put("product_id", &self.product_id)?;
        out.put("product_name", &self.product_name)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        out.put("step", &self.step)?;
        out.put("who", &self.who)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboxItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboxItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
