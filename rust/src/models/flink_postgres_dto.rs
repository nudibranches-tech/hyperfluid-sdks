// this file is @generated

/// A database and user of a managed PostgreSQL instance of the same harbor.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkPostgresDto {
    pub database_name: String,

    pub managed_postgresql_id: uuid::Uuid,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkPostgresDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        database_name: impl Into<String>,
        managed_postgresql_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> Self {
        Self {
            database_name: database_name.into(),
            managed_postgresql_id,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkPostgresDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("database_name")?;
        let field_1 = fields.required("managed_postgresql_id")?;
        let field_2 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            database_name: field_0,
            managed_postgresql_id: field_1,
            user_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkPostgresDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("database_name", &self.database_name)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkPostgresDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkPostgresDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
