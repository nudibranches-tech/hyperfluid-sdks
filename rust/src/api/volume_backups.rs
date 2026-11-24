// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`VolumeBackups::retrieve_organization_harbor_volume_backup_alignment`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions {
    /// The forge's app.
    pub consumer_name: String,
}

impl VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(consumer_name: impl Into<String>) -> Self {
        Self {
            consumer_name: consumer_name.into(),
        }
    }
}

/// Query and header parameters of [`VolumeBackups::list_organization_harbor_volume_backup_coverage`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions {
    /// The `source_kind` query parameter.
    pub source_kind: Option<VolumeBackupSourceKind>,
    /// The `source_name` query parameter.
    pub source_name: Option<String>,
}

impl VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            source_kind: None,
            source_name: None,
        }
    }

    /// Sets the `source_kind` query parameter.
    #[must_use]
    pub fn source_kind(mut self, source_kind: impl Into<VolumeBackupSourceKind>) -> Self {
        self.source_kind = Some(source_kind.into());
        self
    }

    /// Sets the `source_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source_kind(mut self, source_kind: Option<VolumeBackupSourceKind>) -> Self {
        self.source_kind = source_kind;
        self
    }

    /// Sets the `source_name` query parameter.
    #[must_use]
    pub fn source_name(mut self, source_name: impl Into<String>) -> Self {
        self.source_name = Some(source_name.into());
        self
    }

    /// Sets the `source_name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source_name(mut self, source_name: Option<String>) -> Self {
        self.source_name = source_name;
        self
    }
}

/// Query and header parameters of [`VolumeBackups::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VolumeBackupsListOptions {
    /// The `source_kind` query parameter.
    pub source_kind: Option<VolumeBackupSourceKind>,
    /// The `source_name` query parameter.
    pub source_name: Option<String>,
    /// The `claim_name` query parameter.
    pub claim_name: Option<String>,
}

impl VolumeBackupsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            source_kind: None,
            source_name: None,
            claim_name: None,
        }
    }

    /// Sets the `source_kind` query parameter.
    #[must_use]
    pub fn source_kind(mut self, source_kind: impl Into<VolumeBackupSourceKind>) -> Self {
        self.source_kind = Some(source_kind.into());
        self
    }

    /// Sets the `source_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source_kind(mut self, source_kind: Option<VolumeBackupSourceKind>) -> Self {
        self.source_kind = source_kind;
        self
    }

    /// Sets the `source_name` query parameter.
    #[must_use]
    pub fn source_name(mut self, source_name: impl Into<String>) -> Self {
        self.source_name = Some(source_name.into());
        self
    }

    /// Sets the `source_name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_source_name(mut self, source_name: Option<String>) -> Self {
        self.source_name = source_name;
        self
    }

    /// Sets the `claim_name` query parameter.
    #[must_use]
    pub fn claim_name(mut self, claim_name: impl Into<String>) -> Self {
        self.claim_name = Some(claim_name.into());
        self
    }

    /// Sets the `claim_name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_claim_name(mut self, claim_name: Option<String>) -> Self {
        self.claim_name = claim_name;
        self
    }
}

/// Query and header parameters of [`VolumeBackups::list_organization_harbor_volume_restores`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VolumeBackupsListOrganizationHarborVolumeRestoresOptions {
    /// The `consumer_kind` query parameter.
    pub consumer_kind: Option<VolumeBackupSourceKind>,
    /// The `consumer_name` query parameter.
    pub consumer_name: Option<String>,
}

impl VolumeBackupsListOrganizationHarborVolumeRestoresOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            consumer_kind: None,
            consumer_name: None,
        }
    }

    /// Sets the `consumer_kind` query parameter.
    #[must_use]
    pub fn consumer_kind(mut self, consumer_kind: impl Into<VolumeBackupSourceKind>) -> Self {
        self.consumer_kind = Some(consumer_kind.into());
        self
    }

    /// Sets the `consumer_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_consumer_kind(mut self, consumer_kind: Option<VolumeBackupSourceKind>) -> Self {
        self.consumer_kind = consumer_kind;
        self
    }

    /// Sets the `consumer_name` query parameter.
    #[must_use]
    pub fn consumer_name(mut self, consumer_name: impl Into<String>) -> Self {
        self.consumer_name = Some(consumer_name.into());
        self
    }

    /// Sets the `consumer_name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_consumer_name(mut self, consumer_name: Option<String>) -> Self {
        self.consumer_name = consumer_name;
        self
    }
}

/// The volume backups API, from the client's
/// [`volume_backups`](crate::api::Hyperfluid::volume_backups).
#[derive(Clone)]
pub struct VolumeBackups {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VolumeBackups {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VolumeBackups")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VolumeBackups {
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

    /// Which of the source control forge's restore points its database can come back to: the
    /// database's archive window, the points inside it and the newest of them, the one to propose.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-alignment`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_organization_harbor_volume_backup_alignment(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions,
    ) -> crate::api::Call<crate::models::ForgeAlignmentResponse> {
        let VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions { consumer_name } =
            options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-alignment",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_query_param("consumer_name", &consumer_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The backup state of the environment's live volumes: coverage, last success, next run and
    /// point count. Filter by app or workstation for its Backups tab.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-coverage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_harbor_volume_backup_coverage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions>>,
    ) -> crate::api::Call<Vec<crate::models::VolumeBackupCoverageResponse>> {
        let VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions {
            source_kind,
            source_name,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-coverage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("source_kind", source_kind)
        .with_optional_query_param("source_name", source_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The environment's restore points, newest first, deleted apps' and workstations' included.
    ///
    /// History groups by volume name: a volume deleted and re-created under the same name keeps its
    /// earlier points. Another user's workstation points appear only to a caller holding
    /// `volume_backup:manage_workspaces`, and that read is audited.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<VolumeBackupsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::VolumeBackupResponse>> {
        let VolumeBackupsListOptions {
            source_kind,
            source_name,
            claim_name,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("source_kind", source_kind)
        .with_optional_query_param("source_name", source_name)
        .with_optional_query_param("claim_name", claim_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Back up a volume now. `202`: the operator takes the point; poll it until it is no longer
    /// `in_flight`. `409` while a point of the volume is in flight or the volume is not backed up.
    /// A workstation's volume needs its owner, or `volume_backup:manage_workspaces` (audited).
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_volume_backup_request: crate::models::CreateVolumeBackupRequest,
    ) -> crate::api::Call<crate::models::VolumeBackupResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_volume_backup_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One restore point. Another user's workstation point is `403` without
    /// `volume_backup:manage_workspaces`; with it, the read is audited.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::VolumeBackupResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The environment's restores, newest first: running, finished and failed ones.
    ///
    /// A workstation's restore is the user's who asked; another user's appears only to a caller
    /// holding `volume_backup:manage_workspaces`, and that read is audited.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_harbor_volume_restores(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<VolumeBackupsListOrganizationHarborVolumeRestoresOptions>>,
    ) -> crate::api::Call<Vec<crate::models::VolumeRestoreResponse>> {
        let VolumeBackupsListOrganizationHarborVolumeRestoresOptions {
            consumer_kind,
            consumer_name,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("consumer_kind", consumer_kind)
        .with_optional_query_param("consumer_name", consumer_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Restores a restore point. `202`: the operator does the work; poll the restore until it is
    /// no longer `in_flight`.
    ///
    /// `InPlace` replaces the volume of the stopped app the point was taken from (`409` while it
    /// runs). With `align_database`, the source control forge's volume and database come back to
    /// the point's time together; the restore stops and restarts the forge itself, and needs
    /// `app_instance:update` on its `AppInstance` (`409` when the database's archive does not reach
    /// the point, naming the newest point it reaches). `NewClaim` creates a new volume: a new persistence entry of an app (`volume_name`), a
    /// new app, or a new workstation. It also needs `container_app:update` on an existing app, and
    /// the create permission of a new app or workstation. A workstation's point is its owner's, or
    /// `volume_backup:manage_workspaces`' (audited). An app's point restored into another app also
    /// needs `container_app:update` on the source app, and the points of the source control forge
    /// and of template-installed apps only go back to their own app. `409` for a point that is not complete, a
    /// volume another restore still holds, or a volume name already in use; `429` past the
    /// environment's daily limit of restores.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429).
    pub fn create_organization_harbor_volume_restore(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_volume_restore_request: crate::models::CreateVolumeRestoreRequest,
    ) -> crate::api::Call<crate::models::VolumeRestoreResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_volume_restore_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One restore. Another user's workstation restore is `403` without
    /// `volume_backup:manage_workspaces`; with it, the read is audited.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_harbor_volume_restore(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::VolumeRestoreResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Releases the hold of a failed restore: "start with an empty volume". Only a restore that
    /// failed after the old volume was deleted, and kept the volume held, can be released (`409`
    /// otherwise); the operator then lets the app create the volume empty. The release is audited.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_organization_harbor_volume_restore(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
