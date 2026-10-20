// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The forgejo runners API, from the client's
/// [`forgejo_runners`](crate::api::Hyperfluid::forgejo_runners).
#[derive(Clone)]
pub struct ForgejoRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ForgejoRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ForgejoRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ForgejoRunners {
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

    /// List all `ForgejoRunner` CRs for the harbor.
    ///
    /// Filters by the `hyperfluid.nudibranches.tech/harbor-id` label set on
    /// creation, so runners from other harbors sharing the same org namespace are
    /// excluded.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ForgejoRunnerResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a `ForgejoRunner` CR for the harbor's forge.
    ///
    /// The forge coordinates are resolved automatically from `harbor_id` —
    /// the caller never supplies `forge_namespace` or `forge_container_app`
    /// directly.  Returns 201 on success; 409 if a runner with that name already
    /// exists in the forge namespace.
    ///
    /// ## CI registry wiring (best-effort, console-internal)
    ///
    /// After the CR is created the console automatically:
    /// 1. Creates (or rotates) a harbor-scoped service account with the `editor`
    ///    role so CI jobs can pull, push, and delete images within the harbor's
    ///    registry projects.
    /// 2. Sets three org-level Forgejo Actions secrets (`REGISTRY_HOST`,
    ///    `REGISTRY_USERNAME`, `REGISTRY_PASSWORD`) so workflow steps can
    ///    `docker login` without any manual configuration.
    ///
    /// The registry host (`<org>.rg.<base-domain>`) is injected into
    /// `spec.extra_egress_fqdns` so the operator's `CiliumNetworkPolicy` allows
    /// outbound HTTPS to the registry from inside the Kata microVM.
    ///
    /// On clusters with a private platform CA (mkcert / corporate PKI) the
    /// operator additionally mounts the CA cert into the `dind` sidecar at
    /// `/etc/docker/certs.d/<registry_host>/ca.crt`; this is driven by
    /// `spec.registry_host` (set here) and the operator's `platform_ca_cert_b64`.
    ///
    /// **Provisioning failures do not roll back the CR.** The runner itself is
    /// functional regardless. If provisioning fails it is logged as a warning;
    /// deleting and re-creating the runner retries it (idempotent via Vault).
    /// The best-effort choice matches the operator's own pattern of decoupling
    /// CR creation from reconciliation: the CR is the authority, wiring is async.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_forgejo_runner_request: crate::models::CreateForgejoRunnerRequest,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_forgejo_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get a single `ForgejoRunner` CR by name.
    ///
    /// Useful for polling status while the operator provisions the runner.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a `ForgejoRunner` CR by name.
    ///
    /// Idempotent: returns 204 even when the CR does not exist (already deleted or
    /// never created).  The operator's finalizer will clean up the Pod and
    /// `CiliumNetworkPolicy` before the CR is fully removed.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Partially update a `ForgejoRunner` CR.
    ///
    /// Only the fields present in the body are written. Sizing and label changes
    /// roll the runner Deployment; egress changes re-render the network policy in
    /// place. The platform registry host stays in `extra_egress_fqdns` whatever the
    /// caller sends, and every attached allow-list must exist in this harbor.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        update_forgejo_runner_request: crate::models::UpdateForgejoRunnerRequest,
    ) -> crate::api::Call<crate::models::ForgejoRunnerResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_forgejo_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
