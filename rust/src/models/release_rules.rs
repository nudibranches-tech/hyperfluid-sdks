// this file is @generated
use super::{needed_approval::NeededApproval, rule_ref::RuleRef, version_facts::VersionFacts};

/// What the Production pin of a release asks under the catalog's rules
/// (`GET .../releases/{id}/rules`), against what Production runs.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReleaseRules {
    /// The rules of `unmet` the caller may approve on the release now.
    pub can_approve: Vec<uuid::Uuid>,

    pub facts: VersionFacts,

    /// Every approval the release needs, each approver resolved without the writers of what it
    /// carries.
    pub needed: Vec<NeededApproval>,

    /// The organization's models could not be read (see [`RulesEvaluation::partial`]).
    pub partial: bool,

    /// The rules evaluated, at their versions.
    pub rules: Vec<RuleRef>,

    /// What an approval of the release binds to: send it back with one.
    pub subject_hash: String,

    /// The approvals neither its Changes nor the release itself hold: the pin is refused
    /// (`rules_not_approved`) until they are given, here or on the Changes.
    pub unmet: Vec<NeededApproval>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseRules {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_approve: Vec<uuid::Uuid>,
        facts: VersionFacts,
        needed: Vec<NeededApproval>,
        partial: bool,
        rules: Vec<RuleRef>,
        subject_hash: impl Into<String>,
        unmet: Vec<NeededApproval>,
    ) -> Self {
        Self {
            can_approve,
            facts,
            needed,
            partial,
            rules,
            subject_hash: subject_hash.into(),
            unmet,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReleaseRules {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_approve")?;
        let field_1 = fields.required("facts")?;
        let field_2 = fields.required("needed")?;
        let field_3 = fields.required("partial")?;
        let field_4 = fields.required("rules")?;
        let field_5 = fields.required("subject_hash")?;
        let field_6 = fields.required("unmet")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_approve: field_0,
            facts: field_1,
            needed: field_2,
            partial: field_3,
            rules: field_4,
            subject_hash: field_5,
            unmet: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseRules {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_approve", &self.can_approve)?;
        out.put("facts", &self.facts)?;
        out.put("needed", &self.needed)?;
        out.put("partial", &self.partial)?;
        out.put("rules", &self.rules)?;
        out.put("subject_hash", &self.subject_hash)?;
        out.put("unmet", &self.unmet)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseRules {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseRules {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
