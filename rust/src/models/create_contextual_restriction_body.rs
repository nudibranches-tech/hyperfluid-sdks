// this file is @generated

/// Request to create a contextual restriction.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateContextualRestrictionBody {
    pub data_selector: serde_json::Value,

    pub description: Option<Option<String>>,

    pub enabled: Option<Option<bool>>,

    pub name: String,

    pub priority: Option<Option<i32>>,

    pub user_requirement: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContextualRestrictionBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_selector: serde_json::Value,
        name: impl Into<String>,
        user_requirement: serde_json::Value,
    ) -> Self {
        Self {
            data_selector,
            description: None,
            enabled: None,
            name: name.into(),
            priority: None,
            user_requirement,
            extra: serde_json::Map::new(),
        }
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
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `priority`.
    #[must_use]
    pub fn priority(mut self, priority: impl Into<i32>) -> Self {
        self.priority = Some(Some(priority.into()));
        self
    }

    /// Sends `priority` as `null`, clearing it.
    #[must_use]
    pub fn clear_priority(mut self) -> Self {
        self.priority = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateContextualRestrictionBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_selector")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("enabled")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.nullable("priority")?;
        let field_5 = fields.required("user_requirement")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_selector: field_0,
            description: field_1,
            enabled: field_2,
            name: field_3,
            priority: field_4,
            user_requirement: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateContextualRestrictionBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_selector", &self.data_selector)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "priority", &self.priority)?;
        out.put("user_requirement", &self.user_requirement)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateContextualRestrictionBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateContextualRestrictionBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
