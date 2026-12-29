# this file is @generated
"""Hyperfluid API client."""

from __future__ import annotations

import dataclasses
import functools
import os
import typing as t

import httpx

from ..serialization import UNSET, HyperfluidError, Unset
from ._auth import SecurityScheme, TokenProvider
from .common import DEFAULT_MAX_RETRIES, DEFAULT_TIMEOUT, Configuration, Timeout
from .middleware import AsyncMiddleware, SyncMiddleware

# Each resource's module is imported the first time it is used.
if t.TYPE_CHECKING:
    from .accept_invitation import (
        AcceptInvitation,
        AcceptInvitationWithRawResponse,
        AsyncAcceptInvitation,
        AsyncAcceptInvitationWithRawResponse,
    )
    from .access_requests import (
        AccessRequests,
        AccessRequestsWithRawResponse,
        AsyncAccessRequests,
        AsyncAccessRequestsWithRawResponse,
    )
    from .account import (
        Account,
        AccountWithRawResponse,
        AsyncAccount,
        AsyncAccountWithRawResponse,
    )
    from .agent_verdicts import (
        AgentVerdicts,
        AgentVerdictsWithRawResponse,
        AsyncAgentVerdicts,
        AsyncAgentVerdictsWithRawResponse,
    )
    from .ai_agents import (
        AiAgents,
        AiAgentsWithRawResponse,
        AsyncAiAgents,
        AsyncAiAgentsWithRawResponse,
    )
    from .airflow_connections import (
        AirflowConnections,
        AirflowConnectionsWithRawResponse,
        AsyncAirflowConnections,
        AsyncAirflowConnectionsWithRawResponse,
    )
    from .airflows import (
        Airflows,
        AirflowsWithRawResponse,
        AsyncAirflows,
        AsyncAirflowsWithRawResponse,
    )
    from .alert_rule_templates import (
        AlertRuleTemplates,
        AlertRuleTemplatesWithRawResponse,
        AsyncAlertRuleTemplates,
        AsyncAlertRuleTemplatesWithRawResponse,
    )
    from .alert_rules import (
        AlertRules,
        AlertRulesWithRawResponse,
        AsyncAlertRules,
        AsyncAlertRulesWithRawResponse,
    )
    from .alerting_matrix_bots import (
        AlertingMatrixBots,
        AlertingMatrixBotsWithRawResponse,
        AsyncAlertingMatrixBots,
        AsyncAlertingMatrixBotsWithRawResponse,
    )
    from .alerting_settings import (
        AlertingSettings,
        AlertingSettingsWithRawResponse,
        AsyncAlertingSettings,
        AsyncAlertingSettingsWithRawResponse,
    )
    from .api_keys import (
        ApiKeys,
        ApiKeysWithRawResponse,
        AsyncApiKeys,
        AsyncApiKeysWithRawResponse,
    )
    from .app_instances import (
        AppInstances,
        AppInstancesWithRawResponse,
        AsyncAppInstances,
        AsyncAppInstancesWithRawResponse,
    )
    from .app_templates import (
        AppTemplates,
        AppTemplatesWithRawResponse,
        AsyncAppTemplates,
        AsyncAppTemplatesWithRawResponse,
    )
    from .argo_cd import (
        ArgoCd,
        ArgoCdWithRawResponse,
        AsyncArgoCd,
        AsyncArgoCdWithRawResponse,
    )
    from .atlas import (
        AsyncAtlas,
        AsyncAtlasWithRawResponse,
        Atlas,
        AtlasWithRawResponse,
    )
    from .audit_logs import (
        AsyncAuditLogs,
        AsyncAuditLogsWithRawResponse,
        AuditLogs,
        AuditLogsWithRawResponse,
    )
    from .authorization import (
        AsyncAuthorization,
        AsyncAuthorizationWithRawResponse,
        Authorization,
        AuthorizationWithRawResponse,
    )
    from .backup_targets import (
        AsyncBackupTargets,
        AsyncBackupTargetsWithRawResponse,
        BackupTargets,
        BackupTargetsWithRawResponse,
    )
    from .bifrost import (
        AsyncBifrost,
        AsyncBifrostWithRawResponse,
        Bifrost,
        BifrostWithRawResponse,
    )
    from .buckets import (
        AsyncBuckets,
        AsyncBucketsWithRawResponse,
        Buckets,
        BucketsWithRawResponse,
    )
    from .changelogs import (
        AsyncChangelogs,
        AsyncChangelogsWithRawResponse,
        Changelogs,
        ChangelogsWithRawResponse,
    )
    from .check_name_availability import (
        AsyncCheckNameAvailability,
        AsyncCheckNameAvailabilityWithRawResponse,
        CheckNameAvailability,
        CheckNameAvailabilityWithRawResponse,
    )
    from .ci_runners import (
        AsyncCiRunners,
        AsyncCiRunnersWithRawResponse,
        CiRunners,
        CiRunnersWithRawResponse,
    )
    from .cli import (
        AsyncCli,
        AsyncCliWithRawResponse,
        Cli,
        CliWithRawResponse,
    )
    from .code import (
        AsyncCode,
        AsyncCodeWithRawResponse,
        Code,
        CodeWithRawResponse,
    )
    from .compute_docks import (
        AsyncComputeDocks,
        AsyncComputeDocksWithRawResponse,
        ComputeDocks,
        ComputeDocksWithRawResponse,
    )
    from .console_config import (
        AsyncConsoleConfig,
        AsyncConsoleConfigWithRawResponse,
        ConsoleConfig,
        ConsoleConfigWithRawResponse,
    )
    from .container_apps import (
        AsyncContainerApps,
        AsyncContainerAppsWithRawResponse,
        ContainerApps,
        ContainerAppsWithRawResponse,
    )
    from .container_apps_git_source import (
        AsyncContainerAppsGitSource,
        AsyncContainerAppsGitSourceWithRawResponse,
        ContainerAppsGitSource,
        ContainerAppsGitSourceWithRawResponse,
    )
    from .converters import (
        AsyncConverters,
        AsyncConvertersWithRawResponse,
        Converters,
        ConvertersWithRawResponse,
    )
    from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
        AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse,
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse,
    )
    from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
        AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse,
    )
    from .create_invitation import (
        AsyncCreateInvitation,
        AsyncCreateInvitationWithRawResponse,
        CreateInvitation,
        CreateInvitationWithRawResponse,
    )
    from .create_invitation_link import (
        AsyncCreateInvitationLink,
        AsyncCreateInvitationLinkWithRawResponse,
        CreateInvitationLink,
        CreateInvitationLinkWithRawResponse,
    )
    from .create_signup_request import (
        AsyncCreateSignupRequest,
        AsyncCreateSignupRequestWithRawResponse,
        CreateSignupRequest,
        CreateSignupRequestWithRawResponse,
    )
    from .dashboards import (
        AsyncDashboards,
        AsyncDashboardsWithRawResponse,
        Dashboards,
        DashboardsWithRawResponse,
    )
    from .data_docks import (
        AsyncDataDocks,
        AsyncDataDocksWithRawResponse,
        DataDocks,
        DataDocksWithRawResponse,
    )
    from .decisions import (
        AsyncDecisions,
        AsyncDecisionsWithRawResponse,
        Decisions,
        DecisionsWithRawResponse,
    )
    from .decline_invitation import (
        AsyncDeclineInvitation,
        AsyncDeclineInvitationWithRawResponse,
        DeclineInvitation,
        DeclineInvitationWithRawResponse,
    )
    from .deferred_inference import (
        AsyncDeferredInference,
        AsyncDeferredInferenceWithRawResponse,
        DeferredInference,
        DeferredInferenceWithRawResponse,
    )
    from .dev_workstations import (
        AsyncDevWorkstations,
        AsyncDevWorkstationsWithRawResponse,
        DevWorkstations,
        DevWorkstationsWithRawResponse,
    )
    from .dev_workstations_agent_chat import (
        AsyncDevWorkstationsAgentChat,
        AsyncDevWorkstationsAgentChatWithRawResponse,
        DevWorkstationsAgentChat,
        DevWorkstationsAgentChatWithRawResponse,
    )
    from .dev_workstations_ai import (
        AsyncDevWorkstationsAi,
        AsyncDevWorkstationsAiWithRawResponse,
        DevWorkstationsAi,
        DevWorkstationsAiWithRawResponse,
    )
    from .dev_workstations_audit import (
        AsyncDevWorkstationsAudit,
        AsyncDevWorkstationsAuditWithRawResponse,
        DevWorkstationsAudit,
        DevWorkstationsAuditWithRawResponse,
    )
    from .dev_workstations_egress_flows import (
        AsyncDevWorkstationsEgressFlows,
        AsyncDevWorkstationsEgressFlowsWithRawResponse,
        DevWorkstationsEgressFlows,
        DevWorkstationsEgressFlowsWithRawResponse,
    )
    from .dev_workstations_files import (
        AsyncDevWorkstationsFiles,
        AsyncDevWorkstationsFilesWithRawResponse,
        DevWorkstationsFiles,
        DevWorkstationsFilesWithRawResponse,
    )
    from .dev_workstations_forgejo import (
        AsyncDevWorkstationsForgejo,
        AsyncDevWorkstationsForgejoWithRawResponse,
        DevWorkstationsForgejo,
        DevWorkstationsForgejoWithRawResponse,
    )
    from .dev_workstations_git_ops import (
        AsyncDevWorkstationsGitOps,
        AsyncDevWorkstationsGitOpsWithRawResponse,
        DevWorkstationsGitOps,
        DevWorkstationsGitOpsWithRawResponse,
    )
    from .dev_workstations_metrics import (
        AsyncDevWorkstationsMetrics,
        AsyncDevWorkstationsMetricsWithRawResponse,
        DevWorkstationsMetrics,
        DevWorkstationsMetricsWithRawResponse,
    )
    from .dev_workstations_preview_ports import (
        AsyncDevWorkstationsPreviewPorts,
        AsyncDevWorkstationsPreviewPortsWithRawResponse,
        DevWorkstationsPreviewPorts,
        DevWorkstationsPreviewPortsWithRawResponse,
    )
    from .dev_workstations_preview_proxy import (
        AsyncDevWorkstationsPreviewProxy,
        AsyncDevWorkstationsPreviewProxyWithRawResponse,
        DevWorkstationsPreviewProxy,
        DevWorkstationsPreviewProxyWithRawResponse,
    )
    from .dev_workstations_repositories import (
        AsyncDevWorkstationsRepositories,
        AsyncDevWorkstationsRepositoriesWithRawResponse,
        DevWorkstationsRepositories,
        DevWorkstationsRepositoriesWithRawResponse,
    )
    from .dev_workstations_scm import (
        AsyncDevWorkstationsScm,
        AsyncDevWorkstationsScmWithRawResponse,
        DevWorkstationsScm,
        DevWorkstationsScmWithRawResponse,
    )
    from .dev_workstations_scm_credential import (
        AsyncDevWorkstationsScmCredential,
        AsyncDevWorkstationsScmCredentialWithRawResponse,
        DevWorkstationsScmCredential,
        DevWorkstationsScmCredentialWithRawResponse,
    )
    from .dev_workstations_skill_registries import (
        AsyncDevWorkstationsSkillRegistries,
        AsyncDevWorkstationsSkillRegistriesWithRawResponse,
        DevWorkstationsSkillRegistries,
        DevWorkstationsSkillRegistriesWithRawResponse,
    )
    from .domain_verifications import (
        AsyncDomainVerifications,
        AsyncDomainVerificationsWithRawResponse,
        DomainVerifications,
        DomainVerificationsWithRawResponse,
    )
    from .egress import (
        AsyncEgress,
        AsyncEgressWithRawResponse,
        Egress,
        EgressWithRawResponse,
    )
    from .faker_create_schema import (
        AsyncFakerCreateSchema,
        AsyncFakerCreateSchemaWithRawResponse,
        FakerCreateSchema,
        FakerCreateSchemaWithRawResponse,
    )
    from .faker_create_table import (
        AsyncFakerCreateTable,
        AsyncFakerCreateTableWithRawResponse,
        FakerCreateTable,
        FakerCreateTableWithRawResponse,
    )
    from .faker_create_table_structured import (
        AsyncFakerCreateTableStructured,
        AsyncFakerCreateTableStructuredWithRawResponse,
        FakerCreateTableStructured,
        FakerCreateTableStructuredWithRawResponse,
    )
    from .faker_delete_schema import (
        AsyncFakerDeleteSchema,
        AsyncFakerDeleteSchemaWithRawResponse,
        FakerDeleteSchema,
        FakerDeleteSchemaWithRawResponse,
    )
    from .faker_delete_schema_preview import (
        AsyncFakerDeleteSchemaPreview,
        AsyncFakerDeleteSchemaPreviewWithRawResponse,
        FakerDeleteSchemaPreview,
        FakerDeleteSchemaPreviewWithRawResponse,
    )
    from .faker_delete_table import (
        AsyncFakerDeleteTable,
        AsyncFakerDeleteTableWithRawResponse,
        FakerDeleteTable,
        FakerDeleteTableWithRawResponse,
    )
    from .faker_delete_table_preview import (
        AsyncFakerDeleteTablePreview,
        AsyncFakerDeleteTablePreviewWithRawResponse,
        FakerDeleteTablePreview,
        FakerDeleteTablePreviewWithRawResponse,
    )
    from .faker_get_field_types import (
        AsyncFakerGetFieldTypes,
        AsyncFakerGetFieldTypesWithRawResponse,
        FakerGetFieldTypes,
        FakerGetFieldTypesWithRawResponse,
    )
    from .faker_get_schemas import (
        AsyncFakerGetSchemas,
        AsyncFakerGetSchemasWithRawResponse,
        FakerGetSchemas,
        FakerGetSchemasWithRawResponse,
    )
    from .faker_get_table import (
        AsyncFakerGetTable,
        AsyncFakerGetTableWithRawResponse,
        FakerGetTable,
        FakerGetTableWithRawResponse,
    )
    from .faker_get_tables import (
        AsyncFakerGetTables,
        AsyncFakerGetTablesWithRawResponse,
        FakerGetTables,
        FakerGetTablesWithRawResponse,
    )
    from .faker_update_table import (
        AsyncFakerUpdateTable,
        AsyncFakerUpdateTableWithRawResponse,
        FakerUpdateTable,
        FakerUpdateTableWithRawResponse,
    )
    from .flink_artifacts import (
        AsyncFlinkArtifacts,
        AsyncFlinkArtifactsWithRawResponse,
        FlinkArtifacts,
        FlinkArtifactsWithRawResponse,
    )
    from .flink_deployments import (
        AsyncFlinkDeployments,
        AsyncFlinkDeploymentsWithRawResponse,
        FlinkDeployments,
        FlinkDeploymentsWithRawResponse,
    )
    from .flink_jobs import (
        AsyncFlinkJobs,
        AsyncFlinkJobsWithRawResponse,
        FlinkJobs,
        FlinkJobsWithRawResponse,
    )
    from .flink_savepoints import (
        AsyncFlinkSavepoints,
        AsyncFlinkSavepointsWithRawResponse,
        FlinkSavepoints,
        FlinkSavepointsWithRawResponse,
    )
    from .flink_sql import (
        AsyncFlinkSql,
        AsyncFlinkSqlWithRawResponse,
        FlinkSql,
        FlinkSqlWithRawResponse,
    )
    from .forgejo_runners import (
        AsyncForgejoRunners,
        AsyncForgejoRunnersWithRawResponse,
        ForgejoRunners,
        ForgejoRunnersWithRawResponse,
    )
    from .get_data_container import (
        AsyncGetDataContainer,
        AsyncGetDataContainerWithRawResponse,
        GetDataContainer,
        GetDataContainerWithRawResponse,
    )
    from .get_invitation_access import (
        AsyncGetInvitationAccess,
        AsyncGetInvitationAccessWithRawResponse,
        GetInvitationAccess,
        GetInvitationAccessWithRawResponse,
    )
    from .get_invitation_preview import (
        AsyncGetInvitationPreview,
        AsyncGetInvitationPreviewWithRawResponse,
        GetInvitationPreview,
        GetInvitationPreviewWithRawResponse,
    )
    from .get_signup_page_copy import (
        AsyncGetSignupPageCopy,
        AsyncGetSignupPageCopyWithRawResponse,
        GetSignupPageCopy,
        GetSignupPageCopyWithRawResponse,
    )
    from .get_signup_page_settings import (
        AsyncGetSignupPageSettings,
        AsyncGetSignupPageSettingsWithRawResponse,
        GetSignupPageSettings,
        GetSignupPageSettingsWithRawResponse,
    )
    from .git_hub_runners import (
        AsyncGitHubRunners,
        AsyncGitHubRunnersWithRawResponse,
        GitHubRunners,
        GitHubRunnersWithRawResponse,
    )
    from .handlers import (
        AsyncHandlers,
        AsyncHandlersWithRawResponse,
        Handlers,
        HandlersWithRawResponse,
    )
    from .harbors import (
        AsyncHarbors,
        AsyncHarborsWithRawResponse,
        Harbors,
        HarborsWithRawResponse,
    )
    from .helm_conversion import (
        AsyncHelmConversion,
        AsyncHelmConversionWithRawResponse,
        HelmConversion,
        HelmConversionWithRawResponse,
    )
    from .hf_key_value_caches import (
        AsyncHfKeyValueCaches,
        AsyncHfKeyValueCachesWithRawResponse,
        HfKeyValueCaches,
        HfKeyValueCachesWithRawResponse,
    )
    from .hf_rabbit_mqs import (
        AsyncHfRabbitMqs,
        AsyncHfRabbitMqsWithRawResponse,
        HfRabbitMqs,
        HfRabbitMqsWithRawResponse,
    )
    from .iceberg_create_iceberg_data_container import (
        AsyncIcebergCreateIcebergDataContainer,
        AsyncIcebergCreateIcebergDataContainerWithRawResponse,
        IcebergCreateIcebergDataContainer,
        IcebergCreateIcebergDataContainerWithRawResponse,
    )
    from .iceberg_create_schema import (
        AsyncIcebergCreateSchema,
        AsyncIcebergCreateSchemaWithRawResponse,
        IcebergCreateSchema,
        IcebergCreateSchemaWithRawResponse,
    )
    from .iceberg_create_table import (
        AsyncIcebergCreateTable,
        AsyncIcebergCreateTableWithRawResponse,
        IcebergCreateTable,
        IcebergCreateTableWithRawResponse,
    )
    from .iceberg_delete_schema import (
        AsyncIcebergDeleteSchema,
        AsyncIcebergDeleteSchemaWithRawResponse,
        IcebergDeleteSchema,
        IcebergDeleteSchemaWithRawResponse,
    )
    from .iceberg_delete_table import (
        AsyncIcebergDeleteTable,
        AsyncIcebergDeleteTableWithRawResponse,
        IcebergDeleteTable,
        IcebergDeleteTableWithRawResponse,
    )
    from .iceberg_get_iceberg_data_container import (
        AsyncIcebergGetIcebergDataContainer,
        AsyncIcebergGetIcebergDataContainerWithRawResponse,
        IcebergGetIcebergDataContainer,
        IcebergGetIcebergDataContainerWithRawResponse,
    )
    from .iceberg_get_schemas import (
        AsyncIcebergGetSchemas,
        AsyncIcebergGetSchemasWithRawResponse,
        IcebergGetSchemas,
        IcebergGetSchemasWithRawResponse,
    )
    from .iceberg_get_table_columns import (
        AsyncIcebergGetTableColumns,
        AsyncIcebergGetTableColumnsWithRawResponse,
        IcebergGetTableColumns,
        IcebergGetTableColumnsWithRawResponse,
    )
    from .iceberg_get_tables import (
        AsyncIcebergGetTables,
        AsyncIcebergGetTablesWithRawResponse,
        IcebergGetTables,
        IcebergGetTablesWithRawResponse,
    )
    from .iceberg_health import (
        AsyncIcebergHealth,
        AsyncIcebergHealthWithRawResponse,
        IcebergHealth,
        IcebergHealthWithRawResponse,
    )
    from .iceberg_optimize import (
        AsyncIcebergOptimize,
        AsyncIcebergOptimizeWithRawResponse,
        IcebergOptimize,
        IcebergOptimizeWithRawResponse,
    )
    from .identity_providers import (
        AsyncIdentityProviders,
        AsyncIdentityProvidersWithRawResponse,
        IdentityProviders,
        IdentityProvidersWithRawResponse,
    )
    from .image_trust import (
        AsyncImageTrust,
        AsyncImageTrustWithRawResponse,
        ImageTrust,
        ImageTrustWithRawResponse,
    )
    from .inventory import (
        AsyncInventory,
        AsyncInventoryWithRawResponse,
        Inventory,
        InventoryWithRawResponse,
    )
    from .kafka_accesses import (
        AsyncKafkaAccesses,
        AsyncKafkaAccessesWithRawResponse,
        KafkaAccesses,
        KafkaAccessesWithRawResponse,
    )
    from .kafka_clients import (
        AsyncKafkaClients,
        AsyncKafkaClientsWithRawResponse,
        KafkaClients,
        KafkaClientsWithRawResponse,
    )
    from .kafka_consumer_groups import (
        AsyncKafkaConsumerGroups,
        AsyncKafkaConsumerGroupsWithRawResponse,
        KafkaConsumerGroups,
        KafkaConsumerGroupsWithRawResponse,
    )
    from .kafka_messages import (
        AsyncKafkaMessages,
        AsyncKafkaMessagesWithRawResponse,
        KafkaMessages,
        KafkaMessagesWithRawResponse,
    )
    from .kafka_replication import (
        AsyncKafkaReplication,
        AsyncKafkaReplicationWithRawResponse,
        KafkaReplication,
        KafkaReplicationWithRawResponse,
    )
    from .kafka_schemas import (
        AsyncKafkaSchemas,
        AsyncKafkaSchemasWithRawResponse,
        KafkaSchemas,
        KafkaSchemasWithRawResponse,
    )
    from .kafka_services import (
        AsyncKafkaServices,
        AsyncKafkaServicesWithRawResponse,
        KafkaServices,
        KafkaServicesWithRawResponse,
    )
    from .kafka_topics import (
        AsyncKafkaTopics,
        AsyncKafkaTopicsWithRawResponse,
        KafkaTopics,
        KafkaTopicsWithRawResponse,
    )
    from .list_identity_providers import (
        AsyncListIdentityProviders,
        AsyncListIdentityProvidersWithRawResponse,
        ListIdentityProviders,
        ListIdentityProvidersWithRawResponse,
    )
    from .list_invitations import (
        AsyncListInvitations,
        AsyncListInvitationsWithRawResponse,
        ListInvitations,
        ListInvitationsWithRawResponse,
    )
    from .llm_credits import (
        AsyncLlmCredits,
        AsyncLlmCreditsWithRawResponse,
        LlmCredits,
        LlmCreditsWithRawResponse,
    )
    from .llm_token_budgets import (
        AsyncLlmTokenBudgets,
        AsyncLlmTokenBudgetsWithRawResponse,
        LlmTokenBudgets,
        LlmTokenBudgetsWithRawResponse,
    )
    from .log_investigations import (
        AsyncLogInvestigations,
        AsyncLogInvestigationsWithRawResponse,
        LogInvestigations,
        LogInvestigationsWithRawResponse,
    )
    from .managed_postgre_sq_ls import (
        AsyncManagedPostgreSqLs,
        AsyncManagedPostgreSqLsWithRawResponse,
        ManagedPostgreSqLs,
        ManagedPostgreSqLsWithRawResponse,
    )
    from .managed_postgre_sql_users import (
        AsyncManagedPostgreSqlUsers,
        AsyncManagedPostgreSqlUsersWithRawResponse,
        ManagedPostgreSqlUsers,
        ManagedPostgreSqlUsersWithRawResponse,
    )
    from .managed_postgresql_backups import (
        AsyncManagedPostgresqlBackups,
        AsyncManagedPostgresqlBackupsWithRawResponse,
        ManagedPostgresqlBackups,
        ManagedPostgresqlBackupsWithRawResponse,
    )
    from .managed_postgresql_identity_login import (
        AsyncManagedPostgresqlIdentityLogin,
        AsyncManagedPostgresqlIdentityLoginWithRawResponse,
        ManagedPostgresqlIdentityLogin,
        ManagedPostgresqlIdentityLoginWithRawResponse,
    )
    from .managed_postgresql_imports import (
        AsyncManagedPostgresqlImports,
        AsyncManagedPostgresqlImportsWithRawResponse,
        ManagedPostgresqlImports,
        ManagedPostgresqlImportsWithRawResponse,
    )
    from .manifests import (
        AsyncManifests,
        AsyncManifestsWithRawResponse,
        Manifests,
        ManifestsWithRawResponse,
    )
    from .model_catalog import (
        AsyncModelCatalog,
        AsyncModelCatalogWithRawResponse,
        ModelCatalog,
        ModelCatalogWithRawResponse,
    )
    from .model_serving import (
        AsyncModelServing,
        AsyncModelServingWithRawResponse,
        ModelServing,
        ModelServingWithRawResponse,
    )
    from .monitoring import (
        AsyncMonitoring,
        AsyncMonitoringWithRawResponse,
        Monitoring,
        MonitoringWithRawResponse,
    )
    from .network_map import (
        AsyncNetworkMap,
        AsyncNetworkMapWithRawResponse,
        NetworkMap,
        NetworkMapWithRawResponse,
    )
    from .nextflow import (
        AsyncNextflow,
        AsyncNextflowWithRawResponse,
        Nextflow,
        NextflowWithRawResponse,
    )
    from .ontology import (
        AsyncOntology,
        AsyncOntologyWithRawResponse,
        Ontology,
        OntologyWithRawResponse,
    )
    from .open_data import (
        AsyncOpenData,
        AsyncOpenDataWithRawResponse,
        OpenData,
        OpenDataWithRawResponse,
    )
    from .org_storage import (
        AsyncOrgStorage,
        AsyncOrgStorageWithRawResponse,
        OrgStorage,
        OrgStorageWithRawResponse,
    )
    from .organization_features import (
        AsyncOrganizationFeatures,
        AsyncOrganizationFeaturesWithRawResponse,
        OrganizationFeatures,
        OrganizationFeaturesWithRawResponse,
    )
    from .organizations import (
        AsyncOrganizations,
        AsyncOrganizationsWithRawResponse,
        Organizations,
        OrganizationsWithRawResponse,
    )
    from .orgs import (
        AsyncOrgs,
        AsyncOrgsWithRawResponse,
        Orgs,
        OrgsWithRawResponse,
    )
    from .petite_requete import (
        AsyncPetiteRequete,
        AsyncPetiteRequeteWithRawResponse,
        PetiteRequete,
        PetiteRequeteWithRawResponse,
    )
    from .pipelines import (
        AsyncPipelines,
        AsyncPipelinesWithRawResponse,
        Pipelines,
        PipelinesWithRawResponse,
    )
    from .placement_groups import (
        AsyncPlacementGroups,
        AsyncPlacementGroupsWithRawResponse,
        PlacementGroups,
        PlacementGroupsWithRawResponse,
    )
    from .postgresql_create_postgresql_data_container import (
        AsyncPostgresqlCreatePostgresqlDataContainer,
        AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse,
        PostgresqlCreatePostgresqlDataContainer,
        PostgresqlCreatePostgresqlDataContainerWithRawResponse,
    )
    from .postgresql_get_postgresql_data_container import (
        AsyncPostgresqlGetPostgresqlDataContainer,
        AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse,
        PostgresqlGetPostgresqlDataContainer,
        PostgresqlGetPostgresqlDataContainerWithRawResponse,
    )
    from .quotas import (
        AsyncQuotas,
        AsyncQuotasWithRawResponse,
        Quotas,
        QuotasWithRawResponse,
    )
    from .red_team import (
        AsyncRedTeam,
        AsyncRedTeamWithRawResponse,
        RedTeam,
        RedTeamWithRawResponse,
    )
    from .redeem_invitation import (
        AsyncRedeemInvitation,
        AsyncRedeemInvitationWithRawResponse,
        RedeemInvitation,
        RedeemInvitationWithRawResponse,
    )
    from .register_invitation import (
        AsyncRegisterInvitation,
        AsyncRegisterInvitationWithRawResponse,
        RegisterInvitation,
        RegisterInvitationWithRawResponse,
    )
    from .registries import (
        AsyncRegistries,
        AsyncRegistriesWithRawResponse,
        Registries,
        RegistriesWithRawResponse,
    )
    from .registry_projects import (
        AsyncRegistryProjects,
        AsyncRegistryProjectsWithRawResponse,
        RegistryProjects,
        RegistryProjectsWithRawResponse,
    )
    from .registry_views import (
        AsyncRegistryViews,
        AsyncRegistryViewsWithRawResponse,
        RegistryViews,
        RegistryViewsWithRawResponse,
    )
    from .resend_invitation import (
        AsyncResendInvitation,
        AsyncResendInvitationWithRawResponse,
        ResendInvitation,
        ResendInvitationWithRawResponse,
    )
    from .revoke_invitation import (
        AsyncRevokeInvitation,
        AsyncRevokeInvitationWithRawResponse,
        RevokeInvitation,
        RevokeInvitationWithRawResponse,
    )
    from .s3_long_lived_keys import (
        AsyncS3LongLivedKeys,
        AsyncS3LongLivedKeysWithRawResponse,
        S3LongLivedKeys,
        S3LongLivedKeysWithRawResponse,
    )
    from .s3_sessions import (
        AsyncS3Sessions,
        AsyncS3SessionsWithRawResponse,
        S3Sessions,
        S3SessionsWithRawResponse,
    )
    from .sapience_resources import (
        AsyncSapienceResources,
        AsyncSapienceResourcesWithRawResponse,
        SapienceResources,
        SapienceResourcesWithRawResponse,
    )
    from .secrets import (
        AsyncSecrets,
        AsyncSecretsWithRawResponse,
        Secrets,
        SecretsWithRawResponse,
    )
    from .security import (
        AsyncSecurity,
        AsyncSecurityWithRawResponse,
        Security,
        SecurityWithRawResponse,
    )
    from .security_policies import (
        AsyncSecurityPolicies,
        AsyncSecurityPoliciesWithRawResponse,
        SecurityPolicies,
        SecurityPoliciesWithRawResponse,
    )
    from .service_accounts import (
        AsyncServiceAccounts,
        AsyncServiceAccountsWithRawResponse,
        ServiceAccounts,
        ServiceAccountsWithRawResponse,
    )
    from .service_links import (
        AsyncServiceLinks,
        AsyncServiceLinksWithRawResponse,
        ServiceLinks,
        ServiceLinksWithRawResponse,
    )
    from .sftp import (
        AsyncSftp,
        AsyncSftpWithRawResponse,
        Sftp,
        SftpWithRawResponse,
    )
    from .shared_models import (
        AsyncSharedModels,
        AsyncSharedModelsWithRawResponse,
        SharedModels,
        SharedModelsWithRawResponse,
    )
    from .stream_connectors import (
        AsyncStreamConnectors,
        AsyncStreamConnectorsWithRawResponse,
        StreamConnectors,
        StreamConnectorsWithRawResponse,
    )
    from .super_catalog_exposure_handlers import (
        AsyncSuperCatalogExposureHandlers,
        AsyncSuperCatalogExposureHandlersWithRawResponse,
        SuperCatalogExposureHandlers,
        SuperCatalogExposureHandlersWithRawResponse,
    )
    from .super_catalog_handlers import (
        AsyncSuperCatalogHandlers,
        AsyncSuperCatalogHandlersWithRawResponse,
        SuperCatalogHandlers,
        SuperCatalogHandlersWithRawResponse,
    )
    from .super_data_access_handlers import (
        AsyncSuperDataAccessHandlers,
        AsyncSuperDataAccessHandlersWithRawResponse,
        SuperDataAccessHandlers,
        SuperDataAccessHandlersWithRawResponse,
    )
    from .super_internet_exposure_handlers import (
        AsyncSuperInternetExposureHandlers,
        AsyncSuperInternetExposureHandlersWithRawResponse,
        SuperInternetExposureHandlers,
        SuperInternetExposureHandlersWithRawResponse,
    )
    from .super_organizations_list_users import (
        AsyncSuperOrganizationsListUsers,
        AsyncSuperOrganizationsListUsersWithRawResponse,
        SuperOrganizationsListUsers,
        SuperOrganizationsListUsersWithRawResponse,
    )
    from .super_resource_groups_handlers import (
        AsyncSuperResourceGroupsHandlers,
        AsyncSuperResourceGroupsHandlersWithRawResponse,
        SuperResourceGroupsHandlers,
        SuperResourceGroupsHandlersWithRawResponse,
    )
    from .super_search_handlers import (
        AsyncSuperSearchHandlers,
        AsyncSuperSearchHandlersWithRawResponse,
        SuperSearchHandlers,
        SuperSearchHandlersWithRawResponse,
    )
    from .support import (
        AsyncSupport,
        AsyncSupportWithRawResponse,
        Support,
        SupportWithRawResponse,
    )
    from .table_classifications import (
        AsyncTableClassifications,
        AsyncTableClassificationsWithRawResponse,
        TableClassifications,
        TableClassificationsWithRawResponse,
    )
    from .tags import (
        AsyncTags,
        AsyncTagsWithRawResponse,
        Tags,
        TagsWithRawResponse,
    )
    from .terraform_registry import (
        AsyncTerraformRegistry,
        AsyncTerraformRegistryWithRawResponse,
        TerraformRegistry,
        TerraformRegistryWithRawResponse,
    )
    from .token_usage import (
        AsyncTokenUsage,
        AsyncTokenUsageWithRawResponse,
        TokenUsage,
        TokenUsageWithRawResponse,
    )
    from .tool_servers import (
        AsyncToolServers,
        AsyncToolServersWithRawResponse,
        ToolServers,
        ToolServersWithRawResponse,
    )
    from .trino_connectors import (
        AsyncTrinoConnectors,
        AsyncTrinoConnectorsWithRawResponse,
        TrinoConnectors,
        TrinoConnectorsWithRawResponse,
    )
    from .unified_catalog import (
        AsyncUnifiedCatalog,
        AsyncUnifiedCatalogWithRawResponse,
        UnifiedCatalog,
        UnifiedCatalogWithRawResponse,
    )
    from .update_invitation_access import (
        AsyncUpdateInvitationAccess,
        AsyncUpdateInvitationAccessWithRawResponse,
        UpdateInvitationAccess,
        UpdateInvitationAccessWithRawResponse,
    )
    from .user_attributes import (
        AsyncUserAttributes,
        AsyncUserAttributesWithRawResponse,
        UserAttributes,
        UserAttributesWithRawResponse,
    )
    from .user_pools import (
        AsyncUserPools,
        AsyncUserPoolsWithRawResponse,
        UserPools,
        UserPoolsWithRawResponse,
    )
    from .verify_signup_request import (
        AsyncVerifySignupRequest,
        AsyncVerifySignupRequestWithRawResponse,
        VerifySignupRequest,
        VerifySignupRequestWithRawResponse,
    )
    from .virtual_desktops import (
        AsyncVirtualDesktops,
        AsyncVirtualDesktopsWithRawResponse,
        VirtualDesktops,
        VirtualDesktopsWithRawResponse,
    )
    from .virtual_machine_users import (
        AsyncVirtualMachineUsers,
        AsyncVirtualMachineUsersWithRawResponse,
        VirtualMachineUsers,
        VirtualMachineUsersWithRawResponse,
    )
    from .virtual_machines import (
        AsyncVirtualMachines,
        AsyncVirtualMachinesWithRawResponse,
        VirtualMachines,
        VirtualMachinesWithRawResponse,
    )
    from .volume_backends import (
        AsyncVolumeBackends,
        AsyncVolumeBackendsWithRawResponse,
        VolumeBackends,
        VolumeBackendsWithRawResponse,
    )
    from .volume_backups import (
        AsyncVolumeBackups,
        AsyncVolumeBackupsWithRawResponse,
        VolumeBackups,
        VolumeBackupsWithRawResponse,
    )
    from .volumes import (
        AsyncVolumes,
        AsyncVolumesWithRawResponse,
        Volumes,
        VolumesWithRawResponse,
    )
    from .workload_security import (
        AsyncWorkloadSecurity,
        AsyncWorkloadSecurityWithRawResponse,
        WorkloadSecurity,
        WorkloadSecurityWithRawResponse,
    )
    from .workstation_templates import (
        AsyncWorkstationTemplates,
        AsyncWorkstationTemplatesWithRawResponse,
        WorkstationTemplates,
        WorkstationTemplatesWithRawResponse,
    )
    from .yggdrasil import (
        AsyncYggdrasil,
        AsyncYggdrasilWithRawResponse,
        Yggdrasil,
        YggdrasilWithRawResponse,
    )

__all__ = [
    "AsyncHyperfluid",
    "AsyncHyperfluidWithRawResponse",
    "Hyperfluid",
    "HyperfluidWithRawResponse",
]


SECURITY_SCHEMES: dict[str, SecurityScheme] = {
    "bearer": SecurityScheme("bearer"),
}


def _configuration(
    *,
    api_key: str | None,
    base_url: str | httpx.URL | None,
    timeout: Timeout | Unset,
    max_retries: int | None,
    default_headers: t.Mapping[str, str] | None,
    token_provider: TokenProvider | None,
) -> Configuration:
    """The configuration of a client: its arguments, else the environment."""
    base_url = base_url or os.environ.get("HYPERFLUID_BASE_URL")
    if not base_url:
        raise HyperfluidError(
            "pass base_url to the client or set the HYPERFLUID_BASE_URL environment variable"
        )
    return Configuration(
        base_path=str(base_url).rstrip("/"),
        bearer_access_token=api_key
        if api_key is not None
        else os.environ.get("HYPERFLUID_API_KEY"),
        token_provider=token_provider,
        security_schemes=SECURITY_SCHEMES,
        security=[["bearer"]],
        timeout=DEFAULT_TIMEOUT if isinstance(timeout, Unset) else timeout,
        max_retries=DEFAULT_MAX_RETRIES if max_retries is None else max_retries,
        default_headers=dict(default_headers or {}),
    )


class Hyperfluid:
    """Hyperfluid API client.

    Credentials and the base URL default to the ``HYPERFLUID_API_KEY`` and
    ``HYPERFLUID_BASE_URL`` environment variables.

    Example
    -------
    ::

        from hyperfluid import Hyperfluid

        client = Hyperfluid(api_key="your-api-key")
        # Access the generated resources through client.
    """

    _cfg: Configuration
    _httpx_client: httpx.Client
    _owns_httpx_client: bool

    def __init__(
        self,
        *,
        api_key: str | None = None,
        base_url: str | httpx.URL | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
        default_headers: t.Mapping[str, str] | None = None,
        http_client: httpx.Client | None = None,
        token_provider: TokenProvider | None = None,
        middleware: t.Sequence[SyncMiddleware] | None = None,
    ) -> None:
        """Creates a client.

        :param api_key: The token of the API, read from ``HYPERFLUID_API_KEY`` when ``None``.
        :param base_url: Defaults to ``HYPERFLUID_BASE_URL``; one of them is required.
        :param timeout: Of each attempt, in seconds (60 by default); ``None`` waits.
        :param max_retries: Retries of a failed idempotent request (2 by default).
        :param default_headers: Sent with every request.
        :param http_client: The ``httpx`` client to send requests with, left open by :meth:`close`.
        :param token_provider: Called before each request for a fresh bearer token,
            such as an OAuth2 access token; it wins over ``api_key``.
        :param middleware: Wraps every HTTP attempt: caching, logging, signing.
        """
        self._cfg = _configuration(
            api_key=api_key,
            base_url=base_url,
            timeout=timeout,
            max_retries=max_retries,
            default_headers=default_headers,
            token_provider=token_provider,
        )
        self._cfg.middleware = list(middleware or ())
        self._owns_httpx_client = http_client is None
        self._httpx_client = (
            http_client
            if http_client is not None
            else httpx.Client(timeout=self._cfg.timeout)
        )

    def with_options(
        self,
        *,
        api_key: str | None = None,
        base_url: str | httpx.URL | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
        default_headers: t.Mapping[str, str] | None = None,
    ) -> Hyperfluid:
        """A copy of this client with these options changed, sharing its connection pool.

        ``client.with_options(max_retries=0).items.list()`` changes them for one call.
        """
        cfg = dataclasses.replace(self._cfg)
        if api_key is not None:
            cfg.bearer_access_token = api_key
        if base_url is not None:
            cfg.base_path = str(base_url).rstrip("/")
        if not isinstance(timeout, Unset):
            cfg.timeout = timeout
        if max_retries is not None:
            cfg.max_retries = max_retries
        if default_headers is not None:
            cfg.default_headers = {**cfg.default_headers, **default_headers}
        clone = Hyperfluid.__new__(Hyperfluid)
        clone._cfg = cfg
        clone._httpx_client = self._httpx_client
        clone._owns_httpx_client = False
        return clone

    @property
    def with_raw_response(self) -> HyperfluidWithRawResponse:
        """The resources, whose methods return an :class:`APIResponse` with the status and headers."""
        return HyperfluidWithRawResponse(self)

    def close(self) -> None:
        """Closes the connection pool, unless it is the ``http_client`` given."""
        if self._owns_httpx_client:
            self._httpx_client.close()

    def __enter__(self) -> Hyperfluid:
        return self

    def __exit__(self, *exc_info: object) -> None:
        self.close()

    @functools.cached_property
    def accept_invitation(self) -> AcceptInvitation:
        """The accept invitation API."""
        from .accept_invitation import AcceptInvitation

        return AcceptInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def access_requests(self) -> AccessRequests:
        """The access requests API."""
        from .access_requests import AccessRequests

        return AccessRequests(self._cfg, self._httpx_client)

    @functools.cached_property
    def account(self) -> Account:
        """The account API."""
        from .account import Account

        return Account(self._cfg, self._httpx_client)

    @functools.cached_property
    def agent_verdicts(self) -> AgentVerdicts:
        """The agent verdicts API."""
        from .agent_verdicts import AgentVerdicts

        return AgentVerdicts(self._cfg, self._httpx_client)

    @functools.cached_property
    def ai_agents(self) -> AiAgents:
        """The ai agents API."""
        from .ai_agents import AiAgents

        return AiAgents(self._cfg, self._httpx_client)

    @functools.cached_property
    def airflow_connections(self) -> AirflowConnections:
        """The airflow connections API."""
        from .airflow_connections import AirflowConnections

        return AirflowConnections(self._cfg, self._httpx_client)

    @functools.cached_property
    def airflows(self) -> Airflows:
        """The airflows API."""
        from .airflows import Airflows

        return Airflows(self._cfg, self._httpx_client)

    @functools.cached_property
    def alert_rule_templates(self) -> AlertRuleTemplates:
        """The alert rule templates API."""
        from .alert_rule_templates import AlertRuleTemplates

        return AlertRuleTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def alert_rules(self) -> AlertRules:
        """The alert rules API."""
        from .alert_rules import AlertRules

        return AlertRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def alerting_matrix_bots(self) -> AlertingMatrixBots:
        """The alerting matrix bots API."""
        from .alerting_matrix_bots import AlertingMatrixBots

        return AlertingMatrixBots(self._cfg, self._httpx_client)

    @functools.cached_property
    def alerting_settings(self) -> AlertingSettings:
        """The alerting settings API."""
        from .alerting_settings import AlertingSettings

        return AlertingSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def api_keys(self) -> ApiKeys:
        """The api keys API."""
        from .api_keys import ApiKeys

        return ApiKeys(self._cfg, self._httpx_client)

    @functools.cached_property
    def app_instances(self) -> AppInstances:
        """The app instances API."""
        from .app_instances import AppInstances

        return AppInstances(self._cfg, self._httpx_client)

    @functools.cached_property
    def app_templates(self) -> AppTemplates:
        """The app templates API."""
        from .app_templates import AppTemplates

        return AppTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def argo_cd(self) -> ArgoCd:
        """The argo cd API."""
        from .argo_cd import ArgoCd

        return ArgoCd(self._cfg, self._httpx_client)

    @functools.cached_property
    def atlas(self) -> Atlas:
        """The atlas API."""
        from .atlas import Atlas

        return Atlas(self._cfg, self._httpx_client)

    @functools.cached_property
    def audit_logs(self) -> AuditLogs:
        """The audit logs API."""
        from .audit_logs import AuditLogs

        return AuditLogs(self._cfg, self._httpx_client)

    @functools.cached_property
    def authorization(self) -> Authorization:
        """The authorization API."""
        from .authorization import Authorization

        return Authorization(self._cfg, self._httpx_client)

    @functools.cached_property
    def backup_targets(self) -> BackupTargets:
        """The backup targets API."""
        from .backup_targets import BackupTargets

        return BackupTargets(self._cfg, self._httpx_client)

    @functools.cached_property
    def bifrost(self) -> Bifrost:
        """The bifrost API."""
        from .bifrost import Bifrost

        return Bifrost(self._cfg, self._httpx_client)

    @functools.cached_property
    def buckets(self) -> Buckets:
        """The buckets API."""
        from .buckets import Buckets

        return Buckets(self._cfg, self._httpx_client)

    @functools.cached_property
    def changelogs(self) -> Changelogs:
        """The changelogs API."""
        from .changelogs import Changelogs

        return Changelogs(self._cfg, self._httpx_client)

    @functools.cached_property
    def check_name_availability(self) -> CheckNameAvailability:
        """The check name availability API."""
        from .check_name_availability import CheckNameAvailability

        return CheckNameAvailability(self._cfg, self._httpx_client)

    @functools.cached_property
    def ci_runners(self) -> CiRunners:
        """The ci runners API."""
        from .ci_runners import CiRunners

        return CiRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def cli(self) -> Cli:
        """The cli API."""
        from .cli import Cli

        return Cli(self._cfg, self._httpx_client)

    @functools.cached_property
    def code(self) -> Code:
        """The code API."""
        from .code import Code

        return Code(self._cfg, self._httpx_client)

    @functools.cached_property
    def compute_docks(self) -> ComputeDocks:
        """The compute docks API."""
        from .compute_docks import ComputeDocks

        return ComputeDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def console_config(self) -> ConsoleConfig:
        """The console config API."""
        from .console_config import ConsoleConfig

        return ConsoleConfig(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps(self) -> ContainerApps:
        """The container apps API."""
        from .container_apps import ContainerApps

        return ContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps_git_source(self) -> ContainerAppsGitSource:
        """The container apps git source API."""
        from .container_apps_git_source import ContainerAppsGitSource

        return ContainerAppsGitSource(self._cfg, self._httpx_client)

    @functools.cached_property
    def converters(self) -> Converters:
        """The converters API."""
        from .converters import Converters

        return Converters(self._cfg, self._httpx_client)

    @functools.cached_property
    def crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table(
        self,
    ) -> CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable:
        """The crate hf console inbound http handlers data containers iceberg clone table API."""
        from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
            CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        )

        return CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers(
        self,
    ) -> CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers:
        """The crate hf console inbound http handlers data docks data containers handlers API."""
        from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        )

        return CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def create_invitation(self) -> CreateInvitation:
        """The create invitation API."""
        from .create_invitation import CreateInvitation

        return CreateInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def create_invitation_link(self) -> CreateInvitationLink:
        """The create invitation link API."""
        from .create_invitation_link import CreateInvitationLink

        return CreateInvitationLink(self._cfg, self._httpx_client)

    @functools.cached_property
    def create_signup_request(self) -> CreateSignupRequest:
        """The create signup request API."""
        from .create_signup_request import CreateSignupRequest

        return CreateSignupRequest(self._cfg, self._httpx_client)

    @functools.cached_property
    def dashboards(self) -> Dashboards:
        """The dashboards API."""
        from .dashboards import Dashboards

        return Dashboards(self._cfg, self._httpx_client)

    @functools.cached_property
    def data_docks(self) -> DataDocks:
        """The data docks API."""
        from .data_docks import DataDocks

        return DataDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def decisions(self) -> Decisions:
        """The decisions API."""
        from .decisions import Decisions

        return Decisions(self._cfg, self._httpx_client)

    @functools.cached_property
    def decline_invitation(self) -> DeclineInvitation:
        """The decline invitation API."""
        from .decline_invitation import DeclineInvitation

        return DeclineInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def deferred_inference(self) -> DeferredInference:
        """The deferred inference API."""
        from .deferred_inference import DeferredInference

        return DeferredInference(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations(self) -> DevWorkstations:
        """The dev workstations API."""
        from .dev_workstations import DevWorkstations

        return DevWorkstations(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_agent_chat(self) -> DevWorkstationsAgentChat:
        """The dev workstations agent chat API."""
        from .dev_workstations_agent_chat import DevWorkstationsAgentChat

        return DevWorkstationsAgentChat(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_ai(self) -> DevWorkstationsAi:
        """The dev workstations ai API."""
        from .dev_workstations_ai import DevWorkstationsAi

        return DevWorkstationsAi(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_audit(self) -> DevWorkstationsAudit:
        """The dev workstations audit API."""
        from .dev_workstations_audit import DevWorkstationsAudit

        return DevWorkstationsAudit(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_egress_flows(self) -> DevWorkstationsEgressFlows:
        """The dev workstations egress flows API."""
        from .dev_workstations_egress_flows import DevWorkstationsEgressFlows

        return DevWorkstationsEgressFlows(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_files(self) -> DevWorkstationsFiles:
        """The dev workstations files API."""
        from .dev_workstations_files import DevWorkstationsFiles

        return DevWorkstationsFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_forgejo(self) -> DevWorkstationsForgejo:
        """The dev workstations forgejo API."""
        from .dev_workstations_forgejo import DevWorkstationsForgejo

        return DevWorkstationsForgejo(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_git_ops(self) -> DevWorkstationsGitOps:
        """The dev workstations git ops API."""
        from .dev_workstations_git_ops import DevWorkstationsGitOps

        return DevWorkstationsGitOps(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_metrics(self) -> DevWorkstationsMetrics:
        """The dev workstations metrics API."""
        from .dev_workstations_metrics import DevWorkstationsMetrics

        return DevWorkstationsMetrics(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_preview_ports(self) -> DevWorkstationsPreviewPorts:
        """The dev workstations preview ports API."""
        from .dev_workstations_preview_ports import DevWorkstationsPreviewPorts

        return DevWorkstationsPreviewPorts(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_preview_proxy(self) -> DevWorkstationsPreviewProxy:
        """The dev workstations preview proxy API."""
        from .dev_workstations_preview_proxy import DevWorkstationsPreviewProxy

        return DevWorkstationsPreviewProxy(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_repositories(self) -> DevWorkstationsRepositories:
        """The dev workstations repositories API."""
        from .dev_workstations_repositories import DevWorkstationsRepositories

        return DevWorkstationsRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_scm(self) -> DevWorkstationsScm:
        """The dev workstations scm API."""
        from .dev_workstations_scm import DevWorkstationsScm

        return DevWorkstationsScm(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_scm_credential(self) -> DevWorkstationsScmCredential:
        """The dev workstations scm credential API."""
        from .dev_workstations_scm_credential import DevWorkstationsScmCredential

        return DevWorkstationsScmCredential(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_skill_registries(self) -> DevWorkstationsSkillRegistries:
        """The dev workstations skill registries API."""
        from .dev_workstations_skill_registries import DevWorkstationsSkillRegistries

        return DevWorkstationsSkillRegistries(self._cfg, self._httpx_client)

    @functools.cached_property
    def domain_verifications(self) -> DomainVerifications:
        """The domain verifications API."""
        from .domain_verifications import DomainVerifications

        return DomainVerifications(self._cfg, self._httpx_client)

    @functools.cached_property
    def egress(self) -> Egress:
        """The egress API."""
        from .egress import Egress

        return Egress(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_schema(self) -> FakerCreateSchema:
        """The faker create schema API."""
        from .faker_create_schema import FakerCreateSchema

        return FakerCreateSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_table(self) -> FakerCreateTable:
        """The faker create table API."""
        from .faker_create_table import FakerCreateTable

        return FakerCreateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_table_structured(self) -> FakerCreateTableStructured:
        """The faker create table structured API."""
        from .faker_create_table_structured import FakerCreateTableStructured

        return FakerCreateTableStructured(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_schema(self) -> FakerDeleteSchema:
        """The faker delete schema API."""
        from .faker_delete_schema import FakerDeleteSchema

        return FakerDeleteSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_schema_preview(self) -> FakerDeleteSchemaPreview:
        """The faker delete schema preview API."""
        from .faker_delete_schema_preview import FakerDeleteSchemaPreview

        return FakerDeleteSchemaPreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_table(self) -> FakerDeleteTable:
        """The faker delete table API."""
        from .faker_delete_table import FakerDeleteTable

        return FakerDeleteTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_table_preview(self) -> FakerDeleteTablePreview:
        """The faker delete table preview API."""
        from .faker_delete_table_preview import FakerDeleteTablePreview

        return FakerDeleteTablePreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_field_types(self) -> FakerGetFieldTypes:
        """The faker get field types API."""
        from .faker_get_field_types import FakerGetFieldTypes

        return FakerGetFieldTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_schemas(self) -> FakerGetSchemas:
        """The faker get schemas API."""
        from .faker_get_schemas import FakerGetSchemas

        return FakerGetSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_table(self) -> FakerGetTable:
        """The faker get table API."""
        from .faker_get_table import FakerGetTable

        return FakerGetTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_tables(self) -> FakerGetTables:
        """The faker get tables API."""
        from .faker_get_tables import FakerGetTables

        return FakerGetTables(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_update_table(self) -> FakerUpdateTable:
        """The faker update table API."""
        from .faker_update_table import FakerUpdateTable

        return FakerUpdateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_artifacts(self) -> FlinkArtifacts:
        """The flink artifacts API."""
        from .flink_artifacts import FlinkArtifacts

        return FlinkArtifacts(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_deployments(self) -> FlinkDeployments:
        """The flink deployments API."""
        from .flink_deployments import FlinkDeployments

        return FlinkDeployments(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_jobs(self) -> FlinkJobs:
        """The flink jobs API."""
        from .flink_jobs import FlinkJobs

        return FlinkJobs(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_savepoints(self) -> FlinkSavepoints:
        """The flink savepoints API."""
        from .flink_savepoints import FlinkSavepoints

        return FlinkSavepoints(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_sql(self) -> FlinkSql:
        """The flink sql API."""
        from .flink_sql import FlinkSql

        return FlinkSql(self._cfg, self._httpx_client)

    @functools.cached_property
    def forgejo_runners(self) -> ForgejoRunners:
        """The forgejo runners API."""
        from .forgejo_runners import ForgejoRunners

        return ForgejoRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_data_container(self) -> GetDataContainer:
        """The get data container API."""
        from .get_data_container import GetDataContainer

        return GetDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_invitation_access(self) -> GetInvitationAccess:
        """The get invitation access API."""
        from .get_invitation_access import GetInvitationAccess

        return GetInvitationAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_invitation_preview(self) -> GetInvitationPreview:
        """The get invitation preview API."""
        from .get_invitation_preview import GetInvitationPreview

        return GetInvitationPreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_signup_page_copy(self) -> GetSignupPageCopy:
        """The get signup page copy API."""
        from .get_signup_page_copy import GetSignupPageCopy

        return GetSignupPageCopy(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_signup_page_settings(self) -> GetSignupPageSettings:
        """The get signup page settings API."""
        from .get_signup_page_settings import GetSignupPageSettings

        return GetSignupPageSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def git_hub_runners(self) -> GitHubRunners:
        """The git hub runners API."""
        from .git_hub_runners import GitHubRunners

        return GitHubRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def handlers(self) -> Handlers:
        """The handlers API."""
        from .handlers import Handlers

        return Handlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> Harbors:
        """The harbors API."""
        from .harbors import Harbors

        return Harbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def helm_conversion(self) -> HelmConversion:
        """The helm conversion API."""
        from .helm_conversion import HelmConversion

        return HelmConversion(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_key_value_caches(self) -> HfKeyValueCaches:
        """The hf key value caches API."""
        from .hf_key_value_caches import HfKeyValueCaches

        return HfKeyValueCaches(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_rabbit_mqs(self) -> HfRabbitMqs:
        """The hf rabbit mqs API."""
        from .hf_rabbit_mqs import HfRabbitMqs

        return HfRabbitMqs(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_iceberg_data_container(
        self,
    ) -> IcebergCreateIcebergDataContainer:
        """The iceberg create iceberg data container API."""
        from .iceberg_create_iceberg_data_container import (
            IcebergCreateIcebergDataContainer,
        )

        return IcebergCreateIcebergDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_schema(self) -> IcebergCreateSchema:
        """The iceberg create schema API."""
        from .iceberg_create_schema import IcebergCreateSchema

        return IcebergCreateSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_table(self) -> IcebergCreateTable:
        """The iceberg create table API."""
        from .iceberg_create_table import IcebergCreateTable

        return IcebergCreateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_delete_schema(self) -> IcebergDeleteSchema:
        """The iceberg delete schema API."""
        from .iceberg_delete_schema import IcebergDeleteSchema

        return IcebergDeleteSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_delete_table(self) -> IcebergDeleteTable:
        """The iceberg delete table API."""
        from .iceberg_delete_table import IcebergDeleteTable

        return IcebergDeleteTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_iceberg_data_container(self) -> IcebergGetIcebergDataContainer:
        """The iceberg get iceberg data container API."""
        from .iceberg_get_iceberg_data_container import IcebergGetIcebergDataContainer

        return IcebergGetIcebergDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_schemas(self) -> IcebergGetSchemas:
        """The iceberg get schemas API."""
        from .iceberg_get_schemas import IcebergGetSchemas

        return IcebergGetSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_table_columns(self) -> IcebergGetTableColumns:
        """The iceberg get table columns API."""
        from .iceberg_get_table_columns import IcebergGetTableColumns

        return IcebergGetTableColumns(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_tables(self) -> IcebergGetTables:
        """The iceberg get tables API."""
        from .iceberg_get_tables import IcebergGetTables

        return IcebergGetTables(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_health(self) -> IcebergHealth:
        """The iceberg health API."""
        from .iceberg_health import IcebergHealth

        return IcebergHealth(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_optimize(self) -> IcebergOptimize:
        """The iceberg optimize API."""
        from .iceberg_optimize import IcebergOptimize

        return IcebergOptimize(self._cfg, self._httpx_client)

    @functools.cached_property
    def identity_providers(self) -> IdentityProviders:
        """The identity providers API."""
        from .identity_providers import IdentityProviders

        return IdentityProviders(self._cfg, self._httpx_client)

    @functools.cached_property
    def image_trust(self) -> ImageTrust:
        """The image trust API."""
        from .image_trust import ImageTrust

        return ImageTrust(self._cfg, self._httpx_client)

    @functools.cached_property
    def inventory(self) -> Inventory:
        """The inventory API."""
        from .inventory import Inventory

        return Inventory(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_accesses(self) -> KafkaAccesses:
        """The kafka accesses API."""
        from .kafka_accesses import KafkaAccesses

        return KafkaAccesses(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_clients(self) -> KafkaClients:
        """The kafka clients API."""
        from .kafka_clients import KafkaClients

        return KafkaClients(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_consumer_groups(self) -> KafkaConsumerGroups:
        """The kafka consumer groups API."""
        from .kafka_consumer_groups import KafkaConsumerGroups

        return KafkaConsumerGroups(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_messages(self) -> KafkaMessages:
        """The kafka messages API."""
        from .kafka_messages import KafkaMessages

        return KafkaMessages(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_replication(self) -> KafkaReplication:
        """The kafka replication API."""
        from .kafka_replication import KafkaReplication

        return KafkaReplication(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_schemas(self) -> KafkaSchemas:
        """The kafka schemas API."""
        from .kafka_schemas import KafkaSchemas

        return KafkaSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_services(self) -> KafkaServices:
        """The kafka services API."""
        from .kafka_services import KafkaServices

        return KafkaServices(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_topics(self) -> KafkaTopics:
        """The kafka topics API."""
        from .kafka_topics import KafkaTopics

        return KafkaTopics(self._cfg, self._httpx_client)

    @functools.cached_property
    def list_identity_providers(self) -> ListIdentityProviders:
        """The list identity providers API."""
        from .list_identity_providers import ListIdentityProviders

        return ListIdentityProviders(self._cfg, self._httpx_client)

    @functools.cached_property
    def list_invitations(self) -> ListInvitations:
        """The list invitations API."""
        from .list_invitations import ListInvitations

        return ListInvitations(self._cfg, self._httpx_client)

    @functools.cached_property
    def llm_credits(self) -> LlmCredits:
        """The llm credits API."""
        from .llm_credits import LlmCredits

        return LlmCredits(self._cfg, self._httpx_client)

    @functools.cached_property
    def llm_token_budgets(self) -> LlmTokenBudgets:
        """The llm token budgets API."""
        from .llm_token_budgets import LlmTokenBudgets

        return LlmTokenBudgets(self._cfg, self._httpx_client)

    @functools.cached_property
    def log_investigations(self) -> LogInvestigations:
        """The log investigations API."""
        from .log_investigations import LogInvestigations

        return LogInvestigations(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgre_sq_ls(self) -> ManagedPostgreSqLs:
        """The managed postgre sq ls API."""
        from .managed_postgre_sq_ls import ManagedPostgreSqLs

        return ManagedPostgreSqLs(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgre_sql_users(self) -> ManagedPostgreSqlUsers:
        """The managed postgre sql users API."""
        from .managed_postgre_sql_users import ManagedPostgreSqlUsers

        return ManagedPostgreSqlUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_backups(self) -> ManagedPostgresqlBackups:
        """The managed postgresql backups API."""
        from .managed_postgresql_backups import ManagedPostgresqlBackups

        return ManagedPostgresqlBackups(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_identity_login(self) -> ManagedPostgresqlIdentityLogin:
        """The managed postgresql identity login API."""
        from .managed_postgresql_identity_login import ManagedPostgresqlIdentityLogin

        return ManagedPostgresqlIdentityLogin(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_imports(self) -> ManagedPostgresqlImports:
        """The managed postgresql imports API."""
        from .managed_postgresql_imports import ManagedPostgresqlImports

        return ManagedPostgresqlImports(self._cfg, self._httpx_client)

    @functools.cached_property
    def manifests(self) -> Manifests:
        """The manifests API."""
        from .manifests import Manifests

        return Manifests(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_catalog(self) -> ModelCatalog:
        """The model catalog API."""
        from .model_catalog import ModelCatalog

        return ModelCatalog(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_serving(self) -> ModelServing:
        """The model serving API."""
        from .model_serving import ModelServing

        return ModelServing(self._cfg, self._httpx_client)

    @functools.cached_property
    def monitoring(self) -> Monitoring:
        """The monitoring API."""
        from .monitoring import Monitoring

        return Monitoring(self._cfg, self._httpx_client)

    @functools.cached_property
    def network_map(self) -> NetworkMap:
        """The network map API."""
        from .network_map import NetworkMap

        return NetworkMap(self._cfg, self._httpx_client)

    @functools.cached_property
    def nextflow(self) -> Nextflow:
        """The nextflow API."""
        from .nextflow import Nextflow

        return Nextflow(self._cfg, self._httpx_client)

    @functools.cached_property
    def ontology(self) -> Ontology:
        """The ontology API."""
        from .ontology import Ontology

        return Ontology(self._cfg, self._httpx_client)

    @functools.cached_property
    def open_data(self) -> OpenData:
        """The open data API."""
        from .open_data import OpenData

        return OpenData(self._cfg, self._httpx_client)

    @functools.cached_property
    def org_storage(self) -> OrgStorage:
        """The org storage API."""
        from .org_storage import OrgStorage

        return OrgStorage(self._cfg, self._httpx_client)

    @functools.cached_property
    def organization_features(self) -> OrganizationFeatures:
        """The organization features API."""
        from .organization_features import OrganizationFeatures

        return OrganizationFeatures(self._cfg, self._httpx_client)

    @functools.cached_property
    def organizations(self) -> Organizations:
        """The organizations API."""
        from .organizations import Organizations

        return Organizations(self._cfg, self._httpx_client)

    @functools.cached_property
    def orgs(self) -> Orgs:
        """The orgs API."""
        from .orgs import Orgs

        return Orgs(self._cfg, self._httpx_client)

    @functools.cached_property
    def petite_requete(self) -> PetiteRequete:
        """The petite requete API."""
        from .petite_requete import PetiteRequete

        return PetiteRequete(self._cfg, self._httpx_client)

    @functools.cached_property
    def pipelines(self) -> Pipelines:
        """The pipelines API."""
        from .pipelines import Pipelines

        return Pipelines(self._cfg, self._httpx_client)

    @functools.cached_property
    def placement_groups(self) -> PlacementGroups:
        """The placement groups API."""
        from .placement_groups import PlacementGroups

        return PlacementGroups(self._cfg, self._httpx_client)

    @functools.cached_property
    def postgresql_create_postgresql_data_container(
        self,
    ) -> PostgresqlCreatePostgresqlDataContainer:
        """The postgresql create postgresql data container API."""
        from .postgresql_create_postgresql_data_container import (
            PostgresqlCreatePostgresqlDataContainer,
        )

        return PostgresqlCreatePostgresqlDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def postgresql_get_postgresql_data_container(
        self,
    ) -> PostgresqlGetPostgresqlDataContainer:
        """The postgresql get postgresql data container API."""
        from .postgresql_get_postgresql_data_container import (
            PostgresqlGetPostgresqlDataContainer,
        )

        return PostgresqlGetPostgresqlDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def quotas(self) -> Quotas:
        """The quotas API."""
        from .quotas import Quotas

        return Quotas(self._cfg, self._httpx_client)

    @functools.cached_property
    def red_team(self) -> RedTeam:
        """The red team API."""
        from .red_team import RedTeam

        return RedTeam(self._cfg, self._httpx_client)

    @functools.cached_property
    def redeem_invitation(self) -> RedeemInvitation:
        """The redeem invitation API."""
        from .redeem_invitation import RedeemInvitation

        return RedeemInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def register_invitation(self) -> RegisterInvitation:
        """The register invitation API."""
        from .register_invitation import RegisterInvitation

        return RegisterInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def registries(self) -> Registries:
        """The registries API."""
        from .registries import Registries

        return Registries(self._cfg, self._httpx_client)

    @functools.cached_property
    def registry_projects(self) -> RegistryProjects:
        """The registry projects API."""
        from .registry_projects import RegistryProjects

        return RegistryProjects(self._cfg, self._httpx_client)

    @functools.cached_property
    def registry_views(self) -> RegistryViews:
        """The registry views API."""
        from .registry_views import RegistryViews

        return RegistryViews(self._cfg, self._httpx_client)

    @functools.cached_property
    def resend_invitation(self) -> ResendInvitation:
        """The resend invitation API."""
        from .resend_invitation import ResendInvitation

        return ResendInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def revoke_invitation(self) -> RevokeInvitation:
        """The revoke invitation API."""
        from .revoke_invitation import RevokeInvitation

        return RevokeInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def s3_long_lived_keys(self) -> S3LongLivedKeys:
        """The s3 long lived keys API."""
        from .s3_long_lived_keys import S3LongLivedKeys

        return S3LongLivedKeys(self._cfg, self._httpx_client)

    @functools.cached_property
    def s3_sessions(self) -> S3Sessions:
        """The s3 sessions API."""
        from .s3_sessions import S3Sessions

        return S3Sessions(self._cfg, self._httpx_client)

    @functools.cached_property
    def sapience_resources(self) -> SapienceResources:
        """The sapience resources API."""
        from .sapience_resources import SapienceResources

        return SapienceResources(self._cfg, self._httpx_client)

    @functools.cached_property
    def secrets(self) -> Secrets:
        """The secrets API."""
        from .secrets import Secrets

        return Secrets(self._cfg, self._httpx_client)

    @functools.cached_property
    def security(self) -> Security:
        """The security API."""
        from .security import Security

        return Security(self._cfg, self._httpx_client)

    @functools.cached_property
    def security_policies(self) -> SecurityPolicies:
        """The security policies API."""
        from .security_policies import SecurityPolicies

        return SecurityPolicies(self._cfg, self._httpx_client)

    @functools.cached_property
    def service_accounts(self) -> ServiceAccounts:
        """The service accounts API."""
        from .service_accounts import ServiceAccounts

        return ServiceAccounts(self._cfg, self._httpx_client)

    @functools.cached_property
    def service_links(self) -> ServiceLinks:
        """The service links API."""
        from .service_links import ServiceLinks

        return ServiceLinks(self._cfg, self._httpx_client)

    @functools.cached_property
    def sftp(self) -> Sftp:
        """The sftp API."""
        from .sftp import Sftp

        return Sftp(self._cfg, self._httpx_client)

    @functools.cached_property
    def shared_models(self) -> SharedModels:
        """The shared models API."""
        from .shared_models import SharedModels

        return SharedModels(self._cfg, self._httpx_client)

    @functools.cached_property
    def stream_connectors(self) -> StreamConnectors:
        """The stream connectors API."""
        from .stream_connectors import StreamConnectors

        return StreamConnectors(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_catalog_exposure_handlers(self) -> SuperCatalogExposureHandlers:
        """The super catalog exposure handlers API."""
        from .super_catalog_exposure_handlers import SuperCatalogExposureHandlers

        return SuperCatalogExposureHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_catalog_handlers(self) -> SuperCatalogHandlers:
        """The super catalog handlers API."""
        from .super_catalog_handlers import SuperCatalogHandlers

        return SuperCatalogHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_data_access_handlers(self) -> SuperDataAccessHandlers:
        """The super data access handlers API."""
        from .super_data_access_handlers import SuperDataAccessHandlers

        return SuperDataAccessHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_internet_exposure_handlers(self) -> SuperInternetExposureHandlers:
        """The super internet exposure handlers API."""
        from .super_internet_exposure_handlers import SuperInternetExposureHandlers

        return SuperInternetExposureHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_organizations_list_users(self) -> SuperOrganizationsListUsers:
        """The super organizations list users API."""
        from .super_organizations_list_users import SuperOrganizationsListUsers

        return SuperOrganizationsListUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_resource_groups_handlers(self) -> SuperResourceGroupsHandlers:
        """The super resource groups handlers API."""
        from .super_resource_groups_handlers import SuperResourceGroupsHandlers

        return SuperResourceGroupsHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_search_handlers(self) -> SuperSearchHandlers:
        """The super search handlers API."""
        from .super_search_handlers import SuperSearchHandlers

        return SuperSearchHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def support(self) -> Support:
        """The support API."""
        from .support import Support

        return Support(self._cfg, self._httpx_client)

    @functools.cached_property
    def table_classifications(self) -> TableClassifications:
        """The table classifications API."""
        from .table_classifications import TableClassifications

        return TableClassifications(self._cfg, self._httpx_client)

    @functools.cached_property
    def tags(self) -> Tags:
        """The tags API."""
        from .tags import Tags

        return Tags(self._cfg, self._httpx_client)

    @functools.cached_property
    def terraform_registry(self) -> TerraformRegistry:
        """The terraform registry API."""
        from .terraform_registry import TerraformRegistry

        return TerraformRegistry(self._cfg, self._httpx_client)

    @functools.cached_property
    def token_usage(self) -> TokenUsage:
        """The token usage API."""
        from .token_usage import TokenUsage

        return TokenUsage(self._cfg, self._httpx_client)

    @functools.cached_property
    def tool_servers(self) -> ToolServers:
        """The tool servers API."""
        from .tool_servers import ToolServers

        return ToolServers(self._cfg, self._httpx_client)

    @functools.cached_property
    def trino_connectors(self) -> TrinoConnectors:
        """The trino connectors API."""
        from .trino_connectors import TrinoConnectors

        return TrinoConnectors(self._cfg, self._httpx_client)

    @functools.cached_property
    def unified_catalog(self) -> UnifiedCatalog:
        """The unified catalog API."""
        from .unified_catalog import UnifiedCatalog

        return UnifiedCatalog(self._cfg, self._httpx_client)

    @functools.cached_property
    def update_invitation_access(self) -> UpdateInvitationAccess:
        """The update invitation access API."""
        from .update_invitation_access import UpdateInvitationAccess

        return UpdateInvitationAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def user_attributes(self) -> UserAttributes:
        """The user attributes API."""
        from .user_attributes import UserAttributes

        return UserAttributes(self._cfg, self._httpx_client)

    @functools.cached_property
    def user_pools(self) -> UserPools:
        """The user pools API."""
        from .user_pools import UserPools

        return UserPools(self._cfg, self._httpx_client)

    @functools.cached_property
    def verify_signup_request(self) -> VerifySignupRequest:
        """The verify signup request API."""
        from .verify_signup_request import VerifySignupRequest

        return VerifySignupRequest(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_desktops(self) -> VirtualDesktops:
        """The virtual desktops API."""
        from .virtual_desktops import VirtualDesktops

        return VirtualDesktops(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_machine_users(self) -> VirtualMachineUsers:
        """The virtual machine users API."""
        from .virtual_machine_users import VirtualMachineUsers

        return VirtualMachineUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_machines(self) -> VirtualMachines:
        """The virtual machines API."""
        from .virtual_machines import VirtualMachines

        return VirtualMachines(self._cfg, self._httpx_client)

    @functools.cached_property
    def volume_backends(self) -> VolumeBackends:
        """The volume backends API."""
        from .volume_backends import VolumeBackends

        return VolumeBackends(self._cfg, self._httpx_client)

    @functools.cached_property
    def volume_backups(self) -> VolumeBackups:
        """The volume backups API."""
        from .volume_backups import VolumeBackups

        return VolumeBackups(self._cfg, self._httpx_client)

    @functools.cached_property
    def volumes(self) -> Volumes:
        """The volumes API."""
        from .volumes import Volumes

        return Volumes(self._cfg, self._httpx_client)

    @functools.cached_property
    def workload_security(self) -> WorkloadSecurity:
        """The workload security API."""
        from .workload_security import WorkloadSecurity

        return WorkloadSecurity(self._cfg, self._httpx_client)

    @functools.cached_property
    def workstation_templates(self) -> WorkstationTemplates:
        """The workstation templates API."""
        from .workstation_templates import WorkstationTemplates

        return WorkstationTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def yggdrasil(self) -> Yggdrasil:
        """The yggdrasil API."""
        from .yggdrasil import Yggdrasil

        return Yggdrasil(self._cfg, self._httpx_client)


class HyperfluidWithRawResponse:
    """The resources of :class:`Hyperfluid`, whose methods return an :class:`APIResponse`."""

    def __init__(self, client: Hyperfluid) -> None:
        self._client = client

    @property
    def accept_invitation(self) -> AcceptInvitationWithRawResponse:
        """The accept invitation API."""
        from .accept_invitation import AcceptInvitationWithRawResponse

        return AcceptInvitationWithRawResponse(self._client.accept_invitation)

    @property
    def access_requests(self) -> AccessRequestsWithRawResponse:
        """The access requests API."""
        from .access_requests import AccessRequestsWithRawResponse

        return AccessRequestsWithRawResponse(self._client.access_requests)

    @property
    def account(self) -> AccountWithRawResponse:
        """The account API."""
        from .account import AccountWithRawResponse

        return AccountWithRawResponse(self._client.account)

    @property
    def agent_verdicts(self) -> AgentVerdictsWithRawResponse:
        """The agent verdicts API."""
        from .agent_verdicts import AgentVerdictsWithRawResponse

        return AgentVerdictsWithRawResponse(self._client.agent_verdicts)

    @property
    def ai_agents(self) -> AiAgentsWithRawResponse:
        """The ai agents API."""
        from .ai_agents import AiAgentsWithRawResponse

        return AiAgentsWithRawResponse(self._client.ai_agents)

    @property
    def airflow_connections(self) -> AirflowConnectionsWithRawResponse:
        """The airflow connections API."""
        from .airflow_connections import AirflowConnectionsWithRawResponse

        return AirflowConnectionsWithRawResponse(self._client.airflow_connections)

    @property
    def airflows(self) -> AirflowsWithRawResponse:
        """The airflows API."""
        from .airflows import AirflowsWithRawResponse

        return AirflowsWithRawResponse(self._client.airflows)

    @property
    def alert_rule_templates(self) -> AlertRuleTemplatesWithRawResponse:
        """The alert rule templates API."""
        from .alert_rule_templates import AlertRuleTemplatesWithRawResponse

        return AlertRuleTemplatesWithRawResponse(self._client.alert_rule_templates)

    @property
    def alert_rules(self) -> AlertRulesWithRawResponse:
        """The alert rules API."""
        from .alert_rules import AlertRulesWithRawResponse

        return AlertRulesWithRawResponse(self._client.alert_rules)

    @property
    def alerting_matrix_bots(self) -> AlertingMatrixBotsWithRawResponse:
        """The alerting matrix bots API."""
        from .alerting_matrix_bots import AlertingMatrixBotsWithRawResponse

        return AlertingMatrixBotsWithRawResponse(self._client.alerting_matrix_bots)

    @property
    def alerting_settings(self) -> AlertingSettingsWithRawResponse:
        """The alerting settings API."""
        from .alerting_settings import AlertingSettingsWithRawResponse

        return AlertingSettingsWithRawResponse(self._client.alerting_settings)

    @property
    def api_keys(self) -> ApiKeysWithRawResponse:
        """The api keys API."""
        from .api_keys import ApiKeysWithRawResponse

        return ApiKeysWithRawResponse(self._client.api_keys)

    @property
    def app_instances(self) -> AppInstancesWithRawResponse:
        """The app instances API."""
        from .app_instances import AppInstancesWithRawResponse

        return AppInstancesWithRawResponse(self._client.app_instances)

    @property
    def app_templates(self) -> AppTemplatesWithRawResponse:
        """The app templates API."""
        from .app_templates import AppTemplatesWithRawResponse

        return AppTemplatesWithRawResponse(self._client.app_templates)

    @property
    def argo_cd(self) -> ArgoCdWithRawResponse:
        """The argo cd API."""
        from .argo_cd import ArgoCdWithRawResponse

        return ArgoCdWithRawResponse(self._client.argo_cd)

    @property
    def atlas(self) -> AtlasWithRawResponse:
        """The atlas API."""
        from .atlas import AtlasWithRawResponse

        return AtlasWithRawResponse(self._client.atlas)

    @property
    def audit_logs(self) -> AuditLogsWithRawResponse:
        """The audit logs API."""
        from .audit_logs import AuditLogsWithRawResponse

        return AuditLogsWithRawResponse(self._client.audit_logs)

    @property
    def authorization(self) -> AuthorizationWithRawResponse:
        """The authorization API."""
        from .authorization import AuthorizationWithRawResponse

        return AuthorizationWithRawResponse(self._client.authorization)

    @property
    def backup_targets(self) -> BackupTargetsWithRawResponse:
        """The backup targets API."""
        from .backup_targets import BackupTargetsWithRawResponse

        return BackupTargetsWithRawResponse(self._client.backup_targets)

    @property
    def bifrost(self) -> BifrostWithRawResponse:
        """The bifrost API."""
        from .bifrost import BifrostWithRawResponse

        return BifrostWithRawResponse(self._client.bifrost)

    @property
    def buckets(self) -> BucketsWithRawResponse:
        """The buckets API."""
        from .buckets import BucketsWithRawResponse

        return BucketsWithRawResponse(self._client.buckets)

    @property
    def changelogs(self) -> ChangelogsWithRawResponse:
        """The changelogs API."""
        from .changelogs import ChangelogsWithRawResponse

        return ChangelogsWithRawResponse(self._client.changelogs)

    @property
    def check_name_availability(self) -> CheckNameAvailabilityWithRawResponse:
        """The check name availability API."""
        from .check_name_availability import CheckNameAvailabilityWithRawResponse

        return CheckNameAvailabilityWithRawResponse(
            self._client.check_name_availability
        )

    @property
    def ci_runners(self) -> CiRunnersWithRawResponse:
        """The ci runners API."""
        from .ci_runners import CiRunnersWithRawResponse

        return CiRunnersWithRawResponse(self._client.ci_runners)

    @property
    def cli(self) -> CliWithRawResponse:
        """The cli API."""
        from .cli import CliWithRawResponse

        return CliWithRawResponse(self._client.cli)

    @property
    def code(self) -> CodeWithRawResponse:
        """The code API."""
        from .code import CodeWithRawResponse

        return CodeWithRawResponse(self._client.code)

    @property
    def compute_docks(self) -> ComputeDocksWithRawResponse:
        """The compute docks API."""
        from .compute_docks import ComputeDocksWithRawResponse

        return ComputeDocksWithRawResponse(self._client.compute_docks)

    @property
    def console_config(self) -> ConsoleConfigWithRawResponse:
        """The console config API."""
        from .console_config import ConsoleConfigWithRawResponse

        return ConsoleConfigWithRawResponse(self._client.console_config)

    @property
    def container_apps(self) -> ContainerAppsWithRawResponse:
        """The container apps API."""
        from .container_apps import ContainerAppsWithRawResponse

        return ContainerAppsWithRawResponse(self._client.container_apps)

    @property
    def container_apps_git_source(self) -> ContainerAppsGitSourceWithRawResponse:
        """The container apps git source API."""
        from .container_apps_git_source import ContainerAppsGitSourceWithRawResponse

        return ContainerAppsGitSourceWithRawResponse(
            self._client.container_apps_git_source
        )

    @property
    def converters(self) -> ConvertersWithRawResponse:
        """The converters API."""
        from .converters import ConvertersWithRawResponse

        return ConvertersWithRawResponse(self._client.converters)

    @property
    def crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table(
        self,
    ) -> (
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse
    ):
        """The crate hf console inbound http handlers data containers iceberg clone table API."""
        from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
            CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse,
        )

        return CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse(
            self._client.crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table
        )

    @property
    def crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers(
        self,
    ) -> (
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse
    ):
        """The crate hf console inbound http handlers data docks data containers handlers API."""
        from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
            CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse,
        )

        return CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse(
            self._client.crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers
        )

    @property
    def create_invitation(self) -> CreateInvitationWithRawResponse:
        """The create invitation API."""
        from .create_invitation import CreateInvitationWithRawResponse

        return CreateInvitationWithRawResponse(self._client.create_invitation)

    @property
    def create_invitation_link(self) -> CreateInvitationLinkWithRawResponse:
        """The create invitation link API."""
        from .create_invitation_link import CreateInvitationLinkWithRawResponse

        return CreateInvitationLinkWithRawResponse(self._client.create_invitation_link)

    @property
    def create_signup_request(self) -> CreateSignupRequestWithRawResponse:
        """The create signup request API."""
        from .create_signup_request import CreateSignupRequestWithRawResponse

        return CreateSignupRequestWithRawResponse(self._client.create_signup_request)

    @property
    def dashboards(self) -> DashboardsWithRawResponse:
        """The dashboards API."""
        from .dashboards import DashboardsWithRawResponse

        return DashboardsWithRawResponse(self._client.dashboards)

    @property
    def data_docks(self) -> DataDocksWithRawResponse:
        """The data docks API."""
        from .data_docks import DataDocksWithRawResponse

        return DataDocksWithRawResponse(self._client.data_docks)

    @property
    def decisions(self) -> DecisionsWithRawResponse:
        """The decisions API."""
        from .decisions import DecisionsWithRawResponse

        return DecisionsWithRawResponse(self._client.decisions)

    @property
    def decline_invitation(self) -> DeclineInvitationWithRawResponse:
        """The decline invitation API."""
        from .decline_invitation import DeclineInvitationWithRawResponse

        return DeclineInvitationWithRawResponse(self._client.decline_invitation)

    @property
    def deferred_inference(self) -> DeferredInferenceWithRawResponse:
        """The deferred inference API."""
        from .deferred_inference import DeferredInferenceWithRawResponse

        return DeferredInferenceWithRawResponse(self._client.deferred_inference)

    @property
    def dev_workstations(self) -> DevWorkstationsWithRawResponse:
        """The dev workstations API."""
        from .dev_workstations import DevWorkstationsWithRawResponse

        return DevWorkstationsWithRawResponse(self._client.dev_workstations)

    @property
    def dev_workstations_agent_chat(self) -> DevWorkstationsAgentChatWithRawResponse:
        """The dev workstations agent chat API."""
        from .dev_workstations_agent_chat import DevWorkstationsAgentChatWithRawResponse

        return DevWorkstationsAgentChatWithRawResponse(
            self._client.dev_workstations_agent_chat
        )

    @property
    def dev_workstations_ai(self) -> DevWorkstationsAiWithRawResponse:
        """The dev workstations ai API."""
        from .dev_workstations_ai import DevWorkstationsAiWithRawResponse

        return DevWorkstationsAiWithRawResponse(self._client.dev_workstations_ai)

    @property
    def dev_workstations_audit(self) -> DevWorkstationsAuditWithRawResponse:
        """The dev workstations audit API."""
        from .dev_workstations_audit import DevWorkstationsAuditWithRawResponse

        return DevWorkstationsAuditWithRawResponse(self._client.dev_workstations_audit)

    @property
    def dev_workstations_egress_flows(
        self,
    ) -> DevWorkstationsEgressFlowsWithRawResponse:
        """The dev workstations egress flows API."""
        from .dev_workstations_egress_flows import (
            DevWorkstationsEgressFlowsWithRawResponse,
        )

        return DevWorkstationsEgressFlowsWithRawResponse(
            self._client.dev_workstations_egress_flows
        )

    @property
    def dev_workstations_files(self) -> DevWorkstationsFilesWithRawResponse:
        """The dev workstations files API."""
        from .dev_workstations_files import DevWorkstationsFilesWithRawResponse

        return DevWorkstationsFilesWithRawResponse(self._client.dev_workstations_files)

    @property
    def dev_workstations_forgejo(self) -> DevWorkstationsForgejoWithRawResponse:
        """The dev workstations forgejo API."""
        from .dev_workstations_forgejo import DevWorkstationsForgejoWithRawResponse

        return DevWorkstationsForgejoWithRawResponse(
            self._client.dev_workstations_forgejo
        )

    @property
    def dev_workstations_git_ops(self) -> DevWorkstationsGitOpsWithRawResponse:
        """The dev workstations git ops API."""
        from .dev_workstations_git_ops import DevWorkstationsGitOpsWithRawResponse

        return DevWorkstationsGitOpsWithRawResponse(
            self._client.dev_workstations_git_ops
        )

    @property
    def dev_workstations_metrics(self) -> DevWorkstationsMetricsWithRawResponse:
        """The dev workstations metrics API."""
        from .dev_workstations_metrics import DevWorkstationsMetricsWithRawResponse

        return DevWorkstationsMetricsWithRawResponse(
            self._client.dev_workstations_metrics
        )

    @property
    def dev_workstations_preview_ports(
        self,
    ) -> DevWorkstationsPreviewPortsWithRawResponse:
        """The dev workstations preview ports API."""
        from .dev_workstations_preview_ports import (
            DevWorkstationsPreviewPortsWithRawResponse,
        )

        return DevWorkstationsPreviewPortsWithRawResponse(
            self._client.dev_workstations_preview_ports
        )

    @property
    def dev_workstations_preview_proxy(
        self,
    ) -> DevWorkstationsPreviewProxyWithRawResponse:
        """The dev workstations preview proxy API."""
        from .dev_workstations_preview_proxy import (
            DevWorkstationsPreviewProxyWithRawResponse,
        )

        return DevWorkstationsPreviewProxyWithRawResponse(
            self._client.dev_workstations_preview_proxy
        )

    @property
    def dev_workstations_repositories(
        self,
    ) -> DevWorkstationsRepositoriesWithRawResponse:
        """The dev workstations repositories API."""
        from .dev_workstations_repositories import (
            DevWorkstationsRepositoriesWithRawResponse,
        )

        return DevWorkstationsRepositoriesWithRawResponse(
            self._client.dev_workstations_repositories
        )

    @property
    def dev_workstations_scm(self) -> DevWorkstationsScmWithRawResponse:
        """The dev workstations scm API."""
        from .dev_workstations_scm import DevWorkstationsScmWithRawResponse

        return DevWorkstationsScmWithRawResponse(self._client.dev_workstations_scm)

    @property
    def dev_workstations_scm_credential(
        self,
    ) -> DevWorkstationsScmCredentialWithRawResponse:
        """The dev workstations scm credential API."""
        from .dev_workstations_scm_credential import (
            DevWorkstationsScmCredentialWithRawResponse,
        )

        return DevWorkstationsScmCredentialWithRawResponse(
            self._client.dev_workstations_scm_credential
        )

    @property
    def dev_workstations_skill_registries(
        self,
    ) -> DevWorkstationsSkillRegistriesWithRawResponse:
        """The dev workstations skill registries API."""
        from .dev_workstations_skill_registries import (
            DevWorkstationsSkillRegistriesWithRawResponse,
        )

        return DevWorkstationsSkillRegistriesWithRawResponse(
            self._client.dev_workstations_skill_registries
        )

    @property
    def domain_verifications(self) -> DomainVerificationsWithRawResponse:
        """The domain verifications API."""
        from .domain_verifications import DomainVerificationsWithRawResponse

        return DomainVerificationsWithRawResponse(self._client.domain_verifications)

    @property
    def egress(self) -> EgressWithRawResponse:
        """The egress API."""
        from .egress import EgressWithRawResponse

        return EgressWithRawResponse(self._client.egress)

    @property
    def faker_create_schema(self) -> FakerCreateSchemaWithRawResponse:
        """The faker create schema API."""
        from .faker_create_schema import FakerCreateSchemaWithRawResponse

        return FakerCreateSchemaWithRawResponse(self._client.faker_create_schema)

    @property
    def faker_create_table(self) -> FakerCreateTableWithRawResponse:
        """The faker create table API."""
        from .faker_create_table import FakerCreateTableWithRawResponse

        return FakerCreateTableWithRawResponse(self._client.faker_create_table)

    @property
    def faker_create_table_structured(
        self,
    ) -> FakerCreateTableStructuredWithRawResponse:
        """The faker create table structured API."""
        from .faker_create_table_structured import (
            FakerCreateTableStructuredWithRawResponse,
        )

        return FakerCreateTableStructuredWithRawResponse(
            self._client.faker_create_table_structured
        )

    @property
    def faker_delete_schema(self) -> FakerDeleteSchemaWithRawResponse:
        """The faker delete schema API."""
        from .faker_delete_schema import FakerDeleteSchemaWithRawResponse

        return FakerDeleteSchemaWithRawResponse(self._client.faker_delete_schema)

    @property
    def faker_delete_schema_preview(self) -> FakerDeleteSchemaPreviewWithRawResponse:
        """The faker delete schema preview API."""
        from .faker_delete_schema_preview import FakerDeleteSchemaPreviewWithRawResponse

        return FakerDeleteSchemaPreviewWithRawResponse(
            self._client.faker_delete_schema_preview
        )

    @property
    def faker_delete_table(self) -> FakerDeleteTableWithRawResponse:
        """The faker delete table API."""
        from .faker_delete_table import FakerDeleteTableWithRawResponse

        return FakerDeleteTableWithRawResponse(self._client.faker_delete_table)

    @property
    def faker_delete_table_preview(self) -> FakerDeleteTablePreviewWithRawResponse:
        """The faker delete table preview API."""
        from .faker_delete_table_preview import FakerDeleteTablePreviewWithRawResponse

        return FakerDeleteTablePreviewWithRawResponse(
            self._client.faker_delete_table_preview
        )

    @property
    def faker_get_field_types(self) -> FakerGetFieldTypesWithRawResponse:
        """The faker get field types API."""
        from .faker_get_field_types import FakerGetFieldTypesWithRawResponse

        return FakerGetFieldTypesWithRawResponse(self._client.faker_get_field_types)

    @property
    def faker_get_schemas(self) -> FakerGetSchemasWithRawResponse:
        """The faker get schemas API."""
        from .faker_get_schemas import FakerGetSchemasWithRawResponse

        return FakerGetSchemasWithRawResponse(self._client.faker_get_schemas)

    @property
    def faker_get_table(self) -> FakerGetTableWithRawResponse:
        """The faker get table API."""
        from .faker_get_table import FakerGetTableWithRawResponse

        return FakerGetTableWithRawResponse(self._client.faker_get_table)

    @property
    def faker_get_tables(self) -> FakerGetTablesWithRawResponse:
        """The faker get tables API."""
        from .faker_get_tables import FakerGetTablesWithRawResponse

        return FakerGetTablesWithRawResponse(self._client.faker_get_tables)

    @property
    def faker_update_table(self) -> FakerUpdateTableWithRawResponse:
        """The faker update table API."""
        from .faker_update_table import FakerUpdateTableWithRawResponse

        return FakerUpdateTableWithRawResponse(self._client.faker_update_table)

    @property
    def flink_artifacts(self) -> FlinkArtifactsWithRawResponse:
        """The flink artifacts API."""
        from .flink_artifacts import FlinkArtifactsWithRawResponse

        return FlinkArtifactsWithRawResponse(self._client.flink_artifacts)

    @property
    def flink_deployments(self) -> FlinkDeploymentsWithRawResponse:
        """The flink deployments API."""
        from .flink_deployments import FlinkDeploymentsWithRawResponse

        return FlinkDeploymentsWithRawResponse(self._client.flink_deployments)

    @property
    def flink_jobs(self) -> FlinkJobsWithRawResponse:
        """The flink jobs API."""
        from .flink_jobs import FlinkJobsWithRawResponse

        return FlinkJobsWithRawResponse(self._client.flink_jobs)

    @property
    def flink_savepoints(self) -> FlinkSavepointsWithRawResponse:
        """The flink savepoints API."""
        from .flink_savepoints import FlinkSavepointsWithRawResponse

        return FlinkSavepointsWithRawResponse(self._client.flink_savepoints)

    @property
    def flink_sql(self) -> FlinkSqlWithRawResponse:
        """The flink sql API."""
        from .flink_sql import FlinkSqlWithRawResponse

        return FlinkSqlWithRawResponse(self._client.flink_sql)

    @property
    def forgejo_runners(self) -> ForgejoRunnersWithRawResponse:
        """The forgejo runners API."""
        from .forgejo_runners import ForgejoRunnersWithRawResponse

        return ForgejoRunnersWithRawResponse(self._client.forgejo_runners)

    @property
    def get_data_container(self) -> GetDataContainerWithRawResponse:
        """The get data container API."""
        from .get_data_container import GetDataContainerWithRawResponse

        return GetDataContainerWithRawResponse(self._client.get_data_container)

    @property
    def get_invitation_access(self) -> GetInvitationAccessWithRawResponse:
        """The get invitation access API."""
        from .get_invitation_access import GetInvitationAccessWithRawResponse

        return GetInvitationAccessWithRawResponse(self._client.get_invitation_access)

    @property
    def get_invitation_preview(self) -> GetInvitationPreviewWithRawResponse:
        """The get invitation preview API."""
        from .get_invitation_preview import GetInvitationPreviewWithRawResponse

        return GetInvitationPreviewWithRawResponse(self._client.get_invitation_preview)

    @property
    def get_signup_page_copy(self) -> GetSignupPageCopyWithRawResponse:
        """The get signup page copy API."""
        from .get_signup_page_copy import GetSignupPageCopyWithRawResponse

        return GetSignupPageCopyWithRawResponse(self._client.get_signup_page_copy)

    @property
    def get_signup_page_settings(self) -> GetSignupPageSettingsWithRawResponse:
        """The get signup page settings API."""
        from .get_signup_page_settings import GetSignupPageSettingsWithRawResponse

        return GetSignupPageSettingsWithRawResponse(
            self._client.get_signup_page_settings
        )

    @property
    def git_hub_runners(self) -> GitHubRunnersWithRawResponse:
        """The git hub runners API."""
        from .git_hub_runners import GitHubRunnersWithRawResponse

        return GitHubRunnersWithRawResponse(self._client.git_hub_runners)

    @property
    def handlers(self) -> HandlersWithRawResponse:
        """The handlers API."""
        from .handlers import HandlersWithRawResponse

        return HandlersWithRawResponse(self._client.handlers)

    @property
    def harbors(self) -> HarborsWithRawResponse:
        """The harbors API."""
        from .harbors import HarborsWithRawResponse

        return HarborsWithRawResponse(self._client.harbors)

    @property
    def helm_conversion(self) -> HelmConversionWithRawResponse:
        """The helm conversion API."""
        from .helm_conversion import HelmConversionWithRawResponse

        return HelmConversionWithRawResponse(self._client.helm_conversion)

    @property
    def hf_key_value_caches(self) -> HfKeyValueCachesWithRawResponse:
        """The hf key value caches API."""
        from .hf_key_value_caches import HfKeyValueCachesWithRawResponse

        return HfKeyValueCachesWithRawResponse(self._client.hf_key_value_caches)

    @property
    def hf_rabbit_mqs(self) -> HfRabbitMqsWithRawResponse:
        """The hf rabbit mqs API."""
        from .hf_rabbit_mqs import HfRabbitMqsWithRawResponse

        return HfRabbitMqsWithRawResponse(self._client.hf_rabbit_mqs)

    @property
    def iceberg_create_iceberg_data_container(
        self,
    ) -> IcebergCreateIcebergDataContainerWithRawResponse:
        """The iceberg create iceberg data container API."""
        from .iceberg_create_iceberg_data_container import (
            IcebergCreateIcebergDataContainerWithRawResponse,
        )

        return IcebergCreateIcebergDataContainerWithRawResponse(
            self._client.iceberg_create_iceberg_data_container
        )

    @property
    def iceberg_create_schema(self) -> IcebergCreateSchemaWithRawResponse:
        """The iceberg create schema API."""
        from .iceberg_create_schema import IcebergCreateSchemaWithRawResponse

        return IcebergCreateSchemaWithRawResponse(self._client.iceberg_create_schema)

    @property
    def iceberg_create_table(self) -> IcebergCreateTableWithRawResponse:
        """The iceberg create table API."""
        from .iceberg_create_table import IcebergCreateTableWithRawResponse

        return IcebergCreateTableWithRawResponse(self._client.iceberg_create_table)

    @property
    def iceberg_delete_schema(self) -> IcebergDeleteSchemaWithRawResponse:
        """The iceberg delete schema API."""
        from .iceberg_delete_schema import IcebergDeleteSchemaWithRawResponse

        return IcebergDeleteSchemaWithRawResponse(self._client.iceberg_delete_schema)

    @property
    def iceberg_delete_table(self) -> IcebergDeleteTableWithRawResponse:
        """The iceberg delete table API."""
        from .iceberg_delete_table import IcebergDeleteTableWithRawResponse

        return IcebergDeleteTableWithRawResponse(self._client.iceberg_delete_table)

    @property
    def iceberg_get_iceberg_data_container(
        self,
    ) -> IcebergGetIcebergDataContainerWithRawResponse:
        """The iceberg get iceberg data container API."""
        from .iceberg_get_iceberg_data_container import (
            IcebergGetIcebergDataContainerWithRawResponse,
        )

        return IcebergGetIcebergDataContainerWithRawResponse(
            self._client.iceberg_get_iceberg_data_container
        )

    @property
    def iceberg_get_schemas(self) -> IcebergGetSchemasWithRawResponse:
        """The iceberg get schemas API."""
        from .iceberg_get_schemas import IcebergGetSchemasWithRawResponse

        return IcebergGetSchemasWithRawResponse(self._client.iceberg_get_schemas)

    @property
    def iceberg_get_table_columns(self) -> IcebergGetTableColumnsWithRawResponse:
        """The iceberg get table columns API."""
        from .iceberg_get_table_columns import IcebergGetTableColumnsWithRawResponse

        return IcebergGetTableColumnsWithRawResponse(
            self._client.iceberg_get_table_columns
        )

    @property
    def iceberg_get_tables(self) -> IcebergGetTablesWithRawResponse:
        """The iceberg get tables API."""
        from .iceberg_get_tables import IcebergGetTablesWithRawResponse

        return IcebergGetTablesWithRawResponse(self._client.iceberg_get_tables)

    @property
    def iceberg_health(self) -> IcebergHealthWithRawResponse:
        """The iceberg health API."""
        from .iceberg_health import IcebergHealthWithRawResponse

        return IcebergHealthWithRawResponse(self._client.iceberg_health)

    @property
    def iceberg_optimize(self) -> IcebergOptimizeWithRawResponse:
        """The iceberg optimize API."""
        from .iceberg_optimize import IcebergOptimizeWithRawResponse

        return IcebergOptimizeWithRawResponse(self._client.iceberg_optimize)

    @property
    def identity_providers(self) -> IdentityProvidersWithRawResponse:
        """The identity providers API."""
        from .identity_providers import IdentityProvidersWithRawResponse

        return IdentityProvidersWithRawResponse(self._client.identity_providers)

    @property
    def image_trust(self) -> ImageTrustWithRawResponse:
        """The image trust API."""
        from .image_trust import ImageTrustWithRawResponse

        return ImageTrustWithRawResponse(self._client.image_trust)

    @property
    def inventory(self) -> InventoryWithRawResponse:
        """The inventory API."""
        from .inventory import InventoryWithRawResponse

        return InventoryWithRawResponse(self._client.inventory)

    @property
    def kafka_accesses(self) -> KafkaAccessesWithRawResponse:
        """The kafka accesses API."""
        from .kafka_accesses import KafkaAccessesWithRawResponse

        return KafkaAccessesWithRawResponse(self._client.kafka_accesses)

    @property
    def kafka_clients(self) -> KafkaClientsWithRawResponse:
        """The kafka clients API."""
        from .kafka_clients import KafkaClientsWithRawResponse

        return KafkaClientsWithRawResponse(self._client.kafka_clients)

    @property
    def kafka_consumer_groups(self) -> KafkaConsumerGroupsWithRawResponse:
        """The kafka consumer groups API."""
        from .kafka_consumer_groups import KafkaConsumerGroupsWithRawResponse

        return KafkaConsumerGroupsWithRawResponse(self._client.kafka_consumer_groups)

    @property
    def kafka_messages(self) -> KafkaMessagesWithRawResponse:
        """The kafka messages API."""
        from .kafka_messages import KafkaMessagesWithRawResponse

        return KafkaMessagesWithRawResponse(self._client.kafka_messages)

    @property
    def kafka_replication(self) -> KafkaReplicationWithRawResponse:
        """The kafka replication API."""
        from .kafka_replication import KafkaReplicationWithRawResponse

        return KafkaReplicationWithRawResponse(self._client.kafka_replication)

    @property
    def kafka_schemas(self) -> KafkaSchemasWithRawResponse:
        """The kafka schemas API."""
        from .kafka_schemas import KafkaSchemasWithRawResponse

        return KafkaSchemasWithRawResponse(self._client.kafka_schemas)

    @property
    def kafka_services(self) -> KafkaServicesWithRawResponse:
        """The kafka services API."""
        from .kafka_services import KafkaServicesWithRawResponse

        return KafkaServicesWithRawResponse(self._client.kafka_services)

    @property
    def kafka_topics(self) -> KafkaTopicsWithRawResponse:
        """The kafka topics API."""
        from .kafka_topics import KafkaTopicsWithRawResponse

        return KafkaTopicsWithRawResponse(self._client.kafka_topics)

    @property
    def list_identity_providers(self) -> ListIdentityProvidersWithRawResponse:
        """The list identity providers API."""
        from .list_identity_providers import ListIdentityProvidersWithRawResponse

        return ListIdentityProvidersWithRawResponse(
            self._client.list_identity_providers
        )

    @property
    def list_invitations(self) -> ListInvitationsWithRawResponse:
        """The list invitations API."""
        from .list_invitations import ListInvitationsWithRawResponse

        return ListInvitationsWithRawResponse(self._client.list_invitations)

    @property
    def llm_credits(self) -> LlmCreditsWithRawResponse:
        """The llm credits API."""
        from .llm_credits import LlmCreditsWithRawResponse

        return LlmCreditsWithRawResponse(self._client.llm_credits)

    @property
    def llm_token_budgets(self) -> LlmTokenBudgetsWithRawResponse:
        """The llm token budgets API."""
        from .llm_token_budgets import LlmTokenBudgetsWithRawResponse

        return LlmTokenBudgetsWithRawResponse(self._client.llm_token_budgets)

    @property
    def log_investigations(self) -> LogInvestigationsWithRawResponse:
        """The log investigations API."""
        from .log_investigations import LogInvestigationsWithRawResponse

        return LogInvestigationsWithRawResponse(self._client.log_investigations)

    @property
    def managed_postgre_sq_ls(self) -> ManagedPostgreSqLsWithRawResponse:
        """The managed postgre sq ls API."""
        from .managed_postgre_sq_ls import ManagedPostgreSqLsWithRawResponse

        return ManagedPostgreSqLsWithRawResponse(self._client.managed_postgre_sq_ls)

    @property
    def managed_postgre_sql_users(self) -> ManagedPostgreSqlUsersWithRawResponse:
        """The managed postgre sql users API."""
        from .managed_postgre_sql_users import ManagedPostgreSqlUsersWithRawResponse

        return ManagedPostgreSqlUsersWithRawResponse(
            self._client.managed_postgre_sql_users
        )

    @property
    def managed_postgresql_backups(self) -> ManagedPostgresqlBackupsWithRawResponse:
        """The managed postgresql backups API."""
        from .managed_postgresql_backups import ManagedPostgresqlBackupsWithRawResponse

        return ManagedPostgresqlBackupsWithRawResponse(
            self._client.managed_postgresql_backups
        )

    @property
    def managed_postgresql_identity_login(
        self,
    ) -> ManagedPostgresqlIdentityLoginWithRawResponse:
        """The managed postgresql identity login API."""
        from .managed_postgresql_identity_login import (
            ManagedPostgresqlIdentityLoginWithRawResponse,
        )

        return ManagedPostgresqlIdentityLoginWithRawResponse(
            self._client.managed_postgresql_identity_login
        )

    @property
    def managed_postgresql_imports(self) -> ManagedPostgresqlImportsWithRawResponse:
        """The managed postgresql imports API."""
        from .managed_postgresql_imports import ManagedPostgresqlImportsWithRawResponse

        return ManagedPostgresqlImportsWithRawResponse(
            self._client.managed_postgresql_imports
        )

    @property
    def manifests(self) -> ManifestsWithRawResponse:
        """The manifests API."""
        from .manifests import ManifestsWithRawResponse

        return ManifestsWithRawResponse(self._client.manifests)

    @property
    def model_catalog(self) -> ModelCatalogWithRawResponse:
        """The model catalog API."""
        from .model_catalog import ModelCatalogWithRawResponse

        return ModelCatalogWithRawResponse(self._client.model_catalog)

    @property
    def model_serving(self) -> ModelServingWithRawResponse:
        """The model serving API."""
        from .model_serving import ModelServingWithRawResponse

        return ModelServingWithRawResponse(self._client.model_serving)

    @property
    def monitoring(self) -> MonitoringWithRawResponse:
        """The monitoring API."""
        from .monitoring import MonitoringWithRawResponse

        return MonitoringWithRawResponse(self._client.monitoring)

    @property
    def network_map(self) -> NetworkMapWithRawResponse:
        """The network map API."""
        from .network_map import NetworkMapWithRawResponse

        return NetworkMapWithRawResponse(self._client.network_map)

    @property
    def nextflow(self) -> NextflowWithRawResponse:
        """The nextflow API."""
        from .nextflow import NextflowWithRawResponse

        return NextflowWithRawResponse(self._client.nextflow)

    @property
    def ontology(self) -> OntologyWithRawResponse:
        """The ontology API."""
        from .ontology import OntologyWithRawResponse

        return OntologyWithRawResponse(self._client.ontology)

    @property
    def open_data(self) -> OpenDataWithRawResponse:
        """The open data API."""
        from .open_data import OpenDataWithRawResponse

        return OpenDataWithRawResponse(self._client.open_data)

    @property
    def org_storage(self) -> OrgStorageWithRawResponse:
        """The org storage API."""
        from .org_storage import OrgStorageWithRawResponse

        return OrgStorageWithRawResponse(self._client.org_storage)

    @property
    def organization_features(self) -> OrganizationFeaturesWithRawResponse:
        """The organization features API."""
        from .organization_features import OrganizationFeaturesWithRawResponse

        return OrganizationFeaturesWithRawResponse(self._client.organization_features)

    @property
    def organizations(self) -> OrganizationsWithRawResponse:
        """The organizations API."""
        from .organizations import OrganizationsWithRawResponse

        return OrganizationsWithRawResponse(self._client.organizations)

    @property
    def orgs(self) -> OrgsWithRawResponse:
        """The orgs API."""
        from .orgs import OrgsWithRawResponse

        return OrgsWithRawResponse(self._client.orgs)

    @property
    def petite_requete(self) -> PetiteRequeteWithRawResponse:
        """The petite requete API."""
        from .petite_requete import PetiteRequeteWithRawResponse

        return PetiteRequeteWithRawResponse(self._client.petite_requete)

    @property
    def pipelines(self) -> PipelinesWithRawResponse:
        """The pipelines API."""
        from .pipelines import PipelinesWithRawResponse

        return PipelinesWithRawResponse(self._client.pipelines)

    @property
    def placement_groups(self) -> PlacementGroupsWithRawResponse:
        """The placement groups API."""
        from .placement_groups import PlacementGroupsWithRawResponse

        return PlacementGroupsWithRawResponse(self._client.placement_groups)

    @property
    def postgresql_create_postgresql_data_container(
        self,
    ) -> PostgresqlCreatePostgresqlDataContainerWithRawResponse:
        """The postgresql create postgresql data container API."""
        from .postgresql_create_postgresql_data_container import (
            PostgresqlCreatePostgresqlDataContainerWithRawResponse,
        )

        return PostgresqlCreatePostgresqlDataContainerWithRawResponse(
            self._client.postgresql_create_postgresql_data_container
        )

    @property
    def postgresql_get_postgresql_data_container(
        self,
    ) -> PostgresqlGetPostgresqlDataContainerWithRawResponse:
        """The postgresql get postgresql data container API."""
        from .postgresql_get_postgresql_data_container import (
            PostgresqlGetPostgresqlDataContainerWithRawResponse,
        )

        return PostgresqlGetPostgresqlDataContainerWithRawResponse(
            self._client.postgresql_get_postgresql_data_container
        )

    @property
    def quotas(self) -> QuotasWithRawResponse:
        """The quotas API."""
        from .quotas import QuotasWithRawResponse

        return QuotasWithRawResponse(self._client.quotas)

    @property
    def red_team(self) -> RedTeamWithRawResponse:
        """The red team API."""
        from .red_team import RedTeamWithRawResponse

        return RedTeamWithRawResponse(self._client.red_team)

    @property
    def redeem_invitation(self) -> RedeemInvitationWithRawResponse:
        """The redeem invitation API."""
        from .redeem_invitation import RedeemInvitationWithRawResponse

        return RedeemInvitationWithRawResponse(self._client.redeem_invitation)

    @property
    def register_invitation(self) -> RegisterInvitationWithRawResponse:
        """The register invitation API."""
        from .register_invitation import RegisterInvitationWithRawResponse

        return RegisterInvitationWithRawResponse(self._client.register_invitation)

    @property
    def registries(self) -> RegistriesWithRawResponse:
        """The registries API."""
        from .registries import RegistriesWithRawResponse

        return RegistriesWithRawResponse(self._client.registries)

    @property
    def registry_projects(self) -> RegistryProjectsWithRawResponse:
        """The registry projects API."""
        from .registry_projects import RegistryProjectsWithRawResponse

        return RegistryProjectsWithRawResponse(self._client.registry_projects)

    @property
    def registry_views(self) -> RegistryViewsWithRawResponse:
        """The registry views API."""
        from .registry_views import RegistryViewsWithRawResponse

        return RegistryViewsWithRawResponse(self._client.registry_views)

    @property
    def resend_invitation(self) -> ResendInvitationWithRawResponse:
        """The resend invitation API."""
        from .resend_invitation import ResendInvitationWithRawResponse

        return ResendInvitationWithRawResponse(self._client.resend_invitation)

    @property
    def revoke_invitation(self) -> RevokeInvitationWithRawResponse:
        """The revoke invitation API."""
        from .revoke_invitation import RevokeInvitationWithRawResponse

        return RevokeInvitationWithRawResponse(self._client.revoke_invitation)

    @property
    def s3_long_lived_keys(self) -> S3LongLivedKeysWithRawResponse:
        """The s3 long lived keys API."""
        from .s3_long_lived_keys import S3LongLivedKeysWithRawResponse

        return S3LongLivedKeysWithRawResponse(self._client.s3_long_lived_keys)

    @property
    def s3_sessions(self) -> S3SessionsWithRawResponse:
        """The s3 sessions API."""
        from .s3_sessions import S3SessionsWithRawResponse

        return S3SessionsWithRawResponse(self._client.s3_sessions)

    @property
    def sapience_resources(self) -> SapienceResourcesWithRawResponse:
        """The sapience resources API."""
        from .sapience_resources import SapienceResourcesWithRawResponse

        return SapienceResourcesWithRawResponse(self._client.sapience_resources)

    @property
    def secrets(self) -> SecretsWithRawResponse:
        """The secrets API."""
        from .secrets import SecretsWithRawResponse

        return SecretsWithRawResponse(self._client.secrets)

    @property
    def security(self) -> SecurityWithRawResponse:
        """The security API."""
        from .security import SecurityWithRawResponse

        return SecurityWithRawResponse(self._client.security)

    @property
    def security_policies(self) -> SecurityPoliciesWithRawResponse:
        """The security policies API."""
        from .security_policies import SecurityPoliciesWithRawResponse

        return SecurityPoliciesWithRawResponse(self._client.security_policies)

    @property
    def service_accounts(self) -> ServiceAccountsWithRawResponse:
        """The service accounts API."""
        from .service_accounts import ServiceAccountsWithRawResponse

        return ServiceAccountsWithRawResponse(self._client.service_accounts)

    @property
    def service_links(self) -> ServiceLinksWithRawResponse:
        """The service links API."""
        from .service_links import ServiceLinksWithRawResponse

        return ServiceLinksWithRawResponse(self._client.service_links)

    @property
    def sftp(self) -> SftpWithRawResponse:
        """The sftp API."""
        from .sftp import SftpWithRawResponse

        return SftpWithRawResponse(self._client.sftp)

    @property
    def shared_models(self) -> SharedModelsWithRawResponse:
        """The shared models API."""
        from .shared_models import SharedModelsWithRawResponse

        return SharedModelsWithRawResponse(self._client.shared_models)

    @property
    def stream_connectors(self) -> StreamConnectorsWithRawResponse:
        """The stream connectors API."""
        from .stream_connectors import StreamConnectorsWithRawResponse

        return StreamConnectorsWithRawResponse(self._client.stream_connectors)

    @property
    def super_catalog_exposure_handlers(
        self,
    ) -> SuperCatalogExposureHandlersWithRawResponse:
        """The super catalog exposure handlers API."""
        from .super_catalog_exposure_handlers import (
            SuperCatalogExposureHandlersWithRawResponse,
        )

        return SuperCatalogExposureHandlersWithRawResponse(
            self._client.super_catalog_exposure_handlers
        )

    @property
    def super_catalog_handlers(self) -> SuperCatalogHandlersWithRawResponse:
        """The super catalog handlers API."""
        from .super_catalog_handlers import SuperCatalogHandlersWithRawResponse

        return SuperCatalogHandlersWithRawResponse(self._client.super_catalog_handlers)

    @property
    def super_data_access_handlers(self) -> SuperDataAccessHandlersWithRawResponse:
        """The super data access handlers API."""
        from .super_data_access_handlers import SuperDataAccessHandlersWithRawResponse

        return SuperDataAccessHandlersWithRawResponse(
            self._client.super_data_access_handlers
        )

    @property
    def super_internet_exposure_handlers(
        self,
    ) -> SuperInternetExposureHandlersWithRawResponse:
        """The super internet exposure handlers API."""
        from .super_internet_exposure_handlers import (
            SuperInternetExposureHandlersWithRawResponse,
        )

        return SuperInternetExposureHandlersWithRawResponse(
            self._client.super_internet_exposure_handlers
        )

    @property
    def super_organizations_list_users(
        self,
    ) -> SuperOrganizationsListUsersWithRawResponse:
        """The super organizations list users API."""
        from .super_organizations_list_users import (
            SuperOrganizationsListUsersWithRawResponse,
        )

        return SuperOrganizationsListUsersWithRawResponse(
            self._client.super_organizations_list_users
        )

    @property
    def super_resource_groups_handlers(
        self,
    ) -> SuperResourceGroupsHandlersWithRawResponse:
        """The super resource groups handlers API."""
        from .super_resource_groups_handlers import (
            SuperResourceGroupsHandlersWithRawResponse,
        )

        return SuperResourceGroupsHandlersWithRawResponse(
            self._client.super_resource_groups_handlers
        )

    @property
    def super_search_handlers(self) -> SuperSearchHandlersWithRawResponse:
        """The super search handlers API."""
        from .super_search_handlers import SuperSearchHandlersWithRawResponse

        return SuperSearchHandlersWithRawResponse(self._client.super_search_handlers)

    @property
    def support(self) -> SupportWithRawResponse:
        """The support API."""
        from .support import SupportWithRawResponse

        return SupportWithRawResponse(self._client.support)

    @property
    def table_classifications(self) -> TableClassificationsWithRawResponse:
        """The table classifications API."""
        from .table_classifications import TableClassificationsWithRawResponse

        return TableClassificationsWithRawResponse(self._client.table_classifications)

    @property
    def tags(self) -> TagsWithRawResponse:
        """The tags API."""
        from .tags import TagsWithRawResponse

        return TagsWithRawResponse(self._client.tags)

    @property
    def terraform_registry(self) -> TerraformRegistryWithRawResponse:
        """The terraform registry API."""
        from .terraform_registry import TerraformRegistryWithRawResponse

        return TerraformRegistryWithRawResponse(self._client.terraform_registry)

    @property
    def token_usage(self) -> TokenUsageWithRawResponse:
        """The token usage API."""
        from .token_usage import TokenUsageWithRawResponse

        return TokenUsageWithRawResponse(self._client.token_usage)

    @property
    def tool_servers(self) -> ToolServersWithRawResponse:
        """The tool servers API."""
        from .tool_servers import ToolServersWithRawResponse

        return ToolServersWithRawResponse(self._client.tool_servers)

    @property
    def trino_connectors(self) -> TrinoConnectorsWithRawResponse:
        """The trino connectors API."""
        from .trino_connectors import TrinoConnectorsWithRawResponse

        return TrinoConnectorsWithRawResponse(self._client.trino_connectors)

    @property
    def unified_catalog(self) -> UnifiedCatalogWithRawResponse:
        """The unified catalog API."""
        from .unified_catalog import UnifiedCatalogWithRawResponse

        return UnifiedCatalogWithRawResponse(self._client.unified_catalog)

    @property
    def update_invitation_access(self) -> UpdateInvitationAccessWithRawResponse:
        """The update invitation access API."""
        from .update_invitation_access import UpdateInvitationAccessWithRawResponse

        return UpdateInvitationAccessWithRawResponse(
            self._client.update_invitation_access
        )

    @property
    def user_attributes(self) -> UserAttributesWithRawResponse:
        """The user attributes API."""
        from .user_attributes import UserAttributesWithRawResponse

        return UserAttributesWithRawResponse(self._client.user_attributes)

    @property
    def user_pools(self) -> UserPoolsWithRawResponse:
        """The user pools API."""
        from .user_pools import UserPoolsWithRawResponse

        return UserPoolsWithRawResponse(self._client.user_pools)

    @property
    def verify_signup_request(self) -> VerifySignupRequestWithRawResponse:
        """The verify signup request API."""
        from .verify_signup_request import VerifySignupRequestWithRawResponse

        return VerifySignupRequestWithRawResponse(self._client.verify_signup_request)

    @property
    def virtual_desktops(self) -> VirtualDesktopsWithRawResponse:
        """The virtual desktops API."""
        from .virtual_desktops import VirtualDesktopsWithRawResponse

        return VirtualDesktopsWithRawResponse(self._client.virtual_desktops)

    @property
    def virtual_machine_users(self) -> VirtualMachineUsersWithRawResponse:
        """The virtual machine users API."""
        from .virtual_machine_users import VirtualMachineUsersWithRawResponse

        return VirtualMachineUsersWithRawResponse(self._client.virtual_machine_users)

    @property
    def virtual_machines(self) -> VirtualMachinesWithRawResponse:
        """The virtual machines API."""
        from .virtual_machines import VirtualMachinesWithRawResponse

        return VirtualMachinesWithRawResponse(self._client.virtual_machines)

    @property
    def volume_backends(self) -> VolumeBackendsWithRawResponse:
        """The volume backends API."""
        from .volume_backends import VolumeBackendsWithRawResponse

        return VolumeBackendsWithRawResponse(self._client.volume_backends)

    @property
    def volume_backups(self) -> VolumeBackupsWithRawResponse:
        """The volume backups API."""
        from .volume_backups import VolumeBackupsWithRawResponse

        return VolumeBackupsWithRawResponse(self._client.volume_backups)

    @property
    def volumes(self) -> VolumesWithRawResponse:
        """The volumes API."""
        from .volumes import VolumesWithRawResponse

        return VolumesWithRawResponse(self._client.volumes)

    @property
    def workload_security(self) -> WorkloadSecurityWithRawResponse:
        """The workload security API."""
        from .workload_security import WorkloadSecurityWithRawResponse

        return WorkloadSecurityWithRawResponse(self._client.workload_security)

    @property
    def workstation_templates(self) -> WorkstationTemplatesWithRawResponse:
        """The workstation templates API."""
        from .workstation_templates import WorkstationTemplatesWithRawResponse

        return WorkstationTemplatesWithRawResponse(self._client.workstation_templates)

    @property
    def yggdrasil(self) -> YggdrasilWithRawResponse:
        """The yggdrasil API."""
        from .yggdrasil import YggdrasilWithRawResponse

        return YggdrasilWithRawResponse(self._client.yggdrasil)


class AsyncHyperfluid:
    """Asyncio Hyperfluid API client.

    Credentials and the base URL default to the ``HYPERFLUID_API_KEY`` and
    ``HYPERFLUID_BASE_URL`` environment variables.

    Example
    -------
    ::

        from hyperfluid import AsyncHyperfluid

        async with AsyncHyperfluid(api_key="your-api-key") as client:
            pass  # Access the generated resources through client.
    """

    _cfg: Configuration
    _httpx_client: httpx.AsyncClient
    _owns_httpx_client: bool

    def __init__(
        self,
        *,
        api_key: str | None = None,
        base_url: str | httpx.URL | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
        default_headers: t.Mapping[str, str] | None = None,
        http_client: httpx.AsyncClient | None = None,
        token_provider: TokenProvider | None = None,
        middleware: t.Sequence[AsyncMiddleware] | None = None,
    ) -> None:
        """Creates a client.

        :param api_key: The token of the API, read from ``HYPERFLUID_API_KEY`` when ``None``.
        :param base_url: Defaults to ``HYPERFLUID_BASE_URL``; one of them is required.
        :param timeout: Of each attempt, in seconds (60 by default); ``None`` waits.
        :param max_retries: Retries of a failed idempotent request (2 by default).
        :param default_headers: Sent with every request.
        :param http_client: The ``httpx`` client to send requests with, left open by :meth:`close`.
        :param token_provider: Called before each request for a fresh bearer token,
            such as an OAuth2 access token; it wins over ``api_key``.
        :param middleware: Wraps every HTTP attempt: caching, logging, signing.
        """
        self._cfg = _configuration(
            api_key=api_key,
            base_url=base_url,
            timeout=timeout,
            max_retries=max_retries,
            default_headers=default_headers,
            token_provider=token_provider,
        )
        self._cfg.async_middleware = list(middleware or ())
        self._owns_httpx_client = http_client is None
        self._httpx_client = (
            http_client
            if http_client is not None
            else httpx.AsyncClient(timeout=self._cfg.timeout)
        )

    def with_options(
        self,
        *,
        api_key: str | None = None,
        base_url: str | httpx.URL | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
        default_headers: t.Mapping[str, str] | None = None,
    ) -> AsyncHyperfluid:
        """A copy of this client with these options changed, sharing its connection pool.

        ``client.with_options(max_retries=0).items.list()`` changes them for one call.
        """
        cfg = dataclasses.replace(self._cfg)
        if api_key is not None:
            cfg.bearer_access_token = api_key
        if base_url is not None:
            cfg.base_path = str(base_url).rstrip("/")
        if not isinstance(timeout, Unset):
            cfg.timeout = timeout
        if max_retries is not None:
            cfg.max_retries = max_retries
        if default_headers is not None:
            cfg.default_headers = {**cfg.default_headers, **default_headers}
        clone = AsyncHyperfluid.__new__(AsyncHyperfluid)
        clone._cfg = cfg
        clone._httpx_client = self._httpx_client
        clone._owns_httpx_client = False
        return clone

    @property
    def with_raw_response(self) -> AsyncHyperfluidWithRawResponse:
        """The resources, whose methods return an :class:`APIResponse` with the status and headers."""
        return AsyncHyperfluidWithRawResponse(self)

    async def aclose(self) -> None:
        """Closes the connection pool, unless it is the ``http_client`` given."""
        if self._owns_httpx_client:
            await self._httpx_client.aclose()

    async def __aenter__(self) -> AsyncHyperfluid:
        return self

    async def __aexit__(self, *exc_info: object) -> None:
        await self.aclose()

    @functools.cached_property
    def accept_invitation(self) -> AsyncAcceptInvitation:
        """The accept invitation API."""
        from .accept_invitation import AsyncAcceptInvitation

        return AsyncAcceptInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def access_requests(self) -> AsyncAccessRequests:
        """The access requests API."""
        from .access_requests import AsyncAccessRequests

        return AsyncAccessRequests(self._cfg, self._httpx_client)

    @functools.cached_property
    def account(self) -> AsyncAccount:
        """The account API."""
        from .account import AsyncAccount

        return AsyncAccount(self._cfg, self._httpx_client)

    @functools.cached_property
    def agent_verdicts(self) -> AsyncAgentVerdicts:
        """The agent verdicts API."""
        from .agent_verdicts import AsyncAgentVerdicts

        return AsyncAgentVerdicts(self._cfg, self._httpx_client)

    @functools.cached_property
    def ai_agents(self) -> AsyncAiAgents:
        """The ai agents API."""
        from .ai_agents import AsyncAiAgents

        return AsyncAiAgents(self._cfg, self._httpx_client)

    @functools.cached_property
    def airflow_connections(self) -> AsyncAirflowConnections:
        """The airflow connections API."""
        from .airflow_connections import AsyncAirflowConnections

        return AsyncAirflowConnections(self._cfg, self._httpx_client)

    @functools.cached_property
    def airflows(self) -> AsyncAirflows:
        """The airflows API."""
        from .airflows import AsyncAirflows

        return AsyncAirflows(self._cfg, self._httpx_client)

    @functools.cached_property
    def alert_rule_templates(self) -> AsyncAlertRuleTemplates:
        """The alert rule templates API."""
        from .alert_rule_templates import AsyncAlertRuleTemplates

        return AsyncAlertRuleTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def alert_rules(self) -> AsyncAlertRules:
        """The alert rules API."""
        from .alert_rules import AsyncAlertRules

        return AsyncAlertRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def alerting_matrix_bots(self) -> AsyncAlertingMatrixBots:
        """The alerting matrix bots API."""
        from .alerting_matrix_bots import AsyncAlertingMatrixBots

        return AsyncAlertingMatrixBots(self._cfg, self._httpx_client)

    @functools.cached_property
    def alerting_settings(self) -> AsyncAlertingSettings:
        """The alerting settings API."""
        from .alerting_settings import AsyncAlertingSettings

        return AsyncAlertingSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def api_keys(self) -> AsyncApiKeys:
        """The api keys API."""
        from .api_keys import AsyncApiKeys

        return AsyncApiKeys(self._cfg, self._httpx_client)

    @functools.cached_property
    def app_instances(self) -> AsyncAppInstances:
        """The app instances API."""
        from .app_instances import AsyncAppInstances

        return AsyncAppInstances(self._cfg, self._httpx_client)

    @functools.cached_property
    def app_templates(self) -> AsyncAppTemplates:
        """The app templates API."""
        from .app_templates import AsyncAppTemplates

        return AsyncAppTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def argo_cd(self) -> AsyncArgoCd:
        """The argo cd API."""
        from .argo_cd import AsyncArgoCd

        return AsyncArgoCd(self._cfg, self._httpx_client)

    @functools.cached_property
    def atlas(self) -> AsyncAtlas:
        """The atlas API."""
        from .atlas import AsyncAtlas

        return AsyncAtlas(self._cfg, self._httpx_client)

    @functools.cached_property
    def audit_logs(self) -> AsyncAuditLogs:
        """The audit logs API."""
        from .audit_logs import AsyncAuditLogs

        return AsyncAuditLogs(self._cfg, self._httpx_client)

    @functools.cached_property
    def authorization(self) -> AsyncAuthorization:
        """The authorization API."""
        from .authorization import AsyncAuthorization

        return AsyncAuthorization(self._cfg, self._httpx_client)

    @functools.cached_property
    def backup_targets(self) -> AsyncBackupTargets:
        """The backup targets API."""
        from .backup_targets import AsyncBackupTargets

        return AsyncBackupTargets(self._cfg, self._httpx_client)

    @functools.cached_property
    def bifrost(self) -> AsyncBifrost:
        """The bifrost API."""
        from .bifrost import AsyncBifrost

        return AsyncBifrost(self._cfg, self._httpx_client)

    @functools.cached_property
    def buckets(self) -> AsyncBuckets:
        """The buckets API."""
        from .buckets import AsyncBuckets

        return AsyncBuckets(self._cfg, self._httpx_client)

    @functools.cached_property
    def changelogs(self) -> AsyncChangelogs:
        """The changelogs API."""
        from .changelogs import AsyncChangelogs

        return AsyncChangelogs(self._cfg, self._httpx_client)

    @functools.cached_property
    def check_name_availability(self) -> AsyncCheckNameAvailability:
        """The check name availability API."""
        from .check_name_availability import AsyncCheckNameAvailability

        return AsyncCheckNameAvailability(self._cfg, self._httpx_client)

    @functools.cached_property
    def ci_runners(self) -> AsyncCiRunners:
        """The ci runners API."""
        from .ci_runners import AsyncCiRunners

        return AsyncCiRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def cli(self) -> AsyncCli:
        """The cli API."""
        from .cli import AsyncCli

        return AsyncCli(self._cfg, self._httpx_client)

    @functools.cached_property
    def code(self) -> AsyncCode:
        """The code API."""
        from .code import AsyncCode

        return AsyncCode(self._cfg, self._httpx_client)

    @functools.cached_property
    def compute_docks(self) -> AsyncComputeDocks:
        """The compute docks API."""
        from .compute_docks import AsyncComputeDocks

        return AsyncComputeDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def console_config(self) -> AsyncConsoleConfig:
        """The console config API."""
        from .console_config import AsyncConsoleConfig

        return AsyncConsoleConfig(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps(self) -> AsyncContainerApps:
        """The container apps API."""
        from .container_apps import AsyncContainerApps

        return AsyncContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps_git_source(self) -> AsyncContainerAppsGitSource:
        """The container apps git source API."""
        from .container_apps_git_source import AsyncContainerAppsGitSource

        return AsyncContainerAppsGitSource(self._cfg, self._httpx_client)

    @functools.cached_property
    def converters(self) -> AsyncConverters:
        """The converters API."""
        from .converters import AsyncConverters

        return AsyncConverters(self._cfg, self._httpx_client)

    @functools.cached_property
    def crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable:
        """The crate hf console inbound http handlers data containers iceberg clone table API."""
        from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
            AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        )

        return AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers:
        """The crate hf console inbound http handlers data docks data containers handlers API."""
        from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
            AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        )

        return AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def create_invitation(self) -> AsyncCreateInvitation:
        """The create invitation API."""
        from .create_invitation import AsyncCreateInvitation

        return AsyncCreateInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def create_invitation_link(self) -> AsyncCreateInvitationLink:
        """The create invitation link API."""
        from .create_invitation_link import AsyncCreateInvitationLink

        return AsyncCreateInvitationLink(self._cfg, self._httpx_client)

    @functools.cached_property
    def create_signup_request(self) -> AsyncCreateSignupRequest:
        """The create signup request API."""
        from .create_signup_request import AsyncCreateSignupRequest

        return AsyncCreateSignupRequest(self._cfg, self._httpx_client)

    @functools.cached_property
    def dashboards(self) -> AsyncDashboards:
        """The dashboards API."""
        from .dashboards import AsyncDashboards

        return AsyncDashboards(self._cfg, self._httpx_client)

    @functools.cached_property
    def data_docks(self) -> AsyncDataDocks:
        """The data docks API."""
        from .data_docks import AsyncDataDocks

        return AsyncDataDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def decisions(self) -> AsyncDecisions:
        """The decisions API."""
        from .decisions import AsyncDecisions

        return AsyncDecisions(self._cfg, self._httpx_client)

    @functools.cached_property
    def decline_invitation(self) -> AsyncDeclineInvitation:
        """The decline invitation API."""
        from .decline_invitation import AsyncDeclineInvitation

        return AsyncDeclineInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def deferred_inference(self) -> AsyncDeferredInference:
        """The deferred inference API."""
        from .deferred_inference import AsyncDeferredInference

        return AsyncDeferredInference(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations(self) -> AsyncDevWorkstations:
        """The dev workstations API."""
        from .dev_workstations import AsyncDevWorkstations

        return AsyncDevWorkstations(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_agent_chat(self) -> AsyncDevWorkstationsAgentChat:
        """The dev workstations agent chat API."""
        from .dev_workstations_agent_chat import AsyncDevWorkstationsAgentChat

        return AsyncDevWorkstationsAgentChat(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_ai(self) -> AsyncDevWorkstationsAi:
        """The dev workstations ai API."""
        from .dev_workstations_ai import AsyncDevWorkstationsAi

        return AsyncDevWorkstationsAi(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_audit(self) -> AsyncDevWorkstationsAudit:
        """The dev workstations audit API."""
        from .dev_workstations_audit import AsyncDevWorkstationsAudit

        return AsyncDevWorkstationsAudit(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_egress_flows(self) -> AsyncDevWorkstationsEgressFlows:
        """The dev workstations egress flows API."""
        from .dev_workstations_egress_flows import AsyncDevWorkstationsEgressFlows

        return AsyncDevWorkstationsEgressFlows(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_files(self) -> AsyncDevWorkstationsFiles:
        """The dev workstations files API."""
        from .dev_workstations_files import AsyncDevWorkstationsFiles

        return AsyncDevWorkstationsFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_forgejo(self) -> AsyncDevWorkstationsForgejo:
        """The dev workstations forgejo API."""
        from .dev_workstations_forgejo import AsyncDevWorkstationsForgejo

        return AsyncDevWorkstationsForgejo(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_git_ops(self) -> AsyncDevWorkstationsGitOps:
        """The dev workstations git ops API."""
        from .dev_workstations_git_ops import AsyncDevWorkstationsGitOps

        return AsyncDevWorkstationsGitOps(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_metrics(self) -> AsyncDevWorkstationsMetrics:
        """The dev workstations metrics API."""
        from .dev_workstations_metrics import AsyncDevWorkstationsMetrics

        return AsyncDevWorkstationsMetrics(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_preview_ports(self) -> AsyncDevWorkstationsPreviewPorts:
        """The dev workstations preview ports API."""
        from .dev_workstations_preview_ports import AsyncDevWorkstationsPreviewPorts

        return AsyncDevWorkstationsPreviewPorts(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_preview_proxy(self) -> AsyncDevWorkstationsPreviewProxy:
        """The dev workstations preview proxy API."""
        from .dev_workstations_preview_proxy import AsyncDevWorkstationsPreviewProxy

        return AsyncDevWorkstationsPreviewProxy(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_repositories(self) -> AsyncDevWorkstationsRepositories:
        """The dev workstations repositories API."""
        from .dev_workstations_repositories import AsyncDevWorkstationsRepositories

        return AsyncDevWorkstationsRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_scm(self) -> AsyncDevWorkstationsScm:
        """The dev workstations scm API."""
        from .dev_workstations_scm import AsyncDevWorkstationsScm

        return AsyncDevWorkstationsScm(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_scm_credential(self) -> AsyncDevWorkstationsScmCredential:
        """The dev workstations scm credential API."""
        from .dev_workstations_scm_credential import AsyncDevWorkstationsScmCredential

        return AsyncDevWorkstationsScmCredential(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations_skill_registries(self) -> AsyncDevWorkstationsSkillRegistries:
        """The dev workstations skill registries API."""
        from .dev_workstations_skill_registries import (
            AsyncDevWorkstationsSkillRegistries,
        )

        return AsyncDevWorkstationsSkillRegistries(self._cfg, self._httpx_client)

    @functools.cached_property
    def domain_verifications(self) -> AsyncDomainVerifications:
        """The domain verifications API."""
        from .domain_verifications import AsyncDomainVerifications

        return AsyncDomainVerifications(self._cfg, self._httpx_client)

    @functools.cached_property
    def egress(self) -> AsyncEgress:
        """The egress API."""
        from .egress import AsyncEgress

        return AsyncEgress(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_schema(self) -> AsyncFakerCreateSchema:
        """The faker create schema API."""
        from .faker_create_schema import AsyncFakerCreateSchema

        return AsyncFakerCreateSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_table(self) -> AsyncFakerCreateTable:
        """The faker create table API."""
        from .faker_create_table import AsyncFakerCreateTable

        return AsyncFakerCreateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_create_table_structured(self) -> AsyncFakerCreateTableStructured:
        """The faker create table structured API."""
        from .faker_create_table_structured import AsyncFakerCreateTableStructured

        return AsyncFakerCreateTableStructured(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_schema(self) -> AsyncFakerDeleteSchema:
        """The faker delete schema API."""
        from .faker_delete_schema import AsyncFakerDeleteSchema

        return AsyncFakerDeleteSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_schema_preview(self) -> AsyncFakerDeleteSchemaPreview:
        """The faker delete schema preview API."""
        from .faker_delete_schema_preview import AsyncFakerDeleteSchemaPreview

        return AsyncFakerDeleteSchemaPreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_table(self) -> AsyncFakerDeleteTable:
        """The faker delete table API."""
        from .faker_delete_table import AsyncFakerDeleteTable

        return AsyncFakerDeleteTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_delete_table_preview(self) -> AsyncFakerDeleteTablePreview:
        """The faker delete table preview API."""
        from .faker_delete_table_preview import AsyncFakerDeleteTablePreview

        return AsyncFakerDeleteTablePreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_field_types(self) -> AsyncFakerGetFieldTypes:
        """The faker get field types API."""
        from .faker_get_field_types import AsyncFakerGetFieldTypes

        return AsyncFakerGetFieldTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_schemas(self) -> AsyncFakerGetSchemas:
        """The faker get schemas API."""
        from .faker_get_schemas import AsyncFakerGetSchemas

        return AsyncFakerGetSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_table(self) -> AsyncFakerGetTable:
        """The faker get table API."""
        from .faker_get_table import AsyncFakerGetTable

        return AsyncFakerGetTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_get_tables(self) -> AsyncFakerGetTables:
        """The faker get tables API."""
        from .faker_get_tables import AsyncFakerGetTables

        return AsyncFakerGetTables(self._cfg, self._httpx_client)

    @functools.cached_property
    def faker_update_table(self) -> AsyncFakerUpdateTable:
        """The faker update table API."""
        from .faker_update_table import AsyncFakerUpdateTable

        return AsyncFakerUpdateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_artifacts(self) -> AsyncFlinkArtifacts:
        """The flink artifacts API."""
        from .flink_artifacts import AsyncFlinkArtifacts

        return AsyncFlinkArtifacts(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_deployments(self) -> AsyncFlinkDeployments:
        """The flink deployments API."""
        from .flink_deployments import AsyncFlinkDeployments

        return AsyncFlinkDeployments(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_jobs(self) -> AsyncFlinkJobs:
        """The flink jobs API."""
        from .flink_jobs import AsyncFlinkJobs

        return AsyncFlinkJobs(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_savepoints(self) -> AsyncFlinkSavepoints:
        """The flink savepoints API."""
        from .flink_savepoints import AsyncFlinkSavepoints

        return AsyncFlinkSavepoints(self._cfg, self._httpx_client)

    @functools.cached_property
    def flink_sql(self) -> AsyncFlinkSql:
        """The flink sql API."""
        from .flink_sql import AsyncFlinkSql

        return AsyncFlinkSql(self._cfg, self._httpx_client)

    @functools.cached_property
    def forgejo_runners(self) -> AsyncForgejoRunners:
        """The forgejo runners API."""
        from .forgejo_runners import AsyncForgejoRunners

        return AsyncForgejoRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_data_container(self) -> AsyncGetDataContainer:
        """The get data container API."""
        from .get_data_container import AsyncGetDataContainer

        return AsyncGetDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_invitation_access(self) -> AsyncGetInvitationAccess:
        """The get invitation access API."""
        from .get_invitation_access import AsyncGetInvitationAccess

        return AsyncGetInvitationAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_invitation_preview(self) -> AsyncGetInvitationPreview:
        """The get invitation preview API."""
        from .get_invitation_preview import AsyncGetInvitationPreview

        return AsyncGetInvitationPreview(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_signup_page_copy(self) -> AsyncGetSignupPageCopy:
        """The get signup page copy API."""
        from .get_signup_page_copy import AsyncGetSignupPageCopy

        return AsyncGetSignupPageCopy(self._cfg, self._httpx_client)

    @functools.cached_property
    def get_signup_page_settings(self) -> AsyncGetSignupPageSettings:
        """The get signup page settings API."""
        from .get_signup_page_settings import AsyncGetSignupPageSettings

        return AsyncGetSignupPageSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def git_hub_runners(self) -> AsyncGitHubRunners:
        """The git hub runners API."""
        from .git_hub_runners import AsyncGitHubRunners

        return AsyncGitHubRunners(self._cfg, self._httpx_client)

    @functools.cached_property
    def handlers(self) -> AsyncHandlers:
        """The handlers API."""
        from .handlers import AsyncHandlers

        return AsyncHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> AsyncHarbors:
        """The harbors API."""
        from .harbors import AsyncHarbors

        return AsyncHarbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def helm_conversion(self) -> AsyncHelmConversion:
        """The helm conversion API."""
        from .helm_conversion import AsyncHelmConversion

        return AsyncHelmConversion(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_key_value_caches(self) -> AsyncHfKeyValueCaches:
        """The hf key value caches API."""
        from .hf_key_value_caches import AsyncHfKeyValueCaches

        return AsyncHfKeyValueCaches(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_rabbit_mqs(self) -> AsyncHfRabbitMqs:
        """The hf rabbit mqs API."""
        from .hf_rabbit_mqs import AsyncHfRabbitMqs

        return AsyncHfRabbitMqs(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_iceberg_data_container(
        self,
    ) -> AsyncIcebergCreateIcebergDataContainer:
        """The iceberg create iceberg data container API."""
        from .iceberg_create_iceberg_data_container import (
            AsyncIcebergCreateIcebergDataContainer,
        )

        return AsyncIcebergCreateIcebergDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_schema(self) -> AsyncIcebergCreateSchema:
        """The iceberg create schema API."""
        from .iceberg_create_schema import AsyncIcebergCreateSchema

        return AsyncIcebergCreateSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_create_table(self) -> AsyncIcebergCreateTable:
        """The iceberg create table API."""
        from .iceberg_create_table import AsyncIcebergCreateTable

        return AsyncIcebergCreateTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_delete_schema(self) -> AsyncIcebergDeleteSchema:
        """The iceberg delete schema API."""
        from .iceberg_delete_schema import AsyncIcebergDeleteSchema

        return AsyncIcebergDeleteSchema(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_delete_table(self) -> AsyncIcebergDeleteTable:
        """The iceberg delete table API."""
        from .iceberg_delete_table import AsyncIcebergDeleteTable

        return AsyncIcebergDeleteTable(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_iceberg_data_container(self) -> AsyncIcebergGetIcebergDataContainer:
        """The iceberg get iceberg data container API."""
        from .iceberg_get_iceberg_data_container import (
            AsyncIcebergGetIcebergDataContainer,
        )

        return AsyncIcebergGetIcebergDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_schemas(self) -> AsyncIcebergGetSchemas:
        """The iceberg get schemas API."""
        from .iceberg_get_schemas import AsyncIcebergGetSchemas

        return AsyncIcebergGetSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_table_columns(self) -> AsyncIcebergGetTableColumns:
        """The iceberg get table columns API."""
        from .iceberg_get_table_columns import AsyncIcebergGetTableColumns

        return AsyncIcebergGetTableColumns(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_get_tables(self) -> AsyncIcebergGetTables:
        """The iceberg get tables API."""
        from .iceberg_get_tables import AsyncIcebergGetTables

        return AsyncIcebergGetTables(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_health(self) -> AsyncIcebergHealth:
        """The iceberg health API."""
        from .iceberg_health import AsyncIcebergHealth

        return AsyncIcebergHealth(self._cfg, self._httpx_client)

    @functools.cached_property
    def iceberg_optimize(self) -> AsyncIcebergOptimize:
        """The iceberg optimize API."""
        from .iceberg_optimize import AsyncIcebergOptimize

        return AsyncIcebergOptimize(self._cfg, self._httpx_client)

    @functools.cached_property
    def identity_providers(self) -> AsyncIdentityProviders:
        """The identity providers API."""
        from .identity_providers import AsyncIdentityProviders

        return AsyncIdentityProviders(self._cfg, self._httpx_client)

    @functools.cached_property
    def image_trust(self) -> AsyncImageTrust:
        """The image trust API."""
        from .image_trust import AsyncImageTrust

        return AsyncImageTrust(self._cfg, self._httpx_client)

    @functools.cached_property
    def inventory(self) -> AsyncInventory:
        """The inventory API."""
        from .inventory import AsyncInventory

        return AsyncInventory(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_accesses(self) -> AsyncKafkaAccesses:
        """The kafka accesses API."""
        from .kafka_accesses import AsyncKafkaAccesses

        return AsyncKafkaAccesses(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_clients(self) -> AsyncKafkaClients:
        """The kafka clients API."""
        from .kafka_clients import AsyncKafkaClients

        return AsyncKafkaClients(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_consumer_groups(self) -> AsyncKafkaConsumerGroups:
        """The kafka consumer groups API."""
        from .kafka_consumer_groups import AsyncKafkaConsumerGroups

        return AsyncKafkaConsumerGroups(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_messages(self) -> AsyncKafkaMessages:
        """The kafka messages API."""
        from .kafka_messages import AsyncKafkaMessages

        return AsyncKafkaMessages(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_replication(self) -> AsyncKafkaReplication:
        """The kafka replication API."""
        from .kafka_replication import AsyncKafkaReplication

        return AsyncKafkaReplication(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_schemas(self) -> AsyncKafkaSchemas:
        """The kafka schemas API."""
        from .kafka_schemas import AsyncKafkaSchemas

        return AsyncKafkaSchemas(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_services(self) -> AsyncKafkaServices:
        """The kafka services API."""
        from .kafka_services import AsyncKafkaServices

        return AsyncKafkaServices(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_topics(self) -> AsyncKafkaTopics:
        """The kafka topics API."""
        from .kafka_topics import AsyncKafkaTopics

        return AsyncKafkaTopics(self._cfg, self._httpx_client)

    @functools.cached_property
    def list_identity_providers(self) -> AsyncListIdentityProviders:
        """The list identity providers API."""
        from .list_identity_providers import AsyncListIdentityProviders

        return AsyncListIdentityProviders(self._cfg, self._httpx_client)

    @functools.cached_property
    def list_invitations(self) -> AsyncListInvitations:
        """The list invitations API."""
        from .list_invitations import AsyncListInvitations

        return AsyncListInvitations(self._cfg, self._httpx_client)

    @functools.cached_property
    def llm_credits(self) -> AsyncLlmCredits:
        """The llm credits API."""
        from .llm_credits import AsyncLlmCredits

        return AsyncLlmCredits(self._cfg, self._httpx_client)

    @functools.cached_property
    def llm_token_budgets(self) -> AsyncLlmTokenBudgets:
        """The llm token budgets API."""
        from .llm_token_budgets import AsyncLlmTokenBudgets

        return AsyncLlmTokenBudgets(self._cfg, self._httpx_client)

    @functools.cached_property
    def log_investigations(self) -> AsyncLogInvestigations:
        """The log investigations API."""
        from .log_investigations import AsyncLogInvestigations

        return AsyncLogInvestigations(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgre_sq_ls(self) -> AsyncManagedPostgreSqLs:
        """The managed postgre sq ls API."""
        from .managed_postgre_sq_ls import AsyncManagedPostgreSqLs

        return AsyncManagedPostgreSqLs(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgre_sql_users(self) -> AsyncManagedPostgreSqlUsers:
        """The managed postgre sql users API."""
        from .managed_postgre_sql_users import AsyncManagedPostgreSqlUsers

        return AsyncManagedPostgreSqlUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_backups(self) -> AsyncManagedPostgresqlBackups:
        """The managed postgresql backups API."""
        from .managed_postgresql_backups import AsyncManagedPostgresqlBackups

        return AsyncManagedPostgresqlBackups(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_identity_login(self) -> AsyncManagedPostgresqlIdentityLogin:
        """The managed postgresql identity login API."""
        from .managed_postgresql_identity_login import (
            AsyncManagedPostgresqlIdentityLogin,
        )

        return AsyncManagedPostgresqlIdentityLogin(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresql_imports(self) -> AsyncManagedPostgresqlImports:
        """The managed postgresql imports API."""
        from .managed_postgresql_imports import AsyncManagedPostgresqlImports

        return AsyncManagedPostgresqlImports(self._cfg, self._httpx_client)

    @functools.cached_property
    def manifests(self) -> AsyncManifests:
        """The manifests API."""
        from .manifests import AsyncManifests

        return AsyncManifests(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_catalog(self) -> AsyncModelCatalog:
        """The model catalog API."""
        from .model_catalog import AsyncModelCatalog

        return AsyncModelCatalog(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_serving(self) -> AsyncModelServing:
        """The model serving API."""
        from .model_serving import AsyncModelServing

        return AsyncModelServing(self._cfg, self._httpx_client)

    @functools.cached_property
    def monitoring(self) -> AsyncMonitoring:
        """The monitoring API."""
        from .monitoring import AsyncMonitoring

        return AsyncMonitoring(self._cfg, self._httpx_client)

    @functools.cached_property
    def network_map(self) -> AsyncNetworkMap:
        """The network map API."""
        from .network_map import AsyncNetworkMap

        return AsyncNetworkMap(self._cfg, self._httpx_client)

    @functools.cached_property
    def nextflow(self) -> AsyncNextflow:
        """The nextflow API."""
        from .nextflow import AsyncNextflow

        return AsyncNextflow(self._cfg, self._httpx_client)

    @functools.cached_property
    def ontology(self) -> AsyncOntology:
        """The ontology API."""
        from .ontology import AsyncOntology

        return AsyncOntology(self._cfg, self._httpx_client)

    @functools.cached_property
    def open_data(self) -> AsyncOpenData:
        """The open data API."""
        from .open_data import AsyncOpenData

        return AsyncOpenData(self._cfg, self._httpx_client)

    @functools.cached_property
    def org_storage(self) -> AsyncOrgStorage:
        """The org storage API."""
        from .org_storage import AsyncOrgStorage

        return AsyncOrgStorage(self._cfg, self._httpx_client)

    @functools.cached_property
    def organization_features(self) -> AsyncOrganizationFeatures:
        """The organization features API."""
        from .organization_features import AsyncOrganizationFeatures

        return AsyncOrganizationFeatures(self._cfg, self._httpx_client)

    @functools.cached_property
    def organizations(self) -> AsyncOrganizations:
        """The organizations API."""
        from .organizations import AsyncOrganizations

        return AsyncOrganizations(self._cfg, self._httpx_client)

    @functools.cached_property
    def orgs(self) -> AsyncOrgs:
        """The orgs API."""
        from .orgs import AsyncOrgs

        return AsyncOrgs(self._cfg, self._httpx_client)

    @functools.cached_property
    def petite_requete(self) -> AsyncPetiteRequete:
        """The petite requete API."""
        from .petite_requete import AsyncPetiteRequete

        return AsyncPetiteRequete(self._cfg, self._httpx_client)

    @functools.cached_property
    def pipelines(self) -> AsyncPipelines:
        """The pipelines API."""
        from .pipelines import AsyncPipelines

        return AsyncPipelines(self._cfg, self._httpx_client)

    @functools.cached_property
    def placement_groups(self) -> AsyncPlacementGroups:
        """The placement groups API."""
        from .placement_groups import AsyncPlacementGroups

        return AsyncPlacementGroups(self._cfg, self._httpx_client)

    @functools.cached_property
    def postgresql_create_postgresql_data_container(
        self,
    ) -> AsyncPostgresqlCreatePostgresqlDataContainer:
        """The postgresql create postgresql data container API."""
        from .postgresql_create_postgresql_data_container import (
            AsyncPostgresqlCreatePostgresqlDataContainer,
        )

        return AsyncPostgresqlCreatePostgresqlDataContainer(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def postgresql_get_postgresql_data_container(
        self,
    ) -> AsyncPostgresqlGetPostgresqlDataContainer:
        """The postgresql get postgresql data container API."""
        from .postgresql_get_postgresql_data_container import (
            AsyncPostgresqlGetPostgresqlDataContainer,
        )

        return AsyncPostgresqlGetPostgresqlDataContainer(self._cfg, self._httpx_client)

    @functools.cached_property
    def quotas(self) -> AsyncQuotas:
        """The quotas API."""
        from .quotas import AsyncQuotas

        return AsyncQuotas(self._cfg, self._httpx_client)

    @functools.cached_property
    def red_team(self) -> AsyncRedTeam:
        """The red team API."""
        from .red_team import AsyncRedTeam

        return AsyncRedTeam(self._cfg, self._httpx_client)

    @functools.cached_property
    def redeem_invitation(self) -> AsyncRedeemInvitation:
        """The redeem invitation API."""
        from .redeem_invitation import AsyncRedeemInvitation

        return AsyncRedeemInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def register_invitation(self) -> AsyncRegisterInvitation:
        """The register invitation API."""
        from .register_invitation import AsyncRegisterInvitation

        return AsyncRegisterInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def registries(self) -> AsyncRegistries:
        """The registries API."""
        from .registries import AsyncRegistries

        return AsyncRegistries(self._cfg, self._httpx_client)

    @functools.cached_property
    def registry_projects(self) -> AsyncRegistryProjects:
        """The registry projects API."""
        from .registry_projects import AsyncRegistryProjects

        return AsyncRegistryProjects(self._cfg, self._httpx_client)

    @functools.cached_property
    def registry_views(self) -> AsyncRegistryViews:
        """The registry views API."""
        from .registry_views import AsyncRegistryViews

        return AsyncRegistryViews(self._cfg, self._httpx_client)

    @functools.cached_property
    def resend_invitation(self) -> AsyncResendInvitation:
        """The resend invitation API."""
        from .resend_invitation import AsyncResendInvitation

        return AsyncResendInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def revoke_invitation(self) -> AsyncRevokeInvitation:
        """The revoke invitation API."""
        from .revoke_invitation import AsyncRevokeInvitation

        return AsyncRevokeInvitation(self._cfg, self._httpx_client)

    @functools.cached_property
    def s3_long_lived_keys(self) -> AsyncS3LongLivedKeys:
        """The s3 long lived keys API."""
        from .s3_long_lived_keys import AsyncS3LongLivedKeys

        return AsyncS3LongLivedKeys(self._cfg, self._httpx_client)

    @functools.cached_property
    def s3_sessions(self) -> AsyncS3Sessions:
        """The s3 sessions API."""
        from .s3_sessions import AsyncS3Sessions

        return AsyncS3Sessions(self._cfg, self._httpx_client)

    @functools.cached_property
    def sapience_resources(self) -> AsyncSapienceResources:
        """The sapience resources API."""
        from .sapience_resources import AsyncSapienceResources

        return AsyncSapienceResources(self._cfg, self._httpx_client)

    @functools.cached_property
    def secrets(self) -> AsyncSecrets:
        """The secrets API."""
        from .secrets import AsyncSecrets

        return AsyncSecrets(self._cfg, self._httpx_client)

    @functools.cached_property
    def security(self) -> AsyncSecurity:
        """The security API."""
        from .security import AsyncSecurity

        return AsyncSecurity(self._cfg, self._httpx_client)

    @functools.cached_property
    def security_policies(self) -> AsyncSecurityPolicies:
        """The security policies API."""
        from .security_policies import AsyncSecurityPolicies

        return AsyncSecurityPolicies(self._cfg, self._httpx_client)

    @functools.cached_property
    def service_accounts(self) -> AsyncServiceAccounts:
        """The service accounts API."""
        from .service_accounts import AsyncServiceAccounts

        return AsyncServiceAccounts(self._cfg, self._httpx_client)

    @functools.cached_property
    def service_links(self) -> AsyncServiceLinks:
        """The service links API."""
        from .service_links import AsyncServiceLinks

        return AsyncServiceLinks(self._cfg, self._httpx_client)

    @functools.cached_property
    def sftp(self) -> AsyncSftp:
        """The sftp API."""
        from .sftp import AsyncSftp

        return AsyncSftp(self._cfg, self._httpx_client)

    @functools.cached_property
    def shared_models(self) -> AsyncSharedModels:
        """The shared models API."""
        from .shared_models import AsyncSharedModels

        return AsyncSharedModels(self._cfg, self._httpx_client)

    @functools.cached_property
    def stream_connectors(self) -> AsyncStreamConnectors:
        """The stream connectors API."""
        from .stream_connectors import AsyncStreamConnectors

        return AsyncStreamConnectors(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_catalog_exposure_handlers(self) -> AsyncSuperCatalogExposureHandlers:
        """The super catalog exposure handlers API."""
        from .super_catalog_exposure_handlers import AsyncSuperCatalogExposureHandlers

        return AsyncSuperCatalogExposureHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_catalog_handlers(self) -> AsyncSuperCatalogHandlers:
        """The super catalog handlers API."""
        from .super_catalog_handlers import AsyncSuperCatalogHandlers

        return AsyncSuperCatalogHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_data_access_handlers(self) -> AsyncSuperDataAccessHandlers:
        """The super data access handlers API."""
        from .super_data_access_handlers import AsyncSuperDataAccessHandlers

        return AsyncSuperDataAccessHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_internet_exposure_handlers(self) -> AsyncSuperInternetExposureHandlers:
        """The super internet exposure handlers API."""
        from .super_internet_exposure_handlers import AsyncSuperInternetExposureHandlers

        return AsyncSuperInternetExposureHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_organizations_list_users(self) -> AsyncSuperOrganizationsListUsers:
        """The super organizations list users API."""
        from .super_organizations_list_users import AsyncSuperOrganizationsListUsers

        return AsyncSuperOrganizationsListUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_resource_groups_handlers(self) -> AsyncSuperResourceGroupsHandlers:
        """The super resource groups handlers API."""
        from .super_resource_groups_handlers import AsyncSuperResourceGroupsHandlers

        return AsyncSuperResourceGroupsHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def super_search_handlers(self) -> AsyncSuperSearchHandlers:
        """The super search handlers API."""
        from .super_search_handlers import AsyncSuperSearchHandlers

        return AsyncSuperSearchHandlers(self._cfg, self._httpx_client)

    @functools.cached_property
    def support(self) -> AsyncSupport:
        """The support API."""
        from .support import AsyncSupport

        return AsyncSupport(self._cfg, self._httpx_client)

    @functools.cached_property
    def table_classifications(self) -> AsyncTableClassifications:
        """The table classifications API."""
        from .table_classifications import AsyncTableClassifications

        return AsyncTableClassifications(self._cfg, self._httpx_client)

    @functools.cached_property
    def tags(self) -> AsyncTags:
        """The tags API."""
        from .tags import AsyncTags

        return AsyncTags(self._cfg, self._httpx_client)

    @functools.cached_property
    def terraform_registry(self) -> AsyncTerraformRegistry:
        """The terraform registry API."""
        from .terraform_registry import AsyncTerraformRegistry

        return AsyncTerraformRegistry(self._cfg, self._httpx_client)

    @functools.cached_property
    def token_usage(self) -> AsyncTokenUsage:
        """The token usage API."""
        from .token_usage import AsyncTokenUsage

        return AsyncTokenUsage(self._cfg, self._httpx_client)

    @functools.cached_property
    def tool_servers(self) -> AsyncToolServers:
        """The tool servers API."""
        from .tool_servers import AsyncToolServers

        return AsyncToolServers(self._cfg, self._httpx_client)

    @functools.cached_property
    def trino_connectors(self) -> AsyncTrinoConnectors:
        """The trino connectors API."""
        from .trino_connectors import AsyncTrinoConnectors

        return AsyncTrinoConnectors(self._cfg, self._httpx_client)

    @functools.cached_property
    def unified_catalog(self) -> AsyncUnifiedCatalog:
        """The unified catalog API."""
        from .unified_catalog import AsyncUnifiedCatalog

        return AsyncUnifiedCatalog(self._cfg, self._httpx_client)

    @functools.cached_property
    def update_invitation_access(self) -> AsyncUpdateInvitationAccess:
        """The update invitation access API."""
        from .update_invitation_access import AsyncUpdateInvitationAccess

        return AsyncUpdateInvitationAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def user_attributes(self) -> AsyncUserAttributes:
        """The user attributes API."""
        from .user_attributes import AsyncUserAttributes

        return AsyncUserAttributes(self._cfg, self._httpx_client)

    @functools.cached_property
    def user_pools(self) -> AsyncUserPools:
        """The user pools API."""
        from .user_pools import AsyncUserPools

        return AsyncUserPools(self._cfg, self._httpx_client)

    @functools.cached_property
    def verify_signup_request(self) -> AsyncVerifySignupRequest:
        """The verify signup request API."""
        from .verify_signup_request import AsyncVerifySignupRequest

        return AsyncVerifySignupRequest(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_desktops(self) -> AsyncVirtualDesktops:
        """The virtual desktops API."""
        from .virtual_desktops import AsyncVirtualDesktops

        return AsyncVirtualDesktops(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_machine_users(self) -> AsyncVirtualMachineUsers:
        """The virtual machine users API."""
        from .virtual_machine_users import AsyncVirtualMachineUsers

        return AsyncVirtualMachineUsers(self._cfg, self._httpx_client)

    @functools.cached_property
    def virtual_machines(self) -> AsyncVirtualMachines:
        """The virtual machines API."""
        from .virtual_machines import AsyncVirtualMachines

        return AsyncVirtualMachines(self._cfg, self._httpx_client)

    @functools.cached_property
    def volume_backends(self) -> AsyncVolumeBackends:
        """The volume backends API."""
        from .volume_backends import AsyncVolumeBackends

        return AsyncVolumeBackends(self._cfg, self._httpx_client)

    @functools.cached_property
    def volume_backups(self) -> AsyncVolumeBackups:
        """The volume backups API."""
        from .volume_backups import AsyncVolumeBackups

        return AsyncVolumeBackups(self._cfg, self._httpx_client)

    @functools.cached_property
    def volumes(self) -> AsyncVolumes:
        """The volumes API."""
        from .volumes import AsyncVolumes

        return AsyncVolumes(self._cfg, self._httpx_client)

    @functools.cached_property
    def workload_security(self) -> AsyncWorkloadSecurity:
        """The workload security API."""
        from .workload_security import AsyncWorkloadSecurity

        return AsyncWorkloadSecurity(self._cfg, self._httpx_client)

    @functools.cached_property
    def workstation_templates(self) -> AsyncWorkstationTemplates:
        """The workstation templates API."""
        from .workstation_templates import AsyncWorkstationTemplates

        return AsyncWorkstationTemplates(self._cfg, self._httpx_client)

    @functools.cached_property
    def yggdrasil(self) -> AsyncYggdrasil:
        """The yggdrasil API."""
        from .yggdrasil import AsyncYggdrasil

        return AsyncYggdrasil(self._cfg, self._httpx_client)


class AsyncHyperfluidWithRawResponse:
    """The resources of :class:`AsyncHyperfluid`, whose methods return an :class:`APIResponse`."""

    def __init__(self, client: AsyncHyperfluid) -> None:
        self._client = client

    @property
    def accept_invitation(self) -> AsyncAcceptInvitationWithRawResponse:
        """The accept invitation API."""
        from .accept_invitation import AsyncAcceptInvitationWithRawResponse

        return AsyncAcceptInvitationWithRawResponse(self._client.accept_invitation)

    @property
    def access_requests(self) -> AsyncAccessRequestsWithRawResponse:
        """The access requests API."""
        from .access_requests import AsyncAccessRequestsWithRawResponse

        return AsyncAccessRequestsWithRawResponse(self._client.access_requests)

    @property
    def account(self) -> AsyncAccountWithRawResponse:
        """The account API."""
        from .account import AsyncAccountWithRawResponse

        return AsyncAccountWithRawResponse(self._client.account)

    @property
    def agent_verdicts(self) -> AsyncAgentVerdictsWithRawResponse:
        """The agent verdicts API."""
        from .agent_verdicts import AsyncAgentVerdictsWithRawResponse

        return AsyncAgentVerdictsWithRawResponse(self._client.agent_verdicts)

    @property
    def ai_agents(self) -> AsyncAiAgentsWithRawResponse:
        """The ai agents API."""
        from .ai_agents import AsyncAiAgentsWithRawResponse

        return AsyncAiAgentsWithRawResponse(self._client.ai_agents)

    @property
    def airflow_connections(self) -> AsyncAirflowConnectionsWithRawResponse:
        """The airflow connections API."""
        from .airflow_connections import AsyncAirflowConnectionsWithRawResponse

        return AsyncAirflowConnectionsWithRawResponse(self._client.airflow_connections)

    @property
    def airflows(self) -> AsyncAirflowsWithRawResponse:
        """The airflows API."""
        from .airflows import AsyncAirflowsWithRawResponse

        return AsyncAirflowsWithRawResponse(self._client.airflows)

    @property
    def alert_rule_templates(self) -> AsyncAlertRuleTemplatesWithRawResponse:
        """The alert rule templates API."""
        from .alert_rule_templates import AsyncAlertRuleTemplatesWithRawResponse

        return AsyncAlertRuleTemplatesWithRawResponse(self._client.alert_rule_templates)

    @property
    def alert_rules(self) -> AsyncAlertRulesWithRawResponse:
        """The alert rules API."""
        from .alert_rules import AsyncAlertRulesWithRawResponse

        return AsyncAlertRulesWithRawResponse(self._client.alert_rules)

    @property
    def alerting_matrix_bots(self) -> AsyncAlertingMatrixBotsWithRawResponse:
        """The alerting matrix bots API."""
        from .alerting_matrix_bots import AsyncAlertingMatrixBotsWithRawResponse

        return AsyncAlertingMatrixBotsWithRawResponse(self._client.alerting_matrix_bots)

    @property
    def alerting_settings(self) -> AsyncAlertingSettingsWithRawResponse:
        """The alerting settings API."""
        from .alerting_settings import AsyncAlertingSettingsWithRawResponse

        return AsyncAlertingSettingsWithRawResponse(self._client.alerting_settings)

    @property
    def api_keys(self) -> AsyncApiKeysWithRawResponse:
        """The api keys API."""
        from .api_keys import AsyncApiKeysWithRawResponse

        return AsyncApiKeysWithRawResponse(self._client.api_keys)

    @property
    def app_instances(self) -> AsyncAppInstancesWithRawResponse:
        """The app instances API."""
        from .app_instances import AsyncAppInstancesWithRawResponse

        return AsyncAppInstancesWithRawResponse(self._client.app_instances)

    @property
    def app_templates(self) -> AsyncAppTemplatesWithRawResponse:
        """The app templates API."""
        from .app_templates import AsyncAppTemplatesWithRawResponse

        return AsyncAppTemplatesWithRawResponse(self._client.app_templates)

    @property
    def argo_cd(self) -> AsyncArgoCdWithRawResponse:
        """The argo cd API."""
        from .argo_cd import AsyncArgoCdWithRawResponse

        return AsyncArgoCdWithRawResponse(self._client.argo_cd)

    @property
    def atlas(self) -> AsyncAtlasWithRawResponse:
        """The atlas API."""
        from .atlas import AsyncAtlasWithRawResponse

        return AsyncAtlasWithRawResponse(self._client.atlas)

    @property
    def audit_logs(self) -> AsyncAuditLogsWithRawResponse:
        """The audit logs API."""
        from .audit_logs import AsyncAuditLogsWithRawResponse

        return AsyncAuditLogsWithRawResponse(self._client.audit_logs)

    @property
    def authorization(self) -> AsyncAuthorizationWithRawResponse:
        """The authorization API."""
        from .authorization import AsyncAuthorizationWithRawResponse

        return AsyncAuthorizationWithRawResponse(self._client.authorization)

    @property
    def backup_targets(self) -> AsyncBackupTargetsWithRawResponse:
        """The backup targets API."""
        from .backup_targets import AsyncBackupTargetsWithRawResponse

        return AsyncBackupTargetsWithRawResponse(self._client.backup_targets)

    @property
    def bifrost(self) -> AsyncBifrostWithRawResponse:
        """The bifrost API."""
        from .bifrost import AsyncBifrostWithRawResponse

        return AsyncBifrostWithRawResponse(self._client.bifrost)

    @property
    def buckets(self) -> AsyncBucketsWithRawResponse:
        """The buckets API."""
        from .buckets import AsyncBucketsWithRawResponse

        return AsyncBucketsWithRawResponse(self._client.buckets)

    @property
    def changelogs(self) -> AsyncChangelogsWithRawResponse:
        """The changelogs API."""
        from .changelogs import AsyncChangelogsWithRawResponse

        return AsyncChangelogsWithRawResponse(self._client.changelogs)

    @property
    def check_name_availability(self) -> AsyncCheckNameAvailabilityWithRawResponse:
        """The check name availability API."""
        from .check_name_availability import AsyncCheckNameAvailabilityWithRawResponse

        return AsyncCheckNameAvailabilityWithRawResponse(
            self._client.check_name_availability
        )

    @property
    def ci_runners(self) -> AsyncCiRunnersWithRawResponse:
        """The ci runners API."""
        from .ci_runners import AsyncCiRunnersWithRawResponse

        return AsyncCiRunnersWithRawResponse(self._client.ci_runners)

    @property
    def cli(self) -> AsyncCliWithRawResponse:
        """The cli API."""
        from .cli import AsyncCliWithRawResponse

        return AsyncCliWithRawResponse(self._client.cli)

    @property
    def code(self) -> AsyncCodeWithRawResponse:
        """The code API."""
        from .code import AsyncCodeWithRawResponse

        return AsyncCodeWithRawResponse(self._client.code)

    @property
    def compute_docks(self) -> AsyncComputeDocksWithRawResponse:
        """The compute docks API."""
        from .compute_docks import AsyncComputeDocksWithRawResponse

        return AsyncComputeDocksWithRawResponse(self._client.compute_docks)

    @property
    def console_config(self) -> AsyncConsoleConfigWithRawResponse:
        """The console config API."""
        from .console_config import AsyncConsoleConfigWithRawResponse

        return AsyncConsoleConfigWithRawResponse(self._client.console_config)

    @property
    def container_apps(self) -> AsyncContainerAppsWithRawResponse:
        """The container apps API."""
        from .container_apps import AsyncContainerAppsWithRawResponse

        return AsyncContainerAppsWithRawResponse(self._client.container_apps)

    @property
    def container_apps_git_source(self) -> AsyncContainerAppsGitSourceWithRawResponse:
        """The container apps git source API."""
        from .container_apps_git_source import (
            AsyncContainerAppsGitSourceWithRawResponse,
        )

        return AsyncContainerAppsGitSourceWithRawResponse(
            self._client.container_apps_git_source
        )

    @property
    def converters(self) -> AsyncConvertersWithRawResponse:
        """The converters API."""
        from .converters import AsyncConvertersWithRawResponse

        return AsyncConvertersWithRawResponse(self._client.converters)

    @property
    def crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse:
        """The crate hf console inbound http handlers data containers iceberg clone table API."""
        from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
            AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse,
        )

        return AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse(
            self._client.crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table
        )

    @property
    def crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse:
        """The crate hf console inbound http handlers data docks data containers handlers API."""
        from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
            AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse,
        )

        return AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse(
            self._client.crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers
        )

    @property
    def create_invitation(self) -> AsyncCreateInvitationWithRawResponse:
        """The create invitation API."""
        from .create_invitation import AsyncCreateInvitationWithRawResponse

        return AsyncCreateInvitationWithRawResponse(self._client.create_invitation)

    @property
    def create_invitation_link(self) -> AsyncCreateInvitationLinkWithRawResponse:
        """The create invitation link API."""
        from .create_invitation_link import AsyncCreateInvitationLinkWithRawResponse

        return AsyncCreateInvitationLinkWithRawResponse(
            self._client.create_invitation_link
        )

    @property
    def create_signup_request(self) -> AsyncCreateSignupRequestWithRawResponse:
        """The create signup request API."""
        from .create_signup_request import AsyncCreateSignupRequestWithRawResponse

        return AsyncCreateSignupRequestWithRawResponse(
            self._client.create_signup_request
        )

    @property
    def dashboards(self) -> AsyncDashboardsWithRawResponse:
        """The dashboards API."""
        from .dashboards import AsyncDashboardsWithRawResponse

        return AsyncDashboardsWithRawResponse(self._client.dashboards)

    @property
    def data_docks(self) -> AsyncDataDocksWithRawResponse:
        """The data docks API."""
        from .data_docks import AsyncDataDocksWithRawResponse

        return AsyncDataDocksWithRawResponse(self._client.data_docks)

    @property
    def decisions(self) -> AsyncDecisionsWithRawResponse:
        """The decisions API."""
        from .decisions import AsyncDecisionsWithRawResponse

        return AsyncDecisionsWithRawResponse(self._client.decisions)

    @property
    def decline_invitation(self) -> AsyncDeclineInvitationWithRawResponse:
        """The decline invitation API."""
        from .decline_invitation import AsyncDeclineInvitationWithRawResponse

        return AsyncDeclineInvitationWithRawResponse(self._client.decline_invitation)

    @property
    def deferred_inference(self) -> AsyncDeferredInferenceWithRawResponse:
        """The deferred inference API."""
        from .deferred_inference import AsyncDeferredInferenceWithRawResponse

        return AsyncDeferredInferenceWithRawResponse(self._client.deferred_inference)

    @property
    def dev_workstations(self) -> AsyncDevWorkstationsWithRawResponse:
        """The dev workstations API."""
        from .dev_workstations import AsyncDevWorkstationsWithRawResponse

        return AsyncDevWorkstationsWithRawResponse(self._client.dev_workstations)

    @property
    def dev_workstations_agent_chat(
        self,
    ) -> AsyncDevWorkstationsAgentChatWithRawResponse:
        """The dev workstations agent chat API."""
        from .dev_workstations_agent_chat import (
            AsyncDevWorkstationsAgentChatWithRawResponse,
        )

        return AsyncDevWorkstationsAgentChatWithRawResponse(
            self._client.dev_workstations_agent_chat
        )

    @property
    def dev_workstations_ai(self) -> AsyncDevWorkstationsAiWithRawResponse:
        """The dev workstations ai API."""
        from .dev_workstations_ai import AsyncDevWorkstationsAiWithRawResponse

        return AsyncDevWorkstationsAiWithRawResponse(self._client.dev_workstations_ai)

    @property
    def dev_workstations_audit(self) -> AsyncDevWorkstationsAuditWithRawResponse:
        """The dev workstations audit API."""
        from .dev_workstations_audit import AsyncDevWorkstationsAuditWithRawResponse

        return AsyncDevWorkstationsAuditWithRawResponse(
            self._client.dev_workstations_audit
        )

    @property
    def dev_workstations_egress_flows(
        self,
    ) -> AsyncDevWorkstationsEgressFlowsWithRawResponse:
        """The dev workstations egress flows API."""
        from .dev_workstations_egress_flows import (
            AsyncDevWorkstationsEgressFlowsWithRawResponse,
        )

        return AsyncDevWorkstationsEgressFlowsWithRawResponse(
            self._client.dev_workstations_egress_flows
        )

    @property
    def dev_workstations_files(self) -> AsyncDevWorkstationsFilesWithRawResponse:
        """The dev workstations files API."""
        from .dev_workstations_files import AsyncDevWorkstationsFilesWithRawResponse

        return AsyncDevWorkstationsFilesWithRawResponse(
            self._client.dev_workstations_files
        )

    @property
    def dev_workstations_forgejo(self) -> AsyncDevWorkstationsForgejoWithRawResponse:
        """The dev workstations forgejo API."""
        from .dev_workstations_forgejo import AsyncDevWorkstationsForgejoWithRawResponse

        return AsyncDevWorkstationsForgejoWithRawResponse(
            self._client.dev_workstations_forgejo
        )

    @property
    def dev_workstations_git_ops(self) -> AsyncDevWorkstationsGitOpsWithRawResponse:
        """The dev workstations git ops API."""
        from .dev_workstations_git_ops import AsyncDevWorkstationsGitOpsWithRawResponse

        return AsyncDevWorkstationsGitOpsWithRawResponse(
            self._client.dev_workstations_git_ops
        )

    @property
    def dev_workstations_metrics(self) -> AsyncDevWorkstationsMetricsWithRawResponse:
        """The dev workstations metrics API."""
        from .dev_workstations_metrics import AsyncDevWorkstationsMetricsWithRawResponse

        return AsyncDevWorkstationsMetricsWithRawResponse(
            self._client.dev_workstations_metrics
        )

    @property
    def dev_workstations_preview_ports(
        self,
    ) -> AsyncDevWorkstationsPreviewPortsWithRawResponse:
        """The dev workstations preview ports API."""
        from .dev_workstations_preview_ports import (
            AsyncDevWorkstationsPreviewPortsWithRawResponse,
        )

        return AsyncDevWorkstationsPreviewPortsWithRawResponse(
            self._client.dev_workstations_preview_ports
        )

    @property
    def dev_workstations_preview_proxy(
        self,
    ) -> AsyncDevWorkstationsPreviewProxyWithRawResponse:
        """The dev workstations preview proxy API."""
        from .dev_workstations_preview_proxy import (
            AsyncDevWorkstationsPreviewProxyWithRawResponse,
        )

        return AsyncDevWorkstationsPreviewProxyWithRawResponse(
            self._client.dev_workstations_preview_proxy
        )

    @property
    def dev_workstations_repositories(
        self,
    ) -> AsyncDevWorkstationsRepositoriesWithRawResponse:
        """The dev workstations repositories API."""
        from .dev_workstations_repositories import (
            AsyncDevWorkstationsRepositoriesWithRawResponse,
        )

        return AsyncDevWorkstationsRepositoriesWithRawResponse(
            self._client.dev_workstations_repositories
        )

    @property
    def dev_workstations_scm(self) -> AsyncDevWorkstationsScmWithRawResponse:
        """The dev workstations scm API."""
        from .dev_workstations_scm import AsyncDevWorkstationsScmWithRawResponse

        return AsyncDevWorkstationsScmWithRawResponse(self._client.dev_workstations_scm)

    @property
    def dev_workstations_scm_credential(
        self,
    ) -> AsyncDevWorkstationsScmCredentialWithRawResponse:
        """The dev workstations scm credential API."""
        from .dev_workstations_scm_credential import (
            AsyncDevWorkstationsScmCredentialWithRawResponse,
        )

        return AsyncDevWorkstationsScmCredentialWithRawResponse(
            self._client.dev_workstations_scm_credential
        )

    @property
    def dev_workstations_skill_registries(
        self,
    ) -> AsyncDevWorkstationsSkillRegistriesWithRawResponse:
        """The dev workstations skill registries API."""
        from .dev_workstations_skill_registries import (
            AsyncDevWorkstationsSkillRegistriesWithRawResponse,
        )

        return AsyncDevWorkstationsSkillRegistriesWithRawResponse(
            self._client.dev_workstations_skill_registries
        )

    @property
    def domain_verifications(self) -> AsyncDomainVerificationsWithRawResponse:
        """The domain verifications API."""
        from .domain_verifications import AsyncDomainVerificationsWithRawResponse

        return AsyncDomainVerificationsWithRawResponse(
            self._client.domain_verifications
        )

    @property
    def egress(self) -> AsyncEgressWithRawResponse:
        """The egress API."""
        from .egress import AsyncEgressWithRawResponse

        return AsyncEgressWithRawResponse(self._client.egress)

    @property
    def faker_create_schema(self) -> AsyncFakerCreateSchemaWithRawResponse:
        """The faker create schema API."""
        from .faker_create_schema import AsyncFakerCreateSchemaWithRawResponse

        return AsyncFakerCreateSchemaWithRawResponse(self._client.faker_create_schema)

    @property
    def faker_create_table(self) -> AsyncFakerCreateTableWithRawResponse:
        """The faker create table API."""
        from .faker_create_table import AsyncFakerCreateTableWithRawResponse

        return AsyncFakerCreateTableWithRawResponse(self._client.faker_create_table)

    @property
    def faker_create_table_structured(
        self,
    ) -> AsyncFakerCreateTableStructuredWithRawResponse:
        """The faker create table structured API."""
        from .faker_create_table_structured import (
            AsyncFakerCreateTableStructuredWithRawResponse,
        )

        return AsyncFakerCreateTableStructuredWithRawResponse(
            self._client.faker_create_table_structured
        )

    @property
    def faker_delete_schema(self) -> AsyncFakerDeleteSchemaWithRawResponse:
        """The faker delete schema API."""
        from .faker_delete_schema import AsyncFakerDeleteSchemaWithRawResponse

        return AsyncFakerDeleteSchemaWithRawResponse(self._client.faker_delete_schema)

    @property
    def faker_delete_schema_preview(
        self,
    ) -> AsyncFakerDeleteSchemaPreviewWithRawResponse:
        """The faker delete schema preview API."""
        from .faker_delete_schema_preview import (
            AsyncFakerDeleteSchemaPreviewWithRawResponse,
        )

        return AsyncFakerDeleteSchemaPreviewWithRawResponse(
            self._client.faker_delete_schema_preview
        )

    @property
    def faker_delete_table(self) -> AsyncFakerDeleteTableWithRawResponse:
        """The faker delete table API."""
        from .faker_delete_table import AsyncFakerDeleteTableWithRawResponse

        return AsyncFakerDeleteTableWithRawResponse(self._client.faker_delete_table)

    @property
    def faker_delete_table_preview(self) -> AsyncFakerDeleteTablePreviewWithRawResponse:
        """The faker delete table preview API."""
        from .faker_delete_table_preview import (
            AsyncFakerDeleteTablePreviewWithRawResponse,
        )

        return AsyncFakerDeleteTablePreviewWithRawResponse(
            self._client.faker_delete_table_preview
        )

    @property
    def faker_get_field_types(self) -> AsyncFakerGetFieldTypesWithRawResponse:
        """The faker get field types API."""
        from .faker_get_field_types import AsyncFakerGetFieldTypesWithRawResponse

        return AsyncFakerGetFieldTypesWithRawResponse(
            self._client.faker_get_field_types
        )

    @property
    def faker_get_schemas(self) -> AsyncFakerGetSchemasWithRawResponse:
        """The faker get schemas API."""
        from .faker_get_schemas import AsyncFakerGetSchemasWithRawResponse

        return AsyncFakerGetSchemasWithRawResponse(self._client.faker_get_schemas)

    @property
    def faker_get_table(self) -> AsyncFakerGetTableWithRawResponse:
        """The faker get table API."""
        from .faker_get_table import AsyncFakerGetTableWithRawResponse

        return AsyncFakerGetTableWithRawResponse(self._client.faker_get_table)

    @property
    def faker_get_tables(self) -> AsyncFakerGetTablesWithRawResponse:
        """The faker get tables API."""
        from .faker_get_tables import AsyncFakerGetTablesWithRawResponse

        return AsyncFakerGetTablesWithRawResponse(self._client.faker_get_tables)

    @property
    def faker_update_table(self) -> AsyncFakerUpdateTableWithRawResponse:
        """The faker update table API."""
        from .faker_update_table import AsyncFakerUpdateTableWithRawResponse

        return AsyncFakerUpdateTableWithRawResponse(self._client.faker_update_table)

    @property
    def flink_artifacts(self) -> AsyncFlinkArtifactsWithRawResponse:
        """The flink artifacts API."""
        from .flink_artifacts import AsyncFlinkArtifactsWithRawResponse

        return AsyncFlinkArtifactsWithRawResponse(self._client.flink_artifacts)

    @property
    def flink_deployments(self) -> AsyncFlinkDeploymentsWithRawResponse:
        """The flink deployments API."""
        from .flink_deployments import AsyncFlinkDeploymentsWithRawResponse

        return AsyncFlinkDeploymentsWithRawResponse(self._client.flink_deployments)

    @property
    def flink_jobs(self) -> AsyncFlinkJobsWithRawResponse:
        """The flink jobs API."""
        from .flink_jobs import AsyncFlinkJobsWithRawResponse

        return AsyncFlinkJobsWithRawResponse(self._client.flink_jobs)

    @property
    def flink_savepoints(self) -> AsyncFlinkSavepointsWithRawResponse:
        """The flink savepoints API."""
        from .flink_savepoints import AsyncFlinkSavepointsWithRawResponse

        return AsyncFlinkSavepointsWithRawResponse(self._client.flink_savepoints)

    @property
    def flink_sql(self) -> AsyncFlinkSqlWithRawResponse:
        """The flink sql API."""
        from .flink_sql import AsyncFlinkSqlWithRawResponse

        return AsyncFlinkSqlWithRawResponse(self._client.flink_sql)

    @property
    def forgejo_runners(self) -> AsyncForgejoRunnersWithRawResponse:
        """The forgejo runners API."""
        from .forgejo_runners import AsyncForgejoRunnersWithRawResponse

        return AsyncForgejoRunnersWithRawResponse(self._client.forgejo_runners)

    @property
    def get_data_container(self) -> AsyncGetDataContainerWithRawResponse:
        """The get data container API."""
        from .get_data_container import AsyncGetDataContainerWithRawResponse

        return AsyncGetDataContainerWithRawResponse(self._client.get_data_container)

    @property
    def get_invitation_access(self) -> AsyncGetInvitationAccessWithRawResponse:
        """The get invitation access API."""
        from .get_invitation_access import AsyncGetInvitationAccessWithRawResponse

        return AsyncGetInvitationAccessWithRawResponse(
            self._client.get_invitation_access
        )

    @property
    def get_invitation_preview(self) -> AsyncGetInvitationPreviewWithRawResponse:
        """The get invitation preview API."""
        from .get_invitation_preview import AsyncGetInvitationPreviewWithRawResponse

        return AsyncGetInvitationPreviewWithRawResponse(
            self._client.get_invitation_preview
        )

    @property
    def get_signup_page_copy(self) -> AsyncGetSignupPageCopyWithRawResponse:
        """The get signup page copy API."""
        from .get_signup_page_copy import AsyncGetSignupPageCopyWithRawResponse

        return AsyncGetSignupPageCopyWithRawResponse(self._client.get_signup_page_copy)

    @property
    def get_signup_page_settings(self) -> AsyncGetSignupPageSettingsWithRawResponse:
        """The get signup page settings API."""
        from .get_signup_page_settings import AsyncGetSignupPageSettingsWithRawResponse

        return AsyncGetSignupPageSettingsWithRawResponse(
            self._client.get_signup_page_settings
        )

    @property
    def git_hub_runners(self) -> AsyncGitHubRunnersWithRawResponse:
        """The git hub runners API."""
        from .git_hub_runners import AsyncGitHubRunnersWithRawResponse

        return AsyncGitHubRunnersWithRawResponse(self._client.git_hub_runners)

    @property
    def handlers(self) -> AsyncHandlersWithRawResponse:
        """The handlers API."""
        from .handlers import AsyncHandlersWithRawResponse

        return AsyncHandlersWithRawResponse(self._client.handlers)

    @property
    def harbors(self) -> AsyncHarborsWithRawResponse:
        """The harbors API."""
        from .harbors import AsyncHarborsWithRawResponse

        return AsyncHarborsWithRawResponse(self._client.harbors)

    @property
    def helm_conversion(self) -> AsyncHelmConversionWithRawResponse:
        """The helm conversion API."""
        from .helm_conversion import AsyncHelmConversionWithRawResponse

        return AsyncHelmConversionWithRawResponse(self._client.helm_conversion)

    @property
    def hf_key_value_caches(self) -> AsyncHfKeyValueCachesWithRawResponse:
        """The hf key value caches API."""
        from .hf_key_value_caches import AsyncHfKeyValueCachesWithRawResponse

        return AsyncHfKeyValueCachesWithRawResponse(self._client.hf_key_value_caches)

    @property
    def hf_rabbit_mqs(self) -> AsyncHfRabbitMqsWithRawResponse:
        """The hf rabbit mqs API."""
        from .hf_rabbit_mqs import AsyncHfRabbitMqsWithRawResponse

        return AsyncHfRabbitMqsWithRawResponse(self._client.hf_rabbit_mqs)

    @property
    def iceberg_create_iceberg_data_container(
        self,
    ) -> AsyncIcebergCreateIcebergDataContainerWithRawResponse:
        """The iceberg create iceberg data container API."""
        from .iceberg_create_iceberg_data_container import (
            AsyncIcebergCreateIcebergDataContainerWithRawResponse,
        )

        return AsyncIcebergCreateIcebergDataContainerWithRawResponse(
            self._client.iceberg_create_iceberg_data_container
        )

    @property
    def iceberg_create_schema(self) -> AsyncIcebergCreateSchemaWithRawResponse:
        """The iceberg create schema API."""
        from .iceberg_create_schema import AsyncIcebergCreateSchemaWithRawResponse

        return AsyncIcebergCreateSchemaWithRawResponse(
            self._client.iceberg_create_schema
        )

    @property
    def iceberg_create_table(self) -> AsyncIcebergCreateTableWithRawResponse:
        """The iceberg create table API."""
        from .iceberg_create_table import AsyncIcebergCreateTableWithRawResponse

        return AsyncIcebergCreateTableWithRawResponse(self._client.iceberg_create_table)

    @property
    def iceberg_delete_schema(self) -> AsyncIcebergDeleteSchemaWithRawResponse:
        """The iceberg delete schema API."""
        from .iceberg_delete_schema import AsyncIcebergDeleteSchemaWithRawResponse

        return AsyncIcebergDeleteSchemaWithRawResponse(
            self._client.iceberg_delete_schema
        )

    @property
    def iceberg_delete_table(self) -> AsyncIcebergDeleteTableWithRawResponse:
        """The iceberg delete table API."""
        from .iceberg_delete_table import AsyncIcebergDeleteTableWithRawResponse

        return AsyncIcebergDeleteTableWithRawResponse(self._client.iceberg_delete_table)

    @property
    def iceberg_get_iceberg_data_container(
        self,
    ) -> AsyncIcebergGetIcebergDataContainerWithRawResponse:
        """The iceberg get iceberg data container API."""
        from .iceberg_get_iceberg_data_container import (
            AsyncIcebergGetIcebergDataContainerWithRawResponse,
        )

        return AsyncIcebergGetIcebergDataContainerWithRawResponse(
            self._client.iceberg_get_iceberg_data_container
        )

    @property
    def iceberg_get_schemas(self) -> AsyncIcebergGetSchemasWithRawResponse:
        """The iceberg get schemas API."""
        from .iceberg_get_schemas import AsyncIcebergGetSchemasWithRawResponse

        return AsyncIcebergGetSchemasWithRawResponse(self._client.iceberg_get_schemas)

    @property
    def iceberg_get_table_columns(self) -> AsyncIcebergGetTableColumnsWithRawResponse:
        """The iceberg get table columns API."""
        from .iceberg_get_table_columns import (
            AsyncIcebergGetTableColumnsWithRawResponse,
        )

        return AsyncIcebergGetTableColumnsWithRawResponse(
            self._client.iceberg_get_table_columns
        )

    @property
    def iceberg_get_tables(self) -> AsyncIcebergGetTablesWithRawResponse:
        """The iceberg get tables API."""
        from .iceberg_get_tables import AsyncIcebergGetTablesWithRawResponse

        return AsyncIcebergGetTablesWithRawResponse(self._client.iceberg_get_tables)

    @property
    def iceberg_health(self) -> AsyncIcebergHealthWithRawResponse:
        """The iceberg health API."""
        from .iceberg_health import AsyncIcebergHealthWithRawResponse

        return AsyncIcebergHealthWithRawResponse(self._client.iceberg_health)

    @property
    def iceberg_optimize(self) -> AsyncIcebergOptimizeWithRawResponse:
        """The iceberg optimize API."""
        from .iceberg_optimize import AsyncIcebergOptimizeWithRawResponse

        return AsyncIcebergOptimizeWithRawResponse(self._client.iceberg_optimize)

    @property
    def identity_providers(self) -> AsyncIdentityProvidersWithRawResponse:
        """The identity providers API."""
        from .identity_providers import AsyncIdentityProvidersWithRawResponse

        return AsyncIdentityProvidersWithRawResponse(self._client.identity_providers)

    @property
    def image_trust(self) -> AsyncImageTrustWithRawResponse:
        """The image trust API."""
        from .image_trust import AsyncImageTrustWithRawResponse

        return AsyncImageTrustWithRawResponse(self._client.image_trust)

    @property
    def inventory(self) -> AsyncInventoryWithRawResponse:
        """The inventory API."""
        from .inventory import AsyncInventoryWithRawResponse

        return AsyncInventoryWithRawResponse(self._client.inventory)

    @property
    def kafka_accesses(self) -> AsyncKafkaAccessesWithRawResponse:
        """The kafka accesses API."""
        from .kafka_accesses import AsyncKafkaAccessesWithRawResponse

        return AsyncKafkaAccessesWithRawResponse(self._client.kafka_accesses)

    @property
    def kafka_clients(self) -> AsyncKafkaClientsWithRawResponse:
        """The kafka clients API."""
        from .kafka_clients import AsyncKafkaClientsWithRawResponse

        return AsyncKafkaClientsWithRawResponse(self._client.kafka_clients)

    @property
    def kafka_consumer_groups(self) -> AsyncKafkaConsumerGroupsWithRawResponse:
        """The kafka consumer groups API."""
        from .kafka_consumer_groups import AsyncKafkaConsumerGroupsWithRawResponse

        return AsyncKafkaConsumerGroupsWithRawResponse(
            self._client.kafka_consumer_groups
        )

    @property
    def kafka_messages(self) -> AsyncKafkaMessagesWithRawResponse:
        """The kafka messages API."""
        from .kafka_messages import AsyncKafkaMessagesWithRawResponse

        return AsyncKafkaMessagesWithRawResponse(self._client.kafka_messages)

    @property
    def kafka_replication(self) -> AsyncKafkaReplicationWithRawResponse:
        """The kafka replication API."""
        from .kafka_replication import AsyncKafkaReplicationWithRawResponse

        return AsyncKafkaReplicationWithRawResponse(self._client.kafka_replication)

    @property
    def kafka_schemas(self) -> AsyncKafkaSchemasWithRawResponse:
        """The kafka schemas API."""
        from .kafka_schemas import AsyncKafkaSchemasWithRawResponse

        return AsyncKafkaSchemasWithRawResponse(self._client.kafka_schemas)

    @property
    def kafka_services(self) -> AsyncKafkaServicesWithRawResponse:
        """The kafka services API."""
        from .kafka_services import AsyncKafkaServicesWithRawResponse

        return AsyncKafkaServicesWithRawResponse(self._client.kafka_services)

    @property
    def kafka_topics(self) -> AsyncKafkaTopicsWithRawResponse:
        """The kafka topics API."""
        from .kafka_topics import AsyncKafkaTopicsWithRawResponse

        return AsyncKafkaTopicsWithRawResponse(self._client.kafka_topics)

    @property
    def list_identity_providers(self) -> AsyncListIdentityProvidersWithRawResponse:
        """The list identity providers API."""
        from .list_identity_providers import AsyncListIdentityProvidersWithRawResponse

        return AsyncListIdentityProvidersWithRawResponse(
            self._client.list_identity_providers
        )

    @property
    def list_invitations(self) -> AsyncListInvitationsWithRawResponse:
        """The list invitations API."""
        from .list_invitations import AsyncListInvitationsWithRawResponse

        return AsyncListInvitationsWithRawResponse(self._client.list_invitations)

    @property
    def llm_credits(self) -> AsyncLlmCreditsWithRawResponse:
        """The llm credits API."""
        from .llm_credits import AsyncLlmCreditsWithRawResponse

        return AsyncLlmCreditsWithRawResponse(self._client.llm_credits)

    @property
    def llm_token_budgets(self) -> AsyncLlmTokenBudgetsWithRawResponse:
        """The llm token budgets API."""
        from .llm_token_budgets import AsyncLlmTokenBudgetsWithRawResponse

        return AsyncLlmTokenBudgetsWithRawResponse(self._client.llm_token_budgets)

    @property
    def log_investigations(self) -> AsyncLogInvestigationsWithRawResponse:
        """The log investigations API."""
        from .log_investigations import AsyncLogInvestigationsWithRawResponse

        return AsyncLogInvestigationsWithRawResponse(self._client.log_investigations)

    @property
    def managed_postgre_sq_ls(self) -> AsyncManagedPostgreSqLsWithRawResponse:
        """The managed postgre sq ls API."""
        from .managed_postgre_sq_ls import AsyncManagedPostgreSqLsWithRawResponse

        return AsyncManagedPostgreSqLsWithRawResponse(
            self._client.managed_postgre_sq_ls
        )

    @property
    def managed_postgre_sql_users(self) -> AsyncManagedPostgreSqlUsersWithRawResponse:
        """The managed postgre sql users API."""
        from .managed_postgre_sql_users import (
            AsyncManagedPostgreSqlUsersWithRawResponse,
        )

        return AsyncManagedPostgreSqlUsersWithRawResponse(
            self._client.managed_postgre_sql_users
        )

    @property
    def managed_postgresql_backups(
        self,
    ) -> AsyncManagedPostgresqlBackupsWithRawResponse:
        """The managed postgresql backups API."""
        from .managed_postgresql_backups import (
            AsyncManagedPostgresqlBackupsWithRawResponse,
        )

        return AsyncManagedPostgresqlBackupsWithRawResponse(
            self._client.managed_postgresql_backups
        )

    @property
    def managed_postgresql_identity_login(
        self,
    ) -> AsyncManagedPostgresqlIdentityLoginWithRawResponse:
        """The managed postgresql identity login API."""
        from .managed_postgresql_identity_login import (
            AsyncManagedPostgresqlIdentityLoginWithRawResponse,
        )

        return AsyncManagedPostgresqlIdentityLoginWithRawResponse(
            self._client.managed_postgresql_identity_login
        )

    @property
    def managed_postgresql_imports(
        self,
    ) -> AsyncManagedPostgresqlImportsWithRawResponse:
        """The managed postgresql imports API."""
        from .managed_postgresql_imports import (
            AsyncManagedPostgresqlImportsWithRawResponse,
        )

        return AsyncManagedPostgresqlImportsWithRawResponse(
            self._client.managed_postgresql_imports
        )

    @property
    def manifests(self) -> AsyncManifestsWithRawResponse:
        """The manifests API."""
        from .manifests import AsyncManifestsWithRawResponse

        return AsyncManifestsWithRawResponse(self._client.manifests)

    @property
    def model_catalog(self) -> AsyncModelCatalogWithRawResponse:
        """The model catalog API."""
        from .model_catalog import AsyncModelCatalogWithRawResponse

        return AsyncModelCatalogWithRawResponse(self._client.model_catalog)

    @property
    def model_serving(self) -> AsyncModelServingWithRawResponse:
        """The model serving API."""
        from .model_serving import AsyncModelServingWithRawResponse

        return AsyncModelServingWithRawResponse(self._client.model_serving)

    @property
    def monitoring(self) -> AsyncMonitoringWithRawResponse:
        """The monitoring API."""
        from .monitoring import AsyncMonitoringWithRawResponse

        return AsyncMonitoringWithRawResponse(self._client.monitoring)

    @property
    def network_map(self) -> AsyncNetworkMapWithRawResponse:
        """The network map API."""
        from .network_map import AsyncNetworkMapWithRawResponse

        return AsyncNetworkMapWithRawResponse(self._client.network_map)

    @property
    def nextflow(self) -> AsyncNextflowWithRawResponse:
        """The nextflow API."""
        from .nextflow import AsyncNextflowWithRawResponse

        return AsyncNextflowWithRawResponse(self._client.nextflow)

    @property
    def ontology(self) -> AsyncOntologyWithRawResponse:
        """The ontology API."""
        from .ontology import AsyncOntologyWithRawResponse

        return AsyncOntologyWithRawResponse(self._client.ontology)

    @property
    def open_data(self) -> AsyncOpenDataWithRawResponse:
        """The open data API."""
        from .open_data import AsyncOpenDataWithRawResponse

        return AsyncOpenDataWithRawResponse(self._client.open_data)

    @property
    def org_storage(self) -> AsyncOrgStorageWithRawResponse:
        """The org storage API."""
        from .org_storage import AsyncOrgStorageWithRawResponse

        return AsyncOrgStorageWithRawResponse(self._client.org_storage)

    @property
    def organization_features(self) -> AsyncOrganizationFeaturesWithRawResponse:
        """The organization features API."""
        from .organization_features import AsyncOrganizationFeaturesWithRawResponse

        return AsyncOrganizationFeaturesWithRawResponse(
            self._client.organization_features
        )

    @property
    def organizations(self) -> AsyncOrganizationsWithRawResponse:
        """The organizations API."""
        from .organizations import AsyncOrganizationsWithRawResponse

        return AsyncOrganizationsWithRawResponse(self._client.organizations)

    @property
    def orgs(self) -> AsyncOrgsWithRawResponse:
        """The orgs API."""
        from .orgs import AsyncOrgsWithRawResponse

        return AsyncOrgsWithRawResponse(self._client.orgs)

    @property
    def petite_requete(self) -> AsyncPetiteRequeteWithRawResponse:
        """The petite requete API."""
        from .petite_requete import AsyncPetiteRequeteWithRawResponse

        return AsyncPetiteRequeteWithRawResponse(self._client.petite_requete)

    @property
    def pipelines(self) -> AsyncPipelinesWithRawResponse:
        """The pipelines API."""
        from .pipelines import AsyncPipelinesWithRawResponse

        return AsyncPipelinesWithRawResponse(self._client.pipelines)

    @property
    def placement_groups(self) -> AsyncPlacementGroupsWithRawResponse:
        """The placement groups API."""
        from .placement_groups import AsyncPlacementGroupsWithRawResponse

        return AsyncPlacementGroupsWithRawResponse(self._client.placement_groups)

    @property
    def postgresql_create_postgresql_data_container(
        self,
    ) -> AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse:
        """The postgresql create postgresql data container API."""
        from .postgresql_create_postgresql_data_container import (
            AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse,
        )

        return AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse(
            self._client.postgresql_create_postgresql_data_container
        )

    @property
    def postgresql_get_postgresql_data_container(
        self,
    ) -> AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse:
        """The postgresql get postgresql data container API."""
        from .postgresql_get_postgresql_data_container import (
            AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse,
        )

        return AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse(
            self._client.postgresql_get_postgresql_data_container
        )

    @property
    def quotas(self) -> AsyncQuotasWithRawResponse:
        """The quotas API."""
        from .quotas import AsyncQuotasWithRawResponse

        return AsyncQuotasWithRawResponse(self._client.quotas)

    @property
    def red_team(self) -> AsyncRedTeamWithRawResponse:
        """The red team API."""
        from .red_team import AsyncRedTeamWithRawResponse

        return AsyncRedTeamWithRawResponse(self._client.red_team)

    @property
    def redeem_invitation(self) -> AsyncRedeemInvitationWithRawResponse:
        """The redeem invitation API."""
        from .redeem_invitation import AsyncRedeemInvitationWithRawResponse

        return AsyncRedeemInvitationWithRawResponse(self._client.redeem_invitation)

    @property
    def register_invitation(self) -> AsyncRegisterInvitationWithRawResponse:
        """The register invitation API."""
        from .register_invitation import AsyncRegisterInvitationWithRawResponse

        return AsyncRegisterInvitationWithRawResponse(self._client.register_invitation)

    @property
    def registries(self) -> AsyncRegistriesWithRawResponse:
        """The registries API."""
        from .registries import AsyncRegistriesWithRawResponse

        return AsyncRegistriesWithRawResponse(self._client.registries)

    @property
    def registry_projects(self) -> AsyncRegistryProjectsWithRawResponse:
        """The registry projects API."""
        from .registry_projects import AsyncRegistryProjectsWithRawResponse

        return AsyncRegistryProjectsWithRawResponse(self._client.registry_projects)

    @property
    def registry_views(self) -> AsyncRegistryViewsWithRawResponse:
        """The registry views API."""
        from .registry_views import AsyncRegistryViewsWithRawResponse

        return AsyncRegistryViewsWithRawResponse(self._client.registry_views)

    @property
    def resend_invitation(self) -> AsyncResendInvitationWithRawResponse:
        """The resend invitation API."""
        from .resend_invitation import AsyncResendInvitationWithRawResponse

        return AsyncResendInvitationWithRawResponse(self._client.resend_invitation)

    @property
    def revoke_invitation(self) -> AsyncRevokeInvitationWithRawResponse:
        """The revoke invitation API."""
        from .revoke_invitation import AsyncRevokeInvitationWithRawResponse

        return AsyncRevokeInvitationWithRawResponse(self._client.revoke_invitation)

    @property
    def s3_long_lived_keys(self) -> AsyncS3LongLivedKeysWithRawResponse:
        """The s3 long lived keys API."""
        from .s3_long_lived_keys import AsyncS3LongLivedKeysWithRawResponse

        return AsyncS3LongLivedKeysWithRawResponse(self._client.s3_long_lived_keys)

    @property
    def s3_sessions(self) -> AsyncS3SessionsWithRawResponse:
        """The s3 sessions API."""
        from .s3_sessions import AsyncS3SessionsWithRawResponse

        return AsyncS3SessionsWithRawResponse(self._client.s3_sessions)

    @property
    def sapience_resources(self) -> AsyncSapienceResourcesWithRawResponse:
        """The sapience resources API."""
        from .sapience_resources import AsyncSapienceResourcesWithRawResponse

        return AsyncSapienceResourcesWithRawResponse(self._client.sapience_resources)

    @property
    def secrets(self) -> AsyncSecretsWithRawResponse:
        """The secrets API."""
        from .secrets import AsyncSecretsWithRawResponse

        return AsyncSecretsWithRawResponse(self._client.secrets)

    @property
    def security(self) -> AsyncSecurityWithRawResponse:
        """The security API."""
        from .security import AsyncSecurityWithRawResponse

        return AsyncSecurityWithRawResponse(self._client.security)

    @property
    def security_policies(self) -> AsyncSecurityPoliciesWithRawResponse:
        """The security policies API."""
        from .security_policies import AsyncSecurityPoliciesWithRawResponse

        return AsyncSecurityPoliciesWithRawResponse(self._client.security_policies)

    @property
    def service_accounts(self) -> AsyncServiceAccountsWithRawResponse:
        """The service accounts API."""
        from .service_accounts import AsyncServiceAccountsWithRawResponse

        return AsyncServiceAccountsWithRawResponse(self._client.service_accounts)

    @property
    def service_links(self) -> AsyncServiceLinksWithRawResponse:
        """The service links API."""
        from .service_links import AsyncServiceLinksWithRawResponse

        return AsyncServiceLinksWithRawResponse(self._client.service_links)

    @property
    def sftp(self) -> AsyncSftpWithRawResponse:
        """The sftp API."""
        from .sftp import AsyncSftpWithRawResponse

        return AsyncSftpWithRawResponse(self._client.sftp)

    @property
    def shared_models(self) -> AsyncSharedModelsWithRawResponse:
        """The shared models API."""
        from .shared_models import AsyncSharedModelsWithRawResponse

        return AsyncSharedModelsWithRawResponse(self._client.shared_models)

    @property
    def stream_connectors(self) -> AsyncStreamConnectorsWithRawResponse:
        """The stream connectors API."""
        from .stream_connectors import AsyncStreamConnectorsWithRawResponse

        return AsyncStreamConnectorsWithRawResponse(self._client.stream_connectors)

    @property
    def super_catalog_exposure_handlers(
        self,
    ) -> AsyncSuperCatalogExposureHandlersWithRawResponse:
        """The super catalog exposure handlers API."""
        from .super_catalog_exposure_handlers import (
            AsyncSuperCatalogExposureHandlersWithRawResponse,
        )

        return AsyncSuperCatalogExposureHandlersWithRawResponse(
            self._client.super_catalog_exposure_handlers
        )

    @property
    def super_catalog_handlers(self) -> AsyncSuperCatalogHandlersWithRawResponse:
        """The super catalog handlers API."""
        from .super_catalog_handlers import AsyncSuperCatalogHandlersWithRawResponse

        return AsyncSuperCatalogHandlersWithRawResponse(
            self._client.super_catalog_handlers
        )

    @property
    def super_data_access_handlers(self) -> AsyncSuperDataAccessHandlersWithRawResponse:
        """The super data access handlers API."""
        from .super_data_access_handlers import (
            AsyncSuperDataAccessHandlersWithRawResponse,
        )

        return AsyncSuperDataAccessHandlersWithRawResponse(
            self._client.super_data_access_handlers
        )

    @property
    def super_internet_exposure_handlers(
        self,
    ) -> AsyncSuperInternetExposureHandlersWithRawResponse:
        """The super internet exposure handlers API."""
        from .super_internet_exposure_handlers import (
            AsyncSuperInternetExposureHandlersWithRawResponse,
        )

        return AsyncSuperInternetExposureHandlersWithRawResponse(
            self._client.super_internet_exposure_handlers
        )

    @property
    def super_organizations_list_users(
        self,
    ) -> AsyncSuperOrganizationsListUsersWithRawResponse:
        """The super organizations list users API."""
        from .super_organizations_list_users import (
            AsyncSuperOrganizationsListUsersWithRawResponse,
        )

        return AsyncSuperOrganizationsListUsersWithRawResponse(
            self._client.super_organizations_list_users
        )

    @property
    def super_resource_groups_handlers(
        self,
    ) -> AsyncSuperResourceGroupsHandlersWithRawResponse:
        """The super resource groups handlers API."""
        from .super_resource_groups_handlers import (
            AsyncSuperResourceGroupsHandlersWithRawResponse,
        )

        return AsyncSuperResourceGroupsHandlersWithRawResponse(
            self._client.super_resource_groups_handlers
        )

    @property
    def super_search_handlers(self) -> AsyncSuperSearchHandlersWithRawResponse:
        """The super search handlers API."""
        from .super_search_handlers import AsyncSuperSearchHandlersWithRawResponse

        return AsyncSuperSearchHandlersWithRawResponse(
            self._client.super_search_handlers
        )

    @property
    def support(self) -> AsyncSupportWithRawResponse:
        """The support API."""
        from .support import AsyncSupportWithRawResponse

        return AsyncSupportWithRawResponse(self._client.support)

    @property
    def table_classifications(self) -> AsyncTableClassificationsWithRawResponse:
        """The table classifications API."""
        from .table_classifications import AsyncTableClassificationsWithRawResponse

        return AsyncTableClassificationsWithRawResponse(
            self._client.table_classifications
        )

    @property
    def tags(self) -> AsyncTagsWithRawResponse:
        """The tags API."""
        from .tags import AsyncTagsWithRawResponse

        return AsyncTagsWithRawResponse(self._client.tags)

    @property
    def terraform_registry(self) -> AsyncTerraformRegistryWithRawResponse:
        """The terraform registry API."""
        from .terraform_registry import AsyncTerraformRegistryWithRawResponse

        return AsyncTerraformRegistryWithRawResponse(self._client.terraform_registry)

    @property
    def token_usage(self) -> AsyncTokenUsageWithRawResponse:
        """The token usage API."""
        from .token_usage import AsyncTokenUsageWithRawResponse

        return AsyncTokenUsageWithRawResponse(self._client.token_usage)

    @property
    def tool_servers(self) -> AsyncToolServersWithRawResponse:
        """The tool servers API."""
        from .tool_servers import AsyncToolServersWithRawResponse

        return AsyncToolServersWithRawResponse(self._client.tool_servers)

    @property
    def trino_connectors(self) -> AsyncTrinoConnectorsWithRawResponse:
        """The trino connectors API."""
        from .trino_connectors import AsyncTrinoConnectorsWithRawResponse

        return AsyncTrinoConnectorsWithRawResponse(self._client.trino_connectors)

    @property
    def unified_catalog(self) -> AsyncUnifiedCatalogWithRawResponse:
        """The unified catalog API."""
        from .unified_catalog import AsyncUnifiedCatalogWithRawResponse

        return AsyncUnifiedCatalogWithRawResponse(self._client.unified_catalog)

    @property
    def update_invitation_access(self) -> AsyncUpdateInvitationAccessWithRawResponse:
        """The update invitation access API."""
        from .update_invitation_access import AsyncUpdateInvitationAccessWithRawResponse

        return AsyncUpdateInvitationAccessWithRawResponse(
            self._client.update_invitation_access
        )

    @property
    def user_attributes(self) -> AsyncUserAttributesWithRawResponse:
        """The user attributes API."""
        from .user_attributes import AsyncUserAttributesWithRawResponse

        return AsyncUserAttributesWithRawResponse(self._client.user_attributes)

    @property
    def user_pools(self) -> AsyncUserPoolsWithRawResponse:
        """The user pools API."""
        from .user_pools import AsyncUserPoolsWithRawResponse

        return AsyncUserPoolsWithRawResponse(self._client.user_pools)

    @property
    def verify_signup_request(self) -> AsyncVerifySignupRequestWithRawResponse:
        """The verify signup request API."""
        from .verify_signup_request import AsyncVerifySignupRequestWithRawResponse

        return AsyncVerifySignupRequestWithRawResponse(
            self._client.verify_signup_request
        )

    @property
    def virtual_desktops(self) -> AsyncVirtualDesktopsWithRawResponse:
        """The virtual desktops API."""
        from .virtual_desktops import AsyncVirtualDesktopsWithRawResponse

        return AsyncVirtualDesktopsWithRawResponse(self._client.virtual_desktops)

    @property
    def virtual_machine_users(self) -> AsyncVirtualMachineUsersWithRawResponse:
        """The virtual machine users API."""
        from .virtual_machine_users import AsyncVirtualMachineUsersWithRawResponse

        return AsyncVirtualMachineUsersWithRawResponse(
            self._client.virtual_machine_users
        )

    @property
    def virtual_machines(self) -> AsyncVirtualMachinesWithRawResponse:
        """The virtual machines API."""
        from .virtual_machines import AsyncVirtualMachinesWithRawResponse

        return AsyncVirtualMachinesWithRawResponse(self._client.virtual_machines)

    @property
    def volume_backends(self) -> AsyncVolumeBackendsWithRawResponse:
        """The volume backends API."""
        from .volume_backends import AsyncVolumeBackendsWithRawResponse

        return AsyncVolumeBackendsWithRawResponse(self._client.volume_backends)

    @property
    def volume_backups(self) -> AsyncVolumeBackupsWithRawResponse:
        """The volume backups API."""
        from .volume_backups import AsyncVolumeBackupsWithRawResponse

        return AsyncVolumeBackupsWithRawResponse(self._client.volume_backups)

    @property
    def volumes(self) -> AsyncVolumesWithRawResponse:
        """The volumes API."""
        from .volumes import AsyncVolumesWithRawResponse

        return AsyncVolumesWithRawResponse(self._client.volumes)

    @property
    def workload_security(self) -> AsyncWorkloadSecurityWithRawResponse:
        """The workload security API."""
        from .workload_security import AsyncWorkloadSecurityWithRawResponse

        return AsyncWorkloadSecurityWithRawResponse(self._client.workload_security)

    @property
    def workstation_templates(self) -> AsyncWorkstationTemplatesWithRawResponse:
        """The workstation templates API."""
        from .workstation_templates import AsyncWorkstationTemplatesWithRawResponse

        return AsyncWorkstationTemplatesWithRawResponse(
            self._client.workstation_templates
        )

    @property
    def yggdrasil(self) -> AsyncYggdrasilWithRawResponse:
        """The yggdrasil API."""
        from .yggdrasil import AsyncYggdrasilWithRawResponse

        return AsyncYggdrasilWithRawResponse(self._client.yggdrasil)
