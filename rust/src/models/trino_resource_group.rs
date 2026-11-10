// this file is @generated

/// One resource group.
///
/// `hard_concurrency_limit` and `max_queued` are required by Trino itself, so
/// they are required here rather than defaulted — a default would be a number
/// the platform invented and then froze into the user's configuration.
#[derive(Clone, Debug, PartialEq)]
pub struct TrinoResourceGroup {
    /// Queries this group may run at once.
    pub hard_concurrency_limit: i32,

    /// Queries that may wait. Beyond it, Trino rejects with
    /// `QUERY_QUEUE_FULL` rather than queueing further.
    pub max_queued: i32,

    /// Dotted path, e.g. `global` or `global.batch`.
    pub name: String,

    /// `fair`, `weighted`, `weighted_fair` or `query_priority`. Absent means
    /// Trino's own default.
    pub scheduling_policy: Option<String>,

    /// Share of cluster memory, as a percentage (`"50%"`) or an absolute size
    /// (`"10GB"`). Absent means Trino's own default.
    pub soft_memory_limit: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroup {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hard_concurrency_limit: i32, max_queued: i32, name: impl Into<String>) -> Self {
        Self {
            hard_concurrency_limit,
            max_queued,
            name: name.into(),
            scheduling_policy: None,
            soft_memory_limit: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scheduling_policy`.
    #[must_use]
    pub fn scheduling_policy(mut self, scheduling_policy: impl Into<String>) -> Self {
        self.scheduling_policy = Some(scheduling_policy.into());
        self
    }

    /// Sets `soft_memory_limit`.
    #[must_use]
    pub fn soft_memory_limit(mut self, soft_memory_limit: impl Into<String>) -> Self {
        self.soft_memory_limit = Some(soft_memory_limit.into());
        self
    }
}

impl crate::models::codec::Decode for TrinoResourceGroup {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("hardConcurrencyLimit")?;
        let field_1 = fields.required("maxQueued")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("schedulingPolicy")?;
        let field_4 = fields.optional("softMemoryLimit")?;
        let rest = fields.rest()?;
        Ok(Self {
            hard_concurrency_limit: field_0,
            max_queued: field_1,
            name: field_2,
            scheduling_policy: field_3,
            soft_memory_limit: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoResourceGroup {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("hardConcurrencyLimit", &self.hard_concurrency_limit)?;
        out.put("maxQueued", &self.max_queued)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "schedulingPolicy", &self.scheduling_policy)?;
        crate::models::codec::put_some(out, "softMemoryLimit", &self.soft_memory_limit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoResourceGroup {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoResourceGroup {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
