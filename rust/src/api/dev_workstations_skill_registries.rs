// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations skill registries API, from the client's
/// [`dev_workstations_skill_registries`](crate::api::Hyperfluid::dev_workstations_skill_registries).
#[derive(Clone)]
pub struct DevWorkstationsSkillRegistries {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsSkillRegistries {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsSkillRegistries")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsSkillRegistries {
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

    /// The registry catalog for a harbor: its own registries first, then the
    /// platform's stock ones. Every entry carries `scope`, `read_only`,
    /// `auto_attach` and a skill count — enough to render the Skills tab and the
    /// create wizard's picker without a second call.
    ///
    /// A harbor registry shadows a platform registry of the same name. The agent
    /// catalog dedups the other way (built-ins win), but here the two cannot
    /// coexist on a workstation regardless of scope: a registry is mounted at
    /// `/run/skills/<name>`, so attaching both would be two volumes claiming one
    /// path. Hiding the platform row keeps the picker from offering a pair that
    /// cannot both be attached, and the harbor's own authored content is the more
    /// specific answer of the two.
    ///
    /// `GET /api/dev/harbors/{harbor_id}/skill-registries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_dev_harbor_skill_registries(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SkillRegistryCatalogEntry>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/harbors/{harbor_id}/skill-registries",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a registry in this harbor, optionally with its first skills.
    ///
    /// `POST /api/dev/harbors/{harbor_id}/skill-registries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create_dev_harbor_skill_registry(
        &self,
        harbor_id: uuid::Uuid,
        create_skill_registry_request: crate::models::CreateSkillRegistryRequest,
    ) -> crate::api::Call<crate::models::SkillRegistryResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/harbors/{harbor_id}/skill-registries",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_skill_registry_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One platform registry, by name, with every skill body. Read-only: it is a
    /// chart-installed CR with no row behind it, so nothing here can be edited.
    ///
    /// `GET /api/dev/harbors/{harbor_id}/skill-registries/platform/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_harbor_skill_registry_platform(
        &self,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::SkillRegistryResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/harbors/{harbor_id}/skill-registries/platform/{name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One harbor registry with every skill body. A registry id from another harbor
    /// is a 404, not a 403 — the console never confirms that someone else's id
    /// exists.
    ///
    /// `GET /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_harbor_skill_registry(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SkillRegistryResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a registry and its projected CR.
    ///
    /// Workstations that still name it keep the reference: the operator skips a
    /// reference that resolves to nothing rather than failing the reconcile, so a
    /// delete can never wedge a running pod. The console shows such an attachment as
    /// unresolved.
    ///
    /// `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_dev_harbor_skill_registry(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Patch a registry's metadata or root doc. `name` cannot change: it is the CR
    /// name and the in-pod mount directory. Absent fields are untouched; an empty
    /// string clears a nullable one.
    ///
    /// `PATCH /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_dev_harbor_skill_registry(
        &self,
        harbor_id: uuid::Uuid,
        registry_id: uuid::Uuid,
        update_skill_registry_request: crate::models::UpdateSkillRegistryRequest,
    ) -> crate::api::Call<crate::models::SkillRegistryResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("registry_id", &registry_id, "simple", false)
        .with_body_param(update_skill_registry_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Add a skill to a harbor registry. The body is markdown **without** front
    /// matter — the operator composes it when rendering the file into the pod.
    ///
    /// `POST /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_dev_harbor_skill_registry_skill(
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
    pub fn delete_dev_harbor_skill_registry_skill(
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
    pub fn update_dev_harbor_skill_registry_skill(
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
