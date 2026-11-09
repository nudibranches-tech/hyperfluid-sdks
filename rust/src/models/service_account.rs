// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccount {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    /// Mirrored from the CRD. `false` means the account cannot obtain new tokens.
    pub enabled: bool,

    /// The client_id of the Keycloak client.
    pub iam_sa_client_id: String,

    /// The secret path in the secret store for the service account credentials.
    pub iam_sa_credentials_path: String,

    /// This is the storage ID of the Keycloak client NOT the client_id.
    pub iam_sa_id: uuid::Uuid,

    /// Keycloak's id for the client's service-account user — equal to the
    /// `sub` claim on tokens the client mints via `client_credentials`.
    /// `None` for a public client (which has no service-account user) or a
    /// row not yet reconciled by the operator or authenticated since this
    /// column was added. Read-time actor enrichment resolves an audited
    /// `oauth_id` against this column so a service account's name shows up
    /// in the audit trail without querying Keycloak.
    pub iam_sa_subject: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub managed_by_resource_id: Option<uuid::Uuid>,

    /// [`ResourceType`] key of the owning resource
    /// (`backup_target` | `registry` | `airflow` | `data_dock`), `null` when
    /// customer-owned.
    pub managed_by_resource_type: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Mirrored from the `ServiceAccount` CRD by the operator. Kept on the row
    /// so the list screen can show and filter the client type without reading
    /// custom resources.
    pub public_client: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        iam_sa_client_id: impl Into<String>,
        iam_sa_credentials_path: impl Into<String>,
        iam_sa_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        public_client: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            enabled,
            iam_sa_client_id: iam_sa_client_id.into(),
            iam_sa_credentials_path: iam_sa_credentials_path.into(),
            iam_sa_id,
            iam_sa_subject: None,
            id,
            managed_by_resource_id: None,
            managed_by_resource_type: None,
            name: name.into(),
            organization_id,
            public_client,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccount {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("enabled")?;
        let field_3 = fields.required("iam_sa_client_id")?;
        let field_4 = fields.required("iam_sa_credentials_path")?;
        let field_5 = fields.required("iam_sa_id")?;
        let field_6 = fields.optional("iam_sa_subject")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.optional("managed_by_resource_id")?;
        let field_9 = fields.optional("managed_by_resource_type")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.required("public_client")?;
        let field_13 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            description: field_1,
            enabled: field_2,
            iam_sa_client_id: field_3,
            iam_sa_credentials_path: field_4,
            iam_sa_id: field_5,
            iam_sa_subject: field_6,
            id: field_7,
            managed_by_resource_id: field_8,
            managed_by_resource_type: field_9,
            name: field_10,
            organization_id: field_11,
            public_client: field_12,
            updated_at: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccount {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("enabled", &self.enabled)?;
        out.put("iam_sa_client_id", &self.iam_sa_client_id)?;
        out.put("iam_sa_credentials_path", &self.iam_sa_credentials_path)?;
        out.put("iam_sa_id", &self.iam_sa_id)?;
        crate::models::codec::put_some(out, "iam_sa_subject", &self.iam_sa_subject)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(
            out,
            "managed_by_resource_id",
            &self.managed_by_resource_id,
        )?;
        crate::models::codec::put_some(
            out,
            "managed_by_resource_type",
            &self.managed_by_resource_type,
        )?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("public_client", &self.public_client)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccount {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccount {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
