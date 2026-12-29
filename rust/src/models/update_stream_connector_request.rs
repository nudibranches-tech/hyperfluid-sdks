// this file is @generated
use super::stream_connector_state_dto::StreamConnectorStateDto;

/// An edit. Not `Debug`: it carries the credentials. The kind is immutable.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateStreamConnectorRequest {
    /// The whole new config of the connector's kind.
    pub config: Option<Option<std::collections::HashMap<String, serde_json::Value>>>,

    /// Replaces the whole credential set; an empty object removes it.
    pub credentials: Option<Option<std::collections::HashMap<String, String>>>,

    pub state: Option<Option<StreamConnectorStateDto>>,

    /// `null` clears the override: the catalog default applies.
    pub tasks_max: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateStreamConnectorRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            config: None,
            credentials: None,
            state: None,
            tasks_max: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(
        mut self,
        config: impl Into<std::collections::HashMap<String, serde_json::Value>>,
    ) -> Self {
        self.config = Some(Some(config.into()));
        self
    }

    /// Sends `config` as `null`, clearing it.
    #[must_use]
    pub fn clear_config(mut self) -> Self {
        self.config = Some(None);
        self
    }

    /// Sets `credentials`.
    #[must_use]
    pub fn credentials(
        mut self,
        credentials: impl Into<std::collections::HashMap<String, String>>,
    ) -> Self {
        self.credentials = Some(Some(credentials.into()));
        self
    }

    /// Sends `credentials` as `null`, clearing it.
    #[must_use]
    pub fn clear_credentials(mut self) -> Self {
        self.credentials = Some(None);
        self
    }

    /// Sets `state`.
    #[must_use]
    pub fn state(mut self, state: impl Into<StreamConnectorStateDto>) -> Self {
        self.state = Some(Some(state.into()));
        self
    }

    /// Sends `state` as `null`, clearing it.
    #[must_use]
    pub fn clear_state(mut self) -> Self {
        self.state = Some(None);
        self
    }

    /// Sets `tasks_max`.
    #[must_use]
    pub fn tasks_max(mut self, tasks_max: impl Into<i32>) -> Self {
        self.tasks_max = Some(Some(tasks_max.into()));
        self
    }

    /// Sends `tasks_max` as `null`, clearing it.
    #[must_use]
    pub fn clear_tasks_max(mut self) -> Self {
        self.tasks_max = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateStreamConnectorRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("config")?;
        let field_1 = fields.nullable("credentials")?;
        let field_2 = fields.nullable("state")?;
        let field_3 = fields.nullable("tasks_max")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            credentials: field_1,
            state: field_2,
            tasks_max: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateStreamConnectorRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "credentials", &self.credentials)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::put_some(out, "tasks_max", &self.tasks_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateStreamConnectorRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateStreamConnectorRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
