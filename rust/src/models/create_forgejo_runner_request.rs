// this file is @generated
use super::runner_flavor_dto::RunnerFlavorDto;

/// Request body for creating a `ForgejoRunner` CR.
///
/// The forge coordinates (namespace, container-app label) are resolved
/// automatically from `harbor_id` via `resolve_forge`; the caller never
/// supplies them directly.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateForgejoRunnerRequest {
    /// Names of this harbor's egress allow-lists (the same lists Dev
    /// Workstations attach) whose FQDNs the runner may also reach.
    pub allowlists: Option<Vec<String>>,

    /// Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to,
    /// beyond the mandatory set (in-cluster forge + console token endpoint).
    /// Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Forgejo runner labels assigned during registration
    /// (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    /// tags the runner accepts.
    pub labels: Option<Option<Vec<String>>>,

    /// CR name — must be a valid DNS-1123 label:
    /// lowercase alphanumeric characters and hyphens only, 1–63 chars,
    /// cannot start or end with a hyphen.
    pub name: String,

    /// Number of runner pod replicas. Defaults to 1.
    pub replicas: Option<Option<i32>>,

    /// Runner container image. Defaults to the pinned Forgejo runner release
    /// (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a
    /// custom image compatible with the Forgejo runner binary CLI.
    pub runner_image: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateForgejoRunnerRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            allowlists: None,
            extra_egress_fqdns: None,
            flavor: None,
            labels: None,
            name: name.into(),
            replicas: None,
            runner_image: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `extra_egress_fqdns`.
    #[must_use]
    pub fn extra_egress_fqdns(mut self, extra_egress_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_egress_fqdns = Some(Some(extra_egress_fqdns.into()));
        self
    }

    /// Sends `extra_egress_fqdns` as `null`, clearing it.
    #[must_use]
    pub fn clear_extra_egress_fqdns(mut self) -> Self {
        self.extra_egress_fqdns = Some(None);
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
        let field_0 = fields.optional("allowlists")?;
        let field_1 = fields.nullable("extra_egress_fqdns")?;
        let field_2 = fields.nullable("flavor")?;
        let field_3 = fields.nullable("labels")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.nullable("replicas")?;
        let field_6 = fields.nullable("runner_image")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            extra_egress_fqdns: field_1,
            flavor: field_2,
            labels: field_3,
            name: field_4,
            replicas: field_5,
            runner_image: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateForgejoRunnerRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowlists", &self.allowlists)?;
        crate::models::codec::put_some(out, "extra_egress_fqdns", &self.extra_egress_fqdns)?;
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
