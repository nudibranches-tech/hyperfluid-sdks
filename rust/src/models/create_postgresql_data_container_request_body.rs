// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreatePostgresqlDataContainerRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Managed PostgreSQL user whose credentials back the catalog. Must be a
    /// read-only (`viewer`) user of a DBaaS cluster in the same organization
    /// — the console derives the connection secret from the user's CRD
    /// status, so arbitrary secrets can no longer be linked.
    pub managed_postgresql_user_id: uuid::Uuid,

    /// Trino catalog name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePostgresqlDataContainerRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        managed_postgresql_user_id: uuid::Uuid,
        name: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            managed_postgresql_user_id,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreatePostgresqlDataContainerRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.required("managed_postgresql_user_id")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            managed_postgresql_user_id: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePostgresqlDataContainerRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put(
            "managed_postgresql_user_id",
            &self.managed_postgresql_user_id,
        )?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePostgresqlDataContainerRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePostgresqlDataContainerRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
