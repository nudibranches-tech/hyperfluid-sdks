// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IssuedScopedS3Key {
    pub access_key_id: String,

    /// A long-lived key is only valid at the gateway; RGW answers `InvalidAccessKeyId`.
    pub endpoint: String,

    pub id: uuid::Uuid,

    pub key_epoch: i32,

    pub permissions: Vec<String>,

    pub region: String,

    pub scopes: Vec<String>,

    pub secret_access_key: String,

    pub service_account_client_id: String,

    /// The dedicated, customer-owned service account created to carry this key's
    /// grants. Revoke the key, or delete this account, to end the credential.
    pub service_account_id: uuid::Uuid,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssuedScopedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        id: uuid::Uuid,
        key_epoch: i32,
        permissions: Vec<String>,
        region: impl Into<String>,
        scopes: Vec<String>,
        secret_access_key: impl Into<String>,
        service_account_client_id: impl Into<String>,
        service_account_id: uuid::Uuid,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            id,
            key_epoch,
            permissions,
            region: region.into(),
            scopes,
            secret_access_key: secret_access_key.into(),
            service_account_client_id: service_account_client_id.into(),
            service_account_id,
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IssuedScopedS3Key {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_id")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("key_epoch")?;
        let field_4 = fields.required("permissions")?;
        let field_5 = fields.required("region")?;
        let field_6 = fields.required("scopes")?;
        let field_7 = fields.required("secret_access_key")?;
        let field_8 = fields.required("service_account_client_id")?;
        let field_9 = fields.required("service_account_id")?;
        let field_10 = fields.required("tenant")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            endpoint: field_1,
            id: field_2,
            key_epoch: field_3,
            permissions: field_4,
            region: field_5,
            scopes: field_6,
            secret_access_key: field_7,
            service_account_client_id: field_8,
            service_account_id: field_9,
            tenant: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssuedScopedS3Key {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_id", &self.access_key_id)?;
        out.put("endpoint", &self.endpoint)?;
        out.put("id", &self.id)?;
        out.put("key_epoch", &self.key_epoch)?;
        out.put("permissions", &self.permissions)?;
        out.put("region", &self.region)?;
        out.put("scopes", &self.scopes)?;
        out.put("secret_access_key", &self.secret_access_key)?;
        out.put("service_account_client_id", &self.service_account_client_id)?;
        out.put("service_account_id", &self.service_account_id)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssuedScopedS3Key {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssuedScopedS3Key {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
