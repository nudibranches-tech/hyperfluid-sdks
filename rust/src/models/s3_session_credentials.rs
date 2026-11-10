// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3SessionCredentials {
    pub access_key_id: String,

    pub endpoint: String,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub internal_endpoint: String,

    /// SigV4 signs over the region: ours is the RGW zonegroup `api_name`
    /// (`default`), not `us-east-1`. Wrong value fails every signature check.
    pub region: String,

    pub secret_access_key: String,

    pub session_token: String,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3SessionCredentials {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        internal_endpoint: impl Into<String>,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        session_token: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            expires_at: None,
            internal_endpoint: internal_endpoint.into(),
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            session_token: session_token.into(),
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3SessionCredentials {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_id")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.required("internal_endpoint")?;
        let field_4 = fields.required("region")?;
        let field_5 = fields.required("secret_access_key")?;
        let field_6 = fields.required("session_token")?;
        let field_7 = fields.required("tenant")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            endpoint: field_1,
            expires_at: field_2,
            internal_endpoint: field_3,
            region: field_4,
            secret_access_key: field_5,
            session_token: field_6,
            tenant: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3SessionCredentials {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_id", &self.access_key_id)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("internal_endpoint", &self.internal_endpoint)?;
        out.put("region", &self.region)?;
        out.put("secret_access_key", &self.secret_access_key)?;
        out.put("session_token", &self.session_token)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3SessionCredentials {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3SessionCredentials {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
