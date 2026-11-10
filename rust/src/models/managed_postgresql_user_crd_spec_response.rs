// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlUserCrdSpecResponse {
    pub cluster_name: String,

    pub permission_level: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlUserCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cluster_name: impl Into<String>,
        permission_level: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            cluster_name: cluster_name.into(),
            permission_level: permission_level.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlUserCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cluster_name")?;
        let field_1 = fields.required("permission_level")?;
        let field_2 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            cluster_name: field_0,
            permission_level: field_1,
            username: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlUserCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cluster_name", &self.cluster_name)?;
        out.put("permission_level", &self.permission_level)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlUserCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlUserCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
