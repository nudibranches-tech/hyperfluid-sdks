// this file is @generated
use super::{
    alert_level::AlertLevel, cve_action::CveAction, enforcement_status::EnforcementStatus,
    policy_mode::PolicyMode, rule_match::RuleMatch,
};

/// One (workload, rule) violation and what was done about it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CveEnforcement {
    pub actions: Vec<CveAction>,

    pub alert_level: AlertLevel,

    pub applied_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `organization` | `platform` | `unattributed`.
    pub attribution: String,

    pub enforce_at: Option<chrono::DateTime<chrono::Utc>>,

    pub first_seen_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub last_evaluated_at: chrono::DateTime<chrono::Utc>,

    pub matched: RuleMatch,

    pub mode: PolicyMode,

    pub namespace: String,

    pub organization_id: Option<uuid::Uuid>,

    pub quarantine_name: Option<String>,

    pub released_at: Option<chrono::DateTime<chrono::Utc>>,

    pub rule_id: String,

    pub rule_name: String,

    pub status: EnforcementStatus,

    pub status_message: Option<String>,

    /// One line: the matched CVEs and the highest score.
    pub summary: String,

    pub workload_kind: String,

    pub workload_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CveEnforcement {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actions: Vec<CveAction>,
        alert_level: impl Into<AlertLevel>,
        attribution: impl Into<String>,
        first_seen_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        last_evaluated_at: chrono::DateTime<chrono::Utc>,
        matched: RuleMatch,
        mode: impl Into<PolicyMode>,
        namespace: impl Into<String>,
        rule_id: impl Into<String>,
        rule_name: impl Into<String>,
        status: impl Into<EnforcementStatus>,
        summary: impl Into<String>,
        workload_kind: impl Into<String>,
        workload_name: impl Into<String>,
    ) -> Self {
        Self {
            actions,
            alert_level: alert_level.into(),
            applied_at: None,
            attribution: attribution.into(),
            enforce_at: None,
            first_seen_at,
            harbor_id: None,
            id,
            last_evaluated_at,
            matched,
            mode: mode.into(),
            namespace: namespace.into(),
            organization_id: None,
            quarantine_name: None,
            released_at: None,
            rule_id: rule_id.into(),
            rule_name: rule_name.into(),
            status: status.into(),
            status_message: None,
            summary: summary.into(),
            workload_kind: workload_kind.into(),
            workload_name: workload_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CveEnforcement {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actions")?;
        let field_1 = fields.required("alert_level")?;
        let field_2 = fields.optional("applied_at")?;
        let field_3 = fields.required("attribution")?;
        let field_4 = fields.optional("enforce_at")?;
        let field_5 = fields.required("first_seen_at")?;
        let field_6 = fields.optional("harbor_id")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("last_evaluated_at")?;
        let field_9 = fields.required("matched")?;
        let field_10 = fields.required("mode")?;
        let field_11 = fields.required("namespace")?;
        let field_12 = fields.optional("organization_id")?;
        let field_13 = fields.optional("quarantine_name")?;
        let field_14 = fields.optional("released_at")?;
        let field_15 = fields.required("rule_id")?;
        let field_16 = fields.required("rule_name")?;
        let field_17 = fields.required("status")?;
        let field_18 = fields.optional("status_message")?;
        let field_19 = fields.required("summary")?;
        let field_20 = fields.required("workload_kind")?;
        let field_21 = fields.required("workload_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            alert_level: field_1,
            applied_at: field_2,
            attribution: field_3,
            enforce_at: field_4,
            first_seen_at: field_5,
            harbor_id: field_6,
            id: field_7,
            last_evaluated_at: field_8,
            matched: field_9,
            mode: field_10,
            namespace: field_11,
            organization_id: field_12,
            quarantine_name: field_13,
            released_at: field_14,
            rule_id: field_15,
            rule_name: field_16,
            status: field_17,
            status_message: field_18,
            summary: field_19,
            workload_kind: field_20,
            workload_name: field_21,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CveEnforcement {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actions", &self.actions)?;
        out.put("alert_level", &self.alert_level)?;
        crate::models::codec::put_some(out, "applied_at", &self.applied_at)?;
        out.put("attribution", &self.attribution)?;
        crate::models::codec::put_some(out, "enforce_at", &self.enforce_at)?;
        out.put("first_seen_at", &self.first_seen_at)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("last_evaluated_at", &self.last_evaluated_at)?;
        out.put("matched", &self.matched)?;
        out.put("mode", &self.mode)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "quarantine_name", &self.quarantine_name)?;
        crate::models::codec::put_some(out, "released_at", &self.released_at)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_name", &self.rule_name)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "status_message", &self.status_message)?;
        out.put("summary", &self.summary)?;
        out.put("workload_kind", &self.workload_kind)?;
        out.put("workload_name", &self.workload_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CveEnforcement {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CveEnforcement {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
