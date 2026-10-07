# this file is @generated
"""Hyperfluid API resources."""

from __future__ import annotations

import importlib
import typing as t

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
    AsyncEventStream,
    AsyncStream,
    EventStream,
    SseEvent,
    Stream,
    Upload,
)
from .client import AsyncHyperfluid, Hyperfluid

if t.TYPE_CHECKING:
    from .accept_invitation import AcceptInvitation, AsyncAcceptInvitation
    from .ai_agents import AiAgents, AsyncAiAgents
    from .airflow_connections import AirflowConnections, AsyncAirflowConnections
    from .airflows import Airflows, AsyncAirflows
    from .alert_rules import AlertRules, AsyncAlertRules
    from .alerting_settings import AlertingSettings, AsyncAlertingSettings
    from .api_keys import ApiKeys, AsyncApiKeys
    from .app_instances import AppInstances, AsyncAppInstances
    from .app_templates import AppTemplates, AsyncAppTemplates
    from .atlas import AsyncAtlas, Atlas
    from .audit_logs import AsyncAuditLogs, AuditLogs
    from .authorization import AsyncAuthorization, Authorization
    from .backup_targets import AsyncBackupTargets, BackupTargets
    from .bifrost import AsyncBifrost, Bifrost
    from .buckets import AsyncBuckets, Buckets
    from .changelogs import AsyncChangelogs, Changelogs
    from .check_name_availability import (
        AsyncCheckNameAvailability,
        CheckNameAvailability,
    )
    from .ci_runners import AsyncCiRunners, CiRunners
    from .cli import AsyncCli, Cli
    from .compute_docks import AsyncComputeDocks, ComputeDocks
    from .console_config import AsyncConsoleConfig, ConsoleConfig
    from .container_apps import AsyncContainerApps, ContainerApps
    from .converters import (
        AsyncConverters,
        Converters,
        ConvertersFilePreviewBody,
        ConvertersFileToTableBody,
    )
    from .crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table import (
        AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
    )
    from .crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers import (
        AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
    )
    from .create_invitation import AsyncCreateInvitation, CreateInvitation
    from .create_signup_request import AsyncCreateSignupRequest, CreateSignupRequest
    from .dagsters import AsyncDagsters, Dagsters
    from .dashboards import AsyncDashboards, Dashboards
    from .data_docks import AsyncDataDocks, DataDocks
    from .decline_invitation import AsyncDeclineInvitation, DeclineInvitation
    from .dev_workstations import AsyncDevWorkstations, DevWorkstations
    from .dev_workstations_agent_chat import (
        AsyncDevWorkstationsAgentChat,
        DevWorkstationsAgentChat,
    )
    from .dev_workstations_ai import AsyncDevWorkstationsAi, DevWorkstationsAi
    from .dev_workstations_audit import AsyncDevWorkstationsAudit, DevWorkstationsAudit
    from .dev_workstations_egress_allowlists import (
        AsyncDevWorkstationsEgressAllowlists,
        DevWorkstationsEgressAllowlists,
    )
    from .dev_workstations_egress_flows import (
        AsyncDevWorkstationsEgressFlows,
        DevWorkstationsEgressFlows,
    )
    from .dev_workstations_files import AsyncDevWorkstationsFiles, DevWorkstationsFiles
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
    from .dev_workstations_skill_registries import (
        AsyncDevWorkstationsSkillRegistries,
        DevWorkstationsSkillRegistries,
    )
    from .domain_verifications import AsyncDomainVerifications, DomainVerifications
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
    from .forgejo_runners import AsyncForgejoRunners, ForgejoRunners
    from .get_data_container import AsyncGetDataContainer, GetDataContainer
    from .get_invitation_preview import AsyncGetInvitationPreview, GetInvitationPreview
    from .get_signup_page_copy import AsyncGetSignupPageCopy, GetSignupPageCopy
    from .git_hub_runners import AsyncGitHubRunners, GitHubRunners
    from .handlers import AsyncHandlers, Handlers
    from .harbors import AsyncHarbors, Harbors
    from .hf_key_value_caches import AsyncHfKeyValueCaches, HfKeyValueCaches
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
    from .iceberg_optimize import AsyncIcebergOptimize, IcebergOptimize
    from .identity_providers import AsyncIdentityProviders, IdentityProviders
    from .kafka_services import AsyncKafkaServices, KafkaServices
    from .kafka_topics import AsyncKafkaTopics, KafkaTopics
    from .list_identity_providers import (
        AsyncListIdentityProviders,
        ListIdentityProviders,
    )
    from .list_invitations import AsyncListInvitations, ListInvitations
    from .llm_credits import AsyncLlmCredits, LlmCredits
    from .managed_postgre_sq_ls import AsyncManagedPostgreSqLs, ManagedPostgreSqLs
    from .managed_postgre_sql_users import (
        AsyncManagedPostgreSqlUsers,
        ManagedPostgreSqlUsers,
    )
    from .managed_postgresql_backups import (
        AsyncManagedPostgresqlBackups,
        ManagedPostgresqlBackups,
    )
    from .managed_postgresql_imports import (
        AsyncManagedPostgresqlImports,
        ManagedPostgresqlImports,
    )
    from .model_catalog import AsyncModelCatalog, ModelCatalog
    from .model_serving import AsyncModelServing, ModelServing
    from .monitoring import AsyncMonitoring, Monitoring
    from .newsletter import AsyncNewsletter, Newsletter
    from .nextflow import AsyncNextflow, Nextflow
    from .ontology import AsyncOntology, Ontology
    from .open_data import AsyncOpenData, OpenData
    from .org_storage import AsyncOrgStorage, OrgStorage
    from .organization_features import AsyncOrganizationFeatures, OrganizationFeatures
    from .organizations import AsyncOrganizations, Organizations
    from .orgs import AsyncOrgs, Orgs
    from .petite_requete import AsyncPetiteRequete, PetiteRequete
    from .pipelines import AsyncPipelines, Pipelines
    from .postgresql_create_postgresql_data_container import (
        AsyncPostgresqlCreatePostgresqlDataContainer,
        PostgresqlCreatePostgresqlDataContainer,
    )
    from .postgresql_get_postgresql_data_container import (
        AsyncPostgresqlGetPostgresqlDataContainer,
        PostgresqlGetPostgresqlDataContainer,
    )
    from .quotas import AsyncQuotas, Quotas
    from .redeem_invitation import AsyncRedeemInvitation, RedeemInvitation
    from .register_invitation import AsyncRegisterInvitation, RegisterInvitation
    from .registries import AsyncRegistries, Registries
    from .registry import AsyncRegistry, Registry
    from .registry_projects import AsyncRegistryProjects, RegistryProjects
    from .registry_views import AsyncRegistryViews, RegistryViews
    from .resend_invitation import AsyncResendInvitation, ResendInvitation
    from .revoke_invitation import AsyncRevokeInvitation, RevokeInvitation
    from .s3_long_lived_keys import AsyncS3LongLivedKeys, S3LongLivedKeys
    from .s3_sessions import AsyncS3Sessions, S3Sessions
    from .sapience_resources import AsyncSapienceResources, SapienceResources
    from .secrets import AsyncSecrets, Secrets
    from .security import AsyncSecurity, Security
    from .service_accounts import AsyncServiceAccounts, ServiceAccounts
    from .service_links import AsyncServiceLinks, ServiceLinks
    from .shared_models import AsyncSharedModels, SharedModels
    from .super_catalog_exposure_handlers import (
        AsyncSuperCatalogExposureHandlers,
        SuperCatalogExposureHandlers,
    )
    from .super_catalog_handlers import AsyncSuperCatalogHandlers, SuperCatalogHandlers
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
    from .table_classifications import AsyncTableClassifications, TableClassifications
    from .terraform_registry import AsyncTerraformRegistry, TerraformRegistry
    from .token_usage import AsyncTokenUsage, TokenUsage
    from .trino_connectors import AsyncTrinoConnectors, TrinoConnectors
    from .unified_catalog import AsyncUnifiedCatalog, UnifiedCatalog
    from .user_attributes import AsyncUserAttributes, UserAttributes
    from .verify_signup_request import AsyncVerifySignupRequest, VerifySignupRequest
    from .workload_security import AsyncWorkloadSecurity, WorkloadSecurity
    from .workstation_templates import AsyncWorkstationTemplates, WorkstationTemplates

# Each resource's module is imported the first time it is used.
_MODULES: dict[str, str] = {
    "AsyncAcceptInvitation": "accept_invitation",
    "AcceptInvitation": "accept_invitation",
    "AsyncAiAgents": "ai_agents",
    "AiAgents": "ai_agents",
    "AsyncAirflowConnections": "airflow_connections",
    "AirflowConnections": "airflow_connections",
    "AsyncAirflows": "airflows",
    "Airflows": "airflows",
    "AsyncAlertRules": "alert_rules",
    "AlertRules": "alert_rules",
    "AsyncAlertingSettings": "alerting_settings",
    "AlertingSettings": "alerting_settings",
    "AsyncApiKeys": "api_keys",
    "ApiKeys": "api_keys",
    "AsyncAppInstances": "app_instances",
    "AppInstances": "app_instances",
    "AsyncAppTemplates": "app_templates",
    "AppTemplates": "app_templates",
    "AsyncAtlas": "atlas",
    "Atlas": "atlas",
    "AsyncAuditLogs": "audit_logs",
    "AuditLogs": "audit_logs",
    "AsyncAuthorization": "authorization",
    "Authorization": "authorization",
    "AsyncBackupTargets": "backup_targets",
    "BackupTargets": "backup_targets",
    "AsyncBifrost": "bifrost",
    "Bifrost": "bifrost",
    "AsyncBuckets": "buckets",
    "Buckets": "buckets",
    "AsyncChangelogs": "changelogs",
    "Changelogs": "changelogs",
    "AsyncCheckNameAvailability": "check_name_availability",
    "CheckNameAvailability": "check_name_availability",
    "AsyncCiRunners": "ci_runners",
    "CiRunners": "ci_runners",
    "AsyncCli": "cli",
    "Cli": "cli",
    "AsyncComputeDocks": "compute_docks",
    "ComputeDocks": "compute_docks",
    "AsyncConsoleConfig": "console_config",
    "ConsoleConfig": "console_config",
    "AsyncContainerApps": "container_apps",
    "ContainerApps": "container_apps",
    "AsyncConverters": "converters",
    "Converters": "converters",
    "ConvertersFilePreviewBody": "converters",
    "ConvertersFileToTableBody": "converters",
    "AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable": "crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table",
    "CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable": "crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table",
    "AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers": "crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers",
    "CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers": "crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers",
    "AsyncCreateInvitation": "create_invitation",
    "CreateInvitation": "create_invitation",
    "AsyncCreateSignupRequest": "create_signup_request",
    "CreateSignupRequest": "create_signup_request",
    "AsyncDagsters": "dagsters",
    "Dagsters": "dagsters",
    "AsyncDashboards": "dashboards",
    "Dashboards": "dashboards",
    "AsyncDataDocks": "data_docks",
    "DataDocks": "data_docks",
    "AsyncDeclineInvitation": "decline_invitation",
    "DeclineInvitation": "decline_invitation",
    "AsyncDevWorkstations": "dev_workstations",
    "DevWorkstations": "dev_workstations",
    "AsyncDevWorkstationsAgentChat": "dev_workstations_agent_chat",
    "DevWorkstationsAgentChat": "dev_workstations_agent_chat",
    "AsyncDevWorkstationsAi": "dev_workstations_ai",
    "DevWorkstationsAi": "dev_workstations_ai",
    "AsyncDevWorkstationsAudit": "dev_workstations_audit",
    "DevWorkstationsAudit": "dev_workstations_audit",
    "AsyncDevWorkstationsEgressAllowlists": "dev_workstations_egress_allowlists",
    "DevWorkstationsEgressAllowlists": "dev_workstations_egress_allowlists",
    "AsyncDevWorkstationsEgressFlows": "dev_workstations_egress_flows",
    "DevWorkstationsEgressFlows": "dev_workstations_egress_flows",
    "AsyncDevWorkstationsFiles": "dev_workstations_files",
    "DevWorkstationsFiles": "dev_workstations_files",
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
    "AsyncDevWorkstationsSkillRegistries": "dev_workstations_skill_registries",
    "DevWorkstationsSkillRegistries": "dev_workstations_skill_registries",
    "AsyncDomainVerifications": "domain_verifications",
    "DomainVerifications": "domain_verifications",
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
    "AsyncForgejoRunners": "forgejo_runners",
    "ForgejoRunners": "forgejo_runners",
    "AsyncGetDataContainer": "get_data_container",
    "GetDataContainer": "get_data_container",
    "AsyncGetInvitationPreview": "get_invitation_preview",
    "GetInvitationPreview": "get_invitation_preview",
    "AsyncGetSignupPageCopy": "get_signup_page_copy",
    "GetSignupPageCopy": "get_signup_page_copy",
    "AsyncGitHubRunners": "git_hub_runners",
    "GitHubRunners": "git_hub_runners",
    "AsyncHandlers": "handlers",
    "Handlers": "handlers",
    "AsyncHarbors": "harbors",
    "Harbors": "harbors",
    "AsyncHfKeyValueCaches": "hf_key_value_caches",
    "HfKeyValueCaches": "hf_key_value_caches",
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
    "AsyncIcebergOptimize": "iceberg_optimize",
    "IcebergOptimize": "iceberg_optimize",
    "AsyncIdentityProviders": "identity_providers",
    "IdentityProviders": "identity_providers",
    "AsyncKafkaServices": "kafka_services",
    "KafkaServices": "kafka_services",
    "AsyncKafkaTopics": "kafka_topics",
    "KafkaTopics": "kafka_topics",
    "AsyncListIdentityProviders": "list_identity_providers",
    "ListIdentityProviders": "list_identity_providers",
    "AsyncListInvitations": "list_invitations",
    "ListInvitations": "list_invitations",
    "AsyncLlmCredits": "llm_credits",
    "LlmCredits": "llm_credits",
    "AsyncManagedPostgreSqLs": "managed_postgre_sq_ls",
    "ManagedPostgreSqLs": "managed_postgre_sq_ls",
    "AsyncManagedPostgreSqlUsers": "managed_postgre_sql_users",
    "ManagedPostgreSqlUsers": "managed_postgre_sql_users",
    "AsyncManagedPostgresqlBackups": "managed_postgresql_backups",
    "ManagedPostgresqlBackups": "managed_postgresql_backups",
    "AsyncManagedPostgresqlImports": "managed_postgresql_imports",
    "ManagedPostgresqlImports": "managed_postgresql_imports",
    "AsyncModelCatalog": "model_catalog",
    "ModelCatalog": "model_catalog",
    "AsyncModelServing": "model_serving",
    "ModelServing": "model_serving",
    "AsyncMonitoring": "monitoring",
    "Monitoring": "monitoring",
    "AsyncNewsletter": "newsletter",
    "Newsletter": "newsletter",
    "AsyncNextflow": "nextflow",
    "Nextflow": "nextflow",
    "AsyncOntology": "ontology",
    "Ontology": "ontology",
    "AsyncOpenData": "open_data",
    "OpenData": "open_data",
    "AsyncOrgStorage": "org_storage",
    "OrgStorage": "org_storage",
    "AsyncOrganizationFeatures": "organization_features",
    "OrganizationFeatures": "organization_features",
    "AsyncOrganizations": "organizations",
    "Organizations": "organizations",
    "AsyncOrgs": "orgs",
    "Orgs": "orgs",
    "AsyncPetiteRequete": "petite_requete",
    "PetiteRequete": "petite_requete",
    "AsyncPipelines": "pipelines",
    "Pipelines": "pipelines",
    "AsyncPostgresqlCreatePostgresqlDataContainer": "postgresql_create_postgresql_data_container",
    "PostgresqlCreatePostgresqlDataContainer": "postgresql_create_postgresql_data_container",
    "AsyncPostgresqlGetPostgresqlDataContainer": "postgresql_get_postgresql_data_container",
    "PostgresqlGetPostgresqlDataContainer": "postgresql_get_postgresql_data_container",
    "AsyncQuotas": "quotas",
    "Quotas": "quotas",
    "AsyncRedeemInvitation": "redeem_invitation",
    "RedeemInvitation": "redeem_invitation",
    "AsyncRegisterInvitation": "register_invitation",
    "RegisterInvitation": "register_invitation",
    "AsyncRegistries": "registries",
    "Registries": "registries",
    "AsyncRegistry": "registry",
    "Registry": "registry",
    "AsyncRegistryProjects": "registry_projects",
    "RegistryProjects": "registry_projects",
    "AsyncRegistryViews": "registry_views",
    "RegistryViews": "registry_views",
    "AsyncResendInvitation": "resend_invitation",
    "ResendInvitation": "resend_invitation",
    "AsyncRevokeInvitation": "revoke_invitation",
    "RevokeInvitation": "revoke_invitation",
    "AsyncS3LongLivedKeys": "s3_long_lived_keys",
    "S3LongLivedKeys": "s3_long_lived_keys",
    "AsyncS3Sessions": "s3_sessions",
    "S3Sessions": "s3_sessions",
    "AsyncSapienceResources": "sapience_resources",
    "SapienceResources": "sapience_resources",
    "AsyncSecrets": "secrets",
    "Secrets": "secrets",
    "AsyncSecurity": "security",
    "Security": "security",
    "AsyncServiceAccounts": "service_accounts",
    "ServiceAccounts": "service_accounts",
    "AsyncServiceLinks": "service_links",
    "ServiceLinks": "service_links",
    "AsyncSharedModels": "shared_models",
    "SharedModels": "shared_models",
    "AsyncSuperCatalogExposureHandlers": "super_catalog_exposure_handlers",
    "SuperCatalogExposureHandlers": "super_catalog_exposure_handlers",
    "AsyncSuperCatalogHandlers": "super_catalog_handlers",
    "SuperCatalogHandlers": "super_catalog_handlers",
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
    "AsyncTableClassifications": "table_classifications",
    "TableClassifications": "table_classifications",
    "AsyncTerraformRegistry": "terraform_registry",
    "TerraformRegistry": "terraform_registry",
    "AsyncTokenUsage": "token_usage",
    "TokenUsage": "token_usage",
    "AsyncTrinoConnectors": "trino_connectors",
    "TrinoConnectors": "trino_connectors",
    "AsyncUnifiedCatalog": "unified_catalog",
    "UnifiedCatalog": "unified_catalog",
    "AsyncUserAttributes": "user_attributes",
    "UserAttributes": "user_attributes",
    "AsyncVerifySignupRequest": "verify_signup_request",
    "VerifySignupRequest": "verify_signup_request",
    "AsyncWorkloadSecurity": "workload_security",
    "WorkloadSecurity": "workload_security",
    "AsyncWorkstationTemplates": "workstation_templates",
    "WorkstationTemplates": "workstation_templates",
}


def __getattr__(name: str) -> t.Any:
    module = _MODULES.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    value = getattr(importlib.import_module(f".{module}", __name__), name)
    globals()[name] = value
    return value


def __dir__() -> list[str]:
    return sorted({*globals(), *_MODULES})


__all__ = [
    "APIConnectionError",
    "APIError",
    "APIResponse",
    "APIResponseValidationError",
    "APITimeoutError",
    "AsyncHyperfluid",
    "AsyncEventStream",
    "AsyncPage",
    "AsyncPaginator",
    "AsyncStream",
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
    "AsyncAiAgents",
    "AiAgents",
    "AsyncAirflowConnections",
    "AirflowConnections",
    "AsyncAirflows",
    "Airflows",
    "AsyncAlertRules",
    "AlertRules",
    "AsyncAlertingSettings",
    "AlertingSettings",
    "AsyncApiKeys",
    "ApiKeys",
    "AsyncAppInstances",
    "AppInstances",
    "AsyncAppTemplates",
    "AppTemplates",
    "AsyncAtlas",
    "Atlas",
    "AsyncAuditLogs",
    "AuditLogs",
    "AsyncAuthorization",
    "Authorization",
    "AsyncBackupTargets",
    "BackupTargets",
    "AsyncBifrost",
    "Bifrost",
    "AsyncBuckets",
    "Buckets",
    "AsyncChangelogs",
    "Changelogs",
    "AsyncCheckNameAvailability",
    "CheckNameAvailability",
    "AsyncCiRunners",
    "CiRunners",
    "AsyncCli",
    "Cli",
    "AsyncComputeDocks",
    "ComputeDocks",
    "AsyncConsoleConfig",
    "ConsoleConfig",
    "AsyncContainerApps",
    "ContainerApps",
    "AsyncConverters",
    "Converters",
    "ConvertersFilePreviewBody",
    "ConvertersFileToTableBody",
    "AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable",
    "CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable",
    "AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers",
    "CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers",
    "AsyncCreateInvitation",
    "CreateInvitation",
    "AsyncCreateSignupRequest",
    "CreateSignupRequest",
    "AsyncDagsters",
    "Dagsters",
    "AsyncDashboards",
    "Dashboards",
    "AsyncDataDocks",
    "DataDocks",
    "AsyncDeclineInvitation",
    "DeclineInvitation",
    "AsyncDevWorkstations",
    "DevWorkstations",
    "AsyncDevWorkstationsAgentChat",
    "DevWorkstationsAgentChat",
    "AsyncDevWorkstationsAi",
    "DevWorkstationsAi",
    "AsyncDevWorkstationsAudit",
    "DevWorkstationsAudit",
    "AsyncDevWorkstationsEgressAllowlists",
    "DevWorkstationsEgressAllowlists",
    "AsyncDevWorkstationsEgressFlows",
    "DevWorkstationsEgressFlows",
    "AsyncDevWorkstationsFiles",
    "DevWorkstationsFiles",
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
    "AsyncDevWorkstationsSkillRegistries",
    "DevWorkstationsSkillRegistries",
    "AsyncDomainVerifications",
    "DomainVerifications",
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
    "AsyncForgejoRunners",
    "ForgejoRunners",
    "AsyncGetDataContainer",
    "GetDataContainer",
    "AsyncGetInvitationPreview",
    "GetInvitationPreview",
    "AsyncGetSignupPageCopy",
    "GetSignupPageCopy",
    "AsyncGitHubRunners",
    "GitHubRunners",
    "AsyncHandlers",
    "Handlers",
    "AsyncHarbors",
    "Harbors",
    "AsyncHfKeyValueCaches",
    "HfKeyValueCaches",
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
    "AsyncIcebergOptimize",
    "IcebergOptimize",
    "AsyncIdentityProviders",
    "IdentityProviders",
    "AsyncKafkaServices",
    "KafkaServices",
    "AsyncKafkaTopics",
    "KafkaTopics",
    "AsyncListIdentityProviders",
    "ListIdentityProviders",
    "AsyncListInvitations",
    "ListInvitations",
    "AsyncLlmCredits",
    "LlmCredits",
    "AsyncManagedPostgreSqLs",
    "ManagedPostgreSqLs",
    "AsyncManagedPostgreSqlUsers",
    "ManagedPostgreSqlUsers",
    "AsyncManagedPostgresqlBackups",
    "ManagedPostgresqlBackups",
    "AsyncManagedPostgresqlImports",
    "ManagedPostgresqlImports",
    "AsyncModelCatalog",
    "ModelCatalog",
    "AsyncModelServing",
    "ModelServing",
    "AsyncMonitoring",
    "Monitoring",
    "AsyncNewsletter",
    "Newsletter",
    "AsyncNextflow",
    "Nextflow",
    "AsyncOntology",
    "Ontology",
    "AsyncOpenData",
    "OpenData",
    "AsyncOrgStorage",
    "OrgStorage",
    "AsyncOrganizationFeatures",
    "OrganizationFeatures",
    "AsyncOrganizations",
    "Organizations",
    "AsyncOrgs",
    "Orgs",
    "AsyncPetiteRequete",
    "PetiteRequete",
    "AsyncPipelines",
    "Pipelines",
    "AsyncPostgresqlCreatePostgresqlDataContainer",
    "PostgresqlCreatePostgresqlDataContainer",
    "AsyncPostgresqlGetPostgresqlDataContainer",
    "PostgresqlGetPostgresqlDataContainer",
    "AsyncQuotas",
    "Quotas",
    "AsyncRedeemInvitation",
    "RedeemInvitation",
    "AsyncRegisterInvitation",
    "RegisterInvitation",
    "AsyncRegistries",
    "Registries",
    "AsyncRegistry",
    "Registry",
    "AsyncRegistryProjects",
    "RegistryProjects",
    "AsyncRegistryViews",
    "RegistryViews",
    "AsyncResendInvitation",
    "ResendInvitation",
    "AsyncRevokeInvitation",
    "RevokeInvitation",
    "AsyncS3LongLivedKeys",
    "S3LongLivedKeys",
    "AsyncS3Sessions",
    "S3Sessions",
    "AsyncSapienceResources",
    "SapienceResources",
    "AsyncSecrets",
    "Secrets",
    "AsyncSecurity",
    "Security",
    "AsyncServiceAccounts",
    "ServiceAccounts",
    "AsyncServiceLinks",
    "ServiceLinks",
    "AsyncSharedModels",
    "SharedModels",
    "AsyncSuperCatalogExposureHandlers",
    "SuperCatalogExposureHandlers",
    "AsyncSuperCatalogHandlers",
    "SuperCatalogHandlers",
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
    "AsyncTableClassifications",
    "TableClassifications",
    "AsyncTerraformRegistry",
    "TerraformRegistry",
    "AsyncTokenUsage",
    "TokenUsage",
    "AsyncTrinoConnectors",
    "TrinoConnectors",
    "AsyncUnifiedCatalog",
    "UnifiedCatalog",
    "AsyncUserAttributes",
    "UserAttributes",
    "AsyncVerifySignupRequest",
    "VerifySignupRequest",
    "AsyncWorkloadSecurity",
    "WorkloadSecurity",
    "AsyncWorkstationTemplates",
    "WorkstationTemplates",
]
