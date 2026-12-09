// this file is @generated
use super::{
    apply_view::ApplyView, approvable::Approvable, build_view::BuildView, change::Change,
    change_event_view::ChangeEventView, item_delta::ItemDelta, plan_scope::PlanScope,
    plan_view::PlanView, preview_view::PreviewView, proposal_view::ProposalView,
    release_ref::ReleaseRef, release_summary::ReleaseSummary, run_view::RunView,
    spec_file::SpecFile, ygg_approval_view::YggApprovalView, ygg_next_action::YggNextAction,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangeView {
    /// Other roles' open work that can go on in parallel (S5).
    pub also: Vec<YggNextAction>,

    pub apply: Option<ApplyView>,

    pub approvals: Vec<YggApprovalView>,

    /// `main` has commits the branch lacks: bring the Change up to date before it merges.
    pub behind: bool,

    /// What stops putting the version in use now, as `GET …/readiness` lists it: `not_in_review`,
    /// `approvals_pending` and who must agree, `build_missing`, `invariant_failed: I3`… Empty once
    /// Apply (or Ship) would be accepted, and for an applied or closed Change.
    pub blockers: Vec<String>,

    pub build: Option<BuildView>,

    pub can_approve: Vec<Approvable>,

    /// What the Change itself holds for Apply to be offered: its Plan, its Spec and its invariants
    /// (the approvals among them), whatever its Build.
    pub can_merge: bool,

    pub change: Change,

    /// The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to; `None`
    /// once the Change is applied or closed.
    pub code_fingerprint: Option<String>,

    /// What the Change adds, modifies and removes in the Spec, by item.
    pub deltas: Vec<ItemDelta>,

    /// What happened to the Change, the oldest first (its activity, read-only): who did what, the
    /// platform's steps and the AI's on behalf of a person.
    pub events: Vec<ChangeEventView>,

    /// The Spec files at the head of the branch.
    pub files: Vec<SpecFile>,

    /// Everything wrong in the Spec files of the branch.
    pub issues: Vec<String>,

    pub live_in: Option<ReleaseRef>,

    pub next: YggNextAction,

    pub plan: Option<PlanView>,

    /// The forge's page for the Change.
    pub pr_url: Option<String>,

    pub preview: Option<PreviewView>,

    pub proposal: Option<ProposalView>,

    pub release: Option<ReleaseSummary>,

    /// The Builder's runs, the newest first.
    pub runs: Vec<RunView>,

    pub scope: PlanScope,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangeView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        also: Vec<YggNextAction>,
        approvals: Vec<YggApprovalView>,
        behind: bool,
        blockers: Vec<String>,
        can_approve: Vec<Approvable>,
        can_merge: bool,
        change: Change,
        deltas: Vec<ItemDelta>,
        events: Vec<ChangeEventView>,
        files: Vec<SpecFile>,
        issues: Vec<String>,
        next: YggNextAction,
        runs: Vec<RunView>,
        scope: impl Into<PlanScope>,
    ) -> Self {
        Self {
            also,
            apply: None,
            approvals,
            behind,
            blockers,
            build: None,
            can_approve,
            can_merge,
            change,
            code_fingerprint: None,
            deltas,
            events,
            files,
            issues,
            live_in: None,
            next,
            plan: None,
            pr_url: None,
            preview: None,
            proposal: None,
            release: None,
            runs,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangeView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("also")?;
        let field_1 = fields.optional("apply")?;
        let field_2 = fields.required("approvals")?;
        let field_3 = fields.required("behind")?;
        let field_4 = fields.required("blockers")?;
        let field_5 = fields.optional("build")?;
        let field_6 = fields.required("can_approve")?;
        let field_7 = fields.required("can_merge")?;
        let field_8 = fields.required("change")?;
        let field_9 = fields.optional("code_fingerprint")?;
        let field_10 = fields.required("deltas")?;
        let field_11 = fields.required("events")?;
        let field_12 = fields.required("files")?;
        let field_13 = fields.required("issues")?;
        let field_14 = fields.optional("live_in")?;
        let field_15 = fields.required("next")?;
        let field_16 = fields.optional("plan")?;
        let field_17 = fields.optional("pr_url")?;
        let field_18 = fields.optional("preview")?;
        let field_19 = fields.optional("proposal")?;
        let field_20 = fields.optional("release")?;
        let field_21 = fields.required("runs")?;
        let field_22 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            also: field_0,
            apply: field_1,
            approvals: field_2,
            behind: field_3,
            blockers: field_4,
            build: field_5,
            can_approve: field_6,
            can_merge: field_7,
            change: field_8,
            code_fingerprint: field_9,
            deltas: field_10,
            events: field_11,
            files: field_12,
            issues: field_13,
            live_in: field_14,
            next: field_15,
            plan: field_16,
            pr_url: field_17,
            preview: field_18,
            proposal: field_19,
            release: field_20,
            runs: field_21,
            scope: field_22,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangeView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("also", &self.also)?;
        crate::models::codec::put_some(out, "apply", &self.apply)?;
        out.put("approvals", &self.approvals)?;
        out.put("behind", &self.behind)?;
        out.put("blockers", &self.blockers)?;
        crate::models::codec::put_some(out, "build", &self.build)?;
        out.put("can_approve", &self.can_approve)?;
        out.put("can_merge", &self.can_merge)?;
        out.put("change", &self.change)?;
        crate::models::codec::put_some(out, "code_fingerprint", &self.code_fingerprint)?;
        out.put("deltas", &self.deltas)?;
        out.put("events", &self.events)?;
        out.put("files", &self.files)?;
        out.put("issues", &self.issues)?;
        crate::models::codec::put_some(out, "live_in", &self.live_in)?;
        out.put("next", &self.next)?;
        crate::models::codec::put_some(out, "plan", &self.plan)?;
        crate::models::codec::put_some(out, "pr_url", &self.pr_url)?;
        crate::models::codec::put_some(out, "preview", &self.preview)?;
        crate::models::codec::put_some(out, "proposal", &self.proposal)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        out.put("runs", &self.runs)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangeView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangeView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
