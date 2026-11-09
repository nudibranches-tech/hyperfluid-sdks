// this file is @generated
use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateManagedPostgresqlUserCrdRequestBody {
    /// Optional description (DB-only).
    pub description: Option<Option<String>>,

    pub permission_level: Option<PermissionLevel>,

    /// User-defined tags (DB-only).
    pub tags: Option<Vec<String>>,

    /// Postgres role name. Lowercase letters, digits and underscores; must start
    /// with a letter or underscore. The CRD `metadata.name` is derived by
    /// replacing `_` with `-`, so the same identifier shows up in the UI, the
    /// Postgres cluster, and Kubernetes.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlUserCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(username: impl Into<String>) -> Self {
        Self {
            description: None,
            permission_level: None,
            tags: None,
            username: username.into(),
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

    /// Sets `permission_level`.
    #[must_use]
    pub fn permission_level(mut self, permission_level: impl Into<PermissionLevel>) -> Self {
        self.permission_level = Some(permission_level.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateManagedPostgresqlUserCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.optional("permission_level")?;
        let field_2 = fields.optional("tags")?;
        let field_3 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            permission_level: field_1,
            tags: field_2,
            username: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateManagedPostgresqlUserCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "permission_level", &self.permission_level)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateManagedPostgresqlUserCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateManagedPostgresqlUserCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
