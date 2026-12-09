// this file is @generated
use super::{
    in_use_version::InUseVersion, needed_approval::NeededApproval, rule_ref::RuleRef,
    version_facts::VersionFacts,
};

/// What a version needs before it is put in use, and the facts it was read from. `needed` empty:
/// no approval needed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RulesEvaluation {
    pub facts: VersionFacts,

    pub in_use: Option<InUseVersion>,

    pub needed: Vec<NeededApproval>,

    /// The organization's models could not be read: every model counts as outside, so the
    /// evaluation may ask more than it would.
    pub partial: bool,

    /// The rules evaluated (the enabled ones), at their versions.
    pub rules: Vec<RuleRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RulesEvaluation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        facts: VersionFacts,
        needed: Vec<NeededApproval>,
        partial: bool,
        rules: Vec<RuleRef>,
    ) -> Self {
        Self {
            facts,
            in_use: None,
            needed,
            partial,
            rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RulesEvaluation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("facts")?;
        let field_1 = fields.optional("in_use")?;
        let field_2 = fields.required("needed")?;
        let field_3 = fields.required("partial")?;
        let field_4 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            facts: field_0,
            in_use: field_1,
            needed: field_2,
            partial: field_3,
            rules: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RulesEvaluation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("facts", &self.facts)?;
        crate::models::codec::put_some(out, "in_use", &self.in_use)?;
        out.put("needed", &self.needed)?;
        out.put("partial", &self.partial)?;
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RulesEvaluation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RulesEvaluation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
