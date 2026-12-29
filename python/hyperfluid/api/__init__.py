# this file is @generated
"""Hyperfluid API resources."""

from __future__ import annotations

# Importing a submodule (`list.py`, `t.py`) binds its name here, so this module's own names
# are kept clear of them.
import builtins as _builtins
import importlib as _importlib
import typing as _t

from .._exceptions import (
    APIConnectionError,
    APIError,
    APIResponseValidationError,
    APITimeoutError,
)
from ..serialization import HyperfluidError
from ._errors import (
    APIStatusError,
    AuthenticationError,
    BadRequestError,
    ConflictError,
    ErrorBody,
    InternalServerError,
    NotFoundError,
    PermissionDeniedError,
    RateLimitError,
    UnprocessableEntityError,
)
from ._pagination import AsyncPage, AsyncPaginator, SyncPage
from ._response import APIResponse
from ._streaming import (
    AsyncBinaryResponse,
    AsyncEventStream,
    AsyncStream,
    BinaryResponse,
    EventStream,
    SseEvent,
    Stream,
    Upload,
)
from .client import AsyncHyperfluid, Hyperfluid

if _t.TYPE_CHECKING:
    from ._pages import (
        AccessRequestsAccessDirectChangesListPage,
        AccessRequestsAccessListInventoryPage,
        AccessRequestsRequestsListRegisterPage,
        AsyncAccessRequestsAccessDirectChangesListPage,
        AsyncAccessRequestsAccessListInventoryPage,
        AsyncAccessRequestsRequestsListRegisterPage,
        AsyncAuditLogsGetAuditLogHandlerPage,
        AsyncAuditLogsGetAuditLogsHandlerPage,
        AsyncAuditLogsSecurityDecisionsListPage,
        AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
        AsyncFlinkArtifactsListPage,
        AsyncFlinkDeploymentsListPage,
        AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage,
        AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage,
        AsyncKafkaAccessesListKafkaServiceAccessesPage,
        AsyncKafkaClientsListKafkaServiceClientsPage,
        AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
        AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage,
        AsyncKafkaReplicationListPage,
        AsyncKafkaServicesListPage,
        AsyncKafkaTopicsLiveTopicsListPage,
        AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
        AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
        AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
        AsyncModelCatalogRetrievePage,
        AsyncMonitoringBifrostListEventsPage,
        AsyncOntologyObjectTypesInstancesListPage,
        AsyncOntologyObjectTypesInstancesRetrieveLinkPage,
        AsyncPetiteRequeteListHarborTinyQueryHistoryPage,
        AsyncPetiteRequeteListHarborTinyQueryQueriesPage,
        AsyncPipelinesListPage,
        AsyncSecretsListPage,
        AsyncStreamConnectorsListPage,
        AsyncTagsListResourcesPage,
        AsyncToolServersServersListCallsPage,
        AsyncVirtualMachinesListPage,
        AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage,
        AsyncVolumesListPage,
        AuditLogsGetAuditLogHandlerPage,
        AuditLogsGetAuditLogsHandlerPage,
        AuditLogsSecurityDecisionsListPage,
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
        FlinkArtifactsListPage,
        FlinkDeploymentsListPage,
        FlinkSavepointsListFlinkDeploymentSavepointsPage,
        IcebergOptimizeListDataContainerOptimizeHistoryPage,
        KafkaAccessesListKafkaServiceAccessesPage,
        KafkaClientsListKafkaServiceClientsPage,
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
        KafkaMessagesListKafkaServiceLiveTopicMessagesPage,
        KafkaReplicationListPage,
        KafkaServicesListPage,
        KafkaTopicsLiveTopicsListPage,
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
        ModelCatalogRetrievePage,
        MonitoringBifrostListEventsPage,
        OntologyObjectTypesInstancesListPage,
        OntologyObjectTypesInstancesRetrieveLinkPage,
        PetiteRequeteListHarborTinyQueryHistoryPage,
        PetiteRequeteListHarborTinyQueryQueriesPage,
        PipelinesListPage,
        SecretsListPage,
        StreamConnectorsListPage,
        TagsListResourcesPage,
        ToolServersServersListCallsPage,
        VirtualMachinesListPage,
        VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
        VolumesListPage,
    )
    from .accept_invitation import AcceptInvitation, AsyncAcceptInvitation
    from .access_requests import AccessRequests, AsyncAccessRequests
    from .access_requests_access import AccessRequestsAccess, AsyncAccessRequestsAccess
    from .access_requests_access_direct_changes import (
        AccessRequestsAccessDirectChanges,
        AsyncAccessRequestsAccessDirectChanges,
    )
    from .access_requests_approval_rules import (
        AccessRequestsApprovalRules,
        AsyncAccessRequestsApprovalRules,
    )
    from .access_requests_requests import (
        AccessRequestsRequests,
        AsyncAccessRequestsRequests,
    )
    from .account import Account, AsyncAccount
    from .agent_verdicts import AgentVerdicts, AsyncAgentVerdicts
    from .ai_agents import AiAgents, AsyncAiAgents
    from .ai_agents_channel_limits import (
        AiAgentsChannelLimits,
        AsyncAiAgentsChannelLimits,
    )
    from .ai_agents_channels import AiAgentsChannels, AsyncAiAgentsChannels
    from .ai_agents_channels_matrix import (
        AiAgentsChannelsMatrix,
        AsyncAiAgentsChannelsMatrix,
    )
    from .ai_agents_channels_slack import (
        AiAgentsChannelsSlack,
        AsyncAiAgentsChannelsSlack,
    )
    from .ai_agents_sessions import AiAgentsSessions, AsyncAiAgentsSessions
    from .ai_agents_widget import AiAgentsWidget, AsyncAiAgentsWidget
    from .airflow_connections import AirflowConnections, AsyncAirflowConnections
    from .airflow_connections_connections import (
        AirflowConnectionsConnections,
        AsyncAirflowConnectionsConnections,
    )
    from .airflows import Airflows, AsyncAirflows
    from .airflows_pods import AirflowsPods, AsyncAirflowsPods
    from .alert_rule_templates import AlertRuleTemplates, AsyncAlertRuleTemplates
    from .alert_rules import AlertRules, AsyncAlertRules
    from .alert_rules_rules import AlertRulesRules, AsyncAlertRulesRules
    from .alerting_matrix_bots import AlertingMatrixBots, AsyncAlertingMatrixBots
    from .alerting_settings import AlertingSettings, AsyncAlertingSettings
    from .alerting_settings_bindings import (
        AlertingSettingsBindings,
        AsyncAlertingSettingsBindings,
    )
    from .alerting_settings_channels import (
        AlertingSettingsChannels,
        AsyncAlertingSettingsChannels,
    )
    from .alerting_settings_thresholds import (
        AlertingSettingsThresholds,
        AsyncAlertingSettingsThresholds,
    )
    from .api_keys import ApiKeys, AsyncApiKeys
    from .app_instances import AppInstances, AsyncAppInstances
    from .app_templates import AppTemplates, AsyncAppTemplates
    from .argo_cd import ArgoCd, AsyncArgoCd
    from .argo_cd_applications import ArgoCdApplications, AsyncArgoCdApplications
    from .argo_cd_applications_revisions import (
        ArgoCdApplicationsRevisions,
        AsyncArgoCdApplicationsRevisions,
    )
    from .argo_cd_connection import ArgoCdConnection, AsyncArgoCdConnection
    from .atlas import AsyncAtlas, Atlas
    from .atlas_entries import AsyncAtlasEntries, AtlasEntries
    from .audit_logs import AsyncAuditLogs, AuditLogs
    from .audit_logs_security_decisions import (
        AsyncAuditLogsSecurityDecisions,
        AuditLogsSecurityDecisions,
    )
    from .authorization import AsyncAuthorization, Authorization
    from .backup_targets import AsyncBackupTargets, BackupTargets
    from .bifrost import AsyncBifrost, Bifrost
    from .buckets import AsyncBuckets, Buckets
    from .buckets_archive_operations import (
        AsyncBucketsArchiveOperations,
        BucketsArchiveOperations,
    )
    from .buckets_objects import AsyncBucketsObjects, BucketsObjects
    from .buckets_objects_versions import (
        AsyncBucketsObjectsVersions,
        BucketsObjectsVersions,
    )
    from .buckets_tags import AsyncBucketsTags, BucketsTags
    from .changelogs import AsyncChangelogs, Changelogs
    from .check_name_availability import (
        AsyncCheckNameAvailability,
        CheckNameAvailability,
    )
    from .ci_runners import AsyncCiRunners, CiRunners
    from .cli import AsyncCli, Cli
    from .code import AsyncCode, Code
    from .code_profiles import AsyncCodeProfiles, CodeProfiles
    from .code_sessions import AsyncCodeSessions, CodeSessions
    from .code_sessions_access_asks import (
        AsyncCodeSessionsAccessAsks,
        CodeSessionsAccessAsks,
    )
    from .code_sessions_background import (
        AsyncCodeSessionsBackground,
        CodeSessionsBackground,
    )
    from .code_sessions_by_name import AsyncCodeSessionsByName, CodeSessionsByName
    from .code_sessions_files import AsyncCodeSessionsFiles, CodeSessionsFiles
    from .code_sessions_messages import AsyncCodeSessionsMessages, CodeSessionsMessages
    from .code_sessions_permissions import (
        AsyncCodeSessionsPermissions,
        CodeSessionsPermissions,
    )
    from .code_sessions_questions import (
        AsyncCodeSessionsQuestions,
        CodeSessionsQuestions,
    )
    from .code_sessions_queue import AsyncCodeSessionsQueue, CodeSessionsQueue
    from .code_sessions_subagents import (
        AsyncCodeSessionsSubagents,
        CodeSessionsSubagents,
    )
    from .compute_docks import AsyncComputeDocks, ComputeDocks
    from .console_config import AsyncConsoleConfig, ConsoleConfig
    from .container_apps import AsyncContainerApps, ContainerApps
    from .container_apps_crd import AsyncContainerAppsCrd, ContainerAppsCrd
    from .container_apps_git_source import (
        AsyncContainerAppsGitSource,
        ContainerAppsGitSource,
    )
    from .container_apps_git_source_container_apps import (
        AsyncContainerAppsGitSourceContainerApps,
        ContainerAppsGitSourceContainerApps,
    )
    from .container_apps_git_source_container_apps_image_source import (
        AsyncContainerAppsGitSourceContainerAppsImageSource,
        ContainerAppsGitSourceContainerAppsImageSource,
    )
    from .container_apps_git_source_harbors import (
        AsyncContainerAppsGitSourceHarbors,
        ContainerAppsGitSourceHarbors,
    )
    from .container_apps_git_source_harbors_container_apps import (
        AsyncContainerAppsGitSourceHarborsContainerApps,
        ContainerAppsGitSourceHarborsContainerApps,
    )
    from .container_apps_pods import AsyncContainerAppsPods, ContainerAppsPods
    from .converters import AsyncConverters, Converters
    from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
        AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
    )
    from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
        AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
    )
    from .create_invitation import AsyncCreateInvitation, CreateInvitation
    from .create_invitation_link import AsyncCreateInvitationLink, CreateInvitationLink
    from .create_signup_request import AsyncCreateSignupRequest, CreateSignupRequest
    from .dashboards import AsyncDashboards, Dashboards
    from .dashboards_versions import AsyncDashboardsVersions, DashboardsVersions
    from .data_docks import AsyncDataDocks, DataDocks
    from .data_docks_catalog import AsyncDataDocksCatalog, DataDocksCatalog
    from .decisions import AsyncDecisions, Decisions
    from .decline_invitation import AsyncDeclineInvitation, DeclineInvitation
    from .deferred_inference import AsyncDeferredInference, DeferredInference
    from .deferred_inference_async_files import (
        AsyncDeferredInferenceAsyncFiles,
        DeferredInferenceAsyncFiles,
    )
    from .deferred_inference_async_jobs import (
        AsyncDeferredInferenceAsyncJobs,
        DeferredInferenceAsyncJobs,
    )
    from .dev_workstations import AsyncDevWorkstations, DevWorkstations
    from .dev_workstations_agent_chat import (
        AsyncDevWorkstationsAgentChat,
        DevWorkstationsAgentChat,
    )
    from .dev_workstations_agent_chat_files import (
        AsyncDevWorkstationsAgentChatFiles,
        DevWorkstationsAgentChatFiles,
    )
    from .dev_workstations_agent_chat_permission_policy import (
        AsyncDevWorkstationsAgentChatPermissionPolicy,
        DevWorkstationsAgentChatPermissionPolicy,
    )
    from .dev_workstations_agent_chat_questions import (
        AsyncDevWorkstationsAgentChatQuestions,
        DevWorkstationsAgentChatQuestions,
    )
    from .dev_workstations_agent_chat_sessions import (
        AsyncDevWorkstationsAgentChatSessions,
        DevWorkstationsAgentChatSessions,
    )
    from .dev_workstations_agent_chat_sessions_messages import (
        AsyncDevWorkstationsAgentChatSessionsMessages,
        DevWorkstationsAgentChatSessionsMessages,
    )
    from .dev_workstations_agent_chat_workspaces import (
        AsyncDevWorkstationsAgentChatWorkspaces,
        DevWorkstationsAgentChatWorkspaces,
    )
    from .dev_workstations_ai import AsyncDevWorkstationsAi, DevWorkstationsAi
    from .dev_workstations_audit import AsyncDevWorkstationsAudit, DevWorkstationsAudit
    from .dev_workstations_egress_flows import (
        AsyncDevWorkstationsEgressFlows,
        DevWorkstationsEgressFlows,
    )
    from .dev_workstations_files import AsyncDevWorkstationsFiles, DevWorkstationsFiles
    from .dev_workstations_files_file import (
        AsyncDevWorkstationsFilesFile,
        DevWorkstationsFilesFile,
    )
    from .dev_workstations_forgejo import (
        AsyncDevWorkstationsForgejo,
        DevWorkstationsForgejo,
    )
    from .dev_workstations_git_ops import (
        AsyncDevWorkstationsGitOps,
        DevWorkstationsGitOps,
    )
    from .dev_workstations_metrics import (
        AsyncDevWorkstationsMetrics,
        DevWorkstationsMetrics,
    )
    from .dev_workstations_preview_ports import (
        AsyncDevWorkstationsPreviewPorts,
        DevWorkstationsPreviewPorts,
    )
    from .dev_workstations_preview_proxy import (
        AsyncDevWorkstationsPreviewProxy,
        DevWorkstationsPreviewProxy,
    )
    from .dev_workstations_repositories import (
        AsyncDevWorkstationsRepositories,
        DevWorkstationsRepositories,
    )
    from .dev_workstations_scm import AsyncDevWorkstationsScm, DevWorkstationsScm
    from .dev_workstations_scm_credential import (
        AsyncDevWorkstationsScmCredential,
        DevWorkstationsScmCredential,
    )
    from .dev_workstations_skill_registries import (
        AsyncDevWorkstationsSkillRegistries,
        DevWorkstationsSkillRegistries,
    )
    from .dev_workstations_skill_registries_skills import (
        AsyncDevWorkstationsSkillRegistriesSkills,
        DevWorkstationsSkillRegistriesSkills,
    )
    from .dev_workstations_terminals import (
        AsyncDevWorkstationsTerminals,
        DevWorkstationsTerminals,
    )
    from .domain_verifications import AsyncDomainVerifications, DomainVerifications
    from .egress import AsyncEgress, Egress
    from .egress_lists import AsyncEgressLists, EgressLists
    from .egress_lists_items import AsyncEgressListsItems, EgressListsItems
    from .egress_reviews import AsyncEgressReviews, EgressReviews
    from .faker_create_schema import AsyncFakerCreateSchema, FakerCreateSchema
    from .faker_create_table import AsyncFakerCreateTable, FakerCreateTable
    from .faker_create_table_structured import (
        AsyncFakerCreateTableStructured,
        FakerCreateTableStructured,
    )
    from .faker_delete_schema import AsyncFakerDeleteSchema, FakerDeleteSchema
    from .faker_delete_schema_preview import (
        AsyncFakerDeleteSchemaPreview,
        FakerDeleteSchemaPreview,
    )
    from .faker_delete_table import AsyncFakerDeleteTable, FakerDeleteTable
    from .faker_delete_table_preview import (
        AsyncFakerDeleteTablePreview,
        FakerDeleteTablePreview,
    )
    from .faker_get_field_types import AsyncFakerGetFieldTypes, FakerGetFieldTypes
    from .faker_get_schemas import AsyncFakerGetSchemas, FakerGetSchemas
    from .faker_get_table import AsyncFakerGetTable, FakerGetTable
    from .faker_get_tables import AsyncFakerGetTables, FakerGetTables
    from .faker_update_table import AsyncFakerUpdateTable, FakerUpdateTable
    from .flink_artifacts import AsyncFlinkArtifacts, FlinkArtifacts
    from .flink_deployments import AsyncFlinkDeployments, FlinkDeployments
    from .flink_jobs import AsyncFlinkJobs, FlinkJobs
    from .flink_savepoints import AsyncFlinkSavepoints, FlinkSavepoints
    from .flink_sql import AsyncFlinkSql, FlinkSql
    from .flink_sql_sessions import AsyncFlinkSqlSessions, FlinkSqlSessions
    from .forgejo_runners import AsyncForgejoRunners, ForgejoRunners
    from .get_data_container import AsyncGetDataContainer, GetDataContainer
    from .get_invitation_access import AsyncGetInvitationAccess, GetInvitationAccess
    from .get_invitation_preview import AsyncGetInvitationPreview, GetInvitationPreview
    from .get_signup_page_copy import AsyncGetSignupPageCopy, GetSignupPageCopy
    from .get_signup_page_settings import (
        AsyncGetSignupPageSettings,
        GetSignupPageSettings,
    )
    from .git_hub_runners import AsyncGitHubRunners, GitHubRunners
    from .handlers import AsyncHandlers, Handlers
    from .harbors import AsyncHarbors, Harbors
    from .harbors_crd import AsyncHarborsCrd, HarborsCrd
    from .helm_conversion import AsyncHelmConversion, HelmConversion
    from .helm_conversion_repositories import (
        AsyncHelmConversionRepositories,
        HelmConversionRepositories,
    )
    from .helm_conversion_runs import AsyncHelmConversionRuns, HelmConversionRuns
    from .helm_conversion_settings import (
        AsyncHelmConversionSettings,
        HelmConversionSettings,
    )
    from .hf_key_value_caches import AsyncHfKeyValueCaches, HfKeyValueCaches
    from .hf_rabbit_mqs import AsyncHfRabbitMqs, HfRabbitMqs
    from .iceberg_create_iceberg_data_container import (
        AsyncIcebergCreateIcebergDataContainer,
        IcebergCreateIcebergDataContainer,
    )
    from .iceberg_create_schema import AsyncIcebergCreateSchema, IcebergCreateSchema
    from .iceberg_create_table import AsyncIcebergCreateTable, IcebergCreateTable
    from .iceberg_delete_schema import AsyncIcebergDeleteSchema, IcebergDeleteSchema
    from .iceberg_delete_table import AsyncIcebergDeleteTable, IcebergDeleteTable
    from .iceberg_get_iceberg_data_container import (
        AsyncIcebergGetIcebergDataContainer,
        IcebergGetIcebergDataContainer,
    )
    from .iceberg_get_schemas import AsyncIcebergGetSchemas, IcebergGetSchemas
    from .iceberg_get_table_columns import (
        AsyncIcebergGetTableColumns,
        IcebergGetTableColumns,
    )
    from .iceberg_get_tables import AsyncIcebergGetTables, IcebergGetTables
    from .iceberg_health import AsyncIcebergHealth, IcebergHealth
    from .iceberg_health_scan_api import AsyncIcebergHealthScanApi, IcebergHealthScanApi
    from .iceberg_optimize import AsyncIcebergOptimize, IcebergOptimize
    from .iceberg_optimize_runs import AsyncIcebergOptimizeRuns, IcebergOptimizeRuns
    from .identity_providers import AsyncIdentityProviders, IdentityProviders
    from .image_trust import AsyncImageTrust, ImageTrust
    from .inventory import AsyncInventory, Inventory
    from .kafka_accesses import AsyncKafkaAccesses, KafkaAccesses
    from .kafka_clients import AsyncKafkaClients, KafkaClients
    from .kafka_clients_secret import AsyncKafkaClientsSecret, KafkaClientsSecret
    from .kafka_consumer_groups import AsyncKafkaConsumerGroups, KafkaConsumerGroups
    from .kafka_messages import AsyncKafkaMessages, KafkaMessages
    from .kafka_replication import AsyncKafkaReplication, KafkaReplication
    from .kafka_schemas import AsyncKafkaSchemas, KafkaSchemas
    from .kafka_schemas_schemas import AsyncKafkaSchemasSchemas, KafkaSchemasSchemas
    from .kafka_schemas_schemas_subjects import (
        AsyncKafkaSchemasSchemasSubjects,
        KafkaSchemasSchemasSubjects,
    )
    from .kafka_services import AsyncKafkaServices, KafkaServices
    from .kafka_services_rebalance import (
        AsyncKafkaServicesRebalance,
        KafkaServicesRebalance,
    )
    from .kafka_topics import AsyncKafkaTopics, KafkaTopics
    from .kafka_topics_live_topics import (
        AsyncKafkaTopicsLiveTopics,
        KafkaTopicsLiveTopics,
    )
    from .kafka_topics_topics import AsyncKafkaTopicsTopics, KafkaTopicsTopics
    from .list_identity_providers import (
        AsyncListIdentityProviders,
        ListIdentityProviders,
    )
    from .list_invitations import AsyncListInvitations, ListInvitations
    from .llm_credits import AsyncLlmCredits, LlmCredits
    from .llm_credits_budgets import AsyncLlmCreditsBudgets, LlmCreditsBudgets
    from .llm_token_budgets import AsyncLlmTokenBudgets, LlmTokenBudgets
    from .llm_token_budgets_budgets import (
        AsyncLlmTokenBudgetsBudgets,
        LlmTokenBudgetsBudgets,
    )
    from .llm_token_budgets_budgets_limits import (
        AsyncLlmTokenBudgetsBudgetsLimits,
        LlmTokenBudgetsBudgetsLimits,
    )
    from .log_investigations import AsyncLogInvestigations, LogInvestigations
    from .managed_postgre_sq_ls import AsyncManagedPostgreSqLs, ManagedPostgreSqLs
    from .managed_postgre_sq_ls_harbors import (
        AsyncManagedPostgreSqLsHarbors,
        ManagedPostgreSqLsHarbors,
    )
    from .managed_postgre_sq_ls_harbors_managed_postgresqls import (
        AsyncManagedPostgreSqLsHarborsManagedPostgresqls,
        ManagedPostgreSqLsHarborsManagedPostgresqls,
    )
    from .managed_postgre_sq_ls_managed_postgresqls import (
        AsyncManagedPostgreSqLsManagedPostgresqls,
        ManagedPostgreSqLsManagedPostgresqls,
    )
    from .managed_postgre_sq_ls_managed_postgresqls_crd import (
        AsyncManagedPostgreSqLsManagedPostgresqlsCrd,
        ManagedPostgreSqLsManagedPostgresqlsCrd,
    )
    from .managed_postgre_sq_ls_managed_postgresqls_extensions import (
        AsyncManagedPostgreSqLsManagedPostgresqlsExtensions,
        ManagedPostgreSqLsManagedPostgresqlsExtensions,
    )
    from .managed_postgre_sql_users import (
        AsyncManagedPostgreSqlUsers,
        ManagedPostgreSqlUsers,
    )
    from .managed_postgresql_backups import (
        AsyncManagedPostgresqlBackups,
        ManagedPostgresqlBackups,
    )
    from .managed_postgresql_identity_login import (
        AsyncManagedPostgresqlIdentityLogin,
        ManagedPostgresqlIdentityLogin,
    )
    from .managed_postgresql_imports import (
        AsyncManagedPostgresqlImports,
        ManagedPostgresqlImports,
    )
    from .manifests import AsyncManifests, Manifests
    from .model_catalog import AsyncModelCatalog, ModelCatalog
    from .model_serving import AsyncModelServing, ModelServing
    from .monitoring import AsyncMonitoring, Monitoring
    from .monitoring_bifrost import AsyncMonitoringBifrost, MonitoringBifrost
    from .monitoring_compute_docks import (
        AsyncMonitoringComputeDocks,
        MonitoringComputeDocks,
    )
    from .monitoring_container_apps import (
        AsyncMonitoringContainerApps,
        MonitoringContainerApps,
    )
    from .monitoring_container_apps_custom_metrics import (
        AsyncMonitoringContainerAppsCustomMetrics,
        MonitoringContainerAppsCustomMetrics,
    )
    from .monitoring_data_docks import AsyncMonitoringDataDocks, MonitoringDataDocks
    from .monitoring_dev_workstations import (
        AsyncMonitoringDevWorkstations,
        MonitoringDevWorkstations,
    )
    from .monitoring_harbors import AsyncMonitoringHarbors, MonitoringHarbors
    from .monitoring_harbors_github_runners import (
        AsyncMonitoringHarborsGithubRunners,
        MonitoringHarborsGithubRunners,
    )
    from .monitoring_hf_key_value_caches import (
        AsyncMonitoringHfKeyValueCaches,
        MonitoringHfKeyValueCaches,
    )
    from .monitoring_hf_rabbitmqs import (
        AsyncMonitoringHfRabbitmqs,
        MonitoringHfRabbitmqs,
    )
    from .monitoring_kafka_services import (
        AsyncMonitoringKafkaServices,
        MonitoringKafkaServices,
    )
    from .monitoring_managed_postgresqls import (
        AsyncMonitoringManagedPostgresqls,
        MonitoringManagedPostgresqls,
    )
    from .monitoring_model_servings import (
        AsyncMonitoringModelServings,
        MonitoringModelServings,
    )
    from .network_map import AsyncNetworkMap, NetworkMap
    from .network_map_edges import AsyncNetworkMapEdges, NetworkMapEdges
    from .nextflow import AsyncNextflow, Nextflow
    from .nextflow_runs import AsyncNextflowRuns, NextflowRuns
    from .nextflow_runs_tasks import AsyncNextflowRunsTasks, NextflowRunsTasks
    from .ontology import AsyncOntology, Ontology
    from .ontology_action_types import AsyncOntologyActionTypes, OntologyActionTypes
    from .ontology_link_types import AsyncOntologyLinkTypes, OntologyLinkTypes
    from .ontology_object_types import AsyncOntologyObjectTypes, OntologyObjectTypes
    from .ontology_object_types_instances import (
        AsyncOntologyObjectTypesInstances,
        OntologyObjectTypesInstances,
    )
    from .ontology_properties import AsyncOntologyProperties, OntologyProperties
    from .open_data import AsyncOpenData, OpenData
    from .org_storage import AsyncOrgStorage, OrgStorage
    from .org_storage_harbors import AsyncOrgStorageHarbors, OrgStorageHarbors
    from .org_storage_harbors_zones import (
        AsyncOrgStorageHarborsZones,
        OrgStorageHarborsZones,
    )
    from .organization_features import AsyncOrganizationFeatures, OrganizationFeatures
    from .organizations import AsyncOrganizations, Organizations
    from .orgs import AsyncOrgs, Orgs
    from .orgs_data_docks import AsyncOrgsDataDocks, OrgsDataDocks
    from .petite_requete import AsyncPetiteRequete, PetiteRequete
    from .pipelines import AsyncPipelines, Pipelines
    from .pipelines_runs import AsyncPipelinesRuns, PipelinesRuns
    from .pipelines_stats_api import AsyncPipelinesStatsApi, PipelinesStatsApi
    from .placement_groups import AsyncPlacementGroups, PlacementGroups
    from .placement_groups_defaults import (
        AsyncPlacementGroupsDefaults,
        PlacementGroupsDefaults,
    )
    from .postgresql_create_postgresql_data_container import (
        AsyncPostgresqlCreatePostgresqlDataContainer,
        PostgresqlCreatePostgresqlDataContainer,
    )
    from .postgresql_get_postgresql_data_container import (
        AsyncPostgresqlGetPostgresqlDataContainer,
        PostgresqlGetPostgresqlDataContainer,
    )
    from .quotas import AsyncQuotas, Quotas
    from .red_team import AsyncRedTeam, RedTeam
    from .red_team_findings import AsyncRedTeamFindings, RedTeamFindings
    from .red_team_repositories import AsyncRedTeamRepositories, RedTeamRepositories
    from .red_team_runs import AsyncRedTeamRuns, RedTeamRuns
    from .red_team_runs_coverage import AsyncRedTeamRunsCoverage, RedTeamRunsCoverage
    from .red_team_runs_findings import AsyncRedTeamRunsFindings, RedTeamRunsFindings
    from .red_team_schedules import AsyncRedTeamSchedules, RedTeamSchedules
    from .red_team_settings import AsyncRedTeamSettings, RedTeamSettings
    from .redeem_invitation import AsyncRedeemInvitation, RedeemInvitation
    from .register_invitation import AsyncRegisterInvitation, RegisterInvitation
    from .registries import AsyncRegistries, Registries
    from .registry_projects import AsyncRegistryProjects, RegistryProjects
    from .registry_views import AsyncRegistryViews, RegistryViews
    from .registry_views_projects import (
        AsyncRegistryViewsProjects,
        RegistryViewsProjects,
    )
    from .registry_views_projects_images import (
        AsyncRegistryViewsProjectsImages,
        RegistryViewsProjectsImages,
    )
    from .registry_views_proxies import AsyncRegistryViewsProxies, RegistryViewsProxies
    from .resend_invitation import AsyncResendInvitation, ResendInvitation
    from .revoke_invitation import AsyncRevokeInvitation, RevokeInvitation
    from .s3_long_lived_keys import AsyncS3LongLivedKeys, S3LongLivedKeys
    from .s3_long_lived_keys_s3_keys import (
        AsyncS3LongLivedKeysS3Keys,
        S3LongLivedKeysS3Keys,
    )
    from .s3_sessions import AsyncS3Sessions, S3Sessions
    from .sapience_resources import AsyncSapienceResources, SapienceResources
    from .secrets import AsyncSecrets, Secrets
    from .security import AsyncSecurity, Security
    from .security_policies import AsyncSecurityPolicies, SecurityPolicies
    from .security_policies_inference_rules import (
        AsyncSecurityPoliciesInferenceRules,
        SecurityPoliciesInferenceRules,
    )
    from .security_settings import AsyncSecuritySettings, SecuritySettings
    from .service_accounts import AsyncServiceAccounts, ServiceAccounts
    from .service_accounts_attributes import (
        AsyncServiceAccountsAttributes,
        ServiceAccountsAttributes,
    )
    from .service_accounts_crd import AsyncServiceAccountsCrd, ServiceAccountsCrd
    from .service_links import AsyncServiceLinks, ServiceLinks
    from .sftp import AsyncSftp, Sftp
    from .shared_models import AsyncSharedModels, SharedModels
    from .stream_connectors import AsyncStreamConnectors, StreamConnectors
    from .super_catalog_exposure_handlers import (
        AsyncSuperCatalogExposureHandlers,
        SuperCatalogExposureHandlers,
    )
    from .super_catalog_handlers import AsyncSuperCatalogHandlers, SuperCatalogHandlers
    from .super_data_access_handlers import (
        AsyncSuperDataAccessHandlers,
        SuperDataAccessHandlers,
    )
    from .super_internet_exposure_handlers import (
        AsyncSuperInternetExposureHandlers,
        SuperInternetExposureHandlers,
    )
    from .super_organizations_list_users import (
        AsyncSuperOrganizationsListUsers,
        SuperOrganizationsListUsers,
    )
    from .super_resource_groups_handlers import (
        AsyncSuperResourceGroupsHandlers,
        SuperResourceGroupsHandlers,
    )
    from .super_search_handlers import AsyncSuperSearchHandlers, SuperSearchHandlers
    from .support import AsyncSupport, Support
    from .support_tickets import AsyncSupportTickets, SupportTickets
    from .support_tickets_messages import (
        AsyncSupportTicketsMessages,
        SupportTicketsMessages,
    )
    from .table_classifications import AsyncTableClassifications, TableClassifications
    from .tags import AsyncTags, Tags
    from .terraform_registry import AsyncTerraformRegistry, TerraformRegistry
    from .token_usage import AsyncTokenUsage, TokenUsage
    from .token_usage_timeseries import AsyncTokenUsageTimeseries, TokenUsageTimeseries
    from .tool_servers import AsyncToolServers, ToolServers
    from .tool_servers_servers import AsyncToolServersServers, ToolServersServers
    from .trino_connectors import AsyncTrinoConnectors, TrinoConnectors
    from .unified_catalog import AsyncUnifiedCatalog, UnifiedCatalog
    from .update_invitation_access import (
        AsyncUpdateInvitationAccess,
        UpdateInvitationAccess,
    )
    from .user_attributes import AsyncUserAttributes, UserAttributes
    from .user_pools import AsyncUserPools, UserPools
    from .user_pools_clients import AsyncUserPoolsClients, UserPoolsClients
    from .user_pools_organizations import (
        AsyncUserPoolsOrganizations,
        UserPoolsOrganizations,
    )
    from .user_pools_organizations_invitations import (
        AsyncUserPoolsOrganizationsInvitations,
        UserPoolsOrganizationsInvitations,
    )
    from .user_pools_organizations_members import (
        AsyncUserPoolsOrganizationsMembers,
        UserPoolsOrganizationsMembers,
    )
    from .user_pools_users import AsyncUserPoolsUsers, UserPoolsUsers
    from .verify_signup_request import AsyncVerifySignupRequest, VerifySignupRequest
    from .virtual_desktops import AsyncVirtualDesktops, VirtualDesktops
    from .virtual_desktops_channel_rules import (
        AsyncVirtualDesktopsChannelRules,
        VirtualDesktopsChannelRules,
    )
    from .virtual_machine_users import AsyncVirtualMachineUsers, VirtualMachineUsers
    from .virtual_machines import AsyncVirtualMachines, VirtualMachines
    from .virtual_machines_disks import AsyncVirtualMachinesDisks, VirtualMachinesDisks
    from .volume_backends import AsyncVolumeBackends, VolumeBackends
    from .volume_backups import AsyncVolumeBackups, VolumeBackups
    from .volumes import AsyncVolumes, Volumes
    from .workload_security import AsyncWorkloadSecurity, WorkloadSecurity
    from .workload_security_cve_policies import (
        AsyncWorkloadSecurityCvePolicies,
        WorkloadSecurityCvePolicies,
    )
    from .workload_security_cve_policies_rules import (
        AsyncWorkloadSecurityCvePoliciesRules,
        WorkloadSecurityCvePoliciesRules,
    )
    from .workload_security_settings import (
        AsyncWorkloadSecuritySettings,
        WorkloadSecuritySettings,
    )
    from .workload_security_vulnerabilities import (
        AsyncWorkloadSecurityVulnerabilities,
        WorkloadSecurityVulnerabilities,
    )
    from .workload_security_workloads import (
        AsyncWorkloadSecurityWorkloads,
        WorkloadSecurityWorkloads,
    )
    from .workstation_templates import AsyncWorkstationTemplates, WorkstationTemplates
    from .yggdrasil import AsyncYggdrasil, Yggdrasil
    from .yggdrasil_approval_rules import (
        AsyncYggdrasilApprovalRules,
        YggdrasilApprovalRules,
    )
    from .yggdrasil_assist import AsyncYggdrasilAssist, YggdrasilAssist
    from .yggdrasil_builds import AsyncYggdrasilBuilds, YggdrasilBuilds
    from .yggdrasil_changes import AsyncYggdrasilChanges, YggdrasilChanges
    from .yggdrasil_changes_build import (
        AsyncYggdrasilChangesBuild,
        YggdrasilChangesBuild,
    )
    from .yggdrasil_changes_describe import (
        AsyncYggdrasilChangesDescribe,
        YggdrasilChangesDescribe,
    )
    from .yggdrasil_changes_instructions import (
        AsyncYggdrasilChangesInstructions,
        YggdrasilChangesInstructions,
    )
    from .yggdrasil_changes_plan import AsyncYggdrasilChangesPlan, YggdrasilChangesPlan
    from .yggdrasil_changes_proposal import (
        AsyncYggdrasilChangesProposal,
        YggdrasilChangesProposal,
    )
    from .yggdrasil_drafts import AsyncYggdrasilDrafts, YggdrasilDrafts
    from .yggdrasil_nodes import AsyncYggdrasilNodes, YggdrasilNodes
    from .yggdrasil_products import AsyncYggdrasilProducts, YggdrasilProducts
    from .yggdrasil_products_code import (
        AsyncYggdrasilProductsCode,
        YggdrasilProductsCode,
    )
    from .yggdrasil_products_design import (
        AsyncYggdrasilProductsDesign,
        YggdrasilProductsDesign,
    )
    from .yggdrasil_products_environments import (
        AsyncYggdrasilProductsEnvironments,
        YggdrasilProductsEnvironments,
    )
    from .yggdrasil_products_releases import (
        AsyncYggdrasilProductsReleases,
        YggdrasilProductsReleases,
    )
    from .yggdrasil_products_style import (
        AsyncYggdrasilProductsStyle,
        YggdrasilProductsStyle,
    )
    from .yggdrasil_releases import AsyncYggdrasilReleases, YggdrasilReleases
    from .yggdrasil_runs import AsyncYggdrasilRuns, YggdrasilRuns
    from .yggdrasil_settings import AsyncYggdrasilSettings, YggdrasilSettings
    from .yggdrasil_style import AsyncYggdrasilStyle, YggdrasilStyle
    from .yggdrasil_style_versions import (
        AsyncYggdrasilStyleVersions,
        YggdrasilStyleVersions,
    )

# Each resource's module is imported the first time it is used.
_MODULES: _builtins.dict[_builtins.str, _builtins.str] = {
    "AsyncAcceptInvitation": "accept_invitation",
    "AcceptInvitation": "accept_invitation",
    "AsyncAccessRequests": "access_requests",
    "AccessRequests": "access_requests",
    "AsyncAccessRequestsAccess": "access_requests_access",
    "AccessRequestsAccess": "access_requests_access",
    "AsyncAccessRequestsAccessDirectChanges": "access_requests_access_direct_changes",
    "AccessRequestsAccessDirectChanges": "access_requests_access_direct_changes",
    "AsyncAccessRequestsApprovalRules": "access_requests_approval_rules",
    "AccessRequestsApprovalRules": "access_requests_approval_rules",
    "AsyncAccessRequestsRequests": "access_requests_requests",
    "AccessRequestsRequests": "access_requests_requests",
    "AsyncAccount": "account",
    "Account": "account",
    "AsyncAgentVerdicts": "agent_verdicts",
    "AgentVerdicts": "agent_verdicts",
    "AsyncAiAgents": "ai_agents",
    "AiAgents": "ai_agents",
    "AsyncAiAgentsChannelLimits": "ai_agents_channel_limits",
    "AiAgentsChannelLimits": "ai_agents_channel_limits",
    "AsyncAiAgentsChannels": "ai_agents_channels",
    "AiAgentsChannels": "ai_agents_channels",
    "AsyncAiAgentsChannelsMatrix": "ai_agents_channels_matrix",
    "AiAgentsChannelsMatrix": "ai_agents_channels_matrix",
    "AsyncAiAgentsChannelsSlack": "ai_agents_channels_slack",
    "AiAgentsChannelsSlack": "ai_agents_channels_slack",
    "AsyncAiAgentsSessions": "ai_agents_sessions",
    "AiAgentsSessions": "ai_agents_sessions",
    "AsyncAiAgentsWidget": "ai_agents_widget",
    "AiAgentsWidget": "ai_agents_widget",
    "AsyncAirflowConnections": "airflow_connections",
    "AirflowConnections": "airflow_connections",
    "AsyncAirflowConnectionsConnections": "airflow_connections_connections",
    "AirflowConnectionsConnections": "airflow_connections_connections",
    "AsyncAirflows": "airflows",
    "Airflows": "airflows",
    "AsyncAirflowsPods": "airflows_pods",
    "AirflowsPods": "airflows_pods",
    "AsyncAlertRuleTemplates": "alert_rule_templates",
    "AlertRuleTemplates": "alert_rule_templates",
    "AsyncAlertRules": "alert_rules",
    "AlertRules": "alert_rules",
    "AsyncAlertRulesRules": "alert_rules_rules",
    "AlertRulesRules": "alert_rules_rules",
    "AsyncAlertingMatrixBots": "alerting_matrix_bots",
    "AlertingMatrixBots": "alerting_matrix_bots",
    "AsyncAlertingSettings": "alerting_settings",
    "AlertingSettings": "alerting_settings",
    "AsyncAlertingSettingsBindings": "alerting_settings_bindings",
    "AlertingSettingsBindings": "alerting_settings_bindings",
    "AsyncAlertingSettingsChannels": "alerting_settings_channels",
    "AlertingSettingsChannels": "alerting_settings_channels",
    "AsyncAlertingSettingsThresholds": "alerting_settings_thresholds",
    "AlertingSettingsThresholds": "alerting_settings_thresholds",
    "AsyncApiKeys": "api_keys",
    "ApiKeys": "api_keys",
    "AsyncAppInstances": "app_instances",
    "AppInstances": "app_instances",
    "AsyncAppTemplates": "app_templates",
    "AppTemplates": "app_templates",
    "AsyncArgoCd": "argo_cd",
    "ArgoCd": "argo_cd",
    "AsyncArgoCdApplications": "argo_cd_applications",
    "ArgoCdApplications": "argo_cd_applications",
    "AsyncArgoCdApplicationsRevisions": "argo_cd_applications_revisions",
    "ArgoCdApplicationsRevisions": "argo_cd_applications_revisions",
    "AsyncArgoCdConnection": "argo_cd_connection",
    "ArgoCdConnection": "argo_cd_connection",
    "AsyncAtlas": "atlas",
    "Atlas": "atlas",
    "AsyncAtlasEntries": "atlas_entries",
    "AtlasEntries": "atlas_entries",
    "AsyncAuditLogs": "audit_logs",
    "AuditLogs": "audit_logs",
    "AsyncAuditLogsSecurityDecisions": "audit_logs_security_decisions",
    "AuditLogsSecurityDecisions": "audit_logs_security_decisions",
    "AsyncAuthorization": "authorization",
    "Authorization": "authorization",
    "AsyncBackupTargets": "backup_targets",
    "BackupTargets": "backup_targets",
    "AsyncBifrost": "bifrost",
    "Bifrost": "bifrost",
    "AsyncBuckets": "buckets",
    "Buckets": "buckets",
    "AsyncBucketsArchiveOperations": "buckets_archive_operations",
    "BucketsArchiveOperations": "buckets_archive_operations",
    "AsyncBucketsObjects": "buckets_objects",
    "BucketsObjects": "buckets_objects",
    "AsyncBucketsObjectsVersions": "buckets_objects_versions",
    "BucketsObjectsVersions": "buckets_objects_versions",
    "AsyncBucketsTags": "buckets_tags",
    "BucketsTags": "buckets_tags",
    "AsyncChangelogs": "changelogs",
    "Changelogs": "changelogs",
    "AsyncCheckNameAvailability": "check_name_availability",
    "CheckNameAvailability": "check_name_availability",
    "AsyncCiRunners": "ci_runners",
    "CiRunners": "ci_runners",
    "AsyncCli": "cli",
    "Cli": "cli",
    "AsyncCode": "code",
    "Code": "code",
    "AsyncCodeProfiles": "code_profiles",
    "CodeProfiles": "code_profiles",
    "AsyncCodeSessions": "code_sessions",
    "CodeSessions": "code_sessions",
    "AsyncCodeSessionsAccessAsks": "code_sessions_access_asks",
    "CodeSessionsAccessAsks": "code_sessions_access_asks",
    "AsyncCodeSessionsBackground": "code_sessions_background",
    "CodeSessionsBackground": "code_sessions_background",
    "AsyncCodeSessionsByName": "code_sessions_by_name",
    "CodeSessionsByName": "code_sessions_by_name",
    "AsyncCodeSessionsFiles": "code_sessions_files",
    "CodeSessionsFiles": "code_sessions_files",
    "AsyncCodeSessionsMessages": "code_sessions_messages",
    "CodeSessionsMessages": "code_sessions_messages",
    "AsyncCodeSessionsPermissions": "code_sessions_permissions",
    "CodeSessionsPermissions": "code_sessions_permissions",
    "AsyncCodeSessionsQuestions": "code_sessions_questions",
    "CodeSessionsQuestions": "code_sessions_questions",
    "AsyncCodeSessionsQueue": "code_sessions_queue",
    "CodeSessionsQueue": "code_sessions_queue",
    "AsyncCodeSessionsSubagents": "code_sessions_subagents",
    "CodeSessionsSubagents": "code_sessions_subagents",
    "AsyncComputeDocks": "compute_docks",
    "ComputeDocks": "compute_docks",
    "AsyncConsoleConfig": "console_config",
    "ConsoleConfig": "console_config",
    "AsyncContainerApps": "container_apps",
    "ContainerApps": "container_apps",
    "AsyncContainerAppsCrd": "container_apps_crd",
    "ContainerAppsCrd": "container_apps_crd",
    "AsyncContainerAppsPods": "container_apps_pods",
    "ContainerAppsPods": "container_apps_pods",
    "AsyncContainerAppsGitSource": "container_apps_git_source",
    "ContainerAppsGitSource": "container_apps_git_source",
    "AsyncContainerAppsGitSourceContainerApps": "container_apps_git_source_container_apps",
    "ContainerAppsGitSourceContainerApps": "container_apps_git_source_container_apps",
    "AsyncContainerAppsGitSourceContainerAppsImageSource": "container_apps_git_source_container_apps_image_source",
    "ContainerAppsGitSourceContainerAppsImageSource": "container_apps_git_source_container_apps_image_source",
    "AsyncContainerAppsGitSourceHarbors": "container_apps_git_source_harbors",
    "ContainerAppsGitSourceHarbors": "container_apps_git_source_harbors",
    "AsyncContainerAppsGitSourceHarborsContainerApps": "container_apps_git_source_harbors_container_apps",
    "ContainerAppsGitSourceHarborsContainerApps": "container_apps_git_source_harbors_container_apps",
    "AsyncConverters": "converters",
    "Converters": "converters",
    "AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable": "crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table",
    "CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable": "crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table",
    "AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers": "crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers",
    "CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers": "crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers",
    "AsyncCreateInvitation": "create_invitation",
    "CreateInvitation": "create_invitation",
    "AsyncCreateInvitationLink": "create_invitation_link",
    "CreateInvitationLink": "create_invitation_link",
    "AsyncCreateSignupRequest": "create_signup_request",
    "CreateSignupRequest": "create_signup_request",
    "AsyncDashboards": "dashboards",
    "Dashboards": "dashboards",
    "AsyncDashboardsVersions": "dashboards_versions",
    "DashboardsVersions": "dashboards_versions",
    "AsyncDataDocks": "data_docks",
    "DataDocks": "data_docks",
    "AsyncDataDocksCatalog": "data_docks_catalog",
    "DataDocksCatalog": "data_docks_catalog",
    "AsyncDecisions": "decisions",
    "Decisions": "decisions",
    "AsyncDeclineInvitation": "decline_invitation",
    "DeclineInvitation": "decline_invitation",
    "AsyncDeferredInference": "deferred_inference",
    "DeferredInference": "deferred_inference",
    "AsyncDeferredInferenceAsyncFiles": "deferred_inference_async_files",
    "DeferredInferenceAsyncFiles": "deferred_inference_async_files",
    "AsyncDeferredInferenceAsyncJobs": "deferred_inference_async_jobs",
    "DeferredInferenceAsyncJobs": "deferred_inference_async_jobs",
    "AsyncDevWorkstations": "dev_workstations",
    "DevWorkstations": "dev_workstations",
    "AsyncDevWorkstationsTerminals": "dev_workstations_terminals",
    "DevWorkstationsTerminals": "dev_workstations_terminals",
    "AsyncDevWorkstationsAgentChat": "dev_workstations_agent_chat",
    "DevWorkstationsAgentChat": "dev_workstations_agent_chat",
    "AsyncDevWorkstationsAgentChatFiles": "dev_workstations_agent_chat_files",
    "DevWorkstationsAgentChatFiles": "dev_workstations_agent_chat_files",
    "AsyncDevWorkstationsAgentChatPermissionPolicy": "dev_workstations_agent_chat_permission_policy",
    "DevWorkstationsAgentChatPermissionPolicy": "dev_workstations_agent_chat_permission_policy",
    "AsyncDevWorkstationsAgentChatQuestions": "dev_workstations_agent_chat_questions",
    "DevWorkstationsAgentChatQuestions": "dev_workstations_agent_chat_questions",
    "AsyncDevWorkstationsAgentChatSessions": "dev_workstations_agent_chat_sessions",
    "DevWorkstationsAgentChatSessions": "dev_workstations_agent_chat_sessions",
    "AsyncDevWorkstationsAgentChatSessionsMessages": "dev_workstations_agent_chat_sessions_messages",
    "DevWorkstationsAgentChatSessionsMessages": "dev_workstations_agent_chat_sessions_messages",
    "AsyncDevWorkstationsAgentChatWorkspaces": "dev_workstations_agent_chat_workspaces",
    "DevWorkstationsAgentChatWorkspaces": "dev_workstations_agent_chat_workspaces",
    "AsyncDevWorkstationsAi": "dev_workstations_ai",
    "DevWorkstationsAi": "dev_workstations_ai",
    "AsyncDevWorkstationsAudit": "dev_workstations_audit",
    "DevWorkstationsAudit": "dev_workstations_audit",
    "AsyncDevWorkstationsEgressFlows": "dev_workstations_egress_flows",
    "DevWorkstationsEgressFlows": "dev_workstations_egress_flows",
    "AsyncDevWorkstationsFiles": "dev_workstations_files",
    "DevWorkstationsFiles": "dev_workstations_files",
    "AsyncDevWorkstationsFilesFile": "dev_workstations_files_file",
    "DevWorkstationsFilesFile": "dev_workstations_files_file",
    "AsyncDevWorkstationsForgejo": "dev_workstations_forgejo",
    "DevWorkstationsForgejo": "dev_workstations_forgejo",
    "AsyncDevWorkstationsGitOps": "dev_workstations_git_ops",
    "DevWorkstationsGitOps": "dev_workstations_git_ops",
    "AsyncDevWorkstationsMetrics": "dev_workstations_metrics",
    "DevWorkstationsMetrics": "dev_workstations_metrics",
    "AsyncDevWorkstationsPreviewPorts": "dev_workstations_preview_ports",
    "DevWorkstationsPreviewPorts": "dev_workstations_preview_ports",
    "AsyncDevWorkstationsPreviewProxy": "dev_workstations_preview_proxy",
    "DevWorkstationsPreviewProxy": "dev_workstations_preview_proxy",
    "AsyncDevWorkstationsRepositories": "dev_workstations_repositories",
    "DevWorkstationsRepositories": "dev_workstations_repositories",
    "AsyncDevWorkstationsScm": "dev_workstations_scm",
    "DevWorkstationsScm": "dev_workstations_scm",
    "AsyncDevWorkstationsScmCredential": "dev_workstations_scm_credential",
    "DevWorkstationsScmCredential": "dev_workstations_scm_credential",
    "AsyncDevWorkstationsSkillRegistries": "dev_workstations_skill_registries",
    "DevWorkstationsSkillRegistries": "dev_workstations_skill_registries",
    "AsyncDevWorkstationsSkillRegistriesSkills": "dev_workstations_skill_registries_skills",
    "DevWorkstationsSkillRegistriesSkills": "dev_workstations_skill_registries_skills",
    "AsyncDomainVerifications": "domain_verifications",
    "DomainVerifications": "domain_verifications",
    "AsyncEgress": "egress",
    "Egress": "egress",
    "AsyncEgressLists": "egress_lists",
    "EgressLists": "egress_lists",
    "AsyncEgressListsItems": "egress_lists_items",
    "EgressListsItems": "egress_lists_items",
    "AsyncEgressReviews": "egress_reviews",
    "EgressReviews": "egress_reviews",
    "AsyncFakerCreateSchema": "faker_create_schema",
    "FakerCreateSchema": "faker_create_schema",
    "AsyncFakerCreateTable": "faker_create_table",
    "FakerCreateTable": "faker_create_table",
    "AsyncFakerCreateTableStructured": "faker_create_table_structured",
    "FakerCreateTableStructured": "faker_create_table_structured",
    "AsyncFakerDeleteSchema": "faker_delete_schema",
    "FakerDeleteSchema": "faker_delete_schema",
    "AsyncFakerDeleteSchemaPreview": "faker_delete_schema_preview",
    "FakerDeleteSchemaPreview": "faker_delete_schema_preview",
    "AsyncFakerDeleteTable": "faker_delete_table",
    "FakerDeleteTable": "faker_delete_table",
    "AsyncFakerDeleteTablePreview": "faker_delete_table_preview",
    "FakerDeleteTablePreview": "faker_delete_table_preview",
    "AsyncFakerGetFieldTypes": "faker_get_field_types",
    "FakerGetFieldTypes": "faker_get_field_types",
    "AsyncFakerGetSchemas": "faker_get_schemas",
    "FakerGetSchemas": "faker_get_schemas",
    "AsyncFakerGetTable": "faker_get_table",
    "FakerGetTable": "faker_get_table",
    "AsyncFakerGetTables": "faker_get_tables",
    "FakerGetTables": "faker_get_tables",
    "AsyncFakerUpdateTable": "faker_update_table",
    "FakerUpdateTable": "faker_update_table",
    "AsyncFlinkArtifacts": "flink_artifacts",
    "FlinkArtifacts": "flink_artifacts",
    "AsyncFlinkDeployments": "flink_deployments",
    "FlinkDeployments": "flink_deployments",
    "AsyncFlinkJobs": "flink_jobs",
    "FlinkJobs": "flink_jobs",
    "AsyncFlinkSavepoints": "flink_savepoints",
    "FlinkSavepoints": "flink_savepoints",
    "AsyncFlinkSql": "flink_sql",
    "FlinkSql": "flink_sql",
    "AsyncFlinkSqlSessions": "flink_sql_sessions",
    "FlinkSqlSessions": "flink_sql_sessions",
    "AsyncForgejoRunners": "forgejo_runners",
    "ForgejoRunners": "forgejo_runners",
    "AsyncGetDataContainer": "get_data_container",
    "GetDataContainer": "get_data_container",
    "AsyncGetInvitationAccess": "get_invitation_access",
    "GetInvitationAccess": "get_invitation_access",
    "AsyncGetInvitationPreview": "get_invitation_preview",
    "GetInvitationPreview": "get_invitation_preview",
    "AsyncGetSignupPageCopy": "get_signup_page_copy",
    "GetSignupPageCopy": "get_signup_page_copy",
    "AsyncGetSignupPageSettings": "get_signup_page_settings",
    "GetSignupPageSettings": "get_signup_page_settings",
    "AsyncGitHubRunners": "git_hub_runners",
    "GitHubRunners": "git_hub_runners",
    "AsyncHandlers": "handlers",
    "Handlers": "handlers",
    "AsyncHarbors": "harbors",
    "Harbors": "harbors",
    "AsyncHarborsCrd": "harbors_crd",
    "HarborsCrd": "harbors_crd",
    "AsyncHelmConversion": "helm_conversion",
    "HelmConversion": "helm_conversion",
    "AsyncHelmConversionRepositories": "helm_conversion_repositories",
    "HelmConversionRepositories": "helm_conversion_repositories",
    "AsyncHelmConversionRuns": "helm_conversion_runs",
    "HelmConversionRuns": "helm_conversion_runs",
    "AsyncHelmConversionSettings": "helm_conversion_settings",
    "HelmConversionSettings": "helm_conversion_settings",
    "AsyncHfKeyValueCaches": "hf_key_value_caches",
    "HfKeyValueCaches": "hf_key_value_caches",
    "AsyncHfRabbitMqs": "hf_rabbit_mqs",
    "HfRabbitMqs": "hf_rabbit_mqs",
    "AsyncIcebergCreateIcebergDataContainer": "iceberg_create_iceberg_data_container",
    "IcebergCreateIcebergDataContainer": "iceberg_create_iceberg_data_container",
    "AsyncIcebergCreateSchema": "iceberg_create_schema",
    "IcebergCreateSchema": "iceberg_create_schema",
    "AsyncIcebergCreateTable": "iceberg_create_table",
    "IcebergCreateTable": "iceberg_create_table",
    "AsyncIcebergDeleteSchema": "iceberg_delete_schema",
    "IcebergDeleteSchema": "iceberg_delete_schema",
    "AsyncIcebergDeleteTable": "iceberg_delete_table",
    "IcebergDeleteTable": "iceberg_delete_table",
    "AsyncIcebergGetIcebergDataContainer": "iceberg_get_iceberg_data_container",
    "IcebergGetIcebergDataContainer": "iceberg_get_iceberg_data_container",
    "AsyncIcebergGetSchemas": "iceberg_get_schemas",
    "IcebergGetSchemas": "iceberg_get_schemas",
    "AsyncIcebergGetTableColumns": "iceberg_get_table_columns",
    "IcebergGetTableColumns": "iceberg_get_table_columns",
    "AsyncIcebergGetTables": "iceberg_get_tables",
    "IcebergGetTables": "iceberg_get_tables",
    "AsyncIcebergHealth": "iceberg_health",
    "IcebergHealth": "iceberg_health",
    "AsyncIcebergHealthScanApi": "iceberg_health_scan_api",
    "IcebergHealthScanApi": "iceberg_health_scan_api",
    "AsyncIcebergOptimize": "iceberg_optimize",
    "IcebergOptimize": "iceberg_optimize",
    "AsyncIcebergOptimizeRuns": "iceberg_optimize_runs",
    "IcebergOptimizeRuns": "iceberg_optimize_runs",
    "AsyncIdentityProviders": "identity_providers",
    "IdentityProviders": "identity_providers",
    "AsyncImageTrust": "image_trust",
    "ImageTrust": "image_trust",
    "AsyncInventory": "inventory",
    "Inventory": "inventory",
    "AsyncKafkaAccesses": "kafka_accesses",
    "KafkaAccesses": "kafka_accesses",
    "AsyncKafkaClients": "kafka_clients",
    "KafkaClients": "kafka_clients",
    "AsyncKafkaClientsSecret": "kafka_clients_secret",
    "KafkaClientsSecret": "kafka_clients_secret",
    "AsyncKafkaConsumerGroups": "kafka_consumer_groups",
    "KafkaConsumerGroups": "kafka_consumer_groups",
    "AsyncKafkaMessages": "kafka_messages",
    "KafkaMessages": "kafka_messages",
    "AsyncKafkaReplication": "kafka_replication",
    "KafkaReplication": "kafka_replication",
    "AsyncKafkaSchemas": "kafka_schemas",
    "KafkaSchemas": "kafka_schemas",
    "AsyncKafkaSchemasSchemas": "kafka_schemas_schemas",
    "KafkaSchemasSchemas": "kafka_schemas_schemas",
    "AsyncKafkaSchemasSchemasSubjects": "kafka_schemas_schemas_subjects",
    "KafkaSchemasSchemasSubjects": "kafka_schemas_schemas_subjects",
    "AsyncKafkaServices": "kafka_services",
    "KafkaServices": "kafka_services",
    "AsyncKafkaServicesRebalance": "kafka_services_rebalance",
    "KafkaServicesRebalance": "kafka_services_rebalance",
    "AsyncKafkaTopics": "kafka_topics",
    "KafkaTopics": "kafka_topics",
    "AsyncKafkaTopicsLiveTopics": "kafka_topics_live_topics",
    "KafkaTopicsLiveTopics": "kafka_topics_live_topics",
    "AsyncKafkaTopicsTopics": "kafka_topics_topics",
    "KafkaTopicsTopics": "kafka_topics_topics",
    "AsyncListIdentityProviders": "list_identity_providers",
    "ListIdentityProviders": "list_identity_providers",
    "AsyncListInvitations": "list_invitations",
    "ListInvitations": "list_invitations",
    "AsyncLlmCredits": "llm_credits",
    "LlmCredits": "llm_credits",
    "AsyncLlmCreditsBudgets": "llm_credits_budgets",
    "LlmCreditsBudgets": "llm_credits_budgets",
    "AsyncLlmTokenBudgets": "llm_token_budgets",
    "LlmTokenBudgets": "llm_token_budgets",
    "AsyncLlmTokenBudgetsBudgets": "llm_token_budgets_budgets",
    "LlmTokenBudgetsBudgets": "llm_token_budgets_budgets",
    "AsyncLlmTokenBudgetsBudgetsLimits": "llm_token_budgets_budgets_limits",
    "LlmTokenBudgetsBudgetsLimits": "llm_token_budgets_budgets_limits",
    "AsyncLogInvestigations": "log_investigations",
    "LogInvestigations": "log_investigations",
    "AsyncManagedPostgreSqLs": "managed_postgre_sq_ls",
    "ManagedPostgreSqLs": "managed_postgre_sq_ls",
    "AsyncManagedPostgreSqLsHarbors": "managed_postgre_sq_ls_harbors",
    "ManagedPostgreSqLsHarbors": "managed_postgre_sq_ls_harbors",
    "AsyncManagedPostgreSqLsHarborsManagedPostgresqls": "managed_postgre_sq_ls_harbors_managed_postgresqls",
    "ManagedPostgreSqLsHarborsManagedPostgresqls": "managed_postgre_sq_ls_harbors_managed_postgresqls",
    "AsyncManagedPostgreSqLsManagedPostgresqls": "managed_postgre_sq_ls_managed_postgresqls",
    "ManagedPostgreSqLsManagedPostgresqls": "managed_postgre_sq_ls_managed_postgresqls",
    "AsyncManagedPostgreSqLsManagedPostgresqlsCrd": "managed_postgre_sq_ls_managed_postgresqls_crd",
    "ManagedPostgreSqLsManagedPostgresqlsCrd": "managed_postgre_sq_ls_managed_postgresqls_crd",
    "AsyncManagedPostgreSqLsManagedPostgresqlsExtensions": "managed_postgre_sq_ls_managed_postgresqls_extensions",
    "ManagedPostgreSqLsManagedPostgresqlsExtensions": "managed_postgre_sq_ls_managed_postgresqls_extensions",
    "AsyncManagedPostgreSqlUsers": "managed_postgre_sql_users",
    "ManagedPostgreSqlUsers": "managed_postgre_sql_users",
    "AsyncManagedPostgresqlBackups": "managed_postgresql_backups",
    "ManagedPostgresqlBackups": "managed_postgresql_backups",
    "AsyncManagedPostgresqlIdentityLogin": "managed_postgresql_identity_login",
    "ManagedPostgresqlIdentityLogin": "managed_postgresql_identity_login",
    "AsyncManagedPostgresqlImports": "managed_postgresql_imports",
    "ManagedPostgresqlImports": "managed_postgresql_imports",
    "AsyncManifests": "manifests",
    "Manifests": "manifests",
    "AsyncModelCatalog": "model_catalog",
    "ModelCatalog": "model_catalog",
    "AsyncModelServing": "model_serving",
    "ModelServing": "model_serving",
    "AsyncMonitoring": "monitoring",
    "Monitoring": "monitoring",
    "AsyncMonitoringBifrost": "monitoring_bifrost",
    "MonitoringBifrost": "monitoring_bifrost",
    "AsyncMonitoringComputeDocks": "monitoring_compute_docks",
    "MonitoringComputeDocks": "monitoring_compute_docks",
    "AsyncMonitoringContainerApps": "monitoring_container_apps",
    "MonitoringContainerApps": "monitoring_container_apps",
    "AsyncMonitoringContainerAppsCustomMetrics": "monitoring_container_apps_custom_metrics",
    "MonitoringContainerAppsCustomMetrics": "monitoring_container_apps_custom_metrics",
    "AsyncMonitoringDataDocks": "monitoring_data_docks",
    "MonitoringDataDocks": "monitoring_data_docks",
    "AsyncMonitoringDevWorkstations": "monitoring_dev_workstations",
    "MonitoringDevWorkstations": "monitoring_dev_workstations",
    "AsyncMonitoringHarbors": "monitoring_harbors",
    "MonitoringHarbors": "monitoring_harbors",
    "AsyncMonitoringHarborsGithubRunners": "monitoring_harbors_github_runners",
    "MonitoringHarborsGithubRunners": "monitoring_harbors_github_runners",
    "AsyncMonitoringHfKeyValueCaches": "monitoring_hf_key_value_caches",
    "MonitoringHfKeyValueCaches": "monitoring_hf_key_value_caches",
    "AsyncMonitoringHfRabbitmqs": "monitoring_hf_rabbitmqs",
    "MonitoringHfRabbitmqs": "monitoring_hf_rabbitmqs",
    "AsyncMonitoringKafkaServices": "monitoring_kafka_services",
    "MonitoringKafkaServices": "monitoring_kafka_services",
    "AsyncMonitoringManagedPostgresqls": "monitoring_managed_postgresqls",
    "MonitoringManagedPostgresqls": "monitoring_managed_postgresqls",
    "AsyncMonitoringModelServings": "monitoring_model_servings",
    "MonitoringModelServings": "monitoring_model_servings",
    "AsyncNetworkMap": "network_map",
    "NetworkMap": "network_map",
    "AsyncNetworkMapEdges": "network_map_edges",
    "NetworkMapEdges": "network_map_edges",
    "AsyncNextflow": "nextflow",
    "Nextflow": "nextflow",
    "AsyncNextflowRuns": "nextflow_runs",
    "NextflowRuns": "nextflow_runs",
    "AsyncNextflowRunsTasks": "nextflow_runs_tasks",
    "NextflowRunsTasks": "nextflow_runs_tasks",
    "AsyncOntology": "ontology",
    "Ontology": "ontology",
    "AsyncOntologyActionTypes": "ontology_action_types",
    "OntologyActionTypes": "ontology_action_types",
    "AsyncOntologyLinkTypes": "ontology_link_types",
    "OntologyLinkTypes": "ontology_link_types",
    "AsyncOntologyObjectTypes": "ontology_object_types",
    "OntologyObjectTypes": "ontology_object_types",
    "AsyncOntologyObjectTypesInstances": "ontology_object_types_instances",
    "OntologyObjectTypesInstances": "ontology_object_types_instances",
    "AsyncOntologyProperties": "ontology_properties",
    "OntologyProperties": "ontology_properties",
    "AsyncOpenData": "open_data",
    "OpenData": "open_data",
    "AsyncOrgStorage": "org_storage",
    "OrgStorage": "org_storage",
    "AsyncOrgStorageHarbors": "org_storage_harbors",
    "OrgStorageHarbors": "org_storage_harbors",
    "AsyncOrgStorageHarborsZones": "org_storage_harbors_zones",
    "OrgStorageHarborsZones": "org_storage_harbors_zones",
    "AsyncOrganizationFeatures": "organization_features",
    "OrganizationFeatures": "organization_features",
    "AsyncOrganizations": "organizations",
    "Organizations": "organizations",
    "AsyncOrgs": "orgs",
    "Orgs": "orgs",
    "AsyncOrgsDataDocks": "orgs_data_docks",
    "OrgsDataDocks": "orgs_data_docks",
    "AsyncPetiteRequete": "petite_requete",
    "PetiteRequete": "petite_requete",
    "AsyncPipelines": "pipelines",
    "Pipelines": "pipelines",
    "AsyncPipelinesRuns": "pipelines_runs",
    "PipelinesRuns": "pipelines_runs",
    "AsyncPipelinesStatsApi": "pipelines_stats_api",
    "PipelinesStatsApi": "pipelines_stats_api",
    "AsyncPlacementGroups": "placement_groups",
    "PlacementGroups": "placement_groups",
    "AsyncPlacementGroupsDefaults": "placement_groups_defaults",
    "PlacementGroupsDefaults": "placement_groups_defaults",
    "AsyncPostgresqlCreatePostgresqlDataContainer": "postgresql_create_postgresql_data_container",
    "PostgresqlCreatePostgresqlDataContainer": "postgresql_create_postgresql_data_container",
    "AsyncPostgresqlGetPostgresqlDataContainer": "postgresql_get_postgresql_data_container",
    "PostgresqlGetPostgresqlDataContainer": "postgresql_get_postgresql_data_container",
    "AsyncQuotas": "quotas",
    "Quotas": "quotas",
    "AsyncRedTeam": "red_team",
    "RedTeam": "red_team",
    "AsyncRedTeamFindings": "red_team_findings",
    "RedTeamFindings": "red_team_findings",
    "AsyncRedTeamRepositories": "red_team_repositories",
    "RedTeamRepositories": "red_team_repositories",
    "AsyncRedTeamRuns": "red_team_runs",
    "RedTeamRuns": "red_team_runs",
    "AsyncRedTeamRunsCoverage": "red_team_runs_coverage",
    "RedTeamRunsCoverage": "red_team_runs_coverage",
    "AsyncRedTeamRunsFindings": "red_team_runs_findings",
    "RedTeamRunsFindings": "red_team_runs_findings",
    "AsyncRedTeamSchedules": "red_team_schedules",
    "RedTeamSchedules": "red_team_schedules",
    "AsyncRedTeamSettings": "red_team_settings",
    "RedTeamSettings": "red_team_settings",
    "AsyncRedeemInvitation": "redeem_invitation",
    "RedeemInvitation": "redeem_invitation",
    "AsyncRegisterInvitation": "register_invitation",
    "RegisterInvitation": "register_invitation",
    "AsyncRegistries": "registries",
    "Registries": "registries",
    "AsyncRegistryProjects": "registry_projects",
    "RegistryProjects": "registry_projects",
    "AsyncRegistryViews": "registry_views",
    "RegistryViews": "registry_views",
    "AsyncRegistryViewsProjects": "registry_views_projects",
    "RegistryViewsProjects": "registry_views_projects",
    "AsyncRegistryViewsProjectsImages": "registry_views_projects_images",
    "RegistryViewsProjectsImages": "registry_views_projects_images",
    "AsyncRegistryViewsProxies": "registry_views_proxies",
    "RegistryViewsProxies": "registry_views_proxies",
    "AsyncResendInvitation": "resend_invitation",
    "ResendInvitation": "resend_invitation",
    "AsyncRevokeInvitation": "revoke_invitation",
    "RevokeInvitation": "revoke_invitation",
    "AsyncS3LongLivedKeys": "s3_long_lived_keys",
    "S3LongLivedKeys": "s3_long_lived_keys",
    "AsyncS3LongLivedKeysS3Keys": "s3_long_lived_keys_s3_keys",
    "S3LongLivedKeysS3Keys": "s3_long_lived_keys_s3_keys",
    "AsyncS3Sessions": "s3_sessions",
    "S3Sessions": "s3_sessions",
    "AsyncSapienceResources": "sapience_resources",
    "SapienceResources": "sapience_resources",
    "AsyncSecrets": "secrets",
    "Secrets": "secrets",
    "AsyncSecurity": "security",
    "Security": "security",
    "AsyncSecuritySettings": "security_settings",
    "SecuritySettings": "security_settings",
    "AsyncSecurityPolicies": "security_policies",
    "SecurityPolicies": "security_policies",
    "AsyncSecurityPoliciesInferenceRules": "security_policies_inference_rules",
    "SecurityPoliciesInferenceRules": "security_policies_inference_rules",
    "AsyncServiceAccounts": "service_accounts",
    "ServiceAccounts": "service_accounts",
    "AsyncServiceAccountsAttributes": "service_accounts_attributes",
    "ServiceAccountsAttributes": "service_accounts_attributes",
    "AsyncServiceAccountsCrd": "service_accounts_crd",
    "ServiceAccountsCrd": "service_accounts_crd",
    "AsyncServiceLinks": "service_links",
    "ServiceLinks": "service_links",
    "AsyncSftp": "sftp",
    "Sftp": "sftp",
    "AsyncSharedModels": "shared_models",
    "SharedModels": "shared_models",
    "AsyncStreamConnectors": "stream_connectors",
    "StreamConnectors": "stream_connectors",
    "AsyncSuperCatalogExposureHandlers": "super_catalog_exposure_handlers",
    "SuperCatalogExposureHandlers": "super_catalog_exposure_handlers",
    "AsyncSuperCatalogHandlers": "super_catalog_handlers",
    "SuperCatalogHandlers": "super_catalog_handlers",
    "AsyncSuperDataAccessHandlers": "super_data_access_handlers",
    "SuperDataAccessHandlers": "super_data_access_handlers",
    "AsyncSuperInternetExposureHandlers": "super_internet_exposure_handlers",
    "SuperInternetExposureHandlers": "super_internet_exposure_handlers",
    "AsyncSuperOrganizationsListUsers": "super_organizations_list_users",
    "SuperOrganizationsListUsers": "super_organizations_list_users",
    "AsyncSuperResourceGroupsHandlers": "super_resource_groups_handlers",
    "SuperResourceGroupsHandlers": "super_resource_groups_handlers",
    "AsyncSuperSearchHandlers": "super_search_handlers",
    "SuperSearchHandlers": "super_search_handlers",
    "AsyncSupport": "support",
    "Support": "support",
    "AsyncSupportTickets": "support_tickets",
    "SupportTickets": "support_tickets",
    "AsyncSupportTicketsMessages": "support_tickets_messages",
    "SupportTicketsMessages": "support_tickets_messages",
    "AsyncTableClassifications": "table_classifications",
    "TableClassifications": "table_classifications",
    "AsyncTags": "tags",
    "Tags": "tags",
    "AsyncTerraformRegistry": "terraform_registry",
    "TerraformRegistry": "terraform_registry",
    "AsyncTokenUsage": "token_usage",
    "TokenUsage": "token_usage",
    "AsyncTokenUsageTimeseries": "token_usage_timeseries",
    "TokenUsageTimeseries": "token_usage_timeseries",
    "AsyncToolServers": "tool_servers",
    "ToolServers": "tool_servers",
    "AsyncToolServersServers": "tool_servers_servers",
    "ToolServersServers": "tool_servers_servers",
    "AsyncTrinoConnectors": "trino_connectors",
    "TrinoConnectors": "trino_connectors",
    "AsyncUnifiedCatalog": "unified_catalog",
    "UnifiedCatalog": "unified_catalog",
    "AsyncUpdateInvitationAccess": "update_invitation_access",
    "UpdateInvitationAccess": "update_invitation_access",
    "AsyncUserAttributes": "user_attributes",
    "UserAttributes": "user_attributes",
    "AsyncUserPools": "user_pools",
    "UserPools": "user_pools",
    "AsyncUserPoolsClients": "user_pools_clients",
    "UserPoolsClients": "user_pools_clients",
    "AsyncUserPoolsOrganizations": "user_pools_organizations",
    "UserPoolsOrganizations": "user_pools_organizations",
    "AsyncUserPoolsOrganizationsInvitations": "user_pools_organizations_invitations",
    "UserPoolsOrganizationsInvitations": "user_pools_organizations_invitations",
    "AsyncUserPoolsOrganizationsMembers": "user_pools_organizations_members",
    "UserPoolsOrganizationsMembers": "user_pools_organizations_members",
    "AsyncUserPoolsUsers": "user_pools_users",
    "UserPoolsUsers": "user_pools_users",
    "AsyncVerifySignupRequest": "verify_signup_request",
    "VerifySignupRequest": "verify_signup_request",
    "AsyncVirtualDesktops": "virtual_desktops",
    "VirtualDesktops": "virtual_desktops",
    "AsyncVirtualDesktopsChannelRules": "virtual_desktops_channel_rules",
    "VirtualDesktopsChannelRules": "virtual_desktops_channel_rules",
    "AsyncVirtualMachineUsers": "virtual_machine_users",
    "VirtualMachineUsers": "virtual_machine_users",
    "AsyncVirtualMachines": "virtual_machines",
    "VirtualMachines": "virtual_machines",
    "AsyncVirtualMachinesDisks": "virtual_machines_disks",
    "VirtualMachinesDisks": "virtual_machines_disks",
    "AsyncVolumeBackends": "volume_backends",
    "VolumeBackends": "volume_backends",
    "AsyncVolumeBackups": "volume_backups",
    "VolumeBackups": "volume_backups",
    "AsyncVolumes": "volumes",
    "Volumes": "volumes",
    "AsyncWorkloadSecurity": "workload_security",
    "WorkloadSecurity": "workload_security",
    "AsyncWorkloadSecurityCvePolicies": "workload_security_cve_policies",
    "WorkloadSecurityCvePolicies": "workload_security_cve_policies",
    "AsyncWorkloadSecurityCvePoliciesRules": "workload_security_cve_policies_rules",
    "WorkloadSecurityCvePoliciesRules": "workload_security_cve_policies_rules",
    "AsyncWorkloadSecuritySettings": "workload_security_settings",
    "WorkloadSecuritySettings": "workload_security_settings",
    "AsyncWorkloadSecurityVulnerabilities": "workload_security_vulnerabilities",
    "WorkloadSecurityVulnerabilities": "workload_security_vulnerabilities",
    "AsyncWorkloadSecurityWorkloads": "workload_security_workloads",
    "WorkloadSecurityWorkloads": "workload_security_workloads",
    "AsyncWorkstationTemplates": "workstation_templates",
    "WorkstationTemplates": "workstation_templates",
    "AsyncYggdrasil": "yggdrasil",
    "Yggdrasil": "yggdrasil",
    "AsyncYggdrasilApprovalRules": "yggdrasil_approval_rules",
    "YggdrasilApprovalRules": "yggdrasil_approval_rules",
    "AsyncYggdrasilAssist": "yggdrasil_assist",
    "YggdrasilAssist": "yggdrasil_assist",
    "AsyncYggdrasilBuilds": "yggdrasil_builds",
    "YggdrasilBuilds": "yggdrasil_builds",
    "AsyncYggdrasilChanges": "yggdrasil_changes",
    "YggdrasilChanges": "yggdrasil_changes",
    "AsyncYggdrasilChangesBuild": "yggdrasil_changes_build",
    "YggdrasilChangesBuild": "yggdrasil_changes_build",
    "AsyncYggdrasilChangesDescribe": "yggdrasil_changes_describe",
    "YggdrasilChangesDescribe": "yggdrasil_changes_describe",
    "AsyncYggdrasilChangesInstructions": "yggdrasil_changes_instructions",
    "YggdrasilChangesInstructions": "yggdrasil_changes_instructions",
    "AsyncYggdrasilChangesPlan": "yggdrasil_changes_plan",
    "YggdrasilChangesPlan": "yggdrasil_changes_plan",
    "AsyncYggdrasilChangesProposal": "yggdrasil_changes_proposal",
    "YggdrasilChangesProposal": "yggdrasil_changes_proposal",
    "AsyncYggdrasilDrafts": "yggdrasil_drafts",
    "YggdrasilDrafts": "yggdrasil_drafts",
    "AsyncYggdrasilNodes": "yggdrasil_nodes",
    "YggdrasilNodes": "yggdrasil_nodes",
    "AsyncYggdrasilProducts": "yggdrasil_products",
    "YggdrasilProducts": "yggdrasil_products",
    "AsyncYggdrasilProductsCode": "yggdrasil_products_code",
    "YggdrasilProductsCode": "yggdrasil_products_code",
    "AsyncYggdrasilProductsDesign": "yggdrasil_products_design",
    "YggdrasilProductsDesign": "yggdrasil_products_design",
    "AsyncYggdrasilProductsEnvironments": "yggdrasil_products_environments",
    "YggdrasilProductsEnvironments": "yggdrasil_products_environments",
    "AsyncYggdrasilProductsReleases": "yggdrasil_products_releases",
    "YggdrasilProductsReleases": "yggdrasil_products_releases",
    "AsyncYggdrasilProductsStyle": "yggdrasil_products_style",
    "YggdrasilProductsStyle": "yggdrasil_products_style",
    "AsyncYggdrasilReleases": "yggdrasil_releases",
    "YggdrasilReleases": "yggdrasil_releases",
    "AsyncYggdrasilRuns": "yggdrasil_runs",
    "YggdrasilRuns": "yggdrasil_runs",
    "AsyncYggdrasilSettings": "yggdrasil_settings",
    "YggdrasilSettings": "yggdrasil_settings",
    "AsyncYggdrasilStyle": "yggdrasil_style",
    "YggdrasilStyle": "yggdrasil_style",
    "AsyncYggdrasilStyleVersions": "yggdrasil_style_versions",
    "YggdrasilStyleVersions": "yggdrasil_style_versions",
    "AsyncAccessRequestsAccessListInventoryPage": "_pages",
    "AccessRequestsAccessListInventoryPage": "_pages",
    "AsyncAccessRequestsAccessDirectChangesListPage": "_pages",
    "AccessRequestsAccessDirectChangesListPage": "_pages",
    "AsyncAccessRequestsRequestsListRegisterPage": "_pages",
    "AccessRequestsRequestsListRegisterPage": "_pages",
    "AsyncAuditLogsGetAuditLogsHandlerPage": "_pages",
    "AuditLogsGetAuditLogsHandlerPage": "_pages",
    "AsyncAuditLogsGetAuditLogHandlerPage": "_pages",
    "AuditLogsGetAuditLogHandlerPage": "_pages",
    "AsyncAuditLogsSecurityDecisionsListPage": "_pages",
    "AuditLogsSecurityDecisionsListPage": "_pages",
    "AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage": "_pages",
    "ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage": "_pages",
    "AsyncFlinkArtifactsListPage": "_pages",
    "FlinkArtifactsListPage": "_pages",
    "AsyncFlinkDeploymentsListPage": "_pages",
    "FlinkDeploymentsListPage": "_pages",
    "AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage": "_pages",
    "FlinkSavepointsListFlinkDeploymentSavepointsPage": "_pages",
    "AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage": "_pages",
    "IcebergOptimizeListDataContainerOptimizeHistoryPage": "_pages",
    "AsyncKafkaAccessesListKafkaServiceAccessesPage": "_pages",
    "KafkaAccessesListKafkaServiceAccessesPage": "_pages",
    "AsyncKafkaClientsListKafkaServiceClientsPage": "_pages",
    "KafkaClientsListKafkaServiceClientsPage": "_pages",
    "AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage": "_pages",
    "KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage": "_pages",
    "AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage": "_pages",
    "KafkaMessagesListKafkaServiceLiveTopicMessagesPage": "_pages",
    "AsyncKafkaReplicationListPage": "_pages",
    "KafkaReplicationListPage": "_pages",
    "AsyncKafkaServicesListPage": "_pages",
    "KafkaServicesListPage": "_pages",
    "AsyncKafkaTopicsLiveTopicsListPage": "_pages",
    "KafkaTopicsLiveTopicsListPage": "_pages",
    "AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage": "_pages",
    "LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage": "_pages",
    "AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage": "_pages",
    "ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage": "_pages",
    "AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage": "_pages",
    "ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage": "_pages",
    "AsyncModelCatalogRetrievePage": "_pages",
    "ModelCatalogRetrievePage": "_pages",
    "AsyncMonitoringBifrostListEventsPage": "_pages",
    "MonitoringBifrostListEventsPage": "_pages",
    "AsyncOntologyObjectTypesInstancesListPage": "_pages",
    "OntologyObjectTypesInstancesListPage": "_pages",
    "AsyncOntologyObjectTypesInstancesRetrieveLinkPage": "_pages",
    "OntologyObjectTypesInstancesRetrieveLinkPage": "_pages",
    "AsyncPetiteRequeteListHarborTinyQueryHistoryPage": "_pages",
    "PetiteRequeteListHarborTinyQueryHistoryPage": "_pages",
    "AsyncPetiteRequeteListHarborTinyQueryQueriesPage": "_pages",
    "PetiteRequeteListHarborTinyQueryQueriesPage": "_pages",
    "AsyncPipelinesListPage": "_pages",
    "PipelinesListPage": "_pages",
    "AsyncSecretsListPage": "_pages",
    "SecretsListPage": "_pages",
    "AsyncStreamConnectorsListPage": "_pages",
    "StreamConnectorsListPage": "_pages",
    "AsyncTagsListResourcesPage": "_pages",
    "TagsListResourcesPage": "_pages",
    "AsyncToolServersServersListCallsPage": "_pages",
    "ToolServersServersListCallsPage": "_pages",
    "AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage": "_pages",
    "VirtualMachineUsersListOrganizationVirtualMachineUsersPage": "_pages",
    "AsyncVirtualMachinesListPage": "_pages",
    "VirtualMachinesListPage": "_pages",
    "AsyncVolumesListPage": "_pages",
    "VolumesListPage": "_pages",
}


def __getattr__(name: _builtins.str) -> _t.Any:
    module = _MODULES.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    value = _builtins.getattr(_importlib.import_module(f".{module}", __name__), name)
    _builtins.globals()[name] = value
    return value


def __dir__() -> _builtins.list[_builtins.str]:
    return _builtins.sorted({*_builtins.globals(), *_MODULES})


__all__ = [
    "APIConnectionError",
    "APIError",
    "APIResponse",
    "APIResponseValidationError",
    "APITimeoutError",
    "AsyncHyperfluid",
    "AsyncBinaryResponse",
    "AsyncEventStream",
    "AsyncPage",
    "AsyncPaginator",
    "AsyncStream",
    "BinaryResponse",
    "EventStream",
    "Hyperfluid",
    "HyperfluidError",
    "SseEvent",
    "Stream",
    "SyncPage",
    "Upload",
    "APIStatusError",
    "AuthenticationError",
    "BadRequestError",
    "ConflictError",
    "ErrorBody",
    "InternalServerError",
    "NotFoundError",
    "PermissionDeniedError",
    "RateLimitError",
    "UnprocessableEntityError",
    "AsyncAcceptInvitation",
    "AcceptInvitation",
    "AsyncAccessRequests",
    "AccessRequests",
    "AsyncAccessRequestsAccess",
    "AccessRequestsAccess",
    "AsyncAccessRequestsAccessDirectChanges",
    "AccessRequestsAccessDirectChanges",
    "AsyncAccessRequestsApprovalRules",
    "AccessRequestsApprovalRules",
    "AsyncAccessRequestsRequests",
    "AccessRequestsRequests",
    "AsyncAccount",
    "Account",
    "AsyncAgentVerdicts",
    "AgentVerdicts",
    "AsyncAiAgents",
    "AiAgents",
    "AsyncAiAgentsChannelLimits",
    "AiAgentsChannelLimits",
    "AsyncAiAgentsChannels",
    "AiAgentsChannels",
    "AsyncAiAgentsChannelsMatrix",
    "AiAgentsChannelsMatrix",
    "AsyncAiAgentsChannelsSlack",
    "AiAgentsChannelsSlack",
    "AsyncAiAgentsSessions",
    "AiAgentsSessions",
    "AsyncAiAgentsWidget",
    "AiAgentsWidget",
    "AsyncAirflowConnections",
    "AirflowConnections",
    "AsyncAirflowConnectionsConnections",
    "AirflowConnectionsConnections",
    "AsyncAirflows",
    "Airflows",
    "AsyncAirflowsPods",
    "AirflowsPods",
    "AsyncAlertRuleTemplates",
    "AlertRuleTemplates",
    "AsyncAlertRules",
    "AlertRules",
    "AsyncAlertRulesRules",
    "AlertRulesRules",
    "AsyncAlertingMatrixBots",
    "AlertingMatrixBots",
    "AsyncAlertingSettings",
    "AlertingSettings",
    "AsyncAlertingSettingsBindings",
    "AlertingSettingsBindings",
    "AsyncAlertingSettingsChannels",
    "AlertingSettingsChannels",
    "AsyncAlertingSettingsThresholds",
    "AlertingSettingsThresholds",
    "AsyncApiKeys",
    "ApiKeys",
    "AsyncAppInstances",
    "AppInstances",
    "AsyncAppTemplates",
    "AppTemplates",
    "AsyncArgoCd",
    "ArgoCd",
    "AsyncArgoCdApplications",
    "ArgoCdApplications",
    "AsyncArgoCdApplicationsRevisions",
    "ArgoCdApplicationsRevisions",
    "AsyncArgoCdConnection",
    "ArgoCdConnection",
    "AsyncAtlas",
    "Atlas",
    "AsyncAtlasEntries",
    "AtlasEntries",
    "AsyncAuditLogs",
    "AuditLogs",
    "AsyncAuditLogsSecurityDecisions",
    "AuditLogsSecurityDecisions",
    "AsyncAuthorization",
    "Authorization",
    "AsyncBackupTargets",
    "BackupTargets",
    "AsyncBifrost",
    "Bifrost",
    "AsyncBuckets",
    "Buckets",
    "AsyncBucketsArchiveOperations",
    "BucketsArchiveOperations",
    "AsyncBucketsObjects",
    "BucketsObjects",
    "AsyncBucketsObjectsVersions",
    "BucketsObjectsVersions",
    "AsyncBucketsTags",
    "BucketsTags",
    "AsyncChangelogs",
    "Changelogs",
    "AsyncCheckNameAvailability",
    "CheckNameAvailability",
    "AsyncCiRunners",
    "CiRunners",
    "AsyncCli",
    "Cli",
    "AsyncCode",
    "Code",
    "AsyncCodeProfiles",
    "CodeProfiles",
    "AsyncCodeSessions",
    "CodeSessions",
    "AsyncCodeSessionsAccessAsks",
    "CodeSessionsAccessAsks",
    "AsyncCodeSessionsBackground",
    "CodeSessionsBackground",
    "AsyncCodeSessionsByName",
    "CodeSessionsByName",
    "AsyncCodeSessionsFiles",
    "CodeSessionsFiles",
    "AsyncCodeSessionsMessages",
    "CodeSessionsMessages",
    "AsyncCodeSessionsPermissions",
    "CodeSessionsPermissions",
    "AsyncCodeSessionsQuestions",
    "CodeSessionsQuestions",
    "AsyncCodeSessionsQueue",
    "CodeSessionsQueue",
    "AsyncCodeSessionsSubagents",
    "CodeSessionsSubagents",
    "AsyncComputeDocks",
    "ComputeDocks",
    "AsyncConsoleConfig",
    "ConsoleConfig",
    "AsyncContainerApps",
    "ContainerApps",
    "AsyncContainerAppsCrd",
    "ContainerAppsCrd",
    "AsyncContainerAppsPods",
    "ContainerAppsPods",
    "AsyncContainerAppsGitSource",
    "ContainerAppsGitSource",
    "AsyncContainerAppsGitSourceContainerApps",
    "ContainerAppsGitSourceContainerApps",
    "AsyncContainerAppsGitSourceContainerAppsImageSource",
    "ContainerAppsGitSourceContainerAppsImageSource",
    "AsyncContainerAppsGitSourceHarbors",
    "ContainerAppsGitSourceHarbors",
    "AsyncContainerAppsGitSourceHarborsContainerApps",
    "ContainerAppsGitSourceHarborsContainerApps",
    "AsyncConverters",
    "Converters",
    "AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable",
    "CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable",
    "AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers",
    "CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers",
    "AsyncCreateInvitation",
    "CreateInvitation",
    "AsyncCreateInvitationLink",
    "CreateInvitationLink",
    "AsyncCreateSignupRequest",
    "CreateSignupRequest",
    "AsyncDashboards",
    "Dashboards",
    "AsyncDashboardsVersions",
    "DashboardsVersions",
    "AsyncDataDocks",
    "DataDocks",
    "AsyncDataDocksCatalog",
    "DataDocksCatalog",
    "AsyncDecisions",
    "Decisions",
    "AsyncDeclineInvitation",
    "DeclineInvitation",
    "AsyncDeferredInference",
    "DeferredInference",
    "AsyncDeferredInferenceAsyncFiles",
    "DeferredInferenceAsyncFiles",
    "AsyncDeferredInferenceAsyncJobs",
    "DeferredInferenceAsyncJobs",
    "AsyncDevWorkstations",
    "DevWorkstations",
    "AsyncDevWorkstationsTerminals",
    "DevWorkstationsTerminals",
    "AsyncDevWorkstationsAgentChat",
    "DevWorkstationsAgentChat",
    "AsyncDevWorkstationsAgentChatFiles",
    "DevWorkstationsAgentChatFiles",
    "AsyncDevWorkstationsAgentChatPermissionPolicy",
    "DevWorkstationsAgentChatPermissionPolicy",
    "AsyncDevWorkstationsAgentChatQuestions",
    "DevWorkstationsAgentChatQuestions",
    "AsyncDevWorkstationsAgentChatSessions",
    "DevWorkstationsAgentChatSessions",
    "AsyncDevWorkstationsAgentChatSessionsMessages",
    "DevWorkstationsAgentChatSessionsMessages",
    "AsyncDevWorkstationsAgentChatWorkspaces",
    "DevWorkstationsAgentChatWorkspaces",
    "AsyncDevWorkstationsAi",
    "DevWorkstationsAi",
    "AsyncDevWorkstationsAudit",
    "DevWorkstationsAudit",
    "AsyncDevWorkstationsEgressFlows",
    "DevWorkstationsEgressFlows",
    "AsyncDevWorkstationsFiles",
    "DevWorkstationsFiles",
    "AsyncDevWorkstationsFilesFile",
    "DevWorkstationsFilesFile",
    "AsyncDevWorkstationsForgejo",
    "DevWorkstationsForgejo",
    "AsyncDevWorkstationsGitOps",
    "DevWorkstationsGitOps",
    "AsyncDevWorkstationsMetrics",
    "DevWorkstationsMetrics",
    "AsyncDevWorkstationsPreviewPorts",
    "DevWorkstationsPreviewPorts",
    "AsyncDevWorkstationsPreviewProxy",
    "DevWorkstationsPreviewProxy",
    "AsyncDevWorkstationsRepositories",
    "DevWorkstationsRepositories",
    "AsyncDevWorkstationsScm",
    "DevWorkstationsScm",
    "AsyncDevWorkstationsScmCredential",
    "DevWorkstationsScmCredential",
    "AsyncDevWorkstationsSkillRegistries",
    "DevWorkstationsSkillRegistries",
    "AsyncDevWorkstationsSkillRegistriesSkills",
    "DevWorkstationsSkillRegistriesSkills",
    "AsyncDomainVerifications",
    "DomainVerifications",
    "AsyncEgress",
    "Egress",
    "AsyncEgressLists",
    "EgressLists",
    "AsyncEgressListsItems",
    "EgressListsItems",
    "AsyncEgressReviews",
    "EgressReviews",
    "AsyncFakerCreateSchema",
    "FakerCreateSchema",
    "AsyncFakerCreateTable",
    "FakerCreateTable",
    "AsyncFakerCreateTableStructured",
    "FakerCreateTableStructured",
    "AsyncFakerDeleteSchema",
    "FakerDeleteSchema",
    "AsyncFakerDeleteSchemaPreview",
    "FakerDeleteSchemaPreview",
    "AsyncFakerDeleteTable",
    "FakerDeleteTable",
    "AsyncFakerDeleteTablePreview",
    "FakerDeleteTablePreview",
    "AsyncFakerGetFieldTypes",
    "FakerGetFieldTypes",
    "AsyncFakerGetSchemas",
    "FakerGetSchemas",
    "AsyncFakerGetTable",
    "FakerGetTable",
    "AsyncFakerGetTables",
    "FakerGetTables",
    "AsyncFakerUpdateTable",
    "FakerUpdateTable",
    "AsyncFlinkArtifacts",
    "FlinkArtifacts",
    "AsyncFlinkDeployments",
    "FlinkDeployments",
    "AsyncFlinkJobs",
    "FlinkJobs",
    "AsyncFlinkSavepoints",
    "FlinkSavepoints",
    "AsyncFlinkSql",
    "FlinkSql",
    "AsyncFlinkSqlSessions",
    "FlinkSqlSessions",
    "AsyncForgejoRunners",
    "ForgejoRunners",
    "AsyncGetDataContainer",
    "GetDataContainer",
    "AsyncGetInvitationAccess",
    "GetInvitationAccess",
    "AsyncGetInvitationPreview",
    "GetInvitationPreview",
    "AsyncGetSignupPageCopy",
    "GetSignupPageCopy",
    "AsyncGetSignupPageSettings",
    "GetSignupPageSettings",
    "AsyncGitHubRunners",
    "GitHubRunners",
    "AsyncHandlers",
    "Handlers",
    "AsyncHarbors",
    "Harbors",
    "AsyncHarborsCrd",
    "HarborsCrd",
    "AsyncHelmConversion",
    "HelmConversion",
    "AsyncHelmConversionRepositories",
    "HelmConversionRepositories",
    "AsyncHelmConversionRuns",
    "HelmConversionRuns",
    "AsyncHelmConversionSettings",
    "HelmConversionSettings",
    "AsyncHfKeyValueCaches",
    "HfKeyValueCaches",
    "AsyncHfRabbitMqs",
    "HfRabbitMqs",
    "AsyncIcebergCreateIcebergDataContainer",
    "IcebergCreateIcebergDataContainer",
    "AsyncIcebergCreateSchema",
    "IcebergCreateSchema",
    "AsyncIcebergCreateTable",
    "IcebergCreateTable",
    "AsyncIcebergDeleteSchema",
    "IcebergDeleteSchema",
    "AsyncIcebergDeleteTable",
    "IcebergDeleteTable",
    "AsyncIcebergGetIcebergDataContainer",
    "IcebergGetIcebergDataContainer",
    "AsyncIcebergGetSchemas",
    "IcebergGetSchemas",
    "AsyncIcebergGetTableColumns",
    "IcebergGetTableColumns",
    "AsyncIcebergGetTables",
    "IcebergGetTables",
    "AsyncIcebergHealth",
    "IcebergHealth",
    "AsyncIcebergHealthScanApi",
    "IcebergHealthScanApi",
    "AsyncIcebergOptimize",
    "IcebergOptimize",
    "AsyncIcebergOptimizeRuns",
    "IcebergOptimizeRuns",
    "AsyncIdentityProviders",
    "IdentityProviders",
    "AsyncImageTrust",
    "ImageTrust",
    "AsyncInventory",
    "Inventory",
    "AsyncKafkaAccesses",
    "KafkaAccesses",
    "AsyncKafkaClients",
    "KafkaClients",
    "AsyncKafkaClientsSecret",
    "KafkaClientsSecret",
    "AsyncKafkaConsumerGroups",
    "KafkaConsumerGroups",
    "AsyncKafkaMessages",
    "KafkaMessages",
    "AsyncKafkaReplication",
    "KafkaReplication",
    "AsyncKafkaSchemas",
    "KafkaSchemas",
    "AsyncKafkaSchemasSchemas",
    "KafkaSchemasSchemas",
    "AsyncKafkaSchemasSchemasSubjects",
    "KafkaSchemasSchemasSubjects",
    "AsyncKafkaServices",
    "KafkaServices",
    "AsyncKafkaServicesRebalance",
    "KafkaServicesRebalance",
    "AsyncKafkaTopics",
    "KafkaTopics",
    "AsyncKafkaTopicsLiveTopics",
    "KafkaTopicsLiveTopics",
    "AsyncKafkaTopicsTopics",
    "KafkaTopicsTopics",
    "AsyncListIdentityProviders",
    "ListIdentityProviders",
    "AsyncListInvitations",
    "ListInvitations",
    "AsyncLlmCredits",
    "LlmCredits",
    "AsyncLlmCreditsBudgets",
    "LlmCreditsBudgets",
    "AsyncLlmTokenBudgets",
    "LlmTokenBudgets",
    "AsyncLlmTokenBudgetsBudgets",
    "LlmTokenBudgetsBudgets",
    "AsyncLlmTokenBudgetsBudgetsLimits",
    "LlmTokenBudgetsBudgetsLimits",
    "AsyncLogInvestigations",
    "LogInvestigations",
    "AsyncManagedPostgreSqLs",
    "ManagedPostgreSqLs",
    "AsyncManagedPostgreSqLsHarbors",
    "ManagedPostgreSqLsHarbors",
    "AsyncManagedPostgreSqLsHarborsManagedPostgresqls",
    "ManagedPostgreSqLsHarborsManagedPostgresqls",
    "AsyncManagedPostgreSqLsManagedPostgresqls",
    "ManagedPostgreSqLsManagedPostgresqls",
    "AsyncManagedPostgreSqLsManagedPostgresqlsCrd",
    "ManagedPostgreSqLsManagedPostgresqlsCrd",
    "AsyncManagedPostgreSqLsManagedPostgresqlsExtensions",
    "ManagedPostgreSqLsManagedPostgresqlsExtensions",
    "AsyncManagedPostgreSqlUsers",
    "ManagedPostgreSqlUsers",
    "AsyncManagedPostgresqlBackups",
    "ManagedPostgresqlBackups",
    "AsyncManagedPostgresqlIdentityLogin",
    "ManagedPostgresqlIdentityLogin",
    "AsyncManagedPostgresqlImports",
    "ManagedPostgresqlImports",
    "AsyncManifests",
    "Manifests",
    "AsyncModelCatalog",
    "ModelCatalog",
    "AsyncModelServing",
    "ModelServing",
    "AsyncMonitoring",
    "Monitoring",
    "AsyncMonitoringBifrost",
    "MonitoringBifrost",
    "AsyncMonitoringComputeDocks",
    "MonitoringComputeDocks",
    "AsyncMonitoringContainerApps",
    "MonitoringContainerApps",
    "AsyncMonitoringContainerAppsCustomMetrics",
    "MonitoringContainerAppsCustomMetrics",
    "AsyncMonitoringDataDocks",
    "MonitoringDataDocks",
    "AsyncMonitoringDevWorkstations",
    "MonitoringDevWorkstations",
    "AsyncMonitoringHarbors",
    "MonitoringHarbors",
    "AsyncMonitoringHarborsGithubRunners",
    "MonitoringHarborsGithubRunners",
    "AsyncMonitoringHfKeyValueCaches",
    "MonitoringHfKeyValueCaches",
    "AsyncMonitoringHfRabbitmqs",
    "MonitoringHfRabbitmqs",
    "AsyncMonitoringKafkaServices",
    "MonitoringKafkaServices",
    "AsyncMonitoringManagedPostgresqls",
    "MonitoringManagedPostgresqls",
    "AsyncMonitoringModelServings",
    "MonitoringModelServings",
    "AsyncNetworkMap",
    "NetworkMap",
    "AsyncNetworkMapEdges",
    "NetworkMapEdges",
    "AsyncNextflow",
    "Nextflow",
    "AsyncNextflowRuns",
    "NextflowRuns",
    "AsyncNextflowRunsTasks",
    "NextflowRunsTasks",
    "AsyncOntology",
    "Ontology",
    "AsyncOntologyActionTypes",
    "OntologyActionTypes",
    "AsyncOntologyLinkTypes",
    "OntologyLinkTypes",
    "AsyncOntologyObjectTypes",
    "OntologyObjectTypes",
    "AsyncOntologyObjectTypesInstances",
    "OntologyObjectTypesInstances",
    "AsyncOntologyProperties",
    "OntologyProperties",
    "AsyncOpenData",
    "OpenData",
    "AsyncOrgStorage",
    "OrgStorage",
    "AsyncOrgStorageHarbors",
    "OrgStorageHarbors",
    "AsyncOrgStorageHarborsZones",
    "OrgStorageHarborsZones",
    "AsyncOrganizationFeatures",
    "OrganizationFeatures",
    "AsyncOrganizations",
    "Organizations",
    "AsyncOrgs",
    "Orgs",
    "AsyncOrgsDataDocks",
    "OrgsDataDocks",
    "AsyncPetiteRequete",
    "PetiteRequete",
    "AsyncPipelines",
    "Pipelines",
    "AsyncPipelinesRuns",
    "PipelinesRuns",
    "AsyncPipelinesStatsApi",
    "PipelinesStatsApi",
    "AsyncPlacementGroups",
    "PlacementGroups",
    "AsyncPlacementGroupsDefaults",
    "PlacementGroupsDefaults",
    "AsyncPostgresqlCreatePostgresqlDataContainer",
    "PostgresqlCreatePostgresqlDataContainer",
    "AsyncPostgresqlGetPostgresqlDataContainer",
    "PostgresqlGetPostgresqlDataContainer",
    "AsyncQuotas",
    "Quotas",
    "AsyncRedTeam",
    "RedTeam",
    "AsyncRedTeamFindings",
    "RedTeamFindings",
    "AsyncRedTeamRepositories",
    "RedTeamRepositories",
    "AsyncRedTeamRuns",
    "RedTeamRuns",
    "AsyncRedTeamRunsCoverage",
    "RedTeamRunsCoverage",
    "AsyncRedTeamRunsFindings",
    "RedTeamRunsFindings",
    "AsyncRedTeamSchedules",
    "RedTeamSchedules",
    "AsyncRedTeamSettings",
    "RedTeamSettings",
    "AsyncRedeemInvitation",
    "RedeemInvitation",
    "AsyncRegisterInvitation",
    "RegisterInvitation",
    "AsyncRegistries",
    "Registries",
    "AsyncRegistryProjects",
    "RegistryProjects",
    "AsyncRegistryViews",
    "RegistryViews",
    "AsyncRegistryViewsProjects",
    "RegistryViewsProjects",
    "AsyncRegistryViewsProjectsImages",
    "RegistryViewsProjectsImages",
    "AsyncRegistryViewsProxies",
    "RegistryViewsProxies",
    "AsyncResendInvitation",
    "ResendInvitation",
    "AsyncRevokeInvitation",
    "RevokeInvitation",
    "AsyncS3LongLivedKeys",
    "S3LongLivedKeys",
    "AsyncS3LongLivedKeysS3Keys",
    "S3LongLivedKeysS3Keys",
    "AsyncS3Sessions",
    "S3Sessions",
    "AsyncSapienceResources",
    "SapienceResources",
    "AsyncSecrets",
    "Secrets",
    "AsyncSecurity",
    "Security",
    "AsyncSecuritySettings",
    "SecuritySettings",
    "AsyncSecurityPolicies",
    "SecurityPolicies",
    "AsyncSecurityPoliciesInferenceRules",
    "SecurityPoliciesInferenceRules",
    "AsyncServiceAccounts",
    "ServiceAccounts",
    "AsyncServiceAccountsAttributes",
    "ServiceAccountsAttributes",
    "AsyncServiceAccountsCrd",
    "ServiceAccountsCrd",
    "AsyncServiceLinks",
    "ServiceLinks",
    "AsyncSftp",
    "Sftp",
    "AsyncSharedModels",
    "SharedModels",
    "AsyncStreamConnectors",
    "StreamConnectors",
    "AsyncSuperCatalogExposureHandlers",
    "SuperCatalogExposureHandlers",
    "AsyncSuperCatalogHandlers",
    "SuperCatalogHandlers",
    "AsyncSuperDataAccessHandlers",
    "SuperDataAccessHandlers",
    "AsyncSuperInternetExposureHandlers",
    "SuperInternetExposureHandlers",
    "AsyncSuperOrganizationsListUsers",
    "SuperOrganizationsListUsers",
    "AsyncSuperResourceGroupsHandlers",
    "SuperResourceGroupsHandlers",
    "AsyncSuperSearchHandlers",
    "SuperSearchHandlers",
    "AsyncSupport",
    "Support",
    "AsyncSupportTickets",
    "SupportTickets",
    "AsyncSupportTicketsMessages",
    "SupportTicketsMessages",
    "AsyncTableClassifications",
    "TableClassifications",
    "AsyncTags",
    "Tags",
    "AsyncTerraformRegistry",
    "TerraformRegistry",
    "AsyncTokenUsage",
    "TokenUsage",
    "AsyncTokenUsageTimeseries",
    "TokenUsageTimeseries",
    "AsyncToolServers",
    "ToolServers",
    "AsyncToolServersServers",
    "ToolServersServers",
    "AsyncTrinoConnectors",
    "TrinoConnectors",
    "AsyncUnifiedCatalog",
    "UnifiedCatalog",
    "AsyncUpdateInvitationAccess",
    "UpdateInvitationAccess",
    "AsyncUserAttributes",
    "UserAttributes",
    "AsyncUserPools",
    "UserPools",
    "AsyncUserPoolsClients",
    "UserPoolsClients",
    "AsyncUserPoolsOrganizations",
    "UserPoolsOrganizations",
    "AsyncUserPoolsOrganizationsInvitations",
    "UserPoolsOrganizationsInvitations",
    "AsyncUserPoolsOrganizationsMembers",
    "UserPoolsOrganizationsMembers",
    "AsyncUserPoolsUsers",
    "UserPoolsUsers",
    "AsyncVerifySignupRequest",
    "VerifySignupRequest",
    "AsyncVirtualDesktops",
    "VirtualDesktops",
    "AsyncVirtualDesktopsChannelRules",
    "VirtualDesktopsChannelRules",
    "AsyncVirtualMachineUsers",
    "VirtualMachineUsers",
    "AsyncVirtualMachines",
    "VirtualMachines",
    "AsyncVirtualMachinesDisks",
    "VirtualMachinesDisks",
    "AsyncVolumeBackends",
    "VolumeBackends",
    "AsyncVolumeBackups",
    "VolumeBackups",
    "AsyncVolumes",
    "Volumes",
    "AsyncWorkloadSecurity",
    "WorkloadSecurity",
    "AsyncWorkloadSecurityCvePolicies",
    "WorkloadSecurityCvePolicies",
    "AsyncWorkloadSecurityCvePoliciesRules",
    "WorkloadSecurityCvePoliciesRules",
    "AsyncWorkloadSecuritySettings",
    "WorkloadSecuritySettings",
    "AsyncWorkloadSecurityVulnerabilities",
    "WorkloadSecurityVulnerabilities",
    "AsyncWorkloadSecurityWorkloads",
    "WorkloadSecurityWorkloads",
    "AsyncWorkstationTemplates",
    "WorkstationTemplates",
    "AsyncYggdrasil",
    "Yggdrasil",
    "AsyncYggdrasilApprovalRules",
    "YggdrasilApprovalRules",
    "AsyncYggdrasilAssist",
    "YggdrasilAssist",
    "AsyncYggdrasilBuilds",
    "YggdrasilBuilds",
    "AsyncYggdrasilChanges",
    "YggdrasilChanges",
    "AsyncYggdrasilChangesBuild",
    "YggdrasilChangesBuild",
    "AsyncYggdrasilChangesDescribe",
    "YggdrasilChangesDescribe",
    "AsyncYggdrasilChangesInstructions",
    "YggdrasilChangesInstructions",
    "AsyncYggdrasilChangesPlan",
    "YggdrasilChangesPlan",
    "AsyncYggdrasilChangesProposal",
    "YggdrasilChangesProposal",
    "AsyncYggdrasilDrafts",
    "YggdrasilDrafts",
    "AsyncYggdrasilNodes",
    "YggdrasilNodes",
    "AsyncYggdrasilProducts",
    "YggdrasilProducts",
    "AsyncYggdrasilProductsCode",
    "YggdrasilProductsCode",
    "AsyncYggdrasilProductsDesign",
    "YggdrasilProductsDesign",
    "AsyncYggdrasilProductsEnvironments",
    "YggdrasilProductsEnvironments",
    "AsyncYggdrasilProductsReleases",
    "YggdrasilProductsReleases",
    "AsyncYggdrasilProductsStyle",
    "YggdrasilProductsStyle",
    "AsyncYggdrasilReleases",
    "YggdrasilReleases",
    "AsyncYggdrasilRuns",
    "YggdrasilRuns",
    "AsyncYggdrasilSettings",
    "YggdrasilSettings",
    "AsyncYggdrasilStyle",
    "YggdrasilStyle",
    "AsyncYggdrasilStyleVersions",
    "YggdrasilStyleVersions",
    "AsyncAccessRequestsAccessListInventoryPage",
    "AccessRequestsAccessListInventoryPage",
    "AsyncAccessRequestsAccessDirectChangesListPage",
    "AccessRequestsAccessDirectChangesListPage",
    "AsyncAccessRequestsRequestsListRegisterPage",
    "AccessRequestsRequestsListRegisterPage",
    "AsyncAuditLogsGetAuditLogsHandlerPage",
    "AuditLogsGetAuditLogsHandlerPage",
    "AsyncAuditLogsGetAuditLogHandlerPage",
    "AuditLogsGetAuditLogHandlerPage",
    "AsyncAuditLogsSecurityDecisionsListPage",
    "AuditLogsSecurityDecisionsListPage",
    "AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage",
    "ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage",
    "AsyncFlinkArtifactsListPage",
    "FlinkArtifactsListPage",
    "AsyncFlinkDeploymentsListPage",
    "FlinkDeploymentsListPage",
    "AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage",
    "FlinkSavepointsListFlinkDeploymentSavepointsPage",
    "AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage",
    "IcebergOptimizeListDataContainerOptimizeHistoryPage",
    "AsyncKafkaAccessesListKafkaServiceAccessesPage",
    "KafkaAccessesListKafkaServiceAccessesPage",
    "AsyncKafkaClientsListKafkaServiceClientsPage",
    "KafkaClientsListKafkaServiceClientsPage",
    "AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage",
    "KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage",
    "AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage",
    "KafkaMessagesListKafkaServiceLiveTopicMessagesPage",
    "AsyncKafkaReplicationListPage",
    "KafkaReplicationListPage",
    "AsyncKafkaServicesListPage",
    "KafkaServicesListPage",
    "AsyncKafkaTopicsLiveTopicsListPage",
    "KafkaTopicsLiveTopicsListPage",
    "AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage",
    "LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage",
    "AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage",
    "ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage",
    "AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage",
    "ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage",
    "AsyncModelCatalogRetrievePage",
    "ModelCatalogRetrievePage",
    "AsyncMonitoringBifrostListEventsPage",
    "MonitoringBifrostListEventsPage",
    "AsyncOntologyObjectTypesInstancesListPage",
    "OntologyObjectTypesInstancesListPage",
    "AsyncOntologyObjectTypesInstancesRetrieveLinkPage",
    "OntologyObjectTypesInstancesRetrieveLinkPage",
    "AsyncPetiteRequeteListHarborTinyQueryHistoryPage",
    "PetiteRequeteListHarborTinyQueryHistoryPage",
    "AsyncPetiteRequeteListHarborTinyQueryQueriesPage",
    "PetiteRequeteListHarborTinyQueryQueriesPage",
    "AsyncPipelinesListPage",
    "PipelinesListPage",
    "AsyncSecretsListPage",
    "SecretsListPage",
    "AsyncStreamConnectorsListPage",
    "StreamConnectorsListPage",
    "AsyncTagsListResourcesPage",
    "TagsListResourcesPage",
    "AsyncToolServersServersListCallsPage",
    "ToolServersServersListCallsPage",
    "AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage",
    "VirtualMachineUsersListOrganizationVirtualMachineUsersPage",
    "AsyncVirtualMachinesListPage",
    "VirtualMachinesListPage",
    "AsyncVolumesListPage",
    "VolumesListPage",
]
