// this file is @generated
use super::compute_dock_crd_partition::ComputeDockCrdPartition;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockCrdSpecResponse {
    pub accounting_enabled: bool,

    pub auto_suspend_enabled: bool,

    pub auto_suspend_idle_minutes: Option<i32>,

    pub enabled: bool,

    pub engine: String,

    pub home_size: String,

    pub home_storage_class: Option<String>,

    pub login_enabled: bool,

    pub login_replicas: i32,

    pub partitions: Vec<ComputeDockCrdPartition>,

    pub rest_api_enabled: bool,

    pub rest_api_replicas: i32,

    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accounting_enabled: bool,
        auto_suspend_enabled: bool,
        enabled: bool,
        engine: impl Into<String>,
        home_size: impl Into<String>,
        login_enabled: bool,
        login_replicas: i32,
        partitions: Vec<ComputeDockCrdPartition>,
        rest_api_enabled: bool,
        rest_api_replicas: i32,
    ) -> Self {
        Self {
            accounting_enabled,
            auto_suspend_enabled,
            auto_suspend_idle_minutes: None,
            enabled,
            engine: engine.into(),
            home_size: home_size.into(),
            home_storage_class: None,
            login_enabled,
            login_replicas,
            partitions,
            rest_api_enabled,
            rest_api_replicas,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ComputeDockCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("accounting_enabled")?;
        let field_1 = fields.required("auto_suspend_enabled")?;
        let field_2 = fields.optional("auto_suspend_idle_minutes")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.required("engine")?;
        let field_5 = fields.required("home_size")?;
        let field_6 = fields.optional("home_storage_class")?;
        let field_7 = fields.required("login_enabled")?;
        let field_8 = fields.required("login_replicas")?;
        let field_9 = fields.required("partitions")?;
        let field_10 = fields.required("rest_api_enabled")?;
        let field_11 = fields.required("rest_api_replicas")?;
        let field_12 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            accounting_enabled: field_0,
            auto_suspend_enabled: field_1,
            auto_suspend_idle_minutes: field_2,
            enabled: field_3,
            engine: field_4,
            home_size: field_5,
            home_storage_class: field_6,
            login_enabled: field_7,
            login_replicas: field_8,
            partitions: field_9,
            rest_api_enabled: field_10,
            rest_api_replicas: field_11,
            version: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ComputeDockCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("accounting_enabled", &self.accounting_enabled)?;
        out.put("auto_suspend_enabled", &self.auto_suspend_enabled)?;
        crate::models::codec::put_some(
            out,
            "auto_suspend_idle_minutes",
            &self.auto_suspend_idle_minutes,
        )?;
        out.put("enabled", &self.enabled)?;
        out.put("engine", &self.engine)?;
        out.put("home_size", &self.home_size)?;
        crate::models::codec::put_some(out, "home_storage_class", &self.home_storage_class)?;
        out.put("login_enabled", &self.login_enabled)?;
        out.put("login_replicas", &self.login_replicas)?;
        out.put("partitions", &self.partitions)?;
        out.put("rest_api_enabled", &self.rest_api_enabled)?;
        out.put("rest_api_replicas", &self.rest_api_replicas)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ComputeDockCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ComputeDockCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
