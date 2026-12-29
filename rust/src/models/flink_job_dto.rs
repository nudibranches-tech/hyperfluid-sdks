// this file is @generated
use super::{
    flink_jar_dto::FlinkJarDto, flink_sql_dto::FlinkSqlDto,
    flink_upgrade_mode_dto::FlinkUpgradeModeDto,
};

/// The job of an `application` deployment: exactly one of `jar` and `sql`.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkJobDto {
    pub allow_non_restored_state: Option<bool>,

    pub jar: Option<FlinkJarDto>,

    pub parallelism: i32,

    pub sql: Option<FlinkSqlDto>,

    pub upgrade_mode: Option<FlinkUpgradeModeDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(parallelism: i32) -> Self {
        Self {
            allow_non_restored_state: None,
            jar: None,
            parallelism,
            sql: None,
            upgrade_mode: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_non_restored_state`.
    #[must_use]
    pub fn allow_non_restored_state(mut self, allow_non_restored_state: impl Into<bool>) -> Self {
        self.allow_non_restored_state = Some(allow_non_restored_state.into());
        self
    }

    /// Sets `jar`.
    #[must_use]
    pub fn jar(mut self, jar: impl Into<FlinkJarDto>) -> Self {
        self.jar = Some(jar.into());
        self
    }

    /// Sets `sql`.
    #[must_use]
    pub fn sql(mut self, sql: impl Into<FlinkSqlDto>) -> Self {
        self.sql = Some(sql.into());
        self
    }

    /// Sets `upgrade_mode`.
    #[must_use]
    pub fn upgrade_mode(mut self, upgrade_mode: impl Into<FlinkUpgradeModeDto>) -> Self {
        self.upgrade_mode = Some(upgrade_mode.into());
        self
    }
}

impl crate::models::codec::Decode for FlinkJobDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_non_restored_state")?;
        let field_1 = fields.optional("jar")?;
        let field_2 = fields.required("parallelism")?;
        let field_3 = fields.optional("sql")?;
        let field_4 = fields.optional("upgrade_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_non_restored_state: field_0,
            jar: field_1,
            parallelism: field_2,
            sql: field_3,
            upgrade_mode: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "allow_non_restored_state",
            &self.allow_non_restored_state,
        )?;
        crate::models::codec::put_some(out, "jar", &self.jar)?;
        out.put("parallelism", &self.parallelism)?;
        crate::models::codec::put_some(out, "sql", &self.sql)?;
        crate::models::codec::put_some(out, "upgrade_mode", &self.upgrade_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
