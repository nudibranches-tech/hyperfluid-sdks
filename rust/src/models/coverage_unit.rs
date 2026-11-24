// this file is @generated
use super::{
    canonical_refs::CanonicalRefs, coverage_attempt::CoverageAttempt,
    coverage_status::CoverageStatus, excluded_block::ExcludedBlock, local_check::LocalCheck,
    prior_status::PriorStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CoverageUnit {
    /// Required, `null` when unassigned.
    pub agent_id: Option<String>,

    pub attack_class: String,

    pub attempts: Vec<CoverageAttempt>,

    pub boundary: String,

    pub canonical_refs: CanonicalRefs,

    pub coverage_id: String,

    pub excluded_blocks: Vec<ExcludedBlock>,

    /// The parent's bookkeeping of hunter hardening notes (`HUNTING.md`).
    pub hardening: Option<Vec<String>>,

    pub lifecycle: Option<String>,

    pub local_checks: Vec<LocalCheck>,

    /// Required, `null` when no ordinary block applies.
    pub ordinary_attack_class_block: Option<String>,

    pub prior_status: PriorStatus,

    pub result_fingerprints: Vec<String>,

    pub reviewed_paths: Vec<String>,

    pub selected_companion_blocks: Vec<String>,

    pub starting_paths: Vec<String>,

    pub status: CoverageStatus,

    pub subsystem: String,

    pub surface: String,

    pub unresolved: Vec<String>,

    pub wave: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CoverageUnit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attack_class: impl Into<String>,
        attempts: Vec<CoverageAttempt>,
        boundary: impl Into<String>,
        canonical_refs: CanonicalRefs,
        coverage_id: impl Into<String>,
        excluded_blocks: Vec<ExcludedBlock>,
        local_checks: Vec<LocalCheck>,
        prior_status: impl Into<PriorStatus>,
        result_fingerprints: Vec<String>,
        reviewed_paths: Vec<String>,
        selected_companion_blocks: Vec<String>,
        starting_paths: Vec<String>,
        status: impl Into<CoverageStatus>,
        subsystem: impl Into<String>,
        surface: impl Into<String>,
        unresolved: Vec<String>,
        wave: i32,
    ) -> Self {
        Self {
            agent_id: None,
            attack_class: attack_class.into(),
            attempts,
            boundary: boundary.into(),
            canonical_refs,
            coverage_id: coverage_id.into(),
            excluded_blocks,
            hardening: None,
            lifecycle: None,
            local_checks,
            ordinary_attack_class_block: None,
            prior_status: prior_status.into(),
            result_fingerprints,
            reviewed_paths,
            selected_companion_blocks,
            starting_paths,
            status: status.into(),
            subsystem: subsystem.into(),
            surface: surface.into(),
            unresolved,
            wave,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CoverageUnit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("agent_id")?;
        let field_1 = fields.required("attack_class")?;
        let field_2 = fields.required("attempts")?;
        let field_3 = fields.required("boundary")?;
        let field_4 = fields.required("canonical_refs")?;
        let field_5 = fields.required("coverage_id")?;
        let field_6 = fields.required("excluded_blocks")?;
        let field_7 = fields.optional("hardening")?;
        let field_8 = fields.optional("lifecycle")?;
        let field_9 = fields.required("local_checks")?;
        let field_10 = fields.optional("ordinary_attack_class_block")?;
        let field_11 = fields.required("prior_status")?;
        let field_12 = fields.required("result_fingerprints")?;
        let field_13 = fields.required("reviewed_paths")?;
        let field_14 = fields.required("selected_companion_blocks")?;
        let field_15 = fields.required("starting_paths")?;
        let field_16 = fields.required("status")?;
        let field_17 = fields.required("subsystem")?;
        let field_18 = fields.required("surface")?;
        let field_19 = fields.required("unresolved")?;
        let field_20 = fields.required("wave")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_id: field_0,
            attack_class: field_1,
            attempts: field_2,
            boundary: field_3,
            canonical_refs: field_4,
            coverage_id: field_5,
            excluded_blocks: field_6,
            hardening: field_7,
            lifecycle: field_8,
            local_checks: field_9,
            ordinary_attack_class_block: field_10,
            prior_status: field_11,
            result_fingerprints: field_12,
            reviewed_paths: field_13,
            selected_companion_blocks: field_14,
            starting_paths: field_15,
            status: field_16,
            subsystem: field_17,
            surface: field_18,
            unresolved: field_19,
            wave: field_20,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CoverageUnit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent_id", &self.agent_id)?;
        out.put("attack_class", &self.attack_class)?;
        out.put("attempts", &self.attempts)?;
        out.put("boundary", &self.boundary)?;
        out.put("canonical_refs", &self.canonical_refs)?;
        out.put("coverage_id", &self.coverage_id)?;
        out.put("excluded_blocks", &self.excluded_blocks)?;
        crate::models::codec::put_some(out, "hardening", &self.hardening)?;
        crate::models::codec::put_some(out, "lifecycle", &self.lifecycle)?;
        out.put("local_checks", &self.local_checks)?;
        crate::models::codec::put_some(
            out,
            "ordinary_attack_class_block",
            &self.ordinary_attack_class_block,
        )?;
        out.put("prior_status", &self.prior_status)?;
        out.put("result_fingerprints", &self.result_fingerprints)?;
        out.put("reviewed_paths", &self.reviewed_paths)?;
        out.put("selected_companion_blocks", &self.selected_companion_blocks)?;
        out.put("starting_paths", &self.starting_paths)?;
        out.put("status", &self.status)?;
        out.put("subsystem", &self.subsystem)?;
        out.put("surface", &self.surface)?;
        out.put("unresolved", &self.unresolved)?;
        out.put("wave", &self.wave)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CoverageUnit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CoverageUnit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
