// this file is @generated

/// An app of a place as the page shows it: what is stored, and what its live read says.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlaceAppView {
    /// A `job` app: the runs going right now.
    pub active_runs: Option<i32>,

    pub app_slug: String,

    pub container_app_id: Option<uuid::Uuid>,

    pub endpoint: Option<String>,

    /// `web`, `service` or `job`.
    pub kind: String,

    /// A `job` app: when it last started a run (RFC 3339); absent before the first.
    pub last_run_at: Option<String>,

    /// A `job` app: when a run last succeeded (RFC 3339); absent until one has.
    pub last_success_at: Option<String>,

    /// The app of a part the pinned release no longer has: it still runs, Yggdrasil never
    /// deletes it, a person removes it.
    pub orphaned: bool,

    pub part: String,

    /// A `job` app: when it runs (its cron expression, read in UTC), as read from the app.
    pub schedule: Option<String>,

    /// `ready`, `starting`, `missing`, `unreadable`; absent when the app was not read. A `job`
    /// app is `ready` once its CronJob is in place (suspended or not), whatever its last run did.
    pub status: Option<String>,

    /// A `job` app: no run starts on its own (every Preview's job is suspended: draft code never
    /// runs on a schedule by itself).
    pub suspended: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlaceAppView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_slug: impl Into<String>,
        kind: impl Into<String>,
        orphaned: bool,
        part: impl Into<String>,
    ) -> Self {
        Self {
            active_runs: None,
            app_slug: app_slug.into(),
            container_app_id: None,
            endpoint: None,
            kind: kind.into(),
            last_run_at: None,
            last_success_at: None,
            orphaned,
            part: part.into(),
            schedule: None,
            status: None,
            suspended: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlaceAppView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("active_runs")?;
        let field_1 = fields.required("app_slug")?;
        let field_2 = fields.optional("container_app_id")?;
        let field_3 = fields.optional("endpoint")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.optional("last_run_at")?;
        let field_6 = fields.optional("last_success_at")?;
        let field_7 = fields.required("orphaned")?;
        let field_8 = fields.required("part")?;
        let field_9 = fields.optional("schedule")?;
        let field_10 = fields.optional("status")?;
        let field_11 = fields.optional("suspended")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_runs: field_0,
            app_slug: field_1,
            container_app_id: field_2,
            endpoint: field_3,
            kind: field_4,
            last_run_at: field_5,
            last_success_at: field_6,
            orphaned: field_7,
            part: field_8,
            schedule: field_9,
            status: field_10,
            suspended: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlaceAppView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "active_runs", &self.active_runs)?;
        out.put("app_slug", &self.app_slug)?;
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "last_run_at", &self.last_run_at)?;
        crate::models::codec::put_some(out, "last_success_at", &self.last_success_at)?;
        out.put("orphaned", &self.orphaned)?;
        out.put("part", &self.part)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "suspended", &self.suspended)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlaceAppView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlaceAppView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
