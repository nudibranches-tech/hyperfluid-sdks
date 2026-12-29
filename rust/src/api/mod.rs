// this file is @generated
//! The [`Hyperfluid`] client, its resources and what their calls take and return.
#[path = "../binary_response.rs"]
mod binary_response;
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
pub use binary_response::BinaryResponse;
pub use call::{ApiResponse, Call};
pub use event_stream::{EventStream, SseEvent};
pub use upload::{RequestBody, Upload};
#[path = "../auth_schemes.rs"]
pub(crate) mod auth_schemes;
pub use auth_schemes::{BasicAuth, TokenProvider};
#[path = "../pagination.rs"]
pub(crate) mod pagination;
pub use pagination::{Page, PageCall, Pages, Paginator};
#[path = "../request_options.rs"]
mod request_options;
pub use request_options::RequestOptions;

/// The `http` crate, whose `HeaderMap`, `StatusCode` and `Method` the API uses.
pub use ::http;
pub use bytes::Bytes;

/// The error body nearly every operation documents.
pub type ErrorBody = crate::models::ApiErrorBody;

mod accept_invitation;
mod access_requests;
mod access_requests_access;
mod access_requests_access_direct_changes;
mod access_requests_approval_rules;
mod access_requests_requests;
mod account;
mod agent_verdicts;
mod ai_agents;
mod ai_agents_channel_limits;
mod ai_agents_channels;
mod ai_agents_channels_matrix;
mod ai_agents_channels_slack;
mod ai_agents_sessions;
mod ai_agents_widget;
mod airflow_connections;
mod airflow_connections_connections;
mod airflows;
mod airflows_pods;
mod alert_rule_templates;
mod alert_rules;
mod alert_rules_rules;
mod alerting_matrix_bots;
mod alerting_settings;
mod alerting_settings_bindings;
mod alerting_settings_channels;
mod alerting_settings_thresholds;
mod api_keys;
mod app_instances;
mod app_templates;
mod argo_cd;
mod argo_cd_applications;
mod argo_cd_applications_revisions;
mod argo_cd_connection;
mod atlas;
mod atlas_entries;
mod audit_logs;
mod audit_logs_security_decisions;
mod authorization;
mod backup_targets;
mod bifrost;
mod buckets;
mod buckets_archive_operations;
mod buckets_objects;
mod buckets_objects_versions;
mod buckets_tags;
mod changelogs;
mod check_name_availability;
mod ci_runners;
mod cli;
mod code;
mod code_profiles;
mod code_sessions;
mod code_sessions_access_asks;
mod code_sessions_background;
mod code_sessions_by_name;
mod code_sessions_files;
mod code_sessions_messages;
mod code_sessions_permissions;
mod code_sessions_questions;
mod code_sessions_queue;
mod code_sessions_subagents;
mod compute_docks;
mod console_config;
mod container_apps;
mod container_apps_crd;
mod container_apps_git_source;
mod container_apps_git_source_container_apps;
mod container_apps_git_source_container_apps_image_source;
mod container_apps_git_source_harbors;
mod container_apps_git_source_harbors_container_apps;
mod container_apps_pods;
mod converters;
mod crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table;
mod crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers;
mod create_invitation;
mod create_invitation_link;
mod create_signup_request;
mod dashboards;
mod dashboards_versions;
mod data_docks;
mod data_docks_catalog;
mod decisions;
mod decline_invitation;
mod deferred_inference;
mod deferred_inference_async_files;
mod deferred_inference_async_jobs;
mod dev_workstations;
mod dev_workstations_agent_chat;
mod dev_workstations_agent_chat_files;
mod dev_workstations_agent_chat_permission_policy;
mod dev_workstations_agent_chat_questions;
mod dev_workstations_agent_chat_sessions;
mod dev_workstations_agent_chat_sessions_messages;
mod dev_workstations_agent_chat_workspaces;
mod dev_workstations_ai;
mod dev_workstations_audit;
mod dev_workstations_egress_flows;
mod dev_workstations_files;
mod dev_workstations_files_file;
mod dev_workstations_forgejo;
mod dev_workstations_git_ops;
mod dev_workstations_metrics;
mod dev_workstations_preview_ports;
mod dev_workstations_preview_proxy;
mod dev_workstations_repositories;
mod dev_workstations_scm;
mod dev_workstations_scm_credential;
mod dev_workstations_skill_registries;
mod dev_workstations_skill_registries_skills;
mod dev_workstations_terminals;
mod domain_verifications;
mod egress;
mod egress_lists;
mod egress_lists_items;
mod egress_reviews;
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
mod flink_artifacts;
mod flink_deployments;
mod flink_jobs;
mod flink_savepoints;
mod flink_sql;
mod flink_sql_sessions;
mod forgejo_runners;
mod get_data_container;
mod get_invitation_access;
mod get_invitation_preview;
mod get_signup_page_copy;
mod get_signup_page_settings;
mod git_hub_runners;
mod handlers;
mod harbors;
mod harbors_crd;
mod helm_conversion;
mod helm_conversion_repositories;
mod helm_conversion_runs;
mod helm_conversion_settings;
mod hf_key_value_caches;
mod hf_rabbit_mqs;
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
mod iceberg_health_scan_api;
mod iceberg_optimize;
mod iceberg_optimize_runs;
mod identity_providers;
mod image_trust;
mod inventory;
mod kafka_accesses;
mod kafka_clients;
mod kafka_clients_secret;
mod kafka_consumer_groups;
mod kafka_messages;
mod kafka_replication;
mod kafka_schemas;
mod kafka_schemas_schemas;
mod kafka_schemas_schemas_subjects;
mod kafka_services;
mod kafka_services_rebalance;
mod kafka_topics;
mod kafka_topics_live_topics;
mod kafka_topics_topics;
mod list_identity_providers;
mod list_invitations;
mod llm_credits;
mod llm_credits_budgets;
mod llm_token_budgets;
mod llm_token_budgets_budgets;
mod llm_token_budgets_budgets_limits;
mod log_investigations;
mod managed_postgre_sq_ls;
mod managed_postgre_sq_ls_harbors;
mod managed_postgre_sq_ls_harbors_managed_postgresqls;
mod managed_postgre_sq_ls_managed_postgresqls;
mod managed_postgre_sq_ls_managed_postgresqls_crd;
mod managed_postgre_sq_ls_managed_postgresqls_extensions;
mod managed_postgre_sql_users;
mod managed_postgresql_backups;
mod managed_postgresql_identity_login;
mod managed_postgresql_imports;
mod manifests;
mod model_catalog;
mod model_serving;
mod monitoring;
mod monitoring_bifrost;
mod monitoring_compute_docks;
mod monitoring_container_apps;
mod monitoring_container_apps_custom_metrics;
mod monitoring_data_docks;
mod monitoring_dev_workstations;
mod monitoring_harbors;
mod monitoring_harbors_github_runners;
mod monitoring_hf_key_value_caches;
mod monitoring_hf_rabbitmqs;
mod monitoring_kafka_services;
mod monitoring_managed_postgresqls;
mod monitoring_model_servings;
mod network_map;
mod network_map_edges;
mod nextflow;
mod nextflow_runs;
mod nextflow_runs_tasks;
mod ontology;
mod ontology_action_types;
mod ontology_link_types;
mod ontology_object_types;
mod ontology_object_types_instances;
mod ontology_properties;
mod open_data;
mod org_storage;
mod org_storage_harbors;
mod org_storage_harbors_zones;
mod organization_features;
mod organizations;
mod orgs;
mod orgs_data_docks;
mod petite_requete;
mod pipelines;
mod pipelines_runs;
mod pipelines_stats_api;
mod placement_groups;
mod placement_groups_defaults;
mod postgresql_create_postgresql_data_container;
mod postgresql_get_postgresql_data_container;
mod quotas;
mod red_team;
mod red_team_findings;
mod red_team_repositories;
mod red_team_runs;
mod red_team_runs_coverage;
mod red_team_runs_findings;
mod red_team_schedules;
mod red_team_settings;
mod redeem_invitation;
mod register_invitation;
mod registries;
mod registry_projects;
mod registry_views;
mod registry_views_projects;
mod registry_views_projects_images;
mod registry_views_proxies;
mod resend_invitation;
mod revoke_invitation;
mod s3_long_lived_keys;
mod s3_long_lived_keys_s3_keys;
mod s3_sessions;
mod sapience_resources;
mod secrets;
mod security_api;
mod security_policies;
mod security_policies_inference_rules;
mod security_settings;
mod service_accounts;
mod service_accounts_attributes;
mod service_accounts_crd;
mod service_links;
mod sftp;
mod shared_models;
mod stream_connectors;
mod super_catalog_exposure_handlers;
mod super_catalog_handlers;
mod super_data_access_handlers;
mod super_internet_exposure_handlers;
mod super_organizations_list_users;
mod super_resource_groups_handlers;
mod super_search_handlers;
mod support;
mod support_tickets;
mod support_tickets_messages;
mod table_classifications;
mod tags;
mod terraform_registry;
mod token_usage;
mod token_usage_timeseries;
mod tool_servers;
mod tool_servers_servers;
mod trino_connectors;
mod unified_catalog;
mod update_invitation_access;
mod user_attributes;
mod user_pools;
mod user_pools_clients;
mod user_pools_organizations;
mod user_pools_organizations_invitations;
mod user_pools_organizations_members;
mod user_pools_users;
mod verify_signup_request;
mod virtual_desktops;
mod virtual_desktops_channel_rules;
mod virtual_machine_users;
mod virtual_machines;
mod virtual_machines_disks;
mod volume_backends;
mod volume_backups;
mod volumes;
mod workload_security;
mod workload_security_cve_policies;
mod workload_security_cve_policies_rules;
mod workload_security_settings;
mod workload_security_vulnerabilities;
mod workload_security_workloads;
mod workstation_templates;
mod yggdrasil;
mod yggdrasil_approval_rules;
mod yggdrasil_assist;
mod yggdrasil_builds;
mod yggdrasil_changes;
mod yggdrasil_changes_build;
mod yggdrasil_changes_describe;
mod yggdrasil_changes_instructions;
mod yggdrasil_changes_plan;
mod yggdrasil_changes_proposal;
mod yggdrasil_drafts;
mod yggdrasil_nodes;
mod yggdrasil_products;
mod yggdrasil_products_code;
mod yggdrasil_products_design;
mod yggdrasil_products_environments;
mod yggdrasil_products_releases;
mod yggdrasil_products_style;
mod yggdrasil_releases;
mod yggdrasil_runs;
mod yggdrasil_settings;
mod yggdrasil_style;
mod yggdrasil_style_versions;

pub use self::{
    accept_invitation::AcceptInvitation,
    access_requests::AccessRequests,
    access_requests_access::{AccessRequestsAccess, AccessRequestsAccessListInventoryOptions},
    access_requests_access_direct_changes::{
        AccessRequestsAccessDirectChanges, AccessRequestsAccessDirectChangesListOptions,
    },
    access_requests_approval_rules::AccessRequestsApprovalRules,
    access_requests_requests::{
        AccessRequestsRequests, AccessRequestsRequestsListMineOptions,
        AccessRequestsRequestsListRegisterOptions,
    },
    account::Account,
    agent_verdicts::AgentVerdicts,
    ai_agents::AiAgents,
    ai_agents_channel_limits::AiAgentsChannelLimits,
    ai_agents_channels::AiAgentsChannels,
    ai_agents_channels_matrix::AiAgentsChannelsMatrix,
    ai_agents_channels_slack::AiAgentsChannelsSlack,
    ai_agents_sessions::AiAgentsSessions,
    ai_agents_widget::AiAgentsWidget,
    airflow_connections::AirflowConnections,
    airflow_connections_connections::AirflowConnectionsConnections,
    airflows::{Airflows, AirflowsListLogsOptions, AirflowsListOptions},
    airflows_pods::{AirflowsPods, AirflowsPodsListLogsOptions},
    alert_rule_templates::{AlertRuleTemplates, AlertRuleTemplatesListOptions},
    alert_rules::AlertRules,
    alert_rules_rules::AlertRulesRules,
    alerting_matrix_bots::AlertingMatrixBots,
    alerting_settings::{AlertingSettings, AlertingSettingsListOrganizationAlertingEventsOptions},
    alerting_settings_bindings::AlertingSettingsBindings,
    alerting_settings_channels::AlertingSettingsChannels,
    alerting_settings_thresholds::AlertingSettingsThresholds,
    api_keys::ApiKeys,
    app_instances::{AppInstances, AppInstancesListOptions},
    app_templates::AppTemplates,
    argo_cd::ArgoCd,
    argo_cd_applications::{ArgoCdApplications, ArgoCdApplicationsDeleteOptions},
    argo_cd_applications_revisions::ArgoCdApplicationsRevisions,
    argo_cd_connection::{
        ArgoCdConnection, ArgoCdConnectionDeleteOptions, ArgoCdConnectionUpdateOptions,
    },
    atlas::{
        Atlas, AtlasRetrieveOrganizationDocArticleOptions,
        AtlasRetrieveOrganizationDocsManifestOptions,
    },
    atlas_entries::{AtlasEntries, AtlasEntriesDeleteOptions, AtlasEntriesListHistoryOptions},
    audit_logs::{
        AuditLogs, AuditLogsGetAuditLogHandlerOptions, AuditLogsGetAuditLogsHandlerOptions,
        AuditLogsRetrieveLiveOptions,
    },
    audit_logs_security_decisions::{
        AuditLogsSecurityDecisions, AuditLogsSecurityDecisionsListOptions,
        AuditLogsSecurityDecisionsRetrieveSummaryOptions,
    },
    authorization::{
        Authorization, AuthorizationDeleteOrganizationGroupRoleOptions,
        AuthorizationDeleteOrganizationServiceAccountRoleOptions,
        AuthorizationDeleteOrganizationUserRoleOptions, AuthorizationListOrganizationAccessOptions,
        AuthorizationListRolesOptions, AuthorizationPreviewRoleChangeOptions,
        AuthorizationUpdateOrganizationGroupRoleOptions,
        AuthorizationUpdateOrganizationServiceAccountRoleOptions,
        AuthorizationUpdateOrganizationUserRoleOptions,
    },
    backup_targets::{BackupTargets, BackupTargetsListOptions},
    bifrost::Bifrost,
    buckets::{Buckets, BucketsDeleteOptions, BucketsListOptions},
    buckets_archive_operations::{
        BucketsArchiveOperations, BucketsArchiveOperationsDownloadOptions,
        BucketsArchiveOperationsListOptions,
    },
    buckets_objects::{
        BucketsObjects, BucketsObjectsDeleteOptions, BucketsObjectsDeletePrefixOptions,
        BucketsObjectsDownloadOptions, BucketsObjectsListDetailsOptions, BucketsObjectsListOptions,
        BucketsObjectsUploadOptions,
    },
    buckets_objects_versions::{
        BucketsObjectsVersions, BucketsObjectsVersionsDeleteOptions,
        BucketsObjectsVersionsListOptions, BucketsObjectsVersionsRestoreOptions,
    },
    buckets_tags::BucketsTags,
    changelogs::Changelogs,
    check_name_availability::CheckNameAvailability,
    ci_runners::CiRunners,
    cli::Cli,
    client::{Hyperfluid, HyperfluidBuilder},
    code::Code,
    code_profiles::{CodeProfiles, CodeProfilesListOptions},
    code_sessions::{
        CodeSessions, CodeSessionsCodeListOrganizationSessionsOptions,
        CodeSessionsCodeListSessionsOptions, CodeSessionsCreateAttachmentOptions,
        CodeSessionsListChangesOptions, CodeSessionsRetrieveNetworkOptions,
        CodeSessionsRetrieveShellOutputOptions,
    },
    code_sessions_access_asks::CodeSessionsAccessAsks,
    code_sessions_background::CodeSessionsBackground,
    code_sessions_by_name::CodeSessionsByName,
    code_sessions_files::{
        CodeSessionsFiles, CodeSessionsFilesListOptions, CodeSessionsFilesRetrieveOptions,
    },
    code_sessions_messages::CodeSessionsMessages,
    code_sessions_permissions::CodeSessionsPermissions,
    code_sessions_questions::CodeSessionsQuestions,
    code_sessions_queue::CodeSessionsQueue,
    code_sessions_subagents::CodeSessionsSubagents,
    compute_docks::{ComputeDocks, ComputeDocksListOptions},
    console_config::ConsoleConfig,
    container_apps::{
        ContainerApps, ContainerAppsCheckCustomDomainAvailabilityOptions, ContainerAppsListOptions,
        ContainerAppsRetrievePlatformUrlOptions,
    },
    container_apps_crd::{ContainerAppsCrd, ContainerAppsCrdDeleteOptions},
    container_apps_git_source::ContainerAppsGitSource,
    container_apps_git_source_container_apps::ContainerAppsGitSourceContainerApps,
    container_apps_git_source_container_apps_image_source::{
        ContainerAppsGitSourceContainerAppsImageSource,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions,
    },
    container_apps_git_source_harbors::ContainerAppsGitSourceHarbors,
    container_apps_git_source_harbors_container_apps::ContainerAppsGitSourceHarborsContainerApps,
    container_apps_pods::{ContainerAppsPods, ContainerAppsPodsListLogsOptions},
    converters::{Converters, ConvertersFilePreviewBody, ConvertersFileToTableBody},
    crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table::CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
    crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers::{
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions,
    },
    create_invitation::CreateInvitation,
    create_invitation_link::CreateInvitationLink,
    create_signup_request::CreateSignupRequest,
    dashboards::{Dashboards, DashboardsListOptions},
    dashboards_versions::DashboardsVersions,
    data_docks::DataDocks,
    data_docks_catalog::DataDocksCatalog,
    decisions::Decisions,
    decline_invitation::DeclineInvitation,
    deferred_inference::DeferredInference,
    deferred_inference_async_files::{
        DeferredInferenceAsyncFiles, DeferredInferenceAsyncFilesListOptions,
    },
    deferred_inference_async_jobs::{
        DeferredInferenceAsyncJobs, DeferredInferenceAsyncJobsListOptions,
    },
    dev_workstations::{DevWorkstations, DevWorkstationsDeleteDevWorkstationOptions},
    dev_workstations_agent_chat::DevWorkstationsAgentChat,
    dev_workstations_agent_chat_files::{
        DevWorkstationsAgentChatFiles, DevWorkstationsAgentChatFilesFindOptions,
        DevWorkstationsAgentChatFilesListOptions,
    },
    dev_workstations_agent_chat_permission_policy::DevWorkstationsAgentChatPermissionPolicy,
    dev_workstations_agent_chat_questions::DevWorkstationsAgentChatQuestions,
    dev_workstations_agent_chat_sessions::DevWorkstationsAgentChatSessions,
    dev_workstations_agent_chat_sessions_messages::DevWorkstationsAgentChatSessionsMessages,
    dev_workstations_agent_chat_workspaces::{
        DevWorkstationsAgentChatWorkspaces, DevWorkstationsAgentChatWorkspacesListOptions,
    },
    dev_workstations_ai::DevWorkstationsAi,
    dev_workstations_audit::{
        DevWorkstationsAudit, DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions,
    },
    dev_workstations_egress_flows::{
        DevWorkstationsEgressFlows, DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions,
    },
    dev_workstations_files::{DevWorkstationsFiles, DevWorkstationsFilesSearchWorkstationOptions},
    dev_workstations_files_file::{
        DevWorkstationsFilesFile, DevWorkstationsFilesFileDeleteOptions,
        DevWorkstationsFilesFileDownloadOptions, DevWorkstationsFilesFileRetrieveOptions,
        DevWorkstationsFilesFileUploadOptions,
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
        DevWorkstationsScmListDevScmRepositoriesOptions, DevWorkstationsScmListScmBranchesOptions,
        DevWorkstationsScmListScmRepositoriesOptions,
    },
    dev_workstations_scm_credential::{
        DevWorkstationsScmCredential, DevWorkstationsScmCredentialCheckHealthOptions,
    },
    dev_workstations_skill_registries::DevWorkstationsSkillRegistries,
    dev_workstations_skill_registries_skills::DevWorkstationsSkillRegistriesSkills,
    dev_workstations_terminals::DevWorkstationsTerminals,
    domain_verifications::DomainVerifications,
    egress::{Egress, EgressListDroppedOptions, EgressRetrieveExplainOptions},
    egress_lists::EgressLists,
    egress_lists_items::EgressListsItems,
    egress_reviews::{EgressReviews, EgressReviewsListOptions},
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
    flink_artifacts::{FlinkArtifacts, FlinkArtifactsListOptions, FlinkArtifactsUploadBody},
    flink_deployments::{FlinkDeployments, FlinkDeploymentsListOptions},
    flink_jobs::FlinkJobs,
    flink_savepoints::{FlinkSavepoints, FlinkSavepointsListFlinkDeploymentSavepointsOptions},
    flink_sql::FlinkSql,
    flink_sql_sessions::{FlinkSqlSessions, FlinkSqlSessionsListOperationResultsOptions},
    forgejo_runners::ForgejoRunners,
    get_data_container::GetDataContainer,
    get_invitation_access::GetInvitationAccess,
    get_invitation_preview::GetInvitationPreview,
    get_signup_page_copy::GetSignupPageCopy,
    get_signup_page_settings::GetSignupPageSettings,
    git_hub_runners::GitHubRunners,
    handlers::Handlers,
    harbors::{Harbors, HarborsListDataDocksOptions, HarborsListOptions},
    harbors_crd::HarborsCrd,
    helm_conversion::HelmConversion,
    helm_conversion_repositories::HelmConversionRepositories,
    helm_conversion_runs::{HelmConversionRuns, HelmConversionRunsListOptions},
    helm_conversion_settings::HelmConversionSettings,
    hf_key_value_caches::{HfKeyValueCaches, HfKeyValueCachesListOptions},
    hf_rabbit_mqs::{HfRabbitMqs, HfRabbitMqsListOptions},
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
    iceberg_health_scan_api::IcebergHealthScanApi,
    iceberg_optimize::{IcebergOptimize, IcebergOptimizeListDataContainerOptimizeHistoryOptions},
    iceberg_optimize_runs::{IcebergOptimizeRuns, IcebergOptimizeRunsListLogsOptions},
    identity_providers::IdentityProviders,
    image_trust::ImageTrust,
    inventory::{
        Inventory, InventoryListOrganizationResourcesOptions,
        InventoryRetrieveOrganizationOverviewOptions,
    },
    kafka_accesses::{KafkaAccesses, KafkaAccessesListKafkaServiceAccessesOptions},
    kafka_clients::{KafkaClients, KafkaClientsListKafkaServiceClientsOptions},
    kafka_clients_secret::KafkaClientsSecret,
    kafka_consumer_groups::{
        KafkaConsumerGroups, KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions,
    },
    kafka_messages::{KafkaMessages, KafkaMessagesListKafkaServiceLiveTopicMessagesOptions},
    kafka_replication::{KafkaReplication, KafkaReplicationListOptions},
    kafka_schemas::KafkaSchemas,
    kafka_schemas_schemas::KafkaSchemasSchemas,
    kafka_schemas_schemas_subjects::KafkaSchemasSchemasSubjects,
    kafka_services::{KafkaServices, KafkaServicesListOptions},
    kafka_services_rebalance::KafkaServicesRebalance,
    kafka_topics::KafkaTopics,
    kafka_topics_live_topics::{KafkaTopicsLiveTopics, KafkaTopicsLiveTopicsListOptions},
    kafka_topics_topics::{KafkaTopicsTopics, KafkaTopicsTopicsListOptions},
    list_identity_providers::ListIdentityProviders,
    list_invitations::ListInvitations,
    llm_credits::{LlmCredits, LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions},
    llm_credits_budgets::LlmCreditsBudgets,
    llm_token_budgets::{
        LlmTokenBudgets, LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions,
    },
    llm_token_budgets_budgets::{LlmTokenBudgetsBudgets, LlmTokenBudgetsBudgetsListSlotsOptions},
    llm_token_budgets_budgets_limits::LlmTokenBudgetsBudgetsLimits,
    log_investigations::{
        LogInvestigations, LogInvestigationsDeleteAllOptions, LogInvestigationsListEventsOptions,
        LogInvestigationsListOptions,
    },
    managed_postgre_sq_ls::ManagedPostgreSqLs,
    managed_postgre_sq_ls_harbors::ManagedPostgreSqLsHarbors,
    managed_postgre_sq_ls_harbors_managed_postgresqls::{
        ManagedPostgreSqLsHarborsManagedPostgresqls,
        ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions,
    },
    managed_postgre_sq_ls_managed_postgresqls::{
        ManagedPostgreSqLsManagedPostgresqls, ManagedPostgreSqLsManagedPostgresqlsListLogsOptions,
    },
    managed_postgre_sq_ls_managed_postgresqls_crd::ManagedPostgreSqLsManagedPostgresqlsCrd,
    managed_postgre_sq_ls_managed_postgresqls_extensions::ManagedPostgreSqLsManagedPostgresqlsExtensions,
    managed_postgre_sql_users::ManagedPostgreSqlUsers,
    managed_postgresql_backups::{
        ManagedPostgresqlBackups,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions,
    },
    managed_postgresql_identity_login::{
        ManagedPostgresqlIdentityLogin,
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions,
    },
    managed_postgresql_imports::{
        ManagedPostgresqlImports, ManagedPostgresqlImportsListLogsOptions,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions,
        ManagedPostgresqlImportsUploadOptions,
    },
    manifests::{Manifests, ManifestsApplyOptions},
    model_catalog::{ModelCatalog, ModelCatalogRetrieveOptions},
    model_serving::ModelServing,
    monitoring::{
        Monitoring, MonitoringListAiAgentMetricsOptions, MonitoringListAirflowLogsOptions,
        MonitoringListFlinkDeploymentLogsOptions, MonitoringListFlinkDeploymentMetricsOptions,
        MonitoringListKafkaReplicationMetricsOptions, MonitoringListLogsOptions,
        MonitoringListNextflowRunLogsOptions, MonitoringListScheduledQueryMetricsOptions,
        MonitoringRetrieveOverviewOptions,
    },
    monitoring_bifrost::{
        MonitoringBifrost, MonitoringBifrostListEventsOptions,
        MonitoringBifrostListTimeseriesOptions, MonitoringBifrostRetrieveOverviewOptions,
        MonitoringBifrostRetrieveTopOptions,
    },
    monitoring_compute_docks::{
        MonitoringComputeDocks, MonitoringComputeDocksListLogsOptions,
        MonitoringComputeDocksListMetricsOptions,
    },
    monitoring_container_apps::{
        MonitoringContainerApps, MonitoringContainerAppsListLogsOptions,
        MonitoringContainerAppsListMetricsOptions,
    },
    monitoring_container_apps_custom_metrics::{
        MonitoringContainerAppsCustomMetrics, MonitoringContainerAppsCustomMetricsListNamesOptions,
    },
    monitoring_data_docks::{
        MonitoringDataDocks, MonitoringDataDocksListLogsOptions,
        MonitoringDataDocksListMetricsOptions,
    },
    monitoring_dev_workstations::{
        MonitoringDevWorkstations, MonitoringDevWorkstationsListLogsOptions,
        MonitoringDevWorkstationsListMetricsOptions,
    },
    monitoring_harbors::{
        MonitoringHarbors, MonitoringHarborsRetrieveContainerAppsUsageOptions,
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions,
    },
    monitoring_harbors_github_runners::{
        MonitoringHarborsGithubRunners, MonitoringHarborsGithubRunnersListEgressFlowsOptions,
        MonitoringHarborsGithubRunnersListLogsOptions,
        MonitoringHarborsGithubRunnersListMetricsOptions,
    },
    monitoring_hf_key_value_caches::{
        MonitoringHfKeyValueCaches, MonitoringHfKeyValueCachesListLogsOptions,
        MonitoringHfKeyValueCachesListMetricsOptions,
    },
    monitoring_hf_rabbitmqs::{
        MonitoringHfRabbitmqs, MonitoringHfRabbitmqsListLogsOptions,
        MonitoringHfRabbitmqsListMetricsOptions,
    },
    monitoring_kafka_services::{
        MonitoringKafkaServices, MonitoringKafkaServicesListLogsOptions,
        MonitoringKafkaServicesListMetricsOptions,
    },
    monitoring_managed_postgresqls::{
        MonitoringManagedPostgresqls, MonitoringManagedPostgresqlsListLogsOptions,
        MonitoringManagedPostgresqlsListMetricsOptions,
    },
    monitoring_model_servings::{
        MonitoringModelServings, MonitoringModelServingsListLogsOptions,
        MonitoringModelServingsListMetricsOptions,
    },
    network_map::{NetworkMap, NetworkMapRetrieveOptions},
    network_map_edges::{NetworkMapEdges, NetworkMapEdgesRetrieveTrafficOptions},
    nextflow::{Nextflow, NextflowListOptions},
    nextflow_runs::{NextflowRuns, NextflowRunsListLogsOptions},
    nextflow_runs_tasks::{NextflowRunsTasks, NextflowRunsTasksListLogsOptions},
    ontology::Ontology,
    ontology_action_types::OntologyActionTypes,
    ontology_link_types::OntologyLinkTypes,
    ontology_object_types::OntologyObjectTypes,
    ontology_object_types_instances::{
        OntologyObjectTypesInstances, OntologyObjectTypesInstancesListOptions,
        OntologyObjectTypesInstancesRetrieveLinkOptions,
    },
    ontology_properties::OntologyProperties,
    open_data::OpenData,
    org_storage::OrgStorage,
    org_storage_harbors::OrgStorageHarbors,
    org_storage_harbors_zones::OrgStorageHarborsZones,
    organization_features::OrganizationFeatures,
    organizations::{
        Organizations, OrganizationsCheckNameAvailabilityOptions, OrganizationsListOptions,
    },
    orgs::Orgs,
    orgs_data_docks::{OrgsDataDocks, OrgsDataDocksListOptions},
    petite_requete::{
        PetiteRequete, PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions,
        PetiteRequeteListHarborTinyQueryHistoryOptions,
        PetiteRequeteListHarborTinyQueryQueriesOptions,
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions,
        PetiteRequeteRetrieveTinyQueryResultOptions, PetiteRequeteRetrieveTinyQueryRunOptions,
        PetiteRequeteRetrieveTinyQuerySchemaOptions,
    },
    pipelines::{
        Pipelines, PipelinesCountPipelineRefsOptions, PipelinesListOptions,
        PipelinesListRefsListOptions, PipelinesTriggerOptions,
    },
    pipelines_runs::{PipelinesRuns, PipelinesRunsListLogsOptions},
    pipelines_stats_api::{PipelinesStatsApi, PipelinesStatsApiGetPipelinesStatsOptions},
    placement_groups::{PlacementGroups, PlacementGroupsListOptions},
    placement_groups_defaults::PlacementGroupsDefaults,
    postgresql_create_postgresql_data_container::PostgresqlCreatePostgresqlDataContainer,
    postgresql_get_postgresql_data_container::PostgresqlGetPostgresqlDataContainer,
    quotas::Quotas,
    red_team::RedTeam,
    red_team_findings::{RedTeamFindings, RedTeamFindingsListOptions},
    red_team_repositories::{RedTeamRepositories, RedTeamRepositoriesRetrieveTrendOptions},
    red_team_runs::{RedTeamRuns, RedTeamRunsListOptions},
    red_team_runs_coverage::RedTeamRunsCoverage,
    red_team_runs_findings::{
        RedTeamRunsFindings, RedTeamRunsFindingsRetrieveHandoffPromptOptions,
    },
    red_team_schedules::RedTeamSchedules,
    red_team_settings::RedTeamSettings,
    redeem_invitation::RedeemInvitation,
    register_invitation::RegisterInvitation,
    registries::Registries,
    registry_projects::RegistryProjects,
    registry_views::RegistryViews,
    registry_views_projects::RegistryViewsProjects,
    registry_views_projects_images::{
        RegistryViewsProjectsImages, RegistryViewsProjectsImagesRetrieveScanOptions,
        RegistryViewsProjectsImagesScanOptions,
    },
    registry_views_proxies::RegistryViewsProxies,
    resend_invitation::ResendInvitation,
    revoke_invitation::RevokeInvitation,
    s3_long_lived_keys::S3LongLivedKeys,
    s3_long_lived_keys_s3_keys::{
        S3LongLivedKeysS3Keys, S3LongLivedKeysS3KeysListOptions, S3LongLivedKeysS3KeysRevokeOptions,
    },
    s3_sessions::{S3Sessions, S3SessionsCreateOptions},
    sapience_resources::SapienceResources,
    secrets::{
        Secrets, SecretsCountOptions, SecretsDeleteDirectoryOptions, SecretsListOptions,
        SecretsListTagsOptions,
    },
    security_api::{
        SecurityApi, SecurityApiCreateOrgContextualRestrictionOptions,
        SecurityApiListOrgContextualRestrictionsOptions,
    },
    security_policies::SecurityPolicies,
    security_policies_inference_rules::SecurityPoliciesInferenceRules,
    security_settings::SecuritySettings,
    service_accounts::{ServiceAccounts, ServiceAccountsListOptions},
    service_accounts_attributes::ServiceAccountsAttributes,
    service_accounts_crd::ServiceAccountsCrd,
    service_links::ServiceLinks,
    sftp::Sftp,
    shared_models::SharedModels,
    stream_connectors::{StreamConnectors, StreamConnectorsListOptions},
    super_catalog_exposure_handlers::SuperCatalogExposureHandlers,
    super_catalog_handlers::SuperCatalogHandlers,
    super_data_access_handlers::{
        SuperDataAccessHandlers,
        SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions,
    },
    super_internet_exposure_handlers::SuperInternetExposureHandlers,
    super_organizations_list_users::SuperOrganizationsListUsers,
    super_resource_groups_handlers::SuperResourceGroupsHandlers,
    super_search_handlers::SuperSearchHandlers,
    support::Support,
    support_tickets::{SupportTickets, SupportTicketsListOptions},
    support_tickets_messages::SupportTicketsMessages,
    table_classifications::TableClassifications,
    tags::{Tags, TagsListOptions, TagsListResourcesOptions},
    terraform_registry::TerraformRegistry,
    token_usage::{
        TokenUsage, TokenUsageListByModelOptions, TokenUsageListByPrincipalOptions,
        TokenUsageListOrganizationInferenceSitesOptions,
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions,
        TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions,
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions,
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions,
        TokenUsageRetrieveSummaryOptions,
    },
    token_usage_timeseries::{
        TokenUsageTimeseries, TokenUsageTimeseriesListByModelOptions,
        TokenUsageTimeseriesListByPrincipalOptions,
    },
    tool_servers::{ToolServers, ToolServersRetrieveOrganizationMcpGatewayUsageOptions},
    tool_servers_servers::{ToolServersServers, ToolServersServersListCallsOptions},
    trino_connectors::TrinoConnectors,
    unified_catalog::{UnifiedCatalog, UnifiedCatalogRetrieveOptions},
    update_invitation_access::UpdateInvitationAccess,
    user_attributes::UserAttributes,
    user_pools::{UserPools, UserPoolsListActivityOptions},
    user_pools_clients::UserPoolsClients,
    user_pools_organizations::{UserPoolsOrganizations, UserPoolsOrganizationsListOptions},
    user_pools_organizations_invitations::UserPoolsOrganizationsInvitations,
    user_pools_organizations_members::{
        UserPoolsOrganizationsMembers, UserPoolsOrganizationsMembersListOptions,
    },
    user_pools_users::{UserPoolsUsers, UserPoolsUsersListOptions},
    verify_signup_request::VerifySignupRequest,
    virtual_desktops::VirtualDesktops,
    virtual_desktops_channel_rules::VirtualDesktopsChannelRules,
    virtual_machine_users::{
        VirtualMachineUsers, VirtualMachineUsersListOrganizationVirtualMachineUsersOptions,
    },
    virtual_machines::{VirtualMachines, VirtualMachinesListOptions},
    virtual_machines_disks::{VirtualMachinesDisks, VirtualMachinesDisksDetachOptions},
    volume_backends::{VolumeBackends, VolumeBackendsListOptions},
    volume_backups::{
        VolumeBackups, VolumeBackupsListOptions,
        VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions,
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions,
        VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions,
    },
    volumes::{Volumes, VolumesListOptions},
    workload_security::{WorkloadSecurity, WorkloadSecurityListRestartsOptions},
    workload_security_cve_policies::{
        WorkloadSecurityCvePolicies, WorkloadSecurityCvePoliciesListEnforcementsOptions,
    },
    workload_security_cve_policies_rules::WorkloadSecurityCvePoliciesRules,
    workload_security_settings::WorkloadSecuritySettings,
    workload_security_vulnerabilities::{
        WorkloadSecurityVulnerabilities,
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions,
        WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions,
    },
    workload_security_workloads::WorkloadSecurityWorkloads,
    workstation_templates::WorkstationTemplates,
    yggdrasil::Yggdrasil,
    yggdrasil_approval_rules::YggdrasilApprovalRules,
    yggdrasil_assist::{YggdrasilAssist, YggdrasilAssistCreateFileBody},
    yggdrasil_builds::{
        YggdrasilBuilds, YggdrasilBuildsRetrieveLogOptions, YggdrasilBuildsRetrieveRenderOptions,
    },
    yggdrasil_changes::{YggdrasilChanges, YggdrasilChangesRetrieveCompareOptions},
    yggdrasil_changes_build::YggdrasilChangesBuild,
    yggdrasil_changes_describe::YggdrasilChangesDescribe,
    yggdrasil_changes_instructions::YggdrasilChangesInstructions,
    yggdrasil_changes_plan::YggdrasilChangesPlan,
    yggdrasil_changes_proposal::YggdrasilChangesProposal,
    yggdrasil_drafts::YggdrasilDrafts,
    yggdrasil_nodes::YggdrasilNodes,
    yggdrasil_products::{
        YggdrasilProducts, YggdrasilProductsExportOpenspecOptions,
        YggdrasilProductsRetrieveArchitectureOptions, YggdrasilProductsRetrieveSpecOptions,
    },
    yggdrasil_products_code::{
        YggdrasilProductsCode, YggdrasilProductsCodeRetrieveCompareOptions,
        YggdrasilProductsCodeRetrieveDiffOptions, YggdrasilProductsCodeRetrieveFileOptions,
        YggdrasilProductsCodeRetrieveTreeOptions,
    },
    yggdrasil_products_design::{YggdrasilProductsDesign, YggdrasilProductsDesignRetrieveOptions},
    yggdrasil_products_environments::{
        YggdrasilProductsEnvironments, YggdrasilProductsEnvironmentsListOptions,
    },
    yggdrasil_products_releases::YggdrasilProductsReleases,
    yggdrasil_products_style::YggdrasilProductsStyle,
    yggdrasil_releases::YggdrasilReleases,
    yggdrasil_runs::YggdrasilRuns,
    yggdrasil_settings::YggdrasilSettings,
    yggdrasil_style::{
        YggdrasilStyle, YggdrasilStyleDeleteLogoOptions, YggdrasilStyleExportOptions,
    },
    yggdrasil_style_versions::YggdrasilStyleVersions,
};

/// Typed accessors of the paging fields of each paginated operation's response.
pub(crate) mod pages {
    use super::pagination::Fields;
    use crate::models;
    pub(crate) static ACCESS_REQUESTS_ACCESS_LIST_INVENTORY: Fields<
        models::AccessInventoryPage,
        models::AccessLine,
    > = Fields {
        items: |page| Some(&page.lines),
        items_mut: |page| Some(&mut page.lines),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static ACCESS_REQUESTS_ACCESS_DIRECT_CHANGES_LIST: Fields<
        models::DirectAccessChangePage,
        models::DirectAccessChangeResponse,
    > = Fields {
        items: |page| Some(&page.changes),
        items_mut: |page| Some(&mut page.changes),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static ACCESS_REQUESTS_REQUESTS_LIST_REGISTER: Fields<
        models::AccessRequestRegisterPage,
        models::AccessRequestRegisterItem,
    > = Fields {
        items: |page| Some(&page.items),
        items_mut: |page| Some(&mut page.items),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static AUDIT_LOGS_GET_AUDIT_LOGS_HANDLER: Fields<
        models::AuditLogPageListAuditLogItem,
        models::AuditLogPageListAuditLogItemDataItem,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static AUDIT_LOGS_GET_AUDIT_LOG_HANDLER: Fields<
        models::AuditLogPageAuditEntry,
        models::AuditLogPageAuditEntryDataItem,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static AUDIT_LOGS_SECURITY_DECISIONS_LIST: Fields<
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
    pub(crate) static CONTAINER_APPS_GIT_SOURCE_CONTAINER_APPS_IMAGE_SOURCE_LIST_SYNCS: Fields<
        models::ImageSourceSyncsPage,
        models::SourceSyncEvent,
    > = Fields {
        items: |page| Some(&page.items),
        items_mut: |page| Some(&mut page.items),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static FLINK_ARTIFACTS_LIST: Fields<
        models::FlinkArtifactsPage,
        models::FlinkArtifactResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static FLINK_DEPLOYMENTS_LIST: Fields<
        models::FlinkHfDeploymentsPage,
        models::FlinkHfDeploymentResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static FLINK_SAVEPOINTS_LIST_FLINK_DEPLOYMENT_SAVEPOINTS: Fields<
        models::FlinkHfSavepointsPage,
        models::FlinkHfSavepointResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static ICEBERG_OPTIMIZE_LIST_DATA_CONTAINER_OPTIMIZE_HISTORY: Fields<
        models::IcebergOptimizeRunsPage,
        models::IcebergOptimizeRun,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_ACCESSES_LIST_KAFKA_SERVICE_ACCESSES: Fields<
        models::KafkaHfAccessesPage,
        models::KafkaHfAccessResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_CLIENTS_LIST_KAFKA_SERVICE_CLIENTS: Fields<
        models::KafkaHfClientsPage,
        models::KafkaHfClientResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_CONSUMER_GROUPS_LIST_KAFKA_SERVICE_CONSUMER_GROUPS: Fields<
        models::KafkaConsumerGroupsPage,
        models::KafkaConsumerGroupSummary,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_MESSAGES_LIST_KAFKA_SERVICE_LIVE_TOPIC_MESSAGES: Fields<
        models::KafkaMessagesPage,
        models::KafkaMessage,
    > = Fields {
        items: |page| Some(&page.messages),
        items_mut: |page| Some(&mut page.messages),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_REPLICATION_LIST: Fields<
        models::KafkaHfReplicationsPage,
        models::KafkaHfReplicationResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_SERVICES_LIST: Fields<
        models::KafkaHfServicesPage,
        models::KafkaHfServiceResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static KAFKA_TOPICS_LIVE_TOPICS_LIST: Fields<
        models::KafkaLiveTopicsPage,
        models::KafkaLiveTopic,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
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
    pub(crate) static MONITORING_BIFROST_LIST_EVENTS: Fields<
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
    pub(crate) static ONTOLOGY_OBJECT_TYPES_INSTANCES_LIST: Fields<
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
    pub(crate) static ONTOLOGY_OBJECT_TYPES_INSTANCES_RETRIEVE_LINK: Fields<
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
    pub(crate) static STREAM_CONNECTORS_LIST: Fields<
        models::StreamConnectorsPage,
        models::StreamConnectorResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static TAGS_LIST_RESOURCES: Fields<
        models::TaggedResourcesResponse,
        models::TaggedResource,
    > = Fields {
        items: |page| Some(&page.items),
        items_mut: |page| Some(&mut page.items),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static TOOL_SERVERS_SERVERS_LIST_CALLS: Fields<
        models::McpServerCallsView,
        models::McpServerCall,
    > = Fields {
        items: |page| Some(&page.calls),
        items_mut: |page| Some(&mut page.calls),
        next_cursor: Some(|page| page.next_cursor.as_deref()),
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static VIRTUAL_MACHINE_USERS_LIST_ORGANIZATION_VIRTUAL_MACHINE_USERS: Fields<
        models::VirtualMachineUsersPage,
        models::VirtualMachineUserResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static VIRTUAL_MACHINES_LIST: Fields<
        models::VirtualMachinesPage,
        models::VirtualMachineResponse,
    > = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
    pub(crate) static VOLUMES_LIST: Fields<models::VolumesPage, models::VolumeResponse> = Fields {
        items: |page| Some(&page.data),
        items_mut: |page| Some(&mut page.data),
        next_cursor: None,
        item_cursor: None,
        has_more: None,
        total: None,
    };
}
