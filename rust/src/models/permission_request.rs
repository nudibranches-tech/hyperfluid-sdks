// this file is @generated
use super::permission_target::PermissionTarget;

#[derive(Clone, Debug, PartialEq)]
pub struct PermissionRequest {
    /// Hours the access lasts once applied, 1 to 720; absent means it does not
    /// expire. An organization-wide role cannot expire.
    pub duration_hours: Option<i32>,

    pub resource_type: Option<String>,

    /// Pins the access to one resource, as the Access view of that resource does.
    pub resource_uuid: Option<uuid::Uuid>,

    /// Resource-tree path the access is limited to; absent means the whole
    /// organization.
    pub scope_path: Option<String>,

    pub target: PermissionTarget,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(target: impl Into<PermissionTarget>) -> Self {
        Self {
            duration_hours: None,
            resource_type: None,
            resource_uuid: None,
            scope_path: None,
            target: target.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `duration_hours`.
    #[must_use]
    pub fn duration_hours(mut self, duration_hours: impl Into<i32>) -> Self {
        self.duration_hours = Some(duration_hours.into());
        self
    }

    /// Sets `resource_type`.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets `resource_uuid`.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets `scope_path`.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }
}

impl crate::models::codec::Decode for PermissionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("duration_hours")?;
        let field_1 = fields.optional("resource_type")?;
        let field_2 = fields.optional("resource_uuid")?;
        let field_3 = fields.optional("scope_path")?;
        let field_4 = fields.required("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            duration_hours: field_0,
            resource_type: field_1,
            resource_uuid: field_2,
            scope_path: field_3,
            target: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PermissionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "duration_hours", &self.duration_hours)?;
        crate::models::codec::put_some(out, "resource_type", &self.resource_type)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        out.put("target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PermissionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PermissionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
