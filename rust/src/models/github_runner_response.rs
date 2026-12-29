// this file is @generated
use super::{
    github_runner_status_response::GithubRunnerStatusResponse, runner_flavor_dto::RunnerFlavorDto,
    runner_resources_dto::RunnerResourcesDto, workload_egress::WorkloadEgress,
};

/// A pool of GitHub runners, with its live status.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubRunnerResponse {
    /// Leaf name of the `GithubConnection` backing this pool.
    pub connection: String,

    pub egress: Option<WorkloadEgress>,

    pub flavor: RunnerFlavorDto,

    /// GitHub config URL the scale set registers against
    /// (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`).
    pub github_config_url: String,

    pub harbor_id: uuid::Uuid,

    pub max_runners: i32,

    pub min_runners: i32,

    /// Name of the pool. The `runs-on:` target is `status.runner_scale_set_name`, which the
    /// platform derives from this.
    pub name: String,

    pub organization_id: uuid::Uuid,

    pub resources: RunnerResourcesDto,

    pub runner_group: Option<String>,

    pub runner_image: Option<String>,

    /// The `runs-on:` name this pool was explicitly given, or `null` when it
    /// uses the derived one. This is the *configured* value — what a form
    /// should round-trip; the name actually registered with GitHub is
    /// `status.runner_scale_set_name`, which is set either way and is what a
    /// workflow must use.
    pub runs_on: Option<String>,

    pub status: GithubRunnerStatusResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection: impl Into<String>,
        flavor: impl Into<RunnerFlavorDto>,
        github_config_url: impl Into<String>,
        harbor_id: uuid::Uuid,
        max_runners: i32,
        min_runners: i32,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        resources: RunnerResourcesDto,
        status: GithubRunnerStatusResponse,
    ) -> Self {
        Self {
            connection: connection.into(),
            egress: None,
            flavor: flavor.into(),
            github_config_url: github_config_url.into(),
            harbor_id,
            max_runners,
            min_runners,
            name: name.into(),
            organization_id,
            resources,
            runner_group: None,
            runner_image: None,
            runs_on: None,
            status,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubRunnerResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connection")?;
        let field_1 = fields.optional("egress")?;
        let field_2 = fields.required("flavor")?;
        let field_3 = fields.required("github_config_url")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("max_runners")?;
        let field_6 = fields.required("min_runners")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("resources")?;
        let field_10 = fields.optional("runner_group")?;
        let field_11 = fields.optional("runner_image")?;
        let field_12 = fields.optional("runs_on")?;
        let field_13 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            egress: field_1,
            flavor: field_2,
            github_config_url: field_3,
            harbor_id: field_4,
            max_runners: field_5,
            min_runners: field_6,
            name: field_7,
            organization_id: field_8,
            resources: field_9,
            runner_group: field_10,
            runner_image: field_11,
            runs_on: field_12,
            status: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubRunnerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connection", &self.connection)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("flavor", &self.flavor)?;
        out.put("github_config_url", &self.github_config_url)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("max_runners", &self.max_runners)?;
        out.put("min_runners", &self.min_runners)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("resources", &self.resources)?;
        crate::models::codec::put_some(out, "runner_group", &self.runner_group)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        crate::models::codec::put_some(out, "runs_on", &self.runs_on)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubRunnerResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubRunnerResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
