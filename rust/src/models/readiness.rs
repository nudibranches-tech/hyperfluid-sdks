// this file is @generated
use super::{coverage::Coverage, rule_gate::RuleGate, rules_evaluation::RulesEvaluation};

/// Whether a Change can be put in use now, and why not.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Readiness {
    /// What stops it: `not_in_review`, `approvals_pending`, `build_missing`, a failing invariant...
    pub blockers: Vec<String>,

    /// Apply (or Ship) would be accepted now.
    pub can_put_in_use: bool,

    pub checks: Coverage,

    pub evaluation: RulesEvaluation,

    pub gate: RuleGate,

    /// The approvals still missing, as the requester reads them ("Needs the administrators: Apps
    /// reachable from outside the organization are checked by the administrators.").
    pub needs: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Readiness {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        blockers: Vec<String>,
        can_put_in_use: bool,
        checks: Coverage,
        evaluation: RulesEvaluation,
        gate: RuleGate,
        needs: Vec<String>,
    ) -> Self {
        Self {
            blockers,
            can_put_in_use,
            checks,
            evaluation,
            gate,
            needs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Readiness {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blockers")?;
        let field_1 = fields.required("can_put_in_use")?;
        let field_2 = fields.required("checks")?;
        let field_3 = fields.required("evaluation")?;
        let field_4 = fields.required("gate")?;
        let field_5 = fields.required("needs")?;
        let rest = fields.rest()?;
        Ok(Self {
            blockers: field_0,
            can_put_in_use: field_1,
            checks: field_2,
            evaluation: field_3,
            gate: field_4,
            needs: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Readiness {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blockers", &self.blockers)?;
        out.put("can_put_in_use", &self.can_put_in_use)?;
        out.put("checks", &self.checks)?;
        out.put("evaluation", &self.evaluation)?;
        out.put("gate", &self.gate)?;
        out.put("needs", &self.needs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Readiness {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Readiness {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
