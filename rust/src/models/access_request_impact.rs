// this file is @generated
use super::{
    eligibility_basis::EligibilityBasis, extension_chain::ExtensionChain,
    holders_summary::HoldersSummary, impact_key::ImpactKey, impact_scope::ImpactScope,
    planned_write::PlannedWrite, rule_summary::RuleSummary,
    service_account_impact::ServiceAccountImpact, target_summary::TargetSummary,
};

/// What approving a request would do, and what the viewer needs to know to
/// decide it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestImpact {
    pub eligibility_basis: Option<EligibilityBasis>,

    pub extension: Option<ExtensionChain>,

    pub holders_here: Option<HoldersSummary>,

    /// A digest of the request and of everything above that a decision rests
    /// on, as this viewer is shown it. A decider sends it back with the
    /// decision; the decision is refused (`IMPACT_CHANGED`) when what the
    /// request says or what it would do is no longer what produced it. The
    /// time-relative end of a planned write and the names of the holders are
    /// left out: they move without the request changing.
    pub impact_hash: String,

    pub keys: Vec<ImpactKey>,

    /// How many of the viewer's own requests the requester approved in the last
    /// 30 days. Only for a viewer who can decide.
    pub reciprocity_30d: Option<i32>,

    /// A `role_change` of a role the requester holds themselves: the change
    /// widens their own access too.
    pub requester_holds_role: bool,

    /// The role gained a permission that makes the request sensitive since it
    /// was opened.
    pub role_grew_since_asked: bool,

    /// The request is for a role: later edits of the role apply to the
    /// requester.
    pub roles_are_live: bool,

    pub rule: RuleSummary,

    pub scope: ImpactScope,

    pub service_account: Option<ServiceAccountImpact>,

    /// How recent the decider's login must be for a decision, in seconds
    /// (`STEP_UP_REQUIRED` otherwise). Absent when the platform asks nothing.
    pub step_up_max_age_secs: Option<i32>,

    /// The risk tags of the keys the requester does not hold yet, counted.
    pub tag_counts: std::collections::HashMap<String, i32>,

    pub target_today: Option<TargetSummary>,

    /// Empty once the request is no longer open.
    pub writes: Vec<PlannedWrite>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestImpact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        impact_hash: impl Into<String>,
        keys: Vec<ImpactKey>,
        requester_holds_role: bool,
        role_grew_since_asked: bool,
        roles_are_live: bool,
        rule: RuleSummary,
        scope: ImpactScope,
        tag_counts: std::collections::HashMap<String, i32>,
        writes: Vec<PlannedWrite>,
    ) -> Self {
        Self {
            eligibility_basis: None,
            extension: None,
            holders_here: None,
            impact_hash: impact_hash.into(),
            keys,
            reciprocity_30d: None,
            requester_holds_role,
            role_grew_since_asked,
            roles_are_live,
            rule,
            scope,
            service_account: None,
            step_up_max_age_secs: None,
            tag_counts,
            target_today: None,
            writes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestImpact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("eligibility_basis")?;
        let field_1 = fields.optional("extension")?;
        let field_2 = fields.optional("holders_here")?;
        let field_3 = fields.required("impact_hash")?;
        let field_4 = fields.required("keys")?;
        let field_5 = fields.optional("reciprocity_30d")?;
        let field_6 = fields.required("requester_holds_role")?;
        let field_7 = fields.required("role_grew_since_asked")?;
        let field_8 = fields.required("roles_are_live")?;
        let field_9 = fields.required("rule")?;
        let field_10 = fields.required("scope")?;
        let field_11 = fields.optional("service_account")?;
        let field_12 = fields.optional("step_up_max_age_secs")?;
        let field_13 = fields.required("tag_counts")?;
        let field_14 = fields.optional("target_today")?;
        let field_15 = fields.required("writes")?;
        let rest = fields.rest()?;
        Ok(Self {
            eligibility_basis: field_0,
            extension: field_1,
            holders_here: field_2,
            impact_hash: field_3,
            keys: field_4,
            reciprocity_30d: field_5,
            requester_holds_role: field_6,
            role_grew_since_asked: field_7,
            roles_are_live: field_8,
            rule: field_9,
            scope: field_10,
            service_account: field_11,
            step_up_max_age_secs: field_12,
            tag_counts: field_13,
            target_today: field_14,
            writes: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestImpact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "eligibility_basis", &self.eligibility_basis)?;
        crate::models::codec::put_some(out, "extension", &self.extension)?;
        crate::models::codec::put_some(out, "holders_here", &self.holders_here)?;
        out.put("impact_hash", &self.impact_hash)?;
        out.put("keys", &self.keys)?;
        crate::models::codec::put_some(out, "reciprocity_30d", &self.reciprocity_30d)?;
        out.put("requester_holds_role", &self.requester_holds_role)?;
        out.put("role_grew_since_asked", &self.role_grew_since_asked)?;
        out.put("roles_are_live", &self.roles_are_live)?;
        out.put("rule", &self.rule)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        crate::models::codec::put_some(out, "step_up_max_age_secs", &self.step_up_max_age_secs)?;
        out.put("tag_counts", &self.tag_counts)?;
        crate::models::codec::put_some(out, "target_today", &self.target_today)?;
        out.put("writes", &self.writes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestImpact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestImpact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
