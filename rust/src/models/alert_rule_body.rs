// this file is @generated
use super::{comparator::Comparator, resource_kind::ResourceKind};

/// Write payload; maps 1:1 to `AlertRuleInput`.
#[derive(Clone, Debug, PartialEq)]
pub struct AlertRuleBody {
    /// Notification channels of the organization this rule delivers to.
    /// Omitted: unchanged on update, none on create. `[]`: the rule follows
    /// its signal's routing again.
    pub channel_ids: Option<Option<Vec<uuid::Uuid>>>,

    pub comparator: Comparator,

    pub critical_value: Option<Option<f64>>,

    pub enabled: Option<bool>,

    /// Mirrors the column's own default: vmalert-style rules are usually left
    /// at five minutes unless a customer has a reason to tighten or loosen it.
    pub for_seconds: Option<i32>,

    /// Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET
    /// /alertable-panels`.
    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub resource_name: String,

    /// The console-side identity of the watched resource — the same value the
    /// Monitoring page resolves to a `MonitoringTarget` for this kind.
    pub resource_ref: String,

    pub warning_value: Option<Option<f64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        comparator: impl Into<Comparator>,
        panel_id: impl Into<String>,
        resource_kind: impl Into<ResourceKind>,
        resource_name: impl Into<String>,
        resource_ref: impl Into<String>,
    ) -> Self {
        Self {
            channel_ids: None,
            comparator: comparator.into(),
            critical_value: None,
            enabled: None,
            for_seconds: None,
            panel_id: panel_id.into(),
            resource_kind: resource_kind.into(),
            resource_name: resource_name.into(),
            resource_ref: resource_ref.into(),
            warning_value: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `channel_ids`.
    #[must_use]
    pub fn channel_ids(mut self, channel_ids: impl Into<Vec<uuid::Uuid>>) -> Self {
        self.channel_ids = Some(Some(channel_ids.into()));
        self
    }

    /// Sends `channel_ids` as `null`, clearing it.
    #[must_use]
    pub fn clear_channel_ids(mut self) -> Self {
        self.channel_ids = Some(None);
        self
    }

    /// Sets `critical_value`.
    #[must_use]
    pub fn critical_value(mut self, critical_value: impl Into<f64>) -> Self {
        self.critical_value = Some(Some(critical_value.into()));
        self
    }

    /// Sends `critical_value` as `null`, clearing it.
    #[must_use]
    pub fn clear_critical_value(mut self) -> Self {
        self.critical_value = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `for_seconds`.
    #[must_use]
    pub fn for_seconds(mut self, for_seconds: impl Into<i32>) -> Self {
        self.for_seconds = Some(for_seconds.into());
        self
    }

    /// Sets `warning_value`.
    #[must_use]
    pub fn warning_value(mut self, warning_value: impl Into<f64>) -> Self {
        self.warning_value = Some(Some(warning_value.into()));
        self
    }

    /// Sends `warning_value` as `null`, clearing it.
    #[must_use]
    pub fn clear_warning_value(mut self) -> Self {
        self.warning_value = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AlertRuleBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("channel_ids")?;
        let field_1 = fields.required("comparator")?;
        let field_2 = fields.nullable("critical_value")?;
        let field_3 = fields.optional("enabled")?;
        let field_4 = fields.optional("for_seconds")?;
        let field_5 = fields.required("panel_id")?;
        let field_6 = fields.required("resource_kind")?;
        let field_7 = fields.required("resource_name")?;
        let field_8 = fields.required("resource_ref")?;
        let field_9 = fields.nullable("warning_value")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel_ids: field_0,
            comparator: field_1,
            critical_value: field_2,
            enabled: field_3,
            for_seconds: field_4,
            panel_id: field_5,
            resource_kind: field_6,
            resource_name: field_7,
            resource_ref: field_8,
            warning_value: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertRuleBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "channel_ids", &self.channel_ids)?;
        out.put("comparator", &self.comparator)?;
        crate::models::codec::put_some(out, "critical_value", &self.critical_value)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "for_seconds", &self.for_seconds)?;
        out.put("panel_id", &self.panel_id)?;
        out.put("resource_kind", &self.resource_kind)?;
        out.put("resource_name", &self.resource_name)?;
        out.put("resource_ref", &self.resource_ref)?;
        crate::models::codec::put_some(out, "warning_value", &self.warning_value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertRuleBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertRuleBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
