// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppPodInfo {
    /// Name of the container `status_reason`/`status_message` describe, when
    /// it names an init container specifically (e.g. `Init:0/1` surfaces as
    /// "blocked on init container `bootstrap-oidc`" rather than a bare
    /// phase). `None` when the app has no init containers, every init
    /// container has already completed, or the pod is ready.
    pub blocking_container: Option<String>,

    /// Every container this pod actually has, app container first then init
    /// containers in declared order (`pod_container_names`). The log-picker
    /// UI builds its options from here, not from the CRD's current spec, so
    /// an older or newer pod mid-rollout only ever offers containers it
    /// really has.
    pub containers: Vec<String>,

    /// The main container's image reference as Kubernetes resolved it. May
    /// still be a tag rather than a digest. Empty until the container has
    /// reported a status.
    pub image: String,

    /// The digest this pod is actually running (`sha256:...`), read from the
    /// main container's live status. Absent while the container is still
    /// being created or pulled, or if the reported value carries no digest
    /// at all.
    pub image_id: Option<String>,

    pub name: String,

    pub phase: String,

    pub ready: bool,

    pub restarts: i32,

    pub started_at: Option<String>,

    /// True = still starting up (no readiness verdict yet, e.g.
    /// ContainerCreating / PodInitializing); False = container running but
    /// probe actively failing / unready; None when `ready == true`.
    pub starting: Option<bool>,

    /// Longer human-readable explanation (waiting.message / prior-termination
    /// detail / Ready-condition message). None when `ready == true`.
    pub status_message: Option<String>,

    /// Short, machine-ish reason a non-ready instance is unhealthy, e.g.
    /// "ContainerCreating", "CrashLoopBackOff", "ImagePullBackOff",
    /// "ContainersNotReady". None when `ready == true`.
    pub status_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPodInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        containers: Vec<String>,
        image: impl Into<String>,
        name: impl Into<String>,
        phase: impl Into<String>,
        ready: bool,
        restarts: i32,
    ) -> Self {
        Self {
            blocking_container: None,
            containers,
            image: image.into(),
            image_id: None,
            name: name.into(),
            phase: phase.into(),
            ready,
            restarts,
            started_at: None,
            starting: None,
            status_message: None,
            status_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppPodInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("blocking_container")?;
        let field_1 = fields.required("containers")?;
        let field_2 = fields.required("image")?;
        let field_3 = fields.optional("image_id")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("phase")?;
        let field_6 = fields.required("ready")?;
        let field_7 = fields.required("restarts")?;
        let field_8 = fields.optional("started_at")?;
        let field_9 = fields.optional("starting")?;
        let field_10 = fields.optional("status_message")?;
        let field_11 = fields.optional("status_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            blocking_container: field_0,
            containers: field_1,
            image: field_2,
            image_id: field_3,
            name: field_4,
            phase: field_5,
            ready: field_6,
            restarts: field_7,
            started_at: field_8,
            starting: field_9,
            status_message: field_10,
            status_reason: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppPodInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "blocking_container", &self.blocking_container)?;
        out.put("containers", &self.containers)?;
        out.put("image", &self.image)?;
        crate::models::codec::put_some(out, "image_id", &self.image_id)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        out.put("ready", &self.ready)?;
        out.put("restarts", &self.restarts)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "starting", &self.starting)?;
        crate::models::codec::put_some(out, "status_message", &self.status_message)?;
        crate::models::codec::put_some(out, "status_reason", &self.status_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppPodInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppPodInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
