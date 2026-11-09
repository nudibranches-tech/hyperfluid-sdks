// this file is @generated
use super::{
    alert_level::AlertLevel, cve_action::CveAction, policy_mode::PolicyMode,
    rule_conditions::RuleConditions,
};

/// The writable part of a rule (create and replace).
#[derive(Clone, Debug, PartialEq)]
pub struct CveRuleInput {
    pub actions: Vec<CveAction>,

    pub alert_level: Option<AlertLevel>,

    pub conditions: RuleConditions,

    pub description: Option<Option<String>>,

    pub enabled: Option<bool>,

    pub grace_minutes: Option<i32>,

    pub mode: PolicyMode,

    pub name: String,

    pub workload_kinds: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CveRuleInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actions: Vec<CveAction>,
        conditions: RuleConditions,
        mode: impl Into<PolicyMode>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            actions,
            alert_level: None,
            conditions,
            description: None,
            enabled: None,
            grace_minutes: None,
            mode: mode.into(),
            name: name.into(),
            workload_kinds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `alert_level`.
    #[must_use]
    pub fn alert_level(mut self, alert_level: impl Into<AlertLevel>) -> Self {
        self.alert_level = Some(alert_level.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `grace_minutes`.
    #[must_use]
    pub fn grace_minutes(mut self, grace_minutes: impl Into<i32>) -> Self {
        self.grace_minutes = Some(grace_minutes.into());
        self
    }

    /// Sets `workload_kinds`.
    #[must_use]
    pub fn workload_kinds(mut self, workload_kinds: impl Into<Vec<String>>) -> Self {
        self.workload_kinds = Some(workload_kinds.into());
        self
    }
}

impl crate::models::codec::Decode for CveRuleInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actions")?;
        let field_1 = fields.optional("alert_level")?;
        let field_2 = fields.required("conditions")?;
        let field_3 = fields.nullable("description")?;
        let field_4 = fields.optional("enabled")?;
        let field_5 = fields.optional("grace_minutes")?;
        let field_6 = fields.required("mode")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.optional("workload_kinds")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            alert_level: field_1,
            conditions: field_2,
            description: field_3,
            enabled: field_4,
            grace_minutes: field_5,
            mode: field_6,
            name: field_7,
            workload_kinds: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CveRuleInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actions", &self.actions)?;
        crate::models::codec::put_some(out, "alert_level", &self.alert_level)?;
        out.put("conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "grace_minutes", &self.grace_minutes)?;
        out.put("mode", &self.mode)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "workload_kinds", &self.workload_kinds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CveRuleInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CveRuleInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
