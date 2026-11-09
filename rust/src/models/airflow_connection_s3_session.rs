// this file is @generated

/// A short-lived object-store credential for one bucket connection.
///
/// `endpoint` is the IN-CLUSTER gateway address: a session authenticates at the
/// gateway that minted it and nowhere else, and the only caller of this route
/// runs inside the cluster.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowConnectionS3Session {
    pub access_key_id: String,

    pub endpoint: String,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// SigV4 signs over the region: ours is the RGW zonegroup `api_name`
    /// (`default`), not `us-east-1`.
    pub region: String,

    pub secret_access_key: String,

    pub session_token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowConnectionS3Session {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        session_token: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            expires_at: None,
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            session_token: session_token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowConnectionS3Session {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_id")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.required("region")?;
        let field_4 = fields.required("secret_access_key")?;
        let field_5 = fields.required("session_token")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            endpoint: field_1,
            expires_at: field_2,
            region: field_3,
            secret_access_key: field_4,
            session_token: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowConnectionS3Session {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_id", &self.access_key_id)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("region", &self.region)?;
        out.put("secret_access_key", &self.secret_access_key)?;
        out.put("session_token", &self.session_token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowConnectionS3Session {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowConnectionS3Session {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
