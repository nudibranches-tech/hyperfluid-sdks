// this file is @generated
use super::{secret_scope::SecretScope, secret_type::SecretType};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateSecretRequestBody {
    pub description: Option<Option<String>>,

    /// Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10
    /// segments of at least 3 characters each.
    ///
    /// With `scope: user` this is a **leaf**: the stored name becomes
    /// `users/<your oidc sub>/<name>`, so the budget left for it is 212
    /// characters and 8 segments. `users` is a reserved top-level segment and is
    /// refused in either scope. Every response echoes the full stored name.
    pub name: String,

    pub scope: Option<Option<SecretScope>>,

    pub secret_type: SecretType,

    pub tags: Option<Vec<String>>,

    /// The value itself, in the shape `secret_type` calls for: a JSON string
    /// for `plaintext`, any JSON document for `json`, `{auths: {<registry>:
    /// {username, password, auth}}}` for `oci_registry_config`, and `{provider,
    /// token, username?, base_url?}` for `scm_credential`. A value of another
    /// shape is refused with a `400`. Not the `{type, value}` object the value
    /// endpoint answers with: that form is still accepted for `plaintext` and
    /// `json`, for clients written against it, and stored as the bare value.
    pub value: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSecretRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        secret_type: impl Into<SecretType>,
        value: serde_json::Value,
    ) -> Self {
        Self {
            description: None,
            name: name.into(),
            scope: None,
            secret_type: secret_type.into(),
            tags: None,
            value,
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

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<SecretScope>) -> Self {
        self.scope = Some(Some(scope.into()));
        self
    }

    /// Sends `scope` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope(mut self) -> Self {
        self.scope = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateSecretRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("scope")?;
        let field_3 = fields.required("secret_type")?;
        let field_4 = fields.optional("tags")?;
        let field_5 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            name: field_1,
            scope: field_2,
            secret_type: field_3,
            tags: field_4,
            value: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSecretRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        out.put("secret_type", &self.secret_type)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSecretRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSecretRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
