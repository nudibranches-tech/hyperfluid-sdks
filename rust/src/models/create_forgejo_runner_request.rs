// this file is @generated
use super::{runner_flavor_dto::RunnerFlavorDto, workload_egress::WorkloadEgress};

/// Request body for creating a Forgejo runner.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateForgejoRunnerRequest {
    pub egress: Option<Option<WorkloadEgress>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Forgejo runner labels assigned during registration
    /// (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    /// tags the runner accepts.
    pub labels: Option<Option<Vec<String>>>,

    /// Runner name, a valid DNS-1123 label:
    /// lowercase alphanumeric characters and hyphens only, 1–63 chars,
    /// cannot start or end with a hyphen.
    pub name: String,

    /// Number of runner pod replicas. Defaults to 1.
    pub replicas: Option<Option<i32>>,

    /// Runner container image. Defaults to the pinned Forgejo runner release.
    /// Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI.
    pub runner_image: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateForgejoRunnerRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            egress: None,
            flavor: None,
            labels: None,
            name: name.into(),
            replicas: None,
            runner_image: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `flavor`.
    #[must_use]
    pub fn flavor(mut self, flavor: impl Into<RunnerFlavorDto>) -> Self {
        self.flavor = Some(Some(flavor.into()));
        self
    }

    /// Sends `flavor` as `null`, clearing it.
    #[must_use]
    pub fn clear_flavor(mut self) -> Self {
        self.flavor = Some(None);
        self
    }

    /// Sets `labels`.
    #[must_use]
    pub fn labels(mut self, labels: impl Into<Vec<String>>) -> Self {
        self.labels = Some(Some(labels.into()));
        self
    }

    /// Sends `labels` as `null`, clearing it.
    #[must_use]
    pub fn clear_labels(mut self) -> Self {
        self.labels = Some(None);
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(Some(replicas.into()));
        self
    }

    /// Sends `replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_replicas(mut self) -> Self {
        self.replicas = Some(None);
        self
    }

    /// Sets `runner_image`.
    #[must_use]
    pub fn runner_image(mut self, runner_image: impl Into<String>) -> Self {
        self.runner_image = Some(Some(runner_image.into()));
        self
    }

    /// Sends `runner_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_runner_image(mut self) -> Self {
        self.runner_image = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateForgejoRunnerRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("egress")?;
        let field_1 = fields.nullable("flavor")?;
        let field_2 = fields.nullable("labels")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.nullable("replicas")?;
        let field_5 = fields.nullable("runner_image")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            flavor: field_1,
            labels: field_2,
            name: field_3,
            replicas: field_4,
            runner_image: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateForgejoRunnerRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "flavor", &self.flavor)?;
        crate::models::codec::put_some(out, "labels", &self.labels)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateForgejoRunnerRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateForgejoRunnerRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
