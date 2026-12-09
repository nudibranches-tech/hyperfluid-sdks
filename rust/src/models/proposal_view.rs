// this file is @generated
use super::{
    needs_choice::NeedsChoice, proposal_kind::ProposalKind, proposed_edit_view::ProposedEditView,
    upgrade_edit::UpgradeEdit,
};

/// The proposal of a Change, as the person reads it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProposalView {
    pub at: chrono::DateTime<chrono::Utc>,

    pub edits: Vec<ProposedEditView>,

    /// The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
    /// lacked for that run's Tasks. Absent for an instruction's proposal.
    pub from_run: Option<uuid::Uuid>,

    pub instruction: String,

    /// Why some edits no longer apply to the branch (it moved since they were drafted).
    pub issues: Vec<String>,

    pub kind: ProposalKind,

    pub needs_choice: Option<NeedsChoice>,

    /// Drafted by the Builder on behalf of this person.
    pub on_behalf_of: uuid::Uuid,

    /// The Builder's sentence about its edits ("I propose…").
    pub summary: String,

    pub upgrade: Option<UpgradeEdit>,

    /// Its edits and upgrade, in a word: sent back as `version` to keep the whole proposal.
    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposalView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        edits: Vec<ProposedEditView>,
        instruction: impl Into<String>,
        issues: Vec<String>,
        kind: impl Into<ProposalKind>,
        on_behalf_of: uuid::Uuid,
        summary: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            at,
            edits,
            from_run: None,
            instruction: instruction.into(),
            issues,
            kind: kind.into(),
            needs_choice: None,
            on_behalf_of,
            summary: summary.into(),
            upgrade: None,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProposalView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("edits")?;
        let field_2 = fields.optional("from_run")?;
        let field_3 = fields.required("instruction")?;
        let field_4 = fields.required("issues")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.optional("needs_choice")?;
        let field_7 = fields.required("on_behalf_of")?;
        let field_8 = fields.required("summary")?;
        let field_9 = fields.optional("upgrade")?;
        let field_10 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            edits: field_1,
            from_run: field_2,
            instruction: field_3,
            issues: field_4,
            kind: field_5,
            needs_choice: field_6,
            on_behalf_of: field_7,
            summary: field_8,
            upgrade: field_9,
            version: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProposalView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("edits", &self.edits)?;
        crate::models::codec::put_some(out, "from_run", &self.from_run)?;
        out.put("instruction", &self.instruction)?;
        out.put("issues", &self.issues)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "needs_choice", &self.needs_choice)?;
        out.put("on_behalf_of", &self.on_behalf_of)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::put_some(out, "upgrade", &self.upgrade)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProposalView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProposalView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
