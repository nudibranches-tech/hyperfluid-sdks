// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineUserResponse {
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The user has a generated password (readable through its credentials).
    pub has_password: bool,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub slug: String,

    /// Secret-manager name of the SSH public key authorized on the account.
    pub ssh_key_secret_name: Option<String>,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub username: String,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineUserResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        has_password: bool,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        username: impl Into<String>,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            conditions: None,
            created_at,
            has_password,
            id,
            organization_id,
            phase: None,
            slug: slug.into(),
            ssh_key_secret_name: None,
            tags,
            updated_at,
            username: username.into(),
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineUserResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("conditions")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("has_password")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.optional("phase")?;
        let field_6 = fields.required("slug")?;
        let field_7 = fields.optional("ssh_key_secret_name")?;
        let field_8 = fields.required("tags")?;
        let field_9 = fields.required("updated_at")?;
        let field_10 = fields.required("username")?;
        let field_11 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            created_at: field_1,
            has_password: field_2,
            id: field_3,
            organization_id: field_4,
            phase: field_5,
            slug: field_6,
            ssh_key_secret_name: field_7,
            tags: field_8,
            updated_at: field_9,
            username: field_10,
            virtual_machine_id: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineUserResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        out.put("has_password", &self.has_password)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "ssh_key_secret_name", &self.ssh_key_secret_name)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("username", &self.username)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineUserResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineUserResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
