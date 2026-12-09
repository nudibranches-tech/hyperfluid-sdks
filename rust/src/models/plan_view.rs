// this file is @generated
use super::{
    invariant_result::InvariantResult, plan_doc::PlanDoc, plan_scope::PlanScope,
    plan_source::PlanSource, plan_task::PlanTask, review_note::ReviewNote,
};

/// The current Plan of a Change, with what the machine says about it now.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlanView {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: Option<uuid::Uuid>,

    pub doc: PlanDoc,

    pub hash: String,

    /// I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made.
    pub invariants: Vec<InvariantResult>,

    pub notes: Vec<ReviewNote>,

    pub plan_id: uuid::Uuid,

    pub revision: i32,

    pub scope: PlanScope,

    pub source: PlanSource,

    /// What the Change and the Tree say no longer equals the Plan's derived parts: edit or
    /// generate it again before it is approved.
    pub stale: bool,

    pub tasks: Vec<PlanTask>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlanView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        doc: PlanDoc,
        hash: impl Into<String>,
        invariants: Vec<InvariantResult>,
        notes: Vec<ReviewNote>,
        plan_id: uuid::Uuid,
        revision: i32,
        scope: impl Into<PlanScope>,
        source: impl Into<PlanSource>,
        stale: bool,
        tasks: Vec<PlanTask>,
    ) -> Self {
        Self {
            created_at,
            created_by: None,
            doc,
            hash: hash.into(),
            invariants,
            notes,
            plan_id,
            revision,
            scope: scope.into(),
            source: source.into(),
            stale,
            tasks,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlanView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("created_by")?;
        let field_2 = fields.required("doc")?;
        let field_3 = fields.required("hash")?;
        let field_4 = fields.required("invariants")?;
        let field_5 = fields.required("notes")?;
        let field_6 = fields.required("plan_id")?;
        let field_7 = fields.required("revision")?;
        let field_8 = fields.required("scope")?;
        let field_9 = fields.required("source")?;
        let field_10 = fields.required("stale")?;
        let field_11 = fields.required("tasks")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            doc: field_2,
            hash: field_3,
            invariants: field_4,
            notes: field_5,
            plan_id: field_6,
            revision: field_7,
            scope: field_8,
            source: field_9,
            stale: field_10,
            tasks: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlanView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        out.put("doc", &self.doc)?;
        out.put("hash", &self.hash)?;
        out.put("invariants", &self.invariants)?;
        out.put("notes", &self.notes)?;
        out.put("plan_id", &self.plan_id)?;
        out.put("revision", &self.revision)?;
        out.put("scope", &self.scope)?;
        out.put("source", &self.source)?;
        out.put("stale", &self.stale)?;
        out.put("tasks", &self.tasks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlanView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlanView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
