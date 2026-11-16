// this file is @generated
use super::{comparator::Comparator, resource_kind::ResourceKind};

/// A rule plus its live evaluation, so the UI never has to reconstruct
/// pending/firing from raw timestamps itself.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AlertRuleDto {
    /// Notification channels this rule delivers to. Empty: the rule follows
    /// its signal's routing (the bindings, else every enabled channel).
    pub channel_ids: Vec<uuid::Uuid>,

    pub comparator: Comparator,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub critical_value: Option<f64>,

    pub enabled: bool,

    pub for_seconds: i32,

    pub id: uuid::Uuid,

    pub last_error: Option<String>,

    pub last_value: Option<f64>,

    pub organization_id: uuid::Uuid,

    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub resource_name: String,

    pub resource_ref: String,

    /// "firing" | "pending" | "ok" | "unknown", derived here so every caller
    /// (console UI, CLI) renders the same thing without duplicating the rule.
    pub state: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub warning_value: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        channel_ids: Vec<uuid::Uuid>,
        comparator: impl Into<Comparator>,
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        for_seconds: i32,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        panel_id: impl Into<String>,
        resource_kind: impl Into<ResourceKind>,
        resource_name: impl Into<String>,
        resource_ref: impl Into<String>,
        state: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            channel_ids,
            comparator: comparator.into(),
            created_at,
            critical_value: None,
            enabled,
            for_seconds,
            id,
            last_error: None,
            last_value: None,
            organization_id,
            panel_id: panel_id.into(),
            resource_kind: resource_kind.into(),
            resource_name: resource_name.into(),
            resource_ref: resource_ref.into(),
            state: state.into(),
            updated_at,
            warning_value: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AlertRuleDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("channel_ids")?;
        let field_1 = fields.required("comparator")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("critical_value")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("for_seconds")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("last_error")?;
        let field_8 = fields.optional("last_value")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("panel_id")?;
        let field_11 = fields.required("resource_kind")?;
        let field_12 = fields.required("resource_name")?;
        let field_13 = fields.required("resource_ref")?;
        let field_14 = fields.required("state")?;
        let field_15 = fields.required("updated_at")?;
        let field_16 = fields.optional("warning_value")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel_ids: field_0,
            comparator: field_1,
            created_at: field_2,
            critical_value: field_3,
            enabled: field_4,
            for_seconds: field_5,
            id: field_6,
            last_error: field_7,
            last_value: field_8,
            organization_id: field_9,
            panel_id: field_10,
            resource_kind: field_11,
            resource_name: field_12,
            resource_ref: field_13,
            state: field_14,
            updated_at: field_15,
            warning_value: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertRuleDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("channel_ids", &self.channel_ids)?;
        out.put("comparator", &self.comparator)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "critical_value", &self.critical_value)?;
        out.put("enabled", &self.enabled)?;
        out.put("for_seconds", &self.for_seconds)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        crate::models::codec::put_some(out, "last_value", &self.last_value)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("panel_id", &self.panel_id)?;
        out.put("resource_kind", &self.resource_kind)?;
        out.put("resource_name", &self.resource_name)?;
        out.put("resource_ref", &self.resource_ref)?;
        out.put("state", &self.state)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "warning_value", &self.warning_value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertRuleDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertRuleDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
