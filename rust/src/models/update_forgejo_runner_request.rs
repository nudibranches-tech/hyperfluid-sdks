// this file is @generated
use super::runner_flavor_dto::RunnerFlavorDto;

/// Partial update of a `ForgejoRunner` CR. Every field is optional; an absent
/// field leaves the current value untouched.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateForgejoRunnerRequest {
    /// Replacement allow-list references. An empty list detaches them all.
    pub allowlists: Option<Option<Vec<String>>>,

    /// Replacement extra egress FQDNs. The platform registry host the console
    /// injected at creation is always kept, so an empty list leaves only that.
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Replacement registration labels. An empty list clears them (the runner
    /// then only accepts jobs without a label constraint).
    pub labels: Option<Option<Vec<String>>>,

    /// New replica count; must be at least 1.
    pub replicas: Option<Option<i32>>,

    /// Replacement runner image. An empty string returns the runner to the
    /// platform default, which is resolved at reconcile time.
    pub runner_image: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateForgejoRunnerRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            extra_egress_fqdns: None,
            flavor: None,
            labels: None,
            replicas: None,
            runner_image: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(Some(allowlists.into()));
        self
    }

    /// Sends `allowlists` as `null`, clearing it.
    #[must_use]
    pub fn clear_allowlists(mut self) -> Self {
        self.allowlists = Some(None);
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

impl crate::models::codec::Decode for UpdateForgejoRunnerRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("allowlists")?;
        let field_1 = fields.nullable("extra_egress_fqdns")?;
        let field_2 = fields.nullable("flavor")?;
        let field_3 = fields.nullable("labels")?;
        let field_4 = fields.nullable("replicas")?;
        let field_5 = fields.nullable("runner_image")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            extra_egress_fqdns: field_1,
            flavor: field_2,
            labels: field_3,
            replicas: field_4,
            runner_image: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateForgejoRunnerRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowlists", &self.allowlists)?;
        crate::models::codec::put_some(out, "extra_egress_fqdns", &self.extra_egress_fqdns)?;
        crate::models::codec::put_some(out, "flavor", &self.flavor)?;
        crate::models::codec::put_some(out, "labels", &self.labels)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateForgejoRunnerRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateForgejoRunnerRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
