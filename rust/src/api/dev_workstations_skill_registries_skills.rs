// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations skill registries skills API, from
/// [`DevWorkstationsSkillRegistries::skills`](crate::api::DevWorkstationsSkillRegistries::skills).
#[derive(Clone)]
pub struct DevWorkstationsSkillRegistriesSkills {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsSkillRegistriesSkills {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsSkillRegistriesSkills")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsSkillRegistriesSkills {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// Add a skill to a harbor registry. The body is markdown **without** front
    /// matter — the operator composes it when rendering the file into the pod.
    ///
    /// `POST /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
        create_skill_request: crate::models::CreateSkillRequest,
    ) -> crate::api::Call<crate::models::SkillResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_body_param(create_skill_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a skill. The registry's revision is bumped and the CR re-applied, so
    /// the skill stops reaching attached pods on the operator's next pass.
    ///
    /// `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
        skill_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_styled_path_param("skill_id", &skill_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Patch a skill's description or body. `name` is immutable.
    ///
    /// `PATCH /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
        skill_id: uuid::Uuid,
        update_skill_request: crate::models::UpdateSkillRequest,
    ) -> crate::api::Call<crate::models::SkillResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_styled_path_param("skill_id", &skill_id, "simple", false)
        .with_body_param(update_skill_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
