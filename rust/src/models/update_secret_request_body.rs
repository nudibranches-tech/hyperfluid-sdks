// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateSecretRequestBody {
    /// `null` clears the description; absent keeps the current value.
    pub description: Option<Option<String>>,

    /// Rotate the token of an `scm_credential` secret and keep everything else
    /// it holds (provider, username, instance URL, environment). Write-only:
    /// the browser never reads the stored credential back, so a rotation does
    /// not need to rebuild the object it replaces. Mutually exclusive with
    /// `value`, accepted alone, and only for `scm_credential` secrets. 1 to
    /// 4096 bytes with no whitespace or control characters.
    pub scm_token: Option<Option<String>>,

    pub tags: Option<Option<Vec<String>>>,

    /// A new value, in the shape the secret's type calls for (see the create
    /// request); a value of another shape is refused with a `400`.
    pub value: Option<serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSecretRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            scm_token: None,
            tags: None,
            value: None,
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

    /// Sets `scm_token`.
    #[must_use]
    pub fn scm_token(mut self, scm_token: impl Into<String>) -> Self {
        self.scm_token = Some(Some(scm_token.into()));
        self
    }

    /// Sends `scm_token` as `null`, clearing it.
    #[must_use]
    pub fn clear_scm_token(mut self) -> Self {
        self.scm_token = Some(None);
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

    /// Sets `value`.
    #[must_use]
    pub fn value(mut self, value: impl Into<serde_json::Value>) -> Self {
        self.value = Some(value.into());
        self
    }
}

impl crate::models::codec::Decode for UpdateSecretRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("scm_token")?;
        let field_2 = fields.nullable("tags")?;
        let field_3 = fields.optional("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            scm_token: field_1,
            tags: field_2,
            value: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateSecretRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "scm_token", &self.scm_token)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateSecretRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateSecretRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
