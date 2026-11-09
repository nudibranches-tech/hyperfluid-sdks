// this file is @generated

/// Request to update a contextual restriction.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateContextualRestrictionBody {
    pub data_selector: Option<serde_json::Value>,

    pub description: Option<Option<String>>,

    pub enabled: Option<Option<bool>>,

    pub name: Option<Option<String>>,

    pub priority: Option<Option<i32>>,

    pub user_requirement: Option<serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateContextualRestrictionBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_selector: None,
            description: None,
            enabled: None,
            name: None,
            priority: None,
            user_requirement: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `data_selector`.
    #[must_use]
    pub fn data_selector(mut self, data_selector: impl Into<serde_json::Value>) -> Self {
        self.data_selector = Some(data_selector.into());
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
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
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

    /// Sets `user_requirement`.
    #[must_use]
    pub fn user_requirement(mut self, user_requirement: impl Into<serde_json::Value>) -> Self {
        self.user_requirement = Some(user_requirement.into());
        self
    }
}

impl crate::models::codec::Decode for UpdateContextualRestrictionBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("data_selector")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("enabled")?;
        let field_3 = fields.nullable("name")?;
        let field_4 = fields.nullable("priority")?;
        let field_5 = fields.optional("user_requirement")?;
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

impl crate::models::codec::Encode for UpdateContextualRestrictionBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "data_selector", &self.data_selector)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "priority", &self.priority)?;
        crate::models::codec::put_some(out, "user_requirement", &self.user_requirement)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateContextualRestrictionBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateContextualRestrictionBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
