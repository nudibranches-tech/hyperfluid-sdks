// this file is @generated
use super::{
    github_runner_egress_mode_dto::GithubRunnerEgressModeDto,
    github_runner_status_response::GithubRunnerStatusResponse, runner_flavor_dto::RunnerFlavorDto,
    runner_resources_dto::RunnerResourcesDto,
};

/// Response DTO for a `GithubRunner` pool CR, including live status for
/// polling in the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubRunnerResponse {
    /// Leaf name of the `GithubConnection` backing this pool.
    pub connection: String,

    pub egress_mode: GithubRunnerEgressModeDto,

    /// Destinations allowed for this pool ON TOP of the mandatory GitHub
    /// Actions / registry preset every runner gets — the user-editable half of
    /// the pool's egress policy.
    ///
    /// Returned so a client can APPEND to it. Without it the only safe edit is
    /// to replace the whole list, which means the user has to retype every
    /// entry to add one — and makes the "allow this blocked destination"
    /// action on the pool's network tab impossible to write correctly.
    /// `null` when the pool has no extras, which is how it is stored.
    pub extra_egress_fqdns: Option<Vec<String>>,

    pub flavor: RunnerFlavorDto,

    /// GitHub config URL the scale set registers against
    /// (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`).
    pub github_config_url: String,

    pub harbor_id: uuid::Uuid,

    pub max_runners: i32,

    pub min_runners: i32,

    /// CR `metadata.name`. The `runs-on:` target is
    /// `status.runner_scale_set_name`, which the operator derives from this.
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
        egress_mode: impl Into<GithubRunnerEgressModeDto>,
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
            egress_mode: egress_mode.into(),
            extra_egress_fqdns: None,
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
        let field_1 = fields.required("egress_mode")?;
        let field_2 = fields.optional("extra_egress_fqdns")?;
        let field_3 = fields.required("flavor")?;
        let field_4 = fields.required("github_config_url")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("max_runners")?;
        let field_7 = fields.required("min_runners")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("resources")?;
        let field_11 = fields.optional("runner_group")?;
        let field_12 = fields.optional("runner_image")?;
        let field_13 = fields.optional("runs_on")?;
        let field_14 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            egress_mode: field_1,
            extra_egress_fqdns: field_2,
            flavor: field_3,
            github_config_url: field_4,
            harbor_id: field_5,
            max_runners: field_6,
            min_runners: field_7,
            name: field_8,
            organization_id: field_9,
            resources: field_10,
            runner_group: field_11,
            runner_image: field_12,
            runs_on: field_13,
            status: field_14,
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
        out.put("egress_mode", &self.egress_mode)?;
        crate::models::codec::put_some(out, "extra_egress_fqdns", &self.extra_egress_fqdns)?;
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
