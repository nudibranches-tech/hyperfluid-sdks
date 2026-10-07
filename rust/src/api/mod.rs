// this file is @generated
//! The [`Hyperfluid`] client, its resources and what their calls take and return.
#[path = "../call.rs"]
mod call;
pub mod client;
#[path = "../event_stream.rs"]
mod event_stream;
#[path = "../middleware.rs"]
pub mod middleware;
#[path = "../upload.rs"]
pub mod upload;
pub use crate::connector::{http_client, HttpClient};
pub use call::{ApiResponse, Call};
pub use event_stream::{EventStream, SseEvent};
pub use upload::{RequestBody, Upload};
#[path = "../auth_schemes.rs"]
pub(crate) mod auth_schemes;
pub use auth_schemes::{BasicAuth, TokenProvider};
#[path = "../pagination.rs"]
pub(crate) mod pagination;
pub use pagination::{Page, Pages, Paginator};
#[path = "../request_options.rs"]
mod request_options;
pub use request_options::RequestOptions;

/// The `http` crate, whose `HeaderMap`, `StatusCode` and `Method` the API uses.
pub use ::http;
pub use bytes::Bytes;

/// The error body nearly every operation documents.
pub type ErrorBody = crate::models::ApiErrorBody;

mod accept_invitation;
mod ai_agents;
mod airflow_connections;
mod airflows;
mod alert_rules;
mod alerting_settings;
mod api_keys;
mod app_instances;
mod app_templates;
mod atlas;
mod audit_logs;
mod authorization;
mod backup_targets;
mod bifrost;
mod buckets;
mod changelogs;
mod check_name_availability;
mod ci_runners;
mod cli;
mod compute_docks;
mod console_config;
mod container_apps;
mod converters;
mod crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table;
mod crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers;
mod create_invitation;
mod create_signup_request;
mod dagsters;
mod dashboards;
mod data_docks;
mod decline_invitation;
mod dev_workstations;
mod dev_workstations_agent_chat;
mod dev_workstations_ai;
mod dev_workstations_audit;
mod dev_workstations_egress_allowlists;
mod dev_workstations_egress_flows;
mod dev_workstations_files;
mod dev_workstations_forgejo;
mod dev_workstations_git_ops;
mod dev_workstations_metrics;
mod dev_workstations_preview_ports;
mod dev_workstations_preview_proxy;
mod dev_workstations_repositories;
mod dev_workstations_scm;
mod dev_workstations_skill_registries;
mod domain_verifications;
mod faker_create_schema;
mod faker_create_table;
mod faker_create_table_structured;
mod faker_delete_schema;
mod faker_delete_schema_preview;
mod faker_delete_table;
mod faker_delete_table_preview;
mod faker_get_field_types;
mod faker_get_schemas;
mod faker_get_table;
mod faker_get_tables;
mod faker_update_table;
mod forgejo_runners;
mod get_data_container;
mod get_invitation_preview;
mod get_signup_page_copy;
mod git_hub_runners;
mod handlers;
mod harbors;
mod hf_key_value_caches;
mod iceberg_create_iceberg_data_container;
mod iceberg_create_schema;
mod iceberg_create_table;
mod iceberg_delete_schema;
mod iceberg_delete_table;
mod iceberg_get_iceberg_data_container;
mod iceberg_get_schemas;
mod iceberg_get_table_columns;
mod iceberg_get_tables;
mod iceberg_health;
mod iceberg_optimize;
mod identity_providers;
mod kafka_services;
mod kafka_topics;
mod list_identity_providers;
mod list_invitations;
mod llm_credits;
mod managed_postgre_sq_ls;
mod managed_postgre_sql_users;
mod managed_postgresql_backups;
mod managed_postgresql_imports;
mod model_catalog;
mod model_serving;
mod monitoring;
mod newsletter;
mod nextflow;
mod ontology;
mod open_data;
mod org_storage;
mod organization_features;
mod organizations;
mod orgs;
mod petite_requete;
mod pipelines;
mod postgresql_create_postgresql_data_container;
mod postgresql_get_postgresql_data_container;
mod quotas;
mod redeem_invitation;
mod register_invitation;
mod registries;
mod registry;
mod registry_projects;
mod registry_views;
mod resend_invitation;
mod revoke_invitation;
mod s3_long_lived_keys;
mod s3_sessions;
mod sapience_resources;
mod secrets;
mod security_api;
mod service_accounts;
mod service_links;
mod shared_models;
mod super_catalog_exposure_handlers;
mod super_catalog_handlers;
mod super_internet_exposure_handlers;
mod super_organizations_list_users;
mod super_resource_groups_handlers;
mod super_search_handlers;
mod support;
mod table_classifications;
mod terraform_registry;
mod token_usage;
mod trino_connectors;
mod unified_catalog;
mod user_attributes;
mod verify_signup_request;
mod workload_security;
mod workstation_templates;

pub use self::{
    accept_invitation::AcceptInvitation,
    ai_agents::AiAgents,
    airflow_connections::AirflowConnections,
    airflows::{Airflows, AirflowsListLogsOptions, AirflowsListPodLogsOptions},
    alert_rules::AlertRules,
    alerting_settings::{AlertingSettings, AlertingSettingsListOrganizationAlertingEventsOptions},
    api_keys::ApiKeys,
    app_instances::AppInstances,
    app_templates::AppTemplates,
    atlas::{
        Atlas, AtlasDeleteOrganizationDocEntryOptions, AtlasListOrganizationDocEntryHistoryOptions,
        AtlasRetrieveOrganizationDocArticleOptions, AtlasRetrieveOrganizationDocsManifestOptions,
    },
    audit_logs::{
        AuditLogs, AuditLogsGetAuditLogHandlerOptions, AuditLogsGetAuditLogsHandlerOptions,
        AuditLogsListSecurityDecisionsOptions, AuditLogsRetrieveLiveOptions,
        AuditLogsRetrieveSecurityDecisionsSummaryOptions,
    },
    authorization::{
        Authorization, AuthorizationDeleteOrganizationGroupRoleOptions,
        AuthorizationDeleteOrganizationServiceAccountRoleOptions,
        AuthorizationListOrganizationAccessOptions,
        AuthorizationUpdateOrganizationGroupRoleOptions,
        AuthorizationUpdateOrganizationServiceAccountRoleOptions,
    },
    backup_targets::BackupTargets,
    bifrost::Bifrost,
    buckets::{
        Buckets, BucketsArchiveOperationsOptions, BucketsDeleteObjectsOptions,
        BucketsDownloadArchiveOperationOptions, BucketsDownloadObjectOptions,
        BucketsListObjectsOptions, BucketsListOptions, BucketsUploadObjectOptions,
    },
    changelogs::Changelogs,
    check_name_availability::CheckNameAvailability,
    ci_runners::CiRunners,
    cli::Cli,
    client::{Hyperfluid, HyperfluidBuilder},
    compute_docks::ComputeDocks,
    console_config::ConsoleConfig,
    container_apps::{
        ContainerApps, ContainerAppsCheckCustomDomainAvailabilityOptions,
        ContainerAppsListPodLogsOptions, ContainerAppsRetrievePlatformUrlOptions,
    },
    converters::{Converters, ConvertersFilePreviewBody, ConvertersFileToTableBody},
    crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table::CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
    crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers::{
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions,
    },
    create_invitation::CreateInvitation,
    create_signup_request::CreateSignupRequest,
    dagsters::Dagsters,
    dashboards::{Dashboards, DashboardsListOptions},
    data_docks::DataDocks,
    decline_invitation::DeclineInvitation,
    dev_workstations::DevWorkstations,
    dev_workstations_agent_chat::{
        DevWorkstationsAgentChat, DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions,
        DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions,
    },
    dev_workstations_ai::DevWorkstationsAi,
    dev_workstations_audit::{
        DevWorkstationsAudit, DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions,
    },
    dev_workstations_egress_allowlists::DevWorkstationsEgressAllowlists,
    dev_workstations_egress_flows::{
        DevWorkstationsEgressFlows, DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions,
    },
    dev_workstations_files::{
        DevWorkstationsFiles, DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions,
    },
    dev_workstations_forgejo::{
        DevWorkstationsForgejo, DevWorkstationsForgejoListDevForgejoRepositoriesOptions,
    },
    dev_workstations_git_ops::{
        DevWorkstationsGitOps, DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions,
        DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions,
        DevWorkstationsGitOpsAgentGitDevWorkstationOptions,
        DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions,
        DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions,
        DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions,
        DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions,
    },
    dev_workstations_metrics::DevWorkstationsMetrics,
    dev_workstations_preview_ports::DevWorkstationsPreviewPorts,
    dev_workstations_preview_proxy::DevWorkstationsPreviewProxy,
    dev_workstations_repositories::DevWorkstationsRepositories,
    dev_workstations_scm::{
        DevWorkstationsScm, DevWorkstationsScmListDevScmBranchesOptions,
        DevWorkstationsScmListDevScmRepositoriesOptions,
    },
    dev_workstations_skill_registries::DevWorkstationsSkillRegistries,
    domain_verifications::DomainVerifications,
    faker_create_schema::FakerCreateSchema,
    faker_create_table::FakerCreateTable,
    faker_create_table_structured::FakerCreateTableStructured,
    faker_delete_schema::FakerDeleteSchema,
    faker_delete_schema_preview::FakerDeleteSchemaPreview,
    faker_delete_table::FakerDeleteTable,
    faker_delete_table_preview::FakerDeleteTablePreview,
    faker_get_field_types::FakerGetFieldTypes,
    faker_get_schemas::FakerGetSchemas,
    faker_get_table::FakerGetTable,
    faker_get_tables::FakerGetTables,
    faker_update_table::FakerUpdateTable,
    forgejo_runners::ForgejoRunners,
    get_data_container::GetDataContainer,
    get_invitation_preview::GetInvitationPreview,
    get_signup_page_copy::GetSignupPageCopy,
    git_hub_runners::GitHubRunners,
    handlers::Handlers,
    harbors::{Harbors, HarborsListDataDocksOptions, HarborsListOptions},
    hf_key_value_caches::HfKeyValueCaches,
    iceberg_create_iceberg_data_container::IcebergCreateIcebergDataContainer,
    iceberg_create_schema::IcebergCreateSchema,
    iceberg_create_table::IcebergCreateTable,
    iceberg_delete_schema::IcebergDeleteSchema,
    iceberg_delete_table::IcebergDeleteTable,
    iceberg_get_iceberg_data_container::IcebergGetIcebergDataContainer,
    iceberg_get_schemas::IcebergGetSchemas,
    iceberg_get_table_columns::IcebergGetTableColumns,
    iceberg_get_tables::IcebergGetTables,
    iceberg_health::IcebergHealth,
    iceberg_optimize::{
        IcebergOptimize, IcebergOptimizeListDataContainerOptimizeHistoryOptions,
        IcebergOptimizeListDataContainerOptimizeRunLogsOptions,
    },
    identity_providers::IdentityProviders,
    kafka_services::{KafkaServices, KafkaServicesListOptions},
    kafka_topics::{KafkaTopics, KafkaTopicsListKafkaServiceTopicsOptions},
    list_identity_providers::ListIdentityProviders,
    list_invitations::ListInvitations,
    llm_credits::{LlmCredits, LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions},
    managed_postgre_sq_ls::{
        ManagedPostgreSqLs, ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions,
    },
    managed_postgre_sql_users::ManagedPostgreSqlUsers,
    managed_postgresql_backups::{
        ManagedPostgresqlBackups,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions,
    },
    managed_postgresql_imports::{
        ManagedPostgresqlImports,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions,
        ManagedPostgresqlImportsUploadOptions,
    },
    model_catalog::{ModelCatalog, ModelCatalogRetrieveOptions},
    model_serving::ModelServing,
    monitoring::{
        Monitoring, MonitoringListAiAgentMetricsOptions, MonitoringListAirflowLogsOptions,
        MonitoringListBifrostEventsOptions, MonitoringListBifrostTimeseriesOptions,
        MonitoringListComputeDockLogsOptions, MonitoringListComputeDockMetricsOptions,
        MonitoringListContainerAppCustomMetricsNamesOptions, MonitoringListContainerAppLogsOptions,
        MonitoringListContainerAppMetricsOptions, MonitoringListDataDockLogsOptions,
        MonitoringListDataDockMetricsOptions, MonitoringListDevWorkstationLogsOptions,
        MonitoringListDevWorkstationMetricsOptions,
        MonitoringListHarborGithubRunnerEgressFlowsOptions,
        MonitoringListHarborGithubRunnerLogsOptions,
        MonitoringListHarborGithubRunnerMetricsOptions, MonitoringListHfKeyValueCachLogsOptions,
        MonitoringListHfKeyValueCachMetricsOptions, MonitoringListKafkaServiceLogsOptions,
        MonitoringListKafkaServiceMetricsOptions, MonitoringListLogsOptions,
        MonitoringListManagedPostgresqlLogsOptions, MonitoringListManagedPostgresqlMetricsOptions,
        MonitoringListModelServingLogsOptions, MonitoringListModelServingMetricsOptions,
        MonitoringListNextflowRunLogsOptions, MonitoringRetrieveBifrostOverviewOptions,
        MonitoringRetrieveBifrostTopOptions, MonitoringRetrieveOverviewOptions,
    },
    newsletter::Newsletter,
    nextflow::{Nextflow, NextflowListRunLogsOptions, NextflowListRunTaskLogsOptions},
    ontology::{
        Ontology, OntologyListObjectTypeInstancesOptions,
        OntologyRetrieveObjectTypeInstanceLinkOptions,
    },
    open_data::OpenData,
    org_storage::OrgStorage,
    organization_features::OrganizationFeatures,
    organizations::{
        Organizations, OrganizationsCheckNameAvailabilityOptions, OrganizationsListOptions,
    },
    orgs::{Orgs, OrgsListDataDocksOptions},
    petite_requete::{
        PetiteRequete, PetiteRequeteCancelQueryHandlerOptions,
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions,
        PetiteRequeteListHarborTinyQueryHistoryOptions,
        PetiteRequeteListHarborTinyQueryQueriesOptions,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions,
        PetiteRequeteRetrieveTinyQueryResultOptions, PetiteRequeteRetrieveTinyQuerySchemaOptions,
    },
    pipelines::{
        Pipelines, PipelinesCountPipelineRefsOptions, PipelinesGetPipelinesStatsOptions,
        PipelinesListOptions, PipelinesListRefsListOptions, PipelinesListRunLogsOptions,
    },
    postgresql_create_postgresql_data_container::PostgresqlCreatePostgresqlDataContainer,
    postgresql_get_postgresql_data_container::PostgresqlGetPostgresqlDataContainer,
    quotas::Quotas,
    redeem_invitation::RedeemInvitation,
    register_invitation::RegisterInvitation,
    registries::Registries,
    registry::{Registry, RegistryRetrieveTokenOptions},
    registry_projects::RegistryProjects,
    registry_views::{
        RegistryViews, RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions,
        RegistryViewsScanOrganizationHarborRegistryProjectImageOptions,
    },
    resend_invitation::ResendInvitation,
    revoke_invitation::RevokeInvitation,
    s3_long_lived_keys::{
        S3LongLivedKeys, S3LongLivedKeysListHarborS3KeysOptions, S3LongLivedKeysRevokeS3KeyOptions,
    },
    s3_sessions::{S3Sessions, S3SessionsCreateOptions},
    sapience_resources::SapienceResources,
    secrets::{Secrets, SecretsCountOptions, SecretsDeleteDirectoryOptions, SecretsListOptions},
    security_api::{
        SecurityApi, SecurityApiCreateOrgContextualRestrictionOptions,
        SecurityApiListOrgContextualRestrictionsOptions,
    },
    service_accounts::{ServiceAccounts, ServiceAccountsListOptions},
    service_links::ServiceLinks,
    shared_models::SharedModels,
    super_catalog_exposure_handlers::SuperCatalogExposureHandlers,
    super_catalog_handlers::SuperCatalogHandlers,
    super_internet_exposure_handlers::SuperInternetExposureHandlers,
    super_organizations_list_users::SuperOrganizationsListUsers,
    super_resource_groups_handlers::SuperResourceGroupsHandlers,
    super_search_handlers::SuperSearchHandlers,
    support::{Support, SupportListTicketsOptions},
    table_classifications::TableClassifications,
    terraform_registry::TerraformRegistry,
    token_usage::{
        TokenUsage, TokenUsageListByModelOptions, TokenUsageListByPrincipalOptions,
        TokenUsageListTimeseriesByModelOptions, TokenUsageListTimeseriesByPrincipalOptions,
        TokenUsageRetrieveReportOptions, TokenUsageRetrieveSummaryOptions,
    },
    trino_connectors::TrinoConnectors,
    unified_catalog::{UnifiedCatalog, UnifiedCatalogRetrieveOptions},
    user_attributes::UserAttributes,
    verify_signup_request::VerifySignupRequest,
    workload_security::{WorkloadSecurity, WorkloadSecurityListRestartsOptions},
    workstation_templates::WorkstationTemplates,
};

/// Typed accessors of the paging fields of each paginated operation's response.
pub(crate) mod pages {
    use super::pagination::Fields;
    use crate::models;
    pub(crate) static AUDIT_LOGS_GET_AUDIT_LOGS_HANDLER: Fields<
        models::PaginatedResponseListAuditLogItem,
        models::PaginatedResponseListAuditLogItemDataItem,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static AUDIT_LOGS_GET_AUDIT_LOG_HANDLER: Fields<
        models::PaginatedResponseAuditEntry,
        models::PaginatedResponseAuditEntryDataItem,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static AUDIT_LOGS_LIST_SECURITY_DECISIONS: Fields<
        models::ListSecurityDecisionsResponse,
        models::SecurityDecisionLogResponse,
    > = Fields {
        items: |page| Some(&page.logs),
        items_mut: |page| Some(&mut page.logs),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static LLM_CREDITS_RETRIEVE_ORGANIZATION_SAPIENCE_CREDITS_LEDGER: Fields<
        models::CreditLedgerResponse,
        models::CreditLedgerLine,
    > = Fields {
        items: |page| Some(&page.lines),
        items_mut: |page| Some(&mut page.lines),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: Some(|page| Some(page.total)),
    };
    pub(crate) static MANAGED_POSTGRESQL_BACKUPS_LIST_ORGANIZATION_MANAGED_POSTGRESQL_BACKUPS:
        Fields<models::ManagedPostgresqlBackupsPage, models::ManagedPostgresqlBackupResponse> =
        Fields {
            items: |page| Some(&page.data),
            items_mut: |page| Some(&mut page.data),
            next_cursor: None,
            item_cursor: None,
            has_more: None,
            total: None,
        };
    pub(crate) static MANAGED_POSTGRESQL_IMPORTS_LIST_ORGANIZATION_MANAGED_POSTGRESQL_IMPORTS:
        Fields<models::ManagedPostgresqlImportsPage, models::ManagedPostgresqlImportResponse> =
        Fields {
            items: |page| Some(&page.data),
            items_mut: |page| Some(&mut page.data),
            next_cursor: None,
            item_cursor: None,
            has_more: None,
            total: None,
        };
    pub(crate) static MODEL_CATALOG_RETRIEVE: Fields<
        models::ModelCatalogResponse,
        models::CatalogModel,
    > = Fields {
        items: |page| Some(&page.models),
        items_mut: |page| Some(&mut page.models),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: Some(|page| Some(page.total)),
    };
    pub(crate) static MONITORING_LIST_BIFROST_EVENTS: Fields<
        models::BifrostEventsResponse,
        models::BifrostEventDto,
    > = Fields {
        items: |page| Some(&page.events),
        items_mut: |page| Some(&mut page.events),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static ONTOLOGY_LIST_OBJECT_TYPE_INSTANCES: Fields<
        models::InstancePage,
        models::ObjectInstance,
    > = Fields {
        items: |page| Some(&page.instances),
        items_mut: |page| Some(&mut page.instances),
        next_cursor: None,
        item_cursor: None,
        has_more: Some(|page| Some(page.has_more)),
        total: None,
    };
    pub(crate) static ONTOLOGY_RETRIEVE_OBJECT_TYPE_INSTANCE_LINK: Fields<
        models::InstancePage,
        models::ObjectInstance,
    > = Fields {
        items: |page| Some(&page.instances),
        items_mut: |page| Some(&mut page.instances),
        next_cursor: None,
        item_cursor: None,
        has_more: Some(|page| Some(page.has_more)),
        total: None,
    };
    pub(crate) static PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_HISTORY: Fields<
        models::QueryHistoryPage,
        models::QueryHistoryEntry,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static PETITE_REQUETE_LIST_HARBOR_TINY_QUERY_QUERIES: Fields<
        models::SavedQueriesPage,
        models::SavedQuery,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static PIPELINES_LIST: Fields<models::PipelinesPage, models::PipelineResponseData> =
        Fields {
            items: |page| Some(&page.data),
            items_mut: |page| Some(&mut page.data),
            next_cursor: None,
            item_cursor: None,
            has_more: None,
            total: None,
        };
    pub(crate) static SECRETS_LIST: Fields<
        models::ListSecretsResponse,
        models::SecretMetadataResponse,
    > = Fields {
        items: |page| Some(&page.secrets),
        items_mut: |page| Some(&mut page.secrets),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: Some(|page| Some(page.total)),
    };
}
