// this file is @generated
use super::update_data_dock_request_kind::UpdateDataDockRequestKind;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateDataDockRequest {
    pub description: Option<Option<String>>,

    pub kind: Option<Option<UpdateDataDockRequestKind>>,

    pub refresh_interval: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            kind: None,
            refresh_interval: None,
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

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<UpdateDataDockRequestKind>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
        self
    }

    /// Sets `refresh_interval`.
    #[must_use]
    pub fn refresh_interval(mut self, refresh_interval: impl Into<i32>) -> Self {
        self.refresh_interval = Some(Some(refresh_interval.into()));
        self
    }

    /// Sends `refresh_interval` as `null`, clearing it.
    #[must_use]
    pub fn clear_refresh_interval(mut self) -> Self {
        self.refresh_interval = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateDataDockRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("kind")?;
        let field_2 = fields.nullable("refresh_interval")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            kind: field_1,
            refresh_interval: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDataDockRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "refresh_interval", &self.refresh_interval)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDataDockRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDataDockRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
