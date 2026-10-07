// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Ontology::list_object_type_instances`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OntologyListObjectTypeInstancesOptions {
    /// Page size (1–200, default 50)
    pub limit: Option<i64>,
    /// Rows to skip (default 0)
    pub offset: Option<i64>,
}

impl OntologyListObjectTypeInstancesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// Query and header parameters of [`Ontology::retrieve_object_type_instance_link`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OntologyRetrieveObjectTypeInstanceLinkOptions {
    /// Page size (1–200, default 50)
    pub limit: Option<i64>,
    /// Rows to skip (default 0)
    pub offset: Option<i64>,
}

impl OntologyRetrieveObjectTypeInstanceLinkOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// The ontology API, from the client's
/// [`ontology`](crate::api::Hyperfluid::ontology).
#[derive(Clone)]
pub struct Ontology {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Ontology {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Ontology")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Ontology {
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

    /// `GET /api/v1/orgs/{organization_id}/ontology/action-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_action_types(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ActionType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/action-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/action-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_action_type(
        &self,
        organization_id: uuid::Uuid,
        create_action_type_request: crate::models::CreateActionTypeRequest,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/action-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_action_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_action_type(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_action_type(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_action_type(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
        update_action_type_request: crate::models::UpdateActionTypeRequest,
    ) -> crate::api::Call<crate::models::ActionType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_body_param(update_action_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Execute an action type: build one constrained DML statement from the
    /// validated parameters and run it through the caller's JWT.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn execute_action_type(
        &self,
        organization_id: uuid::Uuid,
        action_type_id: uuid::Uuid,
        execute_action_request: crate::models::ExecuteActionRequest,
    ) -> crate::api::Call<crate::models::ActionResult> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("action_type_id", &action_type_id, "simple", false)
        .with_body_param(execute_action_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One-click persist of a reviewed (possibly user-edited) proposal. Not
    /// idempotent in the HTTP sense but idempotent-*ish* in effect: object types
    /// and link types that already exist (by `api_name`) are skipped rather than
    /// erroring, so re-submitting after editing only creates what's missing.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/apply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn apply(
        &self,
        organization_id: uuid::Uuid,
        apply_ontology_proposal_request: crate::models::ApplyOntologyProposalRequest,
    ) -> crate::api::Call<crate::models::AppliedProposal> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/apply",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(apply_ontology_proposal_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Natural-language Q&A over the org's semantic model. Grounds the LLM on the
    /// ontology DEFINITIONS only (object types, properties, links, actions — pure
    /// console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
    /// "what can I do to Z?" and returns validated `api_name` pointers the UI turns
    /// into one-click chips. Invented suggestions are dropped server-side.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/assistant`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500, 503).
    pub fn assistant(
        &self,
        organization_id: uuid::Uuid,
        assistant_request: crate::models::AssistantRequest,
    ) -> crate::api::Call<crate::models::AssistantAnswer> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/assistant",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(assistant_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Data Dock schema in, semantic-model proposal out. The schema is fetched
    /// through `tiny_query_service.get_schema` with the caller's own JWT —
    /// EXACTLY the grounding call `generate_dashboard_widgets` makes — so
    /// generation can never see more of the dock than the caller is themselves
    /// authorized to query.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/generate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500, 503).
    pub fn generate(
        &self,
        organization_id: uuid::Uuid,
        generate_ontology_request: crate::models::GenerateOntologyRequest,
    ) -> crate::api::Call<crate::models::OntologyProposal> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/generate",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(generate_ontology_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/link-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_link_types(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::LinkType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/link-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/link-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_link_type(
        &self,
        organization_id: uuid::Uuid,
        create_link_type_request: crate::models::CreateLinkTypeRequest,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/link-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_link_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_link_type(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_link_type(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_link_type(
        &self,
        organization_id: uuid::Uuid,
        link_type_id: uuid::Uuid,
        update_link_type_request: crate::models::UpdateLinkTypeRequest,
    ) -> crate::api::Call<crate::models::LinkType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
        .with_body_param(update_link_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_object_types(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ObjectType>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/object-types`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn create_object_type(
        &self,
        organization_id: uuid::Uuid,
        create_object_type_request: crate::models::CreateObjectTypeRequest,
    ) -> crate::api::Call<crate::models::ObjectType> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/object-types",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_object_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_object_type(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ObjectTypeWithProperties> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_object_type(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_object_type(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        update_object_type_request: crate::models::UpdateObjectTypeRequest,
    ) -> crate::api::Call<crate::models::ObjectType> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_body_param(update_object_type_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// A page of an object type's instances (real rows of its backing table).
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list_object_type_instances(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyListObjectTypeInstancesOptions>>,
    ) -> crate::api::Call<crate::models::InstancePage> {
        let OntologyListObjectTypeInstancesOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::list_object_type_instances`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_object_type_instances_iter(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyListObjectTypeInstancesOptions>>,
    ) -> crate::api::Paginator<crate::models::InstancePage, crate::models::ObjectInstance> {
        static WALK: crate::api::pagination::Walk<OntologyListObjectTypeInstancesOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: OntologyListObjectTypeInstancesOptions| {
            this.list_object_type_instances(
                organization_id.clone(),
                object_type_id.clone(),
                options,
            )
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ONTOLOGY_LIST_OBJECT_TYPE_INSTANCES,
            call,
        )
    }

    /// One instance by its primary-key value.
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_object_type_instance(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
    ) -> crate::api::Call<crate::models::ObjectInstance> {
        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
            .with_path_param("primary_key", primary_key)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Instances reachable from one instance across a link type — the graph
    /// traversal (e.g. a patient's encounters). Resolves the link direction, reads
    /// the join value off the source instance, then queries the other side.
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_object_type_instance_link(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
        link_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyRetrieveObjectTypeInstanceLinkOptions>>,
    ) -> crate::api::Call<crate::models::InstancePage> {
        let OntologyRetrieveObjectTypeInstanceLinkOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
            .with_path_param("primary_key", primary_key)
            .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("offset", offset)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::retrieve_object_type_instance_link`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn retrieve_object_type_instance_link_iter(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
        link_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyRetrieveObjectTypeInstanceLinkOptions>>,
    ) -> crate::api::Paginator<crate::models::InstancePage, crate::models::ObjectInstance> {
        static WALK: crate::api::pagination::Walk<OntologyRetrieveObjectTypeInstanceLinkOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let primary_key = primary_key.to_string();
        let this = self.clone();
        let call = move |options: OntologyRetrieveObjectTypeInstanceLinkOptions| {
            this.retrieve_object_type_instance_link(
                organization_id.clone(),
                object_type_id.clone(),
                &primary_key,
                link_type_id.clone(),
                options,
            )
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ONTOLOGY_RETRIEVE_OBJECT_TYPE_INSTANCE_LINK,
            call,
        )
    }

    /// `POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create_object_type_property(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        create_property_definition_request: crate::models::CreatePropertyDefinitionRequest,
    ) -> crate::api::Call<crate::models::PropertyDefinition> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_body_param(create_property_definition_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_property(
        &self,
        organization_id: uuid::Uuid,
        property_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("property_id", &property_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_property(
        &self,
        organization_id: uuid::Uuid,
        property_id: uuid::Uuid,
        update_property_definition_request: crate::models::UpdatePropertyDefinitionRequest,
    ) -> crate::api::Call<crate::models::PropertyDefinition> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("property_id", &property_id, "simple", false)
        .with_body_param(update_property_definition_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
