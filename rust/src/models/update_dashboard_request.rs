// this file is @generated
use super::{
    dashboard_status::DashboardStatus, dashboard_variable::DashboardVariable,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateDashboardRequest {
    /// Attach the dashboard to a Container App (issue #4727). Omit to leave
    /// unchanged; like the refresh interval, it cannot be cleared through this
    /// request.
    pub container_app_id: Option<Option<uuid::Uuid>>,

    pub description: Option<Option<String>>,

    pub name: Option<Option<String>>,

    /// Set to `Some(None)` semantics via a sentinel is avoided — send the new
    /// interval, or omit to leave unchanged (issue #2958).
    pub refresh_interval_seconds: Option<Option<i32>>,

    pub status: Option<Option<DashboardStatus>>,

    /// Full replacement of the variable list when present (issue #2948).
    pub variables: Option<Option<Vec<DashboardVariable>>>,

    /// Full replacement of the widget list when present (the spec is one
    /// document; partial widget patches are a client-side concern).
    pub widgets: Option<Option<Vec<DashboardWidget>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDashboardRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            container_app_id: None,
            description: None,
            name: None,
            refresh_interval_seconds: None,
            status: None,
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

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<DashboardStatus>) -> Self {
        self.status = Some(Some(status.into()));
        self
    }

    /// Sends `status` as `null`, clearing it.
    #[must_use]
    pub fn clear_status(mut self) -> Self {
        self.status = Some(None);
        self
    }

    /// Sets `variables`.
    #[must_use]
    pub fn variables(mut self, variables: impl Into<Vec<DashboardVariable>>) -> Self {
        self.variables = Some(Some(variables.into()));
        self
    }

    /// Sends `variables` as `null`, clearing it.
    #[must_use]
    pub fn clear_variables(mut self) -> Self {
        self.variables = Some(None);
        self
    }

    /// Sets `widgets`.
    #[must_use]
    pub fn widgets(mut self, widgets: impl Into<Vec<DashboardWidget>>) -> Self {
        self.widgets = Some(Some(widgets.into()));
        self
    }

    /// Sends `widgets` as `null`, clearing it.
    #[must_use]
    pub fn clear_widgets(mut self) -> Self {
        self.widgets = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateDashboardRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("container_app_id")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("name")?;
        let field_3 = fields.nullable("refresh_interval_seconds")?;
        let field_4 = fields.nullable("status")?;
        let field_5 = fields.nullable("variables")?;
        let field_6 = fields.nullable("widgets")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_app_id: field_0,
            description: field_1,
            name: field_2,
            refresh_interval_seconds: field_3,
            status: field_4,
            variables: field_5,
            widgets: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDashboardRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(
            out,
            "refresh_interval_seconds",
            &self.refresh_interval_seconds,
        )?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "variables", &self.variables)?;
        crate::models::codec::put_some(out, "widgets", &self.widgets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDashboardRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDashboardRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
