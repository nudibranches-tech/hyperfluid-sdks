// this file is @generated
use super::{
    alert_level::AlertLevel, cve_action::CveAction, policy_mode::PolicyMode,
    rule_conditions::RuleConditions, rule_origin::RuleOrigin,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CveRule {
    pub actions: Vec<CveAction>,

    pub alert_level: AlertLevel,

    pub conditions: RuleConditions,

    pub description: Option<String>,

    pub enabled: bool,

    /// Minutes between first detection and enforcement. Alerts are never delayed.
    pub grace_minutes: i32,

    /// `preset:<preset>:<slug>` for a preset rule, a UUID otherwise.
    pub id: String,

    pub mode: PolicyMode,

    pub name: String,

    pub organization_id: Option<uuid::Uuid>,

    pub origin: RuleOrigin,

    /// Workload kinds the rule applies to (empty = every kind).
    pub workload_kinds: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CveRule {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actions: Vec<CveAction>,
        alert_level: impl Into<AlertLevel>,
        conditions: RuleConditions,
        enabled: bool,
        grace_minutes: i32,
        id: impl Into<String>,
        mode: impl Into<PolicyMode>,
        name: impl Into<String>,
        origin: impl Into<RuleOrigin>,
    ) -> Self {
        Self {
            actions,
            alert_level: alert_level.into(),
            conditions,
            description: None,
            enabled,
            grace_minutes,
            id: id.into(),
            mode: mode.into(),
            name: name.into(),
            organization_id: None,
            origin: origin.into(),
            workload_kinds: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CveRule {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actions")?;
        let field_1 = fields.required("alert_level")?;
        let field_2 = fields.required("conditions")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("grace_minutes")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("mode")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.optional("organization_id")?;
        let field_10 = fields.required("origin")?;
        let field_11 = fields.optional("workload_kinds")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            alert_level: field_1,
            conditions: field_2,
            description: field_3,
            enabled: field_4,
            grace_minutes: field_5,
            id: field_6,
            mode: field_7,
            name: field_8,
            organization_id: field_9,
            origin: field_10,
            workload_kinds: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CveRule {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actions", &self.actions)?;
        out.put("alert_level", &self.alert_level)?;
        out.put("conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("enabled", &self.enabled)?;
        out.put("grace_minutes", &self.grace_minutes)?;
        out.put("id", &self.id)?;
        out.put("mode", &self.mode)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "workload_kinds", &self.workload_kinds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CveRule {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CveRule {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
