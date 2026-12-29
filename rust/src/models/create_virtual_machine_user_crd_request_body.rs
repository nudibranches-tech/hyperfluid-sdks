// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateVirtualMachineUserCrdRequestBody {
    /// Generate a password for the account and store it in the secret manager.
    pub generate_password: Option<bool>,

    /// Name of a plaintext secret holding the SSH public key to authorize on
    /// the account.
    pub ssh_public_key_secret_name: Option<Option<String>>,

    /// User-defined tags, under the platform tag rule.
    pub tags: Option<Vec<String>>,

    /// Guest OS account name. Lowercase letters, digits, hyphens, underscores.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVirtualMachineUserCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(username: impl Into<String>) -> Self {
        Self {
            generate_password: None,
            ssh_public_key_secret_name: None,
            tags: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `generate_password`.
    #[must_use]
    pub fn generate_password(mut self, generate_password: impl Into<bool>) -> Self {
        self.generate_password = Some(generate_password.into());
        self
    }

    /// Sets `ssh_public_key_secret_name`.
    #[must_use]
    pub fn ssh_public_key_secret_name(
        mut self,
        ssh_public_key_secret_name: impl Into<String>,
    ) -> Self {
        self.ssh_public_key_secret_name = Some(Some(ssh_public_key_secret_name.into()));
        self
    }

    /// Sends `ssh_public_key_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_ssh_public_key_secret_name(mut self) -> Self {
        self.ssh_public_key_secret_name = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateVirtualMachineUserCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("generate_password")?;
        let field_1 = fields.nullable("ssh_public_key_secret_name")?;
        let field_2 = fields.optional("tags")?;
        let field_3 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            generate_password: field_0,
            ssh_public_key_secret_name: field_1,
            tags: field_2,
            username: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVirtualMachineUserCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "generate_password", &self.generate_password)?;
        crate::models::codec::put_some(
            out,
            "ssh_public_key_secret_name",
            &self.ssh_public_key_secret_name,
        )?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVirtualMachineUserCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVirtualMachineUserCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
