// this file is @generated
use super::persistence::Persistence;

/// What a release runs, copied into the release when it is built.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Runtime {
    pub args: Vec<String>,

    pub command: Vec<String>,

    /// The health check path; empty for a `job` part.
    pub health_path: String,

    /// The manifest digest the image is pinned by (`sha256:…`), read from the registry by the
    /// Build: the app runs `repository:tag@digest`, so a moved tag never changes what runs.
    pub image_digest: Option<String>,

    pub image_repository: String,

    pub image_tag: String,

    pub persistence: Option<Persistence>,

    /// The port the part listens on; 0 for a `job` part, which listens on none.
    pub port: i32,

    /// When a `job` part runs (its cron schedule): the app is a CronJob. Absent for a part that
    /// serves, so the runtime of a `web`/`service` part (and every release hash before job parts)
    /// stays byte-identical.
    pub schedule: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Runtime {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        args: Vec<String>,
        command: Vec<String>,
        health_path: impl Into<String>,
        image_repository: impl Into<String>,
        image_tag: impl Into<String>,
        port: i32,
    ) -> Self {
        Self {
            args,
            command,
            health_path: health_path.into(),
            image_digest: None,
            image_repository: image_repository.into(),
            image_tag: image_tag.into(),
            persistence: None,
            port,
            schedule: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Runtime {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("args")?;
        let field_1 = fields.required("command")?;
        let field_2 = fields.required("health_path")?;
        let field_3 = fields.optional("image_digest")?;
        let field_4 = fields.required("image_repository")?;
        let field_5 = fields.required("image_tag")?;
        let field_6 = fields.optional("persistence")?;
        let field_7 = fields.required("port")?;
        let field_8 = fields.optional("schedule")?;
        let rest = fields.rest()?;
        Ok(Self {
            args: field_0,
            command: field_1,
            health_path: field_2,
            image_digest: field_3,
            image_repository: field_4,
            image_tag: field_5,
            persistence: field_6,
            port: field_7,
            schedule: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Runtime {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("args", &self.args)?;
        out.put("command", &self.command)?;
        out.put("health_path", &self.health_path)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        out.put("image_repository", &self.image_repository)?;
        out.put("image_tag", &self.image_tag)?;
        crate::models::codec::put_some(out, "persistence", &self.persistence)?;
        out.put("port", &self.port)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Runtime {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Runtime {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
