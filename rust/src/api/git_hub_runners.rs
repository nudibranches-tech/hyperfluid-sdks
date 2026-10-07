// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The git hub runners API, from the client's
/// [`git_hub_runners`](crate::api::Hyperfluid::git_hub_runners).
#[derive(Clone)]
pub struct GitHubRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GitHubRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GitHubRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GitHubRunners {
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

    /// List the org's `GithubConnection`s (metadata only, never credentials).
    ///
    /// `GET /api/v1/organizations/{organization_id}/github-connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_github_connections(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GithubConnectionResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/github-connections",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a `GithubConnection`: an org-scoped user-secret holding the GitHub
    /// credential (PAT or App key). Write-only — no read endpoint ever returns it.
    ///
    /// ## The credential is proved against GitHub before it is stored
    /// A credential is only worth storing if GitHub accepts it, and the cost of
    /// finding out later is high: an unusable credential is accepted silently
    /// today, and the first symptom is a pool that never comes online, with the
    /// real reason buried in an ARC listener log the user cannot see. So the
    /// connection is used, once, before anything is written — and if GitHub
    /// refuses it, the 400 carries GitHub's own sentence ("Bad credentials",
    /// "Integration not found", …).
    ///
    /// The same round trip is what makes `installation_id` optional for the App
    /// case: `GET /app/installations` answers it. See [`resolve_app_installation`].
    ///
    /// `POST /api/v1/organizations/{organization_id}/github-connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500, 502).
    pub fn create_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        create_github_connection_request: crate::models::CreateGithubConnectionRequest,
    ) -> crate::api::Call<crate::models::GithubConnectionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/github-connections",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_github_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update a `GithubConnection` in place: rotate the stored credential, and
    /// optionally move the connection to a different GitHub host.
    ///
    /// ## Why the credential is always required
    /// The stored credential is write-only — no endpoint hands one back — so there
    /// is nothing here to partially edit. Requiring it also means every update
    /// re-proves a working credential against the *effective* host before anything
    /// is overwritten, which is what makes the failure mode "GitHub refused this,
    /// nothing changed" instead of "your pools stop renewing their registration
    /// token an hour from now".
    ///
    /// The name is not editable: it is what every pool's `connection_secret_name`
    /// resolves through, and renaming it would orphan them. Rename = create the new
    /// one, move the pools, delete the old one.
    ///
    /// ## Propagation
    /// The operator re-projects each pool's `githubConfigSecret` from this secret
    /// on every reconcile, so a rotation reaches running pools on their next tick
    /// (~2 minutes for a healthy pool) with no pool edit and no restart.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/github-connections/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500, 502).
    pub fn update_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        update_github_connection_request: crate::models::UpdateGithubConnectionRequest,
    ) -> crate::api::Call<crate::models::GithubConnectionResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/github-connections/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_github_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a `GithubConnection` by name.
    ///
    /// Refuses while any pool still references it (409): a pool whose connection
    /// disappeared keeps its already-projected `githubConfigSecret` and then starts
    /// failing token refreshes with no local signal — delete the pools first.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/github-connections/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn delete_organization_github_connection(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/github-connections/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// List every org/user a stored connection can register a runner pool on.
    ///
    /// This is what makes the pool-create form fill itself in: the response carries
    /// the organization login (the value `scope` needs) and, for a GitHub App, the
    /// installation id — the number users were previously copying out of the tail
    /// of a GitHub settings URL.
    ///
    /// For an App connection the result is filtered to the installation the
    /// connection is pinned to. Offering the App's other installations would be
    /// offering pools that cannot work: ARC authenticates with one installation id,
    /// and a pool registered on a different org than that installation covers fails
    /// at listener startup. An empty result for an App connection therefore means
    /// the installation was removed on GitHub's side — which is itself the signal
    /// the user needs.
    ///
    /// Requires `secret:read` on the backing secret in addition to
    /// `forgejo_runner:read`: nothing is returned *from* the credential, but the
    /// credential is used to act as the organization on GitHub, and an org that
    /// denies `secret:read` to a role must not have that role drive it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/github-connections/{name}/targets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500, 502).
    pub fn list_organization_github_connection_targets(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<Vec<crate::models::GithubConnectionTarget>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/github-connections/{name}/targets",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List all `GithubRunner` pool CRs for the harbor.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GithubRunnerResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a `GithubRunner` pool CR for this harbor.
    ///
    /// Validates that the referenced `GithubConnection` exists before creating the
    /// CR (fail fast in the UI rather than at reconcile time). Returns 201; 409 if
    /// a pool with that name already exists.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_github_runner_request: crate::models::CreateGithubRunnerRequest,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_github_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get a single `GithubRunner` pool CR by name (status polling).
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a `GithubRunner` pool CR by name.
    ///
    /// Idempotent: 204 even when already absent. The operator's finalizer tears
    /// down the `AutoscalingRunnerSet` (ARC deregisters the scale set from
    /// GitHub), the config secret, and the network policy via ownerReference GC.
    ///
    /// The 204 is held until the CR is observed gone (bounded — see
    /// [`DELETE_SETTLE_BUDGET`]). `Api::delete` only *marks* a finalized object,
    /// so returning on its acknowledgement made the client's post-delete refetch
    /// race the finalizer and re-render the pool it had just deleted.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Edit a `GithubRunner` pool in place.
    ///
    /// Exists because the alternative — delete and recreate — deregisters the scale
    /// set from GitHub, which drops the `runs-on:` target and interrupts whatever
    /// was running. Every field below can change without that happening.
    ///
    /// ## What the operator does with each field
    /// - **`min_runners` / `max_runners`** — a live resize. ARC moves the target
    ///   count on the existing `AutoscalingRunnerSet`; no pod is recreated and no
    ///   running job is touched.
    /// - **`flavor` / `runner_image`** — a template change. The runner pod spec is
    ///   rewritten, so jobs already executing finish on the old template and the
    ///   next ones start on the new one. Nothing is killed mid-job.
    /// - **`runner_group`** — re-registers the scale set into another GitHub runner
    ///   group. Brief, and the scale-set name is unchanged, so `runs-on:` keeps
    ///   working.
    /// - **`runs_on`** — deregisters the scale set and registers it again under a
    ///   new name. The one edit here that workflows can see, and the one with
    ///   downtime: GitHub will not move a registration's runner label in place, so
    ///   the `AutoscalingRunnerSet` is deleted and re-applied (its Kubernetes name
    ///   is unchanged, as is every other object). ARC drains in-flight runners
    ///   first, so no job is killed, but the pool accepts nothing until the new
    ///   registration is live, and a workflow still naming the old value queues
    ///   until it is updated. `""` hands the name back to the derived one.
    /// - **`extra_egress_fqdns`** — the pool's network policy is re-rendered. It
    ///   replaces the previous list wholesale rather than merging into it. Entries
    ///   are `host` (443/TCP) or `host:port`.
    /// - **`egress_mode`** — the pool's network policy is re-rendered, in place and
    ///   without recreating a pod. Cilium applies the new policy to the live
    ///   endpoints, so a job already running keeps its established connections and
    ///   only its *next* connect is judged by the new posture.
    /// - **`connection`** — the pool's config secret is re-projected from the new
    ///   credential. This is the rotation path: swap in a fresh App key or PAT
    ///   without the scale set ever leaving GitHub.
    ///
    /// `scope` is deliberately not editable; see [`UpdateGithubRunnerRequest`].
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        update_github_runner_request: crate::models::UpdateGithubRunnerRequest,
    ) -> crate::api::Call<crate::models::GithubRunnerResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(update_github_runner_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
