// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BackupTargetCrdSpecResponse {
    pub access_key_secret_name: String,

    pub destination_path: String,

    pub endpoint_url: String,

    /// Effective retention window in days — the spec value, or the platform
    /// default when the spec leaves it unset.
    pub retention_days: i32,

    pub secret_access_key_secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_secret_name: impl Into<String>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        retention_days: i32,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        Self {
            access_key_secret_name: access_key_secret_name.into(),
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            retention_days,
            secret_access_key_secret_name: secret_access_key_secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BackupTargetCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_secret_name")?;
        let field_1 = fields.required("destination_path")?;
        let field_2 = fields.required("endpoint_url")?;
        let field_3 = fields.required("retention_days")?;
        let field_4 = fields.required("secret_access_key_secret_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_secret_name: field_0,
            destination_path: field_1,
            endpoint_url: field_2,
            retention_days: field_3,
            secret_access_key_secret_name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BackupTargetCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_secret_name", &self.access_key_secret_name)?;
        out.put("destination_path", &self.destination_path)?;
        out.put("endpoint_url", &self.endpoint_url)?;
        out.put("retention_days", &self.retention_days)?;
        out.put(
            "secret_access_key_secret_name",
            &self.secret_access_key_secret_name,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BackupTargetCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BackupTargetCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
