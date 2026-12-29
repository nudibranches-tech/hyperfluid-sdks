// this file is @generated

/// What a caller chooses when it instantiates a template.
#[derive(Clone, Debug, PartialEq)]
pub struct InstantiateAlertRuleTemplateBody {
    /// Channels of the organization to deliver to. Empty or omitted: the
    /// organization's default routing.
    pub channel_ids: Option<Vec<uuid::Uuid>>,

    pub critical_value: Option<Option<f64>>,

    /// The template's own duration when omitted.
    pub for_seconds: Option<Option<i32>>,

    /// Display name of the resource on the alert. The id when omitted.
    pub resource_name: Option<Option<String>>,

    /// The id of the watched resource: the Kafka service, stream connector,
    /// Flink deployment or database the template's kind names.
    pub resource_ref: String,

    /// Omit both tiers for the template's defaults. Setting one sets exactly the
    /// tiers given.
    pub warning_value: Option<Option<f64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstantiateAlertRuleTemplateBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(resource_ref: impl Into<String>) -> Self {
        Self {
            channel_ids: None,
            critical_value: None,
            for_seconds: None,
            resource_name: None,
            resource_ref: resource_ref.into(),
            warning_value: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `channel_ids`.
    #[must_use]
    pub fn channel_ids(mut self, channel_ids: impl Into<Vec<uuid::Uuid>>) -> Self {
        self.channel_ids = Some(channel_ids.into());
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

    /// Sets `for_seconds`.
    #[must_use]
    pub fn for_seconds(mut self, for_seconds: impl Into<i32>) -> Self {
        self.for_seconds = Some(Some(for_seconds.into()));
        self
    }

    /// Sends `for_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_for_seconds(mut self) -> Self {
        self.for_seconds = Some(None);
        self
    }

    /// Sets `resource_name`.
    #[must_use]
    pub fn resource_name(mut self, resource_name: impl Into<String>) -> Self {
        self.resource_name = Some(Some(resource_name.into()));
        self
    }

    /// Sends `resource_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_name(mut self) -> Self {
        self.resource_name = Some(None);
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

impl crate::models::codec::Decode for InstantiateAlertRuleTemplateBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("channel_ids")?;
        let field_1 = fields.nullable("critical_value")?;
        let field_2 = fields.nullable("for_seconds")?;
        let field_3 = fields.nullable("resource_name")?;
        let field_4 = fields.required("resource_ref")?;
        let field_5 = fields.nullable("warning_value")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel_ids: field_0,
            critical_value: field_1,
            for_seconds: field_2,
            resource_name: field_3,
            resource_ref: field_4,
            warning_value: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstantiateAlertRuleTemplateBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "channel_ids", &self.channel_ids)?;
        crate::models::codec::put_some(out, "critical_value", &self.critical_value)?;
        crate::models::codec::put_some(out, "for_seconds", &self.for_seconds)?;
        crate::models::codec::put_some(out, "resource_name", &self.resource_name)?;
        out.put("resource_ref", &self.resource_ref)?;
        crate::models::codec::put_some(out, "warning_value", &self.warning_value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstantiateAlertRuleTemplateBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstantiateAlertRuleTemplateBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
