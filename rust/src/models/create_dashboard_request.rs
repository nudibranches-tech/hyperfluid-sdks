// this file is @generated
use super::{dashboard_variable::DashboardVariable, dashboard_widget::DashboardWidget};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateDashboardRequest {
    /// Attach the dashboard to a Container App of the same organization and
    /// Harbor (issue #4727).
    pub container_app_id: Option<Option<uuid::Uuid>>,

    pub description: Option<Option<String>>,

    pub name: String,

    pub refresh_interval_seconds: Option<Option<i32>>,

    pub variables: Option<Vec<DashboardVariable>>,

    pub widgets: Option<Vec<DashboardWidget>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDashboardRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            container_app_id: None,
            description: None,
            name: name.into(),
            refresh_interval_seconds: None,
            variables: None,
            widgets: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `container_app_id`.
    #[must_use]
    pub fn container_app_id(mut self, container_app_id: impl Into<uuid::Uuid>) -> Self {
        self.container_app_id = Some(Some(container_app_id.into()));
        self
    }

    /// Sends `container_app_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_container_app_id(mut self) -> Self {
        self.container_app_id = Some(None);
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

    /// Sets `refresh_interval_seconds`.
    #[must_use]
    pub fn refresh_interval_seconds(mut self, refresh_interval_seconds: impl Into<i32>) -> Self {
        self.refresh_interval_seconds = Some(Some(refresh_interval_seconds.into()));
        self
    }

    /// Sends `refresh_interval_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_refresh_interval_seconds(mut self) -> Self {
        self.refresh_interval_seconds = Some(None);
        self
    }

    /// Sets `variables`.
    #[must_use]
    pub fn variables(mut self, variables: impl Into<Vec<DashboardVariable>>) -> Self {
        self.variables = Some(variables.into());
        self
    }

    /// Sets `widgets`.
    #[must_use]
    pub fn widgets(mut self, widgets: impl Into<Vec<DashboardWidget>>) -> Self {
        self.widgets = Some(widgets.into());
        self
    }
}

impl crate::models::codec::Decode for CreateDashboardRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("container_app_id")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.nullable("refresh_interval_seconds")?;
        let field_4 = fields.optional("variables")?;
        let field_5 = fields.optional("widgets")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_app_id: field_0,
            description: field_1,
            name: field_2,
            refresh_interval_seconds: field_3,
            variables: field_4,
            widgets: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDashboardRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(
            out,
            "refresh_interval_seconds",
            &self.refresh_interval_seconds,
        )?;
        crate::models::codec::put_some(out, "variables", &self.variables)?;
        crate::models::codec::put_some(out, "widgets", &self.widgets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDashboardRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDashboardRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
