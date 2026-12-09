// this file is @generated
use super::{
    carried_change::CarriedChange, check_plan::CheckPlan, commit_range::CommitRange,
    generated_file::GeneratedFile, pin_ledger_row::PinLedgerRow, release_notes::ReleaseNotes,
    release_summary::ReleaseSummary, runtime::Runtime, sign_off_view::SignOffView,
    ygg_next_action::YggNextAction,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReleaseView {
    pub build_id: Option<uuid::Uuid>,

    pub changes: Vec<CarriedChange>,

    /// The check the release carries for each of `examples`: written from the Example at release
    /// time, or why it could not be.
    pub check_plans: Vec<CheckPlan>,

    pub checks: Vec<GeneratedFile>,

    /// The person who made the release, and everyone who wrote a Change it carries.
    pub contributors: Vec<uuid::Uuid>,

    pub digests: std::collections::HashMap<String, String>,

    pub error: Option<String>,

    /// The Examples of the Spec version the release is made of, by id: what its checks and its
    /// sign-off answer for.
    pub examples: Vec<String>,

    /// The hash of the Production infrastructure plan.
    pub infra_hash: Option<String>,

    pub next: YggNextAction,

    pub notes: Option<ReleaseNotes>,

    /// Every pin that put the release on an environment or took it off one, the oldest first.
    pub pins: Vec<PinLedgerRow>,

    pub release: ReleaseSummary,

    pub runtime: Option<Runtime>,

    /// One runtime per part.
    pub runtimes: Option<std::collections::HashMap<String, Runtime>>,

    pub sign_off: Option<SignOffView>,

    /// Stretches of `main` no Change carried: listed at the Production pin, refused under
    /// Organisation (`unreviewed_commits`), recorded under Solo.
    pub unreviewed_commits: Vec<CommitRange>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changes: Vec<CarriedChange>,
        check_plans: Vec<CheckPlan>,
        checks: Vec<GeneratedFile>,
        contributors: Vec<uuid::Uuid>,
        digests: std::collections::HashMap<String, String>,
        examples: Vec<String>,
        next: YggNextAction,
        pins: Vec<PinLedgerRow>,
        release: ReleaseSummary,
        unreviewed_commits: Vec<CommitRange>,
    ) -> Self {
        Self {
            build_id: None,
            changes,
            check_plans,
            checks,
            contributors,
            digests,
            error: None,
            examples,
            infra_hash: None,
            next,
            notes: None,
            pins,
            release,
            runtime: None,
            runtimes: None,
            sign_off: None,
            unreviewed_commits,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReleaseView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build_id")?;
        let field_1 = fields.required("changes")?;
        let field_2 = fields.required("check_plans")?;
        let field_3 = fields.required("checks")?;
        let field_4 = fields.required("contributors")?;
        let field_5 = fields.required("digests")?;
        let field_6 = fields.optional("error")?;
        let field_7 = fields.required("examples")?;
        let field_8 = fields.optional("infra_hash")?;
        let field_9 = fields.required("next")?;
        let field_10 = fields.optional("notes")?;
        let field_11 = fields.required("pins")?;
        let field_12 = fields.required("release")?;
        let field_13 = fields.optional("runtime")?;
        let field_14 = fields.optional("runtimes")?;
        let field_15 = fields.optional("sign_off")?;
        let field_16 = fields.required("unreviewed_commits")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            changes: field_1,
            check_plans: field_2,
            checks: field_3,
            contributors: field_4,
            digests: field_5,
            error: field_6,
            examples: field_7,
            infra_hash: field_8,
            next: field_9,
            notes: field_10,
            pins: field_11,
            release: field_12,
            runtime: field_13,
            runtimes: field_14,
            sign_off: field_15,
            unreviewed_commits: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        out.put("changes", &self.changes)?;
        out.put("check_plans", &self.check_plans)?;
        out.put("checks", &self.checks)?;
        out.put("contributors", &self.contributors)?;
        out.put("digests", &self.digests)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("examples", &self.examples)?;
        crate::models::codec::put_some(out, "infra_hash", &self.infra_hash)?;
        out.put("next", &self.next)?;
        crate::models::codec::put_some(out, "notes", &self.notes)?;
        out.put("pins", &self.pins)?;
        out.put("release", &self.release)?;
        crate::models::codec::put_some(out, "runtime", &self.runtime)?;
        crate::models::codec::put_some(out, "runtimes", &self.runtimes)?;
        crate::models::codec::put_some(out, "sign_off", &self.sign_off)?;
        out.put("unreviewed_commits", &self.unreviewed_commits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
