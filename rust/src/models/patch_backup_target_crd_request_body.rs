// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchBackupTargetCrdRequestBody {
    pub access_key_secret_name: Option<Option<String>>,

    pub description: Option<Option<String>>,

    pub destination_path: Option<Option<String>>,

    pub endpoint_url: Option<Option<String>>,

    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    pub retention_days: Option<Option<i32>>,

    pub secret_access_key_secret_name: Option<Option<String>>,

    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchBackupTargetCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access_key_secret_name: None,
            description: None,
            destination_path: None,
            endpoint_url: None,
            retention_days: None,
            secret_access_key_secret_name: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access_key_secret_name`.
    #[must_use]
    pub fn access_key_secret_name(mut self, access_key_secret_name: impl Into<String>) -> Self {
        self.access_key_secret_name = Some(Some(access_key_secret_name.into()));
        self
    }

    /// Sends `access_key_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_access_key_secret_name(mut self) -> Self {
        self.access_key_secret_name = Some(None);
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

    /// Sets `destination_path`.
    #[must_use]
    pub fn destination_path(mut self, destination_path: impl Into<String>) -> Self {
        self.destination_path = Some(Some(destination_path.into()));
        self
    }

    /// Sends `destination_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_path(mut self) -> Self {
        self.destination_path = Some(None);
        self
    }

    /// Sets `endpoint_url`.
    #[must_use]
    pub fn endpoint_url(mut self, endpoint_url: impl Into<String>) -> Self {
        self.endpoint_url = Some(Some(endpoint_url.into()));
        self
    }

    /// Sends `endpoint_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_endpoint_url(mut self) -> Self {
        self.endpoint_url = Some(None);
        self
    }

    /// Sets `retention_days`.
    #[must_use]
    pub fn retention_days(mut self, retention_days: impl Into<i32>) -> Self {
        self.retention_days = Some(Some(retention_days.into()));
        self
    }

    /// Sends `retention_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_retention_days(mut self) -> Self {
        self.retention_days = Some(None);
        self
    }

    /// Sets `secret_access_key_secret_name`.
    #[must_use]
    pub fn secret_access_key_secret_name(
        mut self,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        self.secret_access_key_secret_name = Some(Some(secret_access_key_secret_name.into()));
        self
    }

    /// Sends `secret_access_key_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_secret_access_key_secret_name(mut self) -> Self {
        self.secret_access_key_secret_name = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchBackupTargetCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("access_key_secret_name")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("destination_path")?;
        let field_3 = fields.nullable("endpoint_url")?;
        let field_4 = fields.nullable("retention_days")?;
        let field_5 = fields.nullable("secret_access_key_secret_name")?;
        let field_6 = fields.nullable("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_secret_name: field_0,
            description: field_1,
            destination_path: field_2,
            endpoint_url: field_3,
            retention_days: field_4,
            secret_access_key_secret_name: field_5,
            tags: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchBackupTargetCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "access_key_secret_name",
            &self.access_key_secret_name,
        )?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "destination_path", &self.destination_path)?;
        crate::models::codec::put_some(out, "endpoint_url", &self.endpoint_url)?;
        crate::models::codec::put_some(out, "retention_days", &self.retention_days)?;
        crate::models::codec::put_some(
            out,
            "secret_access_key_secret_name",
            &self.secret_access_key_secret_name,
        )?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchBackupTargetCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchBackupTargetCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
