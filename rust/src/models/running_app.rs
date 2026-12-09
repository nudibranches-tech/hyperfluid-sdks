// this file is @generated
use super::running_volume::RunningVolume;

/// What runs in an environment, read from its app (never from the release it should run).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunningApp {
    /// The platform URL of the app.
    pub endpoint: Option<String>,

    pub health_path: Option<String>,

    pub image_digest: Option<String>,

    pub image_repository: String,

    pub image_tag: String,

    /// The primary port (`http`), else the first.
    pub port: Option<i32>,

    /// The app is reachable from the internet.
    pub public: bool,

    /// When the app last became ready or stopped being ready, as its status records it; absent
    /// when it records none.
    pub ready_changed_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The replicas that run its current spec and are ready.
    pub ready_replicas: i32,

    /// The replicas the app asks for.
    pub replicas: i32,

    pub volumes: Vec<RunningVolume>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunningApp {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        image_repository: impl Into<String>,
        image_tag: impl Into<String>,
        public: bool,
        ready_replicas: i32,
        replicas: i32,
        volumes: Vec<RunningVolume>,
    ) -> Self {
        Self {
            endpoint: None,
            health_path: None,
            image_digest: None,
            image_repository: image_repository.into(),
            image_tag: image_tag.into(),
            port: None,
            public,
            ready_changed_at: None,
            ready_replicas,
            replicas,
            volumes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunningApp {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("endpoint")?;
        let field_1 = fields.optional("health_path")?;
        let field_2 = fields.optional("image_digest")?;
        let field_3 = fields.required("image_repository")?;
        let field_4 = fields.required("image_tag")?;
        let field_5 = fields.optional("port")?;
        let field_6 = fields.required("public")?;
        let field_7 = fields.optional("ready_changed_at")?;
        let field_8 = fields.required("ready_replicas")?;
        let field_9 = fields.required("replicas")?;
        let field_10 = fields.required("volumes")?;
        let rest = fields.rest()?;
        Ok(Self {
            endpoint: field_0,
            health_path: field_1,
            image_digest: field_2,
            image_repository: field_3,
            image_tag: field_4,
            port: field_5,
            public: field_6,
            ready_changed_at: field_7,
            ready_replicas: field_8,
            replicas: field_9,
            volumes: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunningApp {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "health_path", &self.health_path)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        out.put("image_repository", &self.image_repository)?;
        out.put("image_tag", &self.image_tag)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("public", &self.public)?;
        crate::models::codec::put_some(out, "ready_changed_at", &self.ready_changed_at)?;
        out.put("ready_replicas", &self.ready_replicas)?;
        out.put("replicas", &self.replicas)?;
        out.put("volumes", &self.volumes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunningApp {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunningApp {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
