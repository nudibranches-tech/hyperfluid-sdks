// this file is @generated

/// Detail view of a PostgreSQL connector with the linked DBaaS context
/// resolved (cluster + user), as served to the catalog detail page.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PostgresqlConnectorDetail {
    pub cluster_id: Option<uuid::Uuid>,

    pub cluster_name: Option<String>,

    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_user_id: Option<uuid::Uuid>,

    pub name: String,

    /// Permission level of the linked user (always `viewer` for non-legacy rows).
    pub permission_level: Option<String>,

    pub secret_name: String,

    /// Username of the linked managed PostgreSQL user.
    pub username: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PostgresqlConnectorDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        secret_name: impl Into<String>,
    ) -> Self {
        Self {
            cluster_id: None,
            cluster_name: None,
            data_dock_id,
            id,
            managed_postgresql_user_id: None,
            name: name.into(),
            permission_level: None,
            secret_name: secret_name.into(),
            username: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PostgresqlConnectorDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cluster_id")?;
        let field_1 = fields.optional("cluster_name")?;
        let field_2 = fields.required("data_dock_id")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("managed_postgresql_user_id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("permission_level")?;
        let field_7 = fields.required("secret_name")?;
        let field_8 = fields.optional("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            cluster_id: field_0,
            cluster_name: field_1,
            data_dock_id: field_2,
            id: field_3,
            managed_postgresql_user_id: field_4,
            name: field_5,
            permission_level: field_6,
            secret_name: field_7,
            username: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PostgresqlConnectorDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cluster_id", &self.cluster_id)?;
        crate::models::codec::put_some(out, "cluster_name", &self.cluster_name)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_user_id",
            &self.managed_postgresql_user_id,
        )?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "permission_level", &self.permission_level)?;
        out.put("secret_name", &self.secret_name)?;
        crate::models::codec::put_some(out, "username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PostgresqlConnectorDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PostgresqlConnectorDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
