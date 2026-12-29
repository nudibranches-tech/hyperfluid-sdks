// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Threading;
using System.Threading.Tasks;

namespace Hyperfluid;

/// <summary>The Hyperfluid API, as <see cref="HyperfluidClient"/> implements it; mock it in tests.</summary>
public interface IHyperfluidClient : IDisposable
{
    /// <summary>The <c>accept_invitation</c> operations.</summary>
    IAcceptInvitationApi AcceptInvitation { get; }

    /// <summary>The <c>access_requests</c> operations.</summary>
    IAccessRequestsApi AccessRequests { get; }

    /// <summary>The <c>account</c> operations.</summary>
    IAccountApi Account { get; }

    /// <summary>The <c>agent_verdicts</c> operations.</summary>
    IAgentVerdictsApi AgentVerdicts { get; }

    /// <summary>The <c>ai_agents</c> operations.</summary>
    IAiAgentsApi AiAgents { get; }

    /// <summary>The <c>airflow_connections</c> operations.</summary>
    IAirflowConnectionsApi AirflowConnections { get; }

    /// <summary>The <c>airflows</c> operations.</summary>
    IAirflowsApi Airflows { get; }

    /// <summary>The <c>alert_rule_templates</c> operations.</summary>
    IAlertRuleTemplatesApi AlertRuleTemplates { get; }

    /// <summary>The <c>alert_rules</c> operations.</summary>
    IAlertRulesApi AlertRules { get; }

    /// <summary>The <c>alerting_matrix_bots</c> operations.</summary>
    IAlertingMatrixBotsApi AlertingMatrixBots { get; }

    /// <summary>The <c>alerting_settings</c> operations.</summary>
    IAlertingSettingsApi AlertingSettings { get; }

    /// <summary>The <c>api_keys</c> operations.</summary>
    IApiKeysApi ApiKeys { get; }

    /// <summary>The <c>app_instances</c> operations.</summary>
    IAppInstancesApi AppInstances { get; }

    /// <summary>The <c>app_templates</c> operations.</summary>
    IAppTemplatesApi AppTemplates { get; }

    /// <summary>The <c>argo_cd</c> operations.</summary>
    IArgoCdApi ArgoCd { get; }

    /// <summary>The <c>atlas</c> operations.</summary>
    IAtlasApi Atlas { get; }

    /// <summary>The <c>audit_logs</c> operations.</summary>
    IAuditLogsApi AuditLogs { get; }

    /// <summary>The <c>authorization</c> operations.</summary>
    IAuthorizationApi Authorization { get; }

    /// <summary>The <c>backup_targets</c> operations.</summary>
    IBackupTargetsApi BackupTargets { get; }

    /// <summary>The <c>bifrost</c> operations.</summary>
    IBifrostApi Bifrost { get; }

    /// <summary>The <c>buckets</c> operations.</summary>
    IBucketsApi Buckets { get; }

    /// <summary>The <c>changelogs</c> operations.</summary>
    IChangelogsApi Changelogs { get; }

    /// <summary>The <c>check_name_availability</c> operations.</summary>
    ICheckNameAvailabilityApi CheckNameAvailability { get; }

    /// <summary>The <c>ci_runners</c> operations.</summary>
    ICiRunnersApi CiRunners { get; }

    /// <summary>The <c>cli</c> operations.</summary>
    ICliApi Cli { get; }

    /// <summary>The <c>code</c> operations.</summary>
    ICodeApi Code { get; }

    /// <summary>The <c>compute_docks</c> operations.</summary>
    IComputeDocksApi ComputeDocks { get; }

    /// <summary>The <c>console_config</c> operations.</summary>
    IConsoleConfigApi ConsoleConfig { get; }

    /// <summary>The <c>container_apps</c> operations.</summary>
    IContainerAppsApi ContainerApps { get; }

    /// <summary>The <c>container_apps_git_source</c> operations.</summary>
    IContainerAppsGitSourceApi ContainerAppsGitSource { get; }

    /// <summary>The <c>converters</c> operations.</summary>
    IConvertersApi Converters { get; }

    /// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations.</summary>
    ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable { get; }

    /// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations.</summary>
    ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers { get; }

    /// <summary>The <c>create_invitation</c> operations.</summary>
    ICreateInvitationApi CreateInvitation { get; }

    /// <summary>The <c>create_invitation_link</c> operations.</summary>
    ICreateInvitationLinkApi CreateInvitationLink { get; }

    /// <summary>The <c>create_signup_request</c> operations.</summary>
    ICreateSignupRequestApi CreateSignupRequest { get; }

    /// <summary>The <c>dashboards</c> operations.</summary>
    IDashboardsApi Dashboards { get; }

    /// <summary>The <c>data_docks</c> operations.</summary>
    IDataDocksApi DataDocks { get; }

    /// <summary>The <c>decisions</c> operations.</summary>
    IDecisionsApi Decisions { get; }

    /// <summary>The <c>decline_invitation</c> operations.</summary>
    IDeclineInvitationApi DeclineInvitation { get; }

    /// <summary>The <c>deferred_inference</c> operations.</summary>
    IDeferredInferenceApi DeferredInference { get; }

    /// <summary>The <c>dev_workstations</c> operations.</summary>
    IDevWorkstationsApi DevWorkstations { get; }

    /// <summary>The <c>dev_workstations_agent_chat</c> operations.</summary>
    IDevWorkstationsAgentChatApi DevWorkstationsAgentChat { get; }

    /// <summary>The <c>dev_workstations_ai</c> operations.</summary>
    IDevWorkstationsAiApi DevWorkstationsAi { get; }

    /// <summary>The <c>dev_workstations_audit</c> operations.</summary>
    IDevWorkstationsAuditApi DevWorkstationsAudit { get; }

    /// <summary>The <c>dev_workstations_egress_flows</c> operations.</summary>
    IDevWorkstationsEgressFlowsApi DevWorkstationsEgressFlows { get; }

    /// <summary>The <c>dev_workstations_files</c> operations.</summary>
    IDevWorkstationsFilesApi DevWorkstationsFiles { get; }

    /// <summary>The <c>dev_workstations_forgejo</c> operations.</summary>
    IDevWorkstationsForgejoApi DevWorkstationsForgejo { get; }

    /// <summary>The <c>dev_workstations_git_ops</c> operations.</summary>
    IDevWorkstationsGitOpsApi DevWorkstationsGitOps { get; }

    /// <summary>The <c>dev_workstations_metrics</c> operations.</summary>
    IDevWorkstationsMetricsApi DevWorkstationsMetrics { get; }

    /// <summary>The <c>dev_workstations_preview_ports</c> operations.</summary>
    IDevWorkstationsPreviewPortsApi DevWorkstationsPreviewPorts { get; }

    /// <summary>The <c>dev_workstations_preview_proxy</c> operations.</summary>
    IDevWorkstationsPreviewProxyApi DevWorkstationsPreviewProxy { get; }

    /// <summary>The <c>dev_workstations_repositories</c> operations.</summary>
    IDevWorkstationsRepositoriesApi DevWorkstationsRepositories { get; }

    /// <summary>The <c>dev_workstations_scm</c> operations.</summary>
    IDevWorkstationsScmApi DevWorkstationsScm { get; }

    /// <summary>The <c>dev_workstations_scm_credential</c> operations.</summary>
    IDevWorkstationsScmCredentialApi DevWorkstationsScmCredential { get; }

    /// <summary>The <c>dev_workstations_skill_registries</c> operations.</summary>
    IDevWorkstationsSkillRegistriesApi DevWorkstationsSkillRegistries { get; }

    /// <summary>The <c>domain_verifications</c> operations.</summary>
    IDomainVerificationsApi DomainVerifications { get; }

    /// <summary>The <c>egress</c> operations.</summary>
    IEgressApi Egress { get; }

    /// <summary>The <c>faker_create_schema</c> operations.</summary>
    IFakerCreateSchemaApi FakerCreateSchema { get; }

    /// <summary>The <c>faker_create_table</c> operations.</summary>
    IFakerCreateTableApi FakerCreateTable { get; }

    /// <summary>The <c>faker_create_table_structured</c> operations.</summary>
    IFakerCreateTableStructuredApi FakerCreateTableStructured { get; }

    /// <summary>The <c>faker_delete_schema</c> operations.</summary>
    IFakerDeleteSchemaApi FakerDeleteSchema { get; }

    /// <summary>The <c>faker_delete_schema_preview</c> operations.</summary>
    IFakerDeleteSchemaPreviewApi FakerDeleteSchemaPreview { get; }

    /// <summary>The <c>faker_delete_table</c> operations.</summary>
    IFakerDeleteTableApi FakerDeleteTable { get; }

    /// <summary>The <c>faker_delete_table_preview</c> operations.</summary>
    IFakerDeleteTablePreviewApi FakerDeleteTablePreview { get; }

    /// <summary>The <c>faker_get_field_types</c> operations.</summary>
    IFakerGetFieldTypesApi FakerGetFieldTypes { get; }

    /// <summary>The <c>faker_get_schemas</c> operations.</summary>
    IFakerGetSchemasApi FakerGetSchemas { get; }

    /// <summary>The <c>faker_get_table</c> operations.</summary>
    IFakerGetTableApi FakerGetTable { get; }

    /// <summary>The <c>faker_get_tables</c> operations.</summary>
    IFakerGetTablesApi FakerGetTables { get; }

    /// <summary>The <c>faker_update_table</c> operations.</summary>
    IFakerUpdateTableApi FakerUpdateTable { get; }

    /// <summary>The <c>flink_artifacts</c> operations.</summary>
    IFlinkArtifactsApi FlinkArtifacts { get; }

    /// <summary>The <c>flink_deployments</c> operations.</summary>
    IFlinkDeploymentsApi FlinkDeployments { get; }

    /// <summary>The <c>flink_jobs</c> operations.</summary>
    IFlinkJobsApi FlinkJobs { get; }

    /// <summary>The <c>flink_savepoints</c> operations.</summary>
    IFlinkSavepointsApi FlinkSavepoints { get; }

    /// <summary>The <c>flink_sql</c> operations.</summary>
    IFlinkSqlApi FlinkSql { get; }

    /// <summary>The <c>forgejo_runners</c> operations.</summary>
    IForgejoRunnersApi ForgejoRunners { get; }

    /// <summary>The <c>get_data_container</c> operations.</summary>
    IGetDataContainerApi GetDataContainer { get; }

    /// <summary>The <c>get_invitation_access</c> operations.</summary>
    IGetInvitationAccessApi GetInvitationAccess { get; }

    /// <summary>The <c>get_invitation_preview</c> operations.</summary>
    IGetInvitationPreviewApi GetInvitationPreview { get; }

    /// <summary>The <c>get_signup_page_copy</c> operations.</summary>
    IGetSignupPageCopyApi GetSignupPageCopy { get; }

    /// <summary>The <c>get_signup_page_settings</c> operations.</summary>
    IGetSignupPageSettingsApi GetSignupPageSettings { get; }

    /// <summary>The <c>git_hub_runners</c> operations.</summary>
    IGitHubRunnersApi GitHubRunners { get; }

    /// <summary>The <c>handlers</c> operations.</summary>
    IHandlersApi Handlers { get; }

    /// <summary>The <c>harbors</c> operations.</summary>
    IHarborsApi Harbors { get; }

    /// <summary>The <c>helm_conversion</c> operations.</summary>
    IHelmConversionApi HelmConversion { get; }

    /// <summary>The <c>hf_key_value_caches</c> operations.</summary>
    IHfKeyValueCachesApi HfKeyValueCaches { get; }

    /// <summary>The <c>hf_rabbit_mqs</c> operations.</summary>
    IHfRabbitMqsApi HfRabbitMqs { get; }

    /// <summary>The <c>iceberg_create_iceberg_data_container</c> operations.</summary>
    IIcebergCreateIcebergDataContainerApi IcebergCreateIcebergDataContainer { get; }

    /// <summary>The <c>iceberg_create_schema</c> operations.</summary>
    IIcebergCreateSchemaApi IcebergCreateSchema { get; }

    /// <summary>The <c>iceberg_create_table</c> operations.</summary>
    IIcebergCreateTableApi IcebergCreateTable { get; }

    /// <summary>The <c>iceberg_delete_schema</c> operations.</summary>
    IIcebergDeleteSchemaApi IcebergDeleteSchema { get; }

    /// <summary>The <c>iceberg_delete_table</c> operations.</summary>
    IIcebergDeleteTableApi IcebergDeleteTable { get; }

    /// <summary>The <c>iceberg_get_iceberg_data_container</c> operations.</summary>
    IIcebergGetIcebergDataContainerApi IcebergGetIcebergDataContainer { get; }

    /// <summary>The <c>iceberg_get_schemas</c> operations.</summary>
    IIcebergGetSchemasApi IcebergGetSchemas { get; }

    /// <summary>The <c>iceberg_get_table_columns</c> operations.</summary>
    IIcebergGetTableColumnsApi IcebergGetTableColumns { get; }

    /// <summary>The <c>iceberg_get_tables</c> operations.</summary>
    IIcebergGetTablesApi IcebergGetTables { get; }

    /// <summary>The <c>iceberg_health</c> operations.</summary>
    IIcebergHealthApi IcebergHealth { get; }

    /// <summary>The <c>iceberg_optimize</c> operations.</summary>
    IIcebergOptimizeApi IcebergOptimize { get; }

    /// <summary>The <c>identity_providers</c> operations.</summary>
    IIdentityProvidersApi IdentityProviders { get; }

    /// <summary>The <c>image_trust</c> operations.</summary>
    IImageTrustApi ImageTrust { get; }

    /// <summary>The <c>inventory</c> operations.</summary>
    IInventoryApi Inventory { get; }

    /// <summary>The <c>kafka_accesses</c> operations.</summary>
    IKafkaAccessesApi KafkaAccesses { get; }

    /// <summary>The <c>kafka_clients</c> operations.</summary>
    IKafkaClientsApi KafkaClients { get; }

    /// <summary>The <c>kafka_consumer_groups</c> operations.</summary>
    IKafkaConsumerGroupsApi KafkaConsumerGroups { get; }

    /// <summary>The <c>kafka_messages</c> operations.</summary>
    IKafkaMessagesApi KafkaMessages { get; }

    /// <summary>The <c>kafka_replication</c> operations.</summary>
    IKafkaReplicationApi KafkaReplication { get; }

    /// <summary>The <c>kafka_schemas</c> operations.</summary>
    IKafkaSchemasApi KafkaSchemas { get; }

    /// <summary>The <c>kafka_services</c> operations.</summary>
    IKafkaServicesApi KafkaServices { get; }

    /// <summary>The <c>kafka_topics</c> operations.</summary>
    IKafkaTopicsApi KafkaTopics { get; }

    /// <summary>The <c>list_identity_providers</c> operations.</summary>
    IListIdentityProvidersApi ListIdentityProviders { get; }

    /// <summary>The <c>list_invitations</c> operations.</summary>
    IListInvitationsApi ListInvitations { get; }

    /// <summary>The <c>llm_credits</c> operations.</summary>
    ILlmCreditsApi LlmCredits { get; }

    /// <summary>The <c>llm_token_budgets</c> operations.</summary>
    ILlmTokenBudgetsApi LlmTokenBudgets { get; }

    /// <summary>The <c>log_investigations</c> operations.</summary>
    ILogInvestigationsApi LogInvestigations { get; }

    /// <summary>The <c>managed_postgre_sq_ls</c> operations.</summary>
    IManagedPostgreSqLsApi ManagedPostgreSqLs { get; }

    /// <summary>The <c>managed_postgre_sql_users</c> operations.</summary>
    IManagedPostgreSqlUsersApi ManagedPostgreSqlUsers { get; }

    /// <summary>The <c>managed_postgresql_backups</c> operations.</summary>
    IManagedPostgresqlBackupsApi ManagedPostgresqlBackups { get; }

    /// <summary>The <c>managed_postgresql_identity_login</c> operations.</summary>
    IManagedPostgresqlIdentityLoginApi ManagedPostgresqlIdentityLogin { get; }

    /// <summary>The <c>managed_postgresql_imports</c> operations.</summary>
    IManagedPostgresqlImportsApi ManagedPostgresqlImports { get; }

    /// <summary>The <c>manifests</c> operations.</summary>
    IManifestsApi Manifests { get; }

    /// <summary>The <c>model_catalog</c> operations.</summary>
    IModelCatalogApi ModelCatalog { get; }

    /// <summary>The <c>model_serving</c> operations.</summary>
    IModelServingApi ModelServing { get; }

    /// <summary>The <c>monitoring</c> operations.</summary>
    IMonitoringApi Monitoring { get; }

    /// <summary>The <c>network_map</c> operations.</summary>
    INetworkMapApi NetworkMap { get; }

    /// <summary>The <c>nextflow</c> operations.</summary>
    INextflowApi Nextflow { get; }

    /// <summary>The <c>ontology</c> operations.</summary>
    IOntologyApi Ontology { get; }

    /// <summary>The <c>open_data</c> operations.</summary>
    IOpenDataApi OpenData { get; }

    /// <summary>The <c>org_storage</c> operations.</summary>
    IOrgStorageApi OrgStorage { get; }

    /// <summary>The <c>organization_features</c> operations.</summary>
    IOrganizationFeaturesApi OrganizationFeatures { get; }

    /// <summary>The <c>organizations</c> operations.</summary>
    IOrganizationsApi Organizations { get; }

    /// <summary>The <c>orgs</c> operations.</summary>
    IOrgsApi Orgs { get; }

    /// <summary>The <c>petite_requete</c> operations.</summary>
    IPetiteRequeteApi PetiteRequete { get; }

    /// <summary>The <c>pipelines</c> operations.</summary>
    IPipelinesApi Pipelines { get; }

    /// <summary>The <c>placement_groups</c> operations.</summary>
    IPlacementGroupsApi PlacementGroups { get; }

    /// <summary>The <c>postgresql_create_postgresql_data_container</c> operations.</summary>
    IPostgresqlCreatePostgresqlDataContainerApi PostgresqlCreatePostgresqlDataContainer { get; }

    /// <summary>The <c>postgresql_get_postgresql_data_container</c> operations.</summary>
    IPostgresqlGetPostgresqlDataContainerApi PostgresqlGetPostgresqlDataContainer { get; }

    /// <summary>The <c>quotas</c> operations.</summary>
    IQuotasApi Quotas { get; }

    /// <summary>The <c>red_team</c> operations.</summary>
    IRedTeamApi RedTeam { get; }

    /// <summary>The <c>redeem_invitation</c> operations.</summary>
    IRedeemInvitationApi RedeemInvitation { get; }

    /// <summary>The <c>register_invitation</c> operations.</summary>
    IRegisterInvitationApi RegisterInvitation { get; }

    /// <summary>The <c>registries</c> operations.</summary>
    IRegistriesApi Registries { get; }

    /// <summary>The <c>registry_projects</c> operations.</summary>
    IRegistryProjectsApi RegistryProjects { get; }

    /// <summary>The <c>registry_views</c> operations.</summary>
    IRegistryViewsApi RegistryViews { get; }

    /// <summary>The <c>resend_invitation</c> operations.</summary>
    IResendInvitationApi ResendInvitation { get; }

    /// <summary>The <c>revoke_invitation</c> operations.</summary>
    IRevokeInvitationApi RevokeInvitation { get; }

    /// <summary>The <c>s3_long_lived_keys</c> operations.</summary>
    IS3LongLivedKeysApi S3LongLivedKeys { get; }

    /// <summary>The <c>s3_sessions</c> operations.</summary>
    IS3SessionsApi S3Sessions { get; }

    /// <summary>The <c>sapience_resources</c> operations.</summary>
    ISapienceResourcesApi SapienceResources { get; }

    /// <summary>The <c>secrets</c> operations.</summary>
    ISecretsApi Secrets { get; }

    /// <summary>The <c>security</c> operations.</summary>
    ISecurityApi Security { get; }

    /// <summary>The <c>security_policies</c> operations.</summary>
    ISecurityPoliciesApi SecurityPolicies { get; }

    /// <summary>The <c>service_accounts</c> operations.</summary>
    IServiceAccountsApi ServiceAccounts { get; }

    /// <summary>The <c>service_links</c> operations.</summary>
    IServiceLinksApi ServiceLinks { get; }

    /// <summary>The <c>sftp</c> operations.</summary>
    ISftpApi Sftp { get; }

    /// <summary>The <c>shared_models</c> operations.</summary>
    ISharedModelsApi SharedModels { get; }

    /// <summary>The <c>stream_connectors</c> operations.</summary>
    IStreamConnectorsApi StreamConnectors { get; }

    /// <summary>The <c>super_catalog_exposure_handlers</c> operations.</summary>
    ISuperCatalogExposureHandlersApi SuperCatalogExposureHandlers { get; }

    /// <summary>The <c>super_catalog_handlers</c> operations.</summary>
    ISuperCatalogHandlersApi SuperCatalogHandlers { get; }

    /// <summary>The <c>super_data_access_handlers</c> operations.</summary>
    ISuperDataAccessHandlersApi SuperDataAccessHandlers { get; }

    /// <summary>The <c>super_internet_exposure_handlers</c> operations.</summary>
    ISuperInternetExposureHandlersApi SuperInternetExposureHandlers { get; }

    /// <summary>The <c>super_organizations_list_users</c> operations.</summary>
    ISuperOrganizationsListUsersApi SuperOrganizationsListUsers { get; }

    /// <summary>The <c>super_resource_groups_handlers</c> operations.</summary>
    ISuperResourceGroupsHandlersApi SuperResourceGroupsHandlers { get; }

    /// <summary>The <c>super_search_handlers</c> operations.</summary>
    ISuperSearchHandlersApi SuperSearchHandlers { get; }

    /// <summary>The <c>support</c> operations.</summary>
    ISupportApi Support { get; }

    /// <summary>The <c>table_classifications</c> operations.</summary>
    ITableClassificationsApi TableClassifications { get; }

    /// <summary>The <c>tags</c> operations.</summary>
    ITagsApi Tags { get; }

    /// <summary>The <c>terraform_registry</c> operations.</summary>
    ITerraformRegistryApi TerraformRegistry { get; }

    /// <summary>The <c>token_usage</c> operations.</summary>
    ITokenUsageApi TokenUsage { get; }

    /// <summary>The <c>tool_servers</c> operations.</summary>
    IToolServersApi ToolServers { get; }

    /// <summary>The <c>trino_connectors</c> operations.</summary>
    ITrinoConnectorsApi TrinoConnectors { get; }

    /// <summary>The <c>unified_catalog</c> operations.</summary>
    IUnifiedCatalogApi UnifiedCatalog { get; }

    /// <summary>The <c>update_invitation_access</c> operations.</summary>
    IUpdateInvitationAccessApi UpdateInvitationAccess { get; }

    /// <summary>The <c>user_attributes</c> operations.</summary>
    IUserAttributesApi UserAttributes { get; }

    /// <summary>The <c>user_pools</c> operations.</summary>
    IUserPoolsApi UserPools { get; }

    /// <summary>The <c>verify_signup_request</c> operations.</summary>
    IVerifySignupRequestApi VerifySignupRequest { get; }

    /// <summary>The <c>virtual_desktops</c> operations.</summary>
    IVirtualDesktopsApi VirtualDesktops { get; }

    /// <summary>The <c>virtual_machine_users</c> operations.</summary>
    IVirtualMachineUsersApi VirtualMachineUsers { get; }

    /// <summary>The <c>virtual_machines</c> operations.</summary>
    IVirtualMachinesApi VirtualMachines { get; }

    /// <summary>The <c>volume_backends</c> operations.</summary>
    IVolumeBackendsApi VolumeBackends { get; }

    /// <summary>The <c>volume_backups</c> operations.</summary>
    IVolumeBackupsApi VolumeBackups { get; }

    /// <summary>The <c>volumes</c> operations.</summary>
    IVolumesApi Volumes { get; }

    /// <summary>The <c>workload_security</c> operations.</summary>
    IWorkloadSecurityApi WorkloadSecurity { get; }

    /// <summary>The <c>workstation_templates</c> operations.</summary>
    IWorkstationTemplatesApi WorkstationTemplates { get; }

    /// <summary>The <c>yggdrasil</c> operations.</summary>
    IYggdrasilApi Yggdrasil { get; }
}

/// <summary>
/// Entry point of the Hyperfluid API. Thread-safe: create one and reuse it.
/// </summary>
/// <example>
/// <code>
/// using var client = new HyperfluidClient(); // reads HYPERFLUID_API_KEY
/// </code>
/// With <c>IHttpClientFactory</c>: <c>new HyperfluidClient(factory.CreateClient("hyperfluid"), "your-api-key")</c>.
/// </example>
public sealed partial class HyperfluidClient : IHyperfluidClient
{
    private static readonly ApiAuth s_auth = new(
        new Dictionary<string, SecurityScheme> { ["bearer"] = new(SchemeKind.Bearer) },
        [
            ["bearer"],
        ]
    );

    private readonly ApiTransport _transport;

    /// <summary>Creates a client with its own connection pool.</summary>
    /// <param name="token">The bearer token; when null, <c>Token</c> of the options, else the <c>HYPERFLUID_API_KEY</c> environment variable.</param>
    /// <param name="options">Base URL, timeout, retries, middleware and credentials.</param>
    public HyperfluidClient(string? token = null, HyperfluidClientOptions? options = null)
    {
        _transport = CreateTransport(token, options ?? new(), http: null);
        AcceptInvitation = new(_transport);
        AccessRequests = new(_transport);
        Account = new(_transport);
        AgentVerdicts = new(_transport);
        AiAgents = new(_transport);
        AirflowConnections = new(_transport);
        Airflows = new(_transport);
        AlertRuleTemplates = new(_transport);
        AlertRules = new(_transport);
        AlertingMatrixBots = new(_transport);
        AlertingSettings = new(_transport);
        ApiKeys = new(_transport);
        AppInstances = new(_transport);
        AppTemplates = new(_transport);
        ArgoCd = new(_transport);
        Atlas = new(_transport);
        AuditLogs = new(_transport);
        Authorization = new(_transport);
        BackupTargets = new(_transport);
        Bifrost = new(_transport);
        Buckets = new(_transport);
        Changelogs = new(_transport);
        CheckNameAvailability = new(_transport);
        CiRunners = new(_transport);
        Cli = new(_transport);
        Code = new(_transport);
        ComputeDocks = new(_transport);
        ConsoleConfig = new(_transport);
        ContainerApps = new(_transport);
        ContainerAppsGitSource = new(_transport);
        Converters = new(_transport);
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable = new(_transport);
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers = new(_transport);
        CreateInvitation = new(_transport);
        CreateInvitationLink = new(_transport);
        CreateSignupRequest = new(_transport);
        Dashboards = new(_transport);
        DataDocks = new(_transport);
        Decisions = new(_transport);
        DeclineInvitation = new(_transport);
        DeferredInference = new(_transport);
        DevWorkstations = new(_transport);
        DevWorkstationsAgentChat = new(_transport);
        DevWorkstationsAi = new(_transport);
        DevWorkstationsAudit = new(_transport);
        DevWorkstationsEgressFlows = new(_transport);
        DevWorkstationsFiles = new(_transport);
        DevWorkstationsForgejo = new(_transport);
        DevWorkstationsGitOps = new(_transport);
        DevWorkstationsMetrics = new(_transport);
        DevWorkstationsPreviewPorts = new(_transport);
        DevWorkstationsPreviewProxy = new(_transport);
        DevWorkstationsRepositories = new(_transport);
        DevWorkstationsScm = new(_transport);
        DevWorkstationsScmCredential = new(_transport);
        DevWorkstationsSkillRegistries = new(_transport);
        DomainVerifications = new(_transport);
        Egress = new(_transport);
        FakerCreateSchema = new(_transport);
        FakerCreateTable = new(_transport);
        FakerCreateTableStructured = new(_transport);
        FakerDeleteSchema = new(_transport);
        FakerDeleteSchemaPreview = new(_transport);
        FakerDeleteTable = new(_transport);
        FakerDeleteTablePreview = new(_transport);
        FakerGetFieldTypes = new(_transport);
        FakerGetSchemas = new(_transport);
        FakerGetTable = new(_transport);
        FakerGetTables = new(_transport);
        FakerUpdateTable = new(_transport);
        FlinkArtifacts = new(_transport);
        FlinkDeployments = new(_transport);
        FlinkJobs = new(_transport);
        FlinkSavepoints = new(_transport);
        FlinkSql = new(_transport);
        ForgejoRunners = new(_transport);
        GetDataContainer = new(_transport);
        GetInvitationAccess = new(_transport);
        GetInvitationPreview = new(_transport);
        GetSignupPageCopy = new(_transport);
        GetSignupPageSettings = new(_transport);
        GitHubRunners = new(_transport);
        Handlers = new(_transport);
        Harbors = new(_transport);
        HelmConversion = new(_transport);
        HfKeyValueCaches = new(_transport);
        HfRabbitMqs = new(_transport);
        IcebergCreateIcebergDataContainer = new(_transport);
        IcebergCreateSchema = new(_transport);
        IcebergCreateTable = new(_transport);
        IcebergDeleteSchema = new(_transport);
        IcebergDeleteTable = new(_transport);
        IcebergGetIcebergDataContainer = new(_transport);
        IcebergGetSchemas = new(_transport);
        IcebergGetTableColumns = new(_transport);
        IcebergGetTables = new(_transport);
        IcebergHealth = new(_transport);
        IcebergOptimize = new(_transport);
        IdentityProviders = new(_transport);
        ImageTrust = new(_transport);
        Inventory = new(_transport);
        KafkaAccesses = new(_transport);
        KafkaClients = new(_transport);
        KafkaConsumerGroups = new(_transport);
        KafkaMessages = new(_transport);
        KafkaReplication = new(_transport);
        KafkaSchemas = new(_transport);
        KafkaServices = new(_transport);
        KafkaTopics = new(_transport);
        ListIdentityProviders = new(_transport);
        ListInvitations = new(_transport);
        LlmCredits = new(_transport);
        LlmTokenBudgets = new(_transport);
        LogInvestigations = new(_transport);
        ManagedPostgreSqLs = new(_transport);
        ManagedPostgreSqlUsers = new(_transport);
        ManagedPostgresqlBackups = new(_transport);
        ManagedPostgresqlIdentityLogin = new(_transport);
        ManagedPostgresqlImports = new(_transport);
        Manifests = new(_transport);
        ModelCatalog = new(_transport);
        ModelServing = new(_transport);
        Monitoring = new(_transport);
        NetworkMap = new(_transport);
        Nextflow = new(_transport);
        Ontology = new(_transport);
        OpenData = new(_transport);
        OrgStorage = new(_transport);
        OrganizationFeatures = new(_transport);
        Organizations = new(_transport);
        Orgs = new(_transport);
        PetiteRequete = new(_transport);
        Pipelines = new(_transport);
        PlacementGroups = new(_transport);
        PostgresqlCreatePostgresqlDataContainer = new(_transport);
        PostgresqlGetPostgresqlDataContainer = new(_transport);
        Quotas = new(_transport);
        RedTeam = new(_transport);
        RedeemInvitation = new(_transport);
        RegisterInvitation = new(_transport);
        Registries = new(_transport);
        RegistryProjects = new(_transport);
        RegistryViews = new(_transport);
        ResendInvitation = new(_transport);
        RevokeInvitation = new(_transport);
        S3LongLivedKeys = new(_transport);
        S3Sessions = new(_transport);
        SapienceResources = new(_transport);
        Secrets = new(_transport);
        Security = new(_transport);
        SecurityPolicies = new(_transport);
        ServiceAccounts = new(_transport);
        ServiceLinks = new(_transport);
        Sftp = new(_transport);
        SharedModels = new(_transport);
        StreamConnectors = new(_transport);
        SuperCatalogExposureHandlers = new(_transport);
        SuperCatalogHandlers = new(_transport);
        SuperDataAccessHandlers = new(_transport);
        SuperInternetExposureHandlers = new(_transport);
        SuperOrganizationsListUsers = new(_transport);
        SuperResourceGroupsHandlers = new(_transport);
        SuperSearchHandlers = new(_transport);
        Support = new(_transport);
        TableClassifications = new(_transport);
        Tags = new(_transport);
        TerraformRegistry = new(_transport);
        TokenUsage = new(_transport);
        ToolServers = new(_transport);
        TrinoConnectors = new(_transport);
        UnifiedCatalog = new(_transport);
        UpdateInvitationAccess = new(_transport);
        UserAttributes = new(_transport);
        UserPools = new(_transport);
        VerifySignupRequest = new(_transport);
        VirtualDesktops = new(_transport);
        VirtualMachineUsers = new(_transport);
        VirtualMachines = new(_transport);
        VolumeBackends = new(_transport);
        VolumeBackups = new(_transport);
        Volumes = new(_transport);
        WorkloadSecurity = new(_transport);
        WorkstationTemplates = new(_transport);
        Yggdrasil = new(_transport);
    }

    /// <summary>
    /// Creates a client sending requests through <paramref name="httpClient"/>, for instance one from
    /// <c>IHttpClientFactory</c>. The caller keeps ownership of it.
    /// </summary>
    /// <param name="httpClient">The HTTP client, whose own <c>Timeout</c> also applies.</param>
    /// <param name="token">The bearer token; when null, <c>Token</c> of the options, else the <c>HYPERFLUID_API_KEY</c> environment variable.</param>
    /// <param name="options">Base URL, timeout, retries, middleware and credentials.</param>
    public HyperfluidClient(HttpClient httpClient, string? token, HyperfluidClientOptions? options = null)
    {
        ArgumentNullException.ThrowIfNull(httpClient);
        _transport = CreateTransport(token, options ?? new(), httpClient);
        AcceptInvitation = new(_transport);
        AccessRequests = new(_transport);
        Account = new(_transport);
        AgentVerdicts = new(_transport);
        AiAgents = new(_transport);
        AirflowConnections = new(_transport);
        Airflows = new(_transport);
        AlertRuleTemplates = new(_transport);
        AlertRules = new(_transport);
        AlertingMatrixBots = new(_transport);
        AlertingSettings = new(_transport);
        ApiKeys = new(_transport);
        AppInstances = new(_transport);
        AppTemplates = new(_transport);
        ArgoCd = new(_transport);
        Atlas = new(_transport);
        AuditLogs = new(_transport);
        Authorization = new(_transport);
        BackupTargets = new(_transport);
        Bifrost = new(_transport);
        Buckets = new(_transport);
        Changelogs = new(_transport);
        CheckNameAvailability = new(_transport);
        CiRunners = new(_transport);
        Cli = new(_transport);
        Code = new(_transport);
        ComputeDocks = new(_transport);
        ConsoleConfig = new(_transport);
        ContainerApps = new(_transport);
        ContainerAppsGitSource = new(_transport);
        Converters = new(_transport);
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable = new(_transport);
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers = new(_transport);
        CreateInvitation = new(_transport);
        CreateInvitationLink = new(_transport);
        CreateSignupRequest = new(_transport);
        Dashboards = new(_transport);
        DataDocks = new(_transport);
        Decisions = new(_transport);
        DeclineInvitation = new(_transport);
        DeferredInference = new(_transport);
        DevWorkstations = new(_transport);
        DevWorkstationsAgentChat = new(_transport);
        DevWorkstationsAi = new(_transport);
        DevWorkstationsAudit = new(_transport);
        DevWorkstationsEgressFlows = new(_transport);
        DevWorkstationsFiles = new(_transport);
        DevWorkstationsForgejo = new(_transport);
        DevWorkstationsGitOps = new(_transport);
        DevWorkstationsMetrics = new(_transport);
        DevWorkstationsPreviewPorts = new(_transport);
        DevWorkstationsPreviewProxy = new(_transport);
        DevWorkstationsRepositories = new(_transport);
        DevWorkstationsScm = new(_transport);
        DevWorkstationsScmCredential = new(_transport);
        DevWorkstationsSkillRegistries = new(_transport);
        DomainVerifications = new(_transport);
        Egress = new(_transport);
        FakerCreateSchema = new(_transport);
        FakerCreateTable = new(_transport);
        FakerCreateTableStructured = new(_transport);
        FakerDeleteSchema = new(_transport);
        FakerDeleteSchemaPreview = new(_transport);
        FakerDeleteTable = new(_transport);
        FakerDeleteTablePreview = new(_transport);
        FakerGetFieldTypes = new(_transport);
        FakerGetSchemas = new(_transport);
        FakerGetTable = new(_transport);
        FakerGetTables = new(_transport);
        FakerUpdateTable = new(_transport);
        FlinkArtifacts = new(_transport);
        FlinkDeployments = new(_transport);
        FlinkJobs = new(_transport);
        FlinkSavepoints = new(_transport);
        FlinkSql = new(_transport);
        ForgejoRunners = new(_transport);
        GetDataContainer = new(_transport);
        GetInvitationAccess = new(_transport);
        GetInvitationPreview = new(_transport);
        GetSignupPageCopy = new(_transport);
        GetSignupPageSettings = new(_transport);
        GitHubRunners = new(_transport);
        Handlers = new(_transport);
        Harbors = new(_transport);
        HelmConversion = new(_transport);
        HfKeyValueCaches = new(_transport);
        HfRabbitMqs = new(_transport);
        IcebergCreateIcebergDataContainer = new(_transport);
        IcebergCreateSchema = new(_transport);
        IcebergCreateTable = new(_transport);
        IcebergDeleteSchema = new(_transport);
        IcebergDeleteTable = new(_transport);
        IcebergGetIcebergDataContainer = new(_transport);
        IcebergGetSchemas = new(_transport);
        IcebergGetTableColumns = new(_transport);
        IcebergGetTables = new(_transport);
        IcebergHealth = new(_transport);
        IcebergOptimize = new(_transport);
        IdentityProviders = new(_transport);
        ImageTrust = new(_transport);
        Inventory = new(_transport);
        KafkaAccesses = new(_transport);
        KafkaClients = new(_transport);
        KafkaConsumerGroups = new(_transport);
        KafkaMessages = new(_transport);
        KafkaReplication = new(_transport);
        KafkaSchemas = new(_transport);
        KafkaServices = new(_transport);
        KafkaTopics = new(_transport);
        ListIdentityProviders = new(_transport);
        ListInvitations = new(_transport);
        LlmCredits = new(_transport);
        LlmTokenBudgets = new(_transport);
        LogInvestigations = new(_transport);
        ManagedPostgreSqLs = new(_transport);
        ManagedPostgreSqlUsers = new(_transport);
        ManagedPostgresqlBackups = new(_transport);
        ManagedPostgresqlIdentityLogin = new(_transport);
        ManagedPostgresqlImports = new(_transport);
        Manifests = new(_transport);
        ModelCatalog = new(_transport);
        ModelServing = new(_transport);
        Monitoring = new(_transport);
        NetworkMap = new(_transport);
        Nextflow = new(_transport);
        Ontology = new(_transport);
        OpenData = new(_transport);
        OrgStorage = new(_transport);
        OrganizationFeatures = new(_transport);
        Organizations = new(_transport);
        Orgs = new(_transport);
        PetiteRequete = new(_transport);
        Pipelines = new(_transport);
        PlacementGroups = new(_transport);
        PostgresqlCreatePostgresqlDataContainer = new(_transport);
        PostgresqlGetPostgresqlDataContainer = new(_transport);
        Quotas = new(_transport);
        RedTeam = new(_transport);
        RedeemInvitation = new(_transport);
        RegisterInvitation = new(_transport);
        Registries = new(_transport);
        RegistryProjects = new(_transport);
        RegistryViews = new(_transport);
        ResendInvitation = new(_transport);
        RevokeInvitation = new(_transport);
        S3LongLivedKeys = new(_transport);
        S3Sessions = new(_transport);
        SapienceResources = new(_transport);
        Secrets = new(_transport);
        Security = new(_transport);
        SecurityPolicies = new(_transport);
        ServiceAccounts = new(_transport);
        ServiceLinks = new(_transport);
        Sftp = new(_transport);
        SharedModels = new(_transport);
        StreamConnectors = new(_transport);
        SuperCatalogExposureHandlers = new(_transport);
        SuperCatalogHandlers = new(_transport);
        SuperDataAccessHandlers = new(_transport);
        SuperInternetExposureHandlers = new(_transport);
        SuperOrganizationsListUsers = new(_transport);
        SuperResourceGroupsHandlers = new(_transport);
        SuperSearchHandlers = new(_transport);
        Support = new(_transport);
        TableClassifications = new(_transport);
        Tags = new(_transport);
        TerraformRegistry = new(_transport);
        TokenUsage = new(_transport);
        ToolServers = new(_transport);
        TrinoConnectors = new(_transport);
        UnifiedCatalog = new(_transport);
        UpdateInvitationAccess = new(_transport);
        UserAttributes = new(_transport);
        UserPools = new(_transport);
        VerifySignupRequest = new(_transport);
        VirtualDesktops = new(_transport);
        VirtualMachineUsers = new(_transport);
        VirtualMachines = new(_transport);
        VolumeBackends = new(_transport);
        VolumeBackups = new(_transport);
        Volumes = new(_transport);
        WorkloadSecurity = new(_transport);
        WorkstationTemplates = new(_transport);
        Yggdrasil = new(_transport);
    }

    private static ApiTransport CreateTransport(string? token, HyperfluidClientOptions options, HttpClient? http)
    {
        var credentials = new Credentials(
            token ?? options.Token ?? ApiTransport.NonEmpty(Environment.GetEnvironmentVariable("HYPERFLUID_API_KEY")),
            options.TokenProvider,
            null,
            new Dictionary<string, string?>()
        );
        return new ApiTransport(s_auth, credentials, options, http);
    }

    /// <summary>The <c>accept_invitation</c> operations.</summary>
    public AcceptInvitationApi AcceptInvitation { get; }

    IAcceptInvitationApi IHyperfluidClient.AcceptInvitation => AcceptInvitation;

    /// <summary>The <c>access_requests</c> operations.</summary>
    public AccessRequestsApi AccessRequests { get; }

    IAccessRequestsApi IHyperfluidClient.AccessRequests => AccessRequests;

    /// <summary>The <c>account</c> operations.</summary>
    public AccountApi Account { get; }

    IAccountApi IHyperfluidClient.Account => Account;

    /// <summary>The <c>agent_verdicts</c> operations.</summary>
    public AgentVerdictsApi AgentVerdicts { get; }

    IAgentVerdictsApi IHyperfluidClient.AgentVerdicts => AgentVerdicts;

    /// <summary>The <c>ai_agents</c> operations.</summary>
    public AiAgentsApi AiAgents { get; }

    IAiAgentsApi IHyperfluidClient.AiAgents => AiAgents;

    /// <summary>The <c>airflow_connections</c> operations.</summary>
    public AirflowConnectionsApi AirflowConnections { get; }

    IAirflowConnectionsApi IHyperfluidClient.AirflowConnections => AirflowConnections;

    /// <summary>The <c>airflows</c> operations.</summary>
    public AirflowsApi Airflows { get; }

    IAirflowsApi IHyperfluidClient.Airflows => Airflows;

    /// <summary>The <c>alert_rule_templates</c> operations.</summary>
    public AlertRuleTemplatesApi AlertRuleTemplates { get; }

    IAlertRuleTemplatesApi IHyperfluidClient.AlertRuleTemplates => AlertRuleTemplates;

    /// <summary>The <c>alert_rules</c> operations.</summary>
    public AlertRulesApi AlertRules { get; }

    IAlertRulesApi IHyperfluidClient.AlertRules => AlertRules;

    /// <summary>The <c>alerting_matrix_bots</c> operations.</summary>
    public AlertingMatrixBotsApi AlertingMatrixBots { get; }

    IAlertingMatrixBotsApi IHyperfluidClient.AlertingMatrixBots => AlertingMatrixBots;

    /// <summary>The <c>alerting_settings</c> operations.</summary>
    public AlertingSettingsApi AlertingSettings { get; }

    IAlertingSettingsApi IHyperfluidClient.AlertingSettings => AlertingSettings;

    /// <summary>The <c>api_keys</c> operations.</summary>
    public ApiKeysApi ApiKeys { get; }

    IApiKeysApi IHyperfluidClient.ApiKeys => ApiKeys;

    /// <summary>The <c>app_instances</c> operations.</summary>
    public AppInstancesApi AppInstances { get; }

    IAppInstancesApi IHyperfluidClient.AppInstances => AppInstances;

    /// <summary>The <c>app_templates</c> operations.</summary>
    public AppTemplatesApi AppTemplates { get; }

    IAppTemplatesApi IHyperfluidClient.AppTemplates => AppTemplates;

    /// <summary>The <c>argo_cd</c> operations.</summary>
    public ArgoCdApi ArgoCd { get; }

    IArgoCdApi IHyperfluidClient.ArgoCd => ArgoCd;

    /// <summary>The <c>atlas</c> operations.</summary>
    public AtlasApi Atlas { get; }

    IAtlasApi IHyperfluidClient.Atlas => Atlas;

    /// <summary>The <c>audit_logs</c> operations.</summary>
    public AuditLogsApi AuditLogs { get; }

    IAuditLogsApi IHyperfluidClient.AuditLogs => AuditLogs;

    /// <summary>The <c>authorization</c> operations.</summary>
    public AuthorizationApi Authorization { get; }

    IAuthorizationApi IHyperfluidClient.Authorization => Authorization;

    /// <summary>The <c>backup_targets</c> operations.</summary>
    public BackupTargetsApi BackupTargets { get; }

    IBackupTargetsApi IHyperfluidClient.BackupTargets => BackupTargets;

    /// <summary>The <c>bifrost</c> operations.</summary>
    public BifrostApi Bifrost { get; }

    IBifrostApi IHyperfluidClient.Bifrost => Bifrost;

    /// <summary>The <c>buckets</c> operations.</summary>
    public BucketsApi Buckets { get; }

    IBucketsApi IHyperfluidClient.Buckets => Buckets;

    /// <summary>The <c>changelogs</c> operations.</summary>
    public ChangelogsApi Changelogs { get; }

    IChangelogsApi IHyperfluidClient.Changelogs => Changelogs;

    /// <summary>The <c>check_name_availability</c> operations.</summary>
    public CheckNameAvailabilityApi CheckNameAvailability { get; }

    ICheckNameAvailabilityApi IHyperfluidClient.CheckNameAvailability => CheckNameAvailability;

    /// <summary>The <c>ci_runners</c> operations.</summary>
    public CiRunnersApi CiRunners { get; }

    ICiRunnersApi IHyperfluidClient.CiRunners => CiRunners;

    /// <summary>The <c>cli</c> operations.</summary>
    public CliApi Cli { get; }

    ICliApi IHyperfluidClient.Cli => Cli;

    /// <summary>The <c>code</c> operations.</summary>
    public CodeApi Code { get; }

    ICodeApi IHyperfluidClient.Code => Code;

    /// <summary>The <c>compute_docks</c> operations.</summary>
    public ComputeDocksApi ComputeDocks { get; }

    IComputeDocksApi IHyperfluidClient.ComputeDocks => ComputeDocks;

    /// <summary>The <c>console_config</c> operations.</summary>
    public ConsoleConfigApi ConsoleConfig { get; }

    IConsoleConfigApi IHyperfluidClient.ConsoleConfig => ConsoleConfig;

    /// <summary>The <c>container_apps</c> operations.</summary>
    public ContainerAppsApi ContainerApps { get; }

    IContainerAppsApi IHyperfluidClient.ContainerApps => ContainerApps;

    /// <summary>The <c>container_apps_git_source</c> operations.</summary>
    public ContainerAppsGitSourceApi ContainerAppsGitSource { get; }

    IContainerAppsGitSourceApi IHyperfluidClient.ContainerAppsGitSource => ContainerAppsGitSource;

    /// <summary>The <c>converters</c> operations.</summary>
    public ConvertersApi Converters { get; }

    IConvertersApi IHyperfluidClient.Converters => Converters;

    /// <summary>The <c>crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table</c> operations.</summary>
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable { get; }

    ICrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableApi IHyperfluidClient.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable =>
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;

    /// <summary>The <c>crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers</c> operations.</summary>
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers { get; }

    ICrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersApi IHyperfluidClient.CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers =>
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;

    /// <summary>The <c>create_invitation</c> operations.</summary>
    public CreateInvitationApi CreateInvitation { get; }

    ICreateInvitationApi IHyperfluidClient.CreateInvitation => CreateInvitation;

    /// <summary>The <c>create_invitation_link</c> operations.</summary>
    public CreateInvitationLinkApi CreateInvitationLink { get; }

    ICreateInvitationLinkApi IHyperfluidClient.CreateInvitationLink => CreateInvitationLink;

    /// <summary>The <c>create_signup_request</c> operations.</summary>
    public CreateSignupRequestApi CreateSignupRequest { get; }

    ICreateSignupRequestApi IHyperfluidClient.CreateSignupRequest => CreateSignupRequest;

    /// <summary>The <c>dashboards</c> operations.</summary>
    public DashboardsApi Dashboards { get; }

    IDashboardsApi IHyperfluidClient.Dashboards => Dashboards;

    /// <summary>The <c>data_docks</c> operations.</summary>
    public DataDocksApi DataDocks { get; }

    IDataDocksApi IHyperfluidClient.DataDocks => DataDocks;

    /// <summary>The <c>decisions</c> operations.</summary>
    public DecisionsApi Decisions { get; }

    IDecisionsApi IHyperfluidClient.Decisions => Decisions;

    /// <summary>The <c>decline_invitation</c> operations.</summary>
    public DeclineInvitationApi DeclineInvitation { get; }

    IDeclineInvitationApi IHyperfluidClient.DeclineInvitation => DeclineInvitation;

    /// <summary>The <c>deferred_inference</c> operations.</summary>
    public DeferredInferenceApi DeferredInference { get; }

    IDeferredInferenceApi IHyperfluidClient.DeferredInference => DeferredInference;

    /// <summary>The <c>dev_workstations</c> operations.</summary>
    public DevWorkstationsApi DevWorkstations { get; }

    IDevWorkstationsApi IHyperfluidClient.DevWorkstations => DevWorkstations;

    /// <summary>The <c>dev_workstations_agent_chat</c> operations.</summary>
    public DevWorkstationsAgentChatApi DevWorkstationsAgentChat { get; }

    IDevWorkstationsAgentChatApi IHyperfluidClient.DevWorkstationsAgentChat => DevWorkstationsAgentChat;

    /// <summary>The <c>dev_workstations_ai</c> operations.</summary>
    public DevWorkstationsAiApi DevWorkstationsAi { get; }

    IDevWorkstationsAiApi IHyperfluidClient.DevWorkstationsAi => DevWorkstationsAi;

    /// <summary>The <c>dev_workstations_audit</c> operations.</summary>
    public DevWorkstationsAuditApi DevWorkstationsAudit { get; }

    IDevWorkstationsAuditApi IHyperfluidClient.DevWorkstationsAudit => DevWorkstationsAudit;

    /// <summary>The <c>dev_workstations_egress_flows</c> operations.</summary>
    public DevWorkstationsEgressFlowsApi DevWorkstationsEgressFlows { get; }

    IDevWorkstationsEgressFlowsApi IHyperfluidClient.DevWorkstationsEgressFlows => DevWorkstationsEgressFlows;

    /// <summary>The <c>dev_workstations_files</c> operations.</summary>
    public DevWorkstationsFilesApi DevWorkstationsFiles { get; }

    IDevWorkstationsFilesApi IHyperfluidClient.DevWorkstationsFiles => DevWorkstationsFiles;

    /// <summary>The <c>dev_workstations_forgejo</c> operations.</summary>
    public DevWorkstationsForgejoApi DevWorkstationsForgejo { get; }

    IDevWorkstationsForgejoApi IHyperfluidClient.DevWorkstationsForgejo => DevWorkstationsForgejo;

    /// <summary>The <c>dev_workstations_git_ops</c> operations.</summary>
    public DevWorkstationsGitOpsApi DevWorkstationsGitOps { get; }

    IDevWorkstationsGitOpsApi IHyperfluidClient.DevWorkstationsGitOps => DevWorkstationsGitOps;

    /// <summary>The <c>dev_workstations_metrics</c> operations.</summary>
    public DevWorkstationsMetricsApi DevWorkstationsMetrics { get; }

    IDevWorkstationsMetricsApi IHyperfluidClient.DevWorkstationsMetrics => DevWorkstationsMetrics;

    /// <summary>The <c>dev_workstations_preview_ports</c> operations.</summary>
    public DevWorkstationsPreviewPortsApi DevWorkstationsPreviewPorts { get; }

    IDevWorkstationsPreviewPortsApi IHyperfluidClient.DevWorkstationsPreviewPorts => DevWorkstationsPreviewPorts;

    /// <summary>The <c>dev_workstations_preview_proxy</c> operations.</summary>
    public DevWorkstationsPreviewProxyApi DevWorkstationsPreviewProxy { get; }

    IDevWorkstationsPreviewProxyApi IHyperfluidClient.DevWorkstationsPreviewProxy => DevWorkstationsPreviewProxy;

    /// <summary>The <c>dev_workstations_repositories</c> operations.</summary>
    public DevWorkstationsRepositoriesApi DevWorkstationsRepositories { get; }

    IDevWorkstationsRepositoriesApi IHyperfluidClient.DevWorkstationsRepositories => DevWorkstationsRepositories;

    /// <summary>The <c>dev_workstations_scm</c> operations.</summary>
    public DevWorkstationsScmApi DevWorkstationsScm { get; }

    IDevWorkstationsScmApi IHyperfluidClient.DevWorkstationsScm => DevWorkstationsScm;

    /// <summary>The <c>dev_workstations_scm_credential</c> operations.</summary>
    public DevWorkstationsScmCredentialApi DevWorkstationsScmCredential { get; }

    IDevWorkstationsScmCredentialApi IHyperfluidClient.DevWorkstationsScmCredential => DevWorkstationsScmCredential;

    /// <summary>The <c>dev_workstations_skill_registries</c> operations.</summary>
    public DevWorkstationsSkillRegistriesApi DevWorkstationsSkillRegistries { get; }

    IDevWorkstationsSkillRegistriesApi IHyperfluidClient.DevWorkstationsSkillRegistries =>
        DevWorkstationsSkillRegistries;

    /// <summary>The <c>domain_verifications</c> operations.</summary>
    public DomainVerificationsApi DomainVerifications { get; }

    IDomainVerificationsApi IHyperfluidClient.DomainVerifications => DomainVerifications;

    /// <summary>The <c>egress</c> operations.</summary>
    public EgressApi Egress { get; }

    IEgressApi IHyperfluidClient.Egress => Egress;

    /// <summary>The <c>faker_create_schema</c> operations.</summary>
    public FakerCreateSchemaApi FakerCreateSchema { get; }

    IFakerCreateSchemaApi IHyperfluidClient.FakerCreateSchema => FakerCreateSchema;

    /// <summary>The <c>faker_create_table</c> operations.</summary>
    public FakerCreateTableApi FakerCreateTable { get; }

    IFakerCreateTableApi IHyperfluidClient.FakerCreateTable => FakerCreateTable;

    /// <summary>The <c>faker_create_table_structured</c> operations.</summary>
    public FakerCreateTableStructuredApi FakerCreateTableStructured { get; }

    IFakerCreateTableStructuredApi IHyperfluidClient.FakerCreateTableStructured => FakerCreateTableStructured;

    /// <summary>The <c>faker_delete_schema</c> operations.</summary>
    public FakerDeleteSchemaApi FakerDeleteSchema { get; }

    IFakerDeleteSchemaApi IHyperfluidClient.FakerDeleteSchema => FakerDeleteSchema;

    /// <summary>The <c>faker_delete_schema_preview</c> operations.</summary>
    public FakerDeleteSchemaPreviewApi FakerDeleteSchemaPreview { get; }

    IFakerDeleteSchemaPreviewApi IHyperfluidClient.FakerDeleteSchemaPreview => FakerDeleteSchemaPreview;

    /// <summary>The <c>faker_delete_table</c> operations.</summary>
    public FakerDeleteTableApi FakerDeleteTable { get; }

    IFakerDeleteTableApi IHyperfluidClient.FakerDeleteTable => FakerDeleteTable;

    /// <summary>The <c>faker_delete_table_preview</c> operations.</summary>
    public FakerDeleteTablePreviewApi FakerDeleteTablePreview { get; }

    IFakerDeleteTablePreviewApi IHyperfluidClient.FakerDeleteTablePreview => FakerDeleteTablePreview;

    /// <summary>The <c>faker_get_field_types</c> operations.</summary>
    public FakerGetFieldTypesApi FakerGetFieldTypes { get; }

    IFakerGetFieldTypesApi IHyperfluidClient.FakerGetFieldTypes => FakerGetFieldTypes;

    /// <summary>The <c>faker_get_schemas</c> operations.</summary>
    public FakerGetSchemasApi FakerGetSchemas { get; }

    IFakerGetSchemasApi IHyperfluidClient.FakerGetSchemas => FakerGetSchemas;

    /// <summary>The <c>faker_get_table</c> operations.</summary>
    public FakerGetTableApi FakerGetTable { get; }

    IFakerGetTableApi IHyperfluidClient.FakerGetTable => FakerGetTable;

    /// <summary>The <c>faker_get_tables</c> operations.</summary>
    public FakerGetTablesApi FakerGetTables { get; }

    IFakerGetTablesApi IHyperfluidClient.FakerGetTables => FakerGetTables;

    /// <summary>The <c>faker_update_table</c> operations.</summary>
    public FakerUpdateTableApi FakerUpdateTable { get; }

    IFakerUpdateTableApi IHyperfluidClient.FakerUpdateTable => FakerUpdateTable;

    /// <summary>The <c>flink_artifacts</c> operations.</summary>
    public FlinkArtifactsApi FlinkArtifacts { get; }

    IFlinkArtifactsApi IHyperfluidClient.FlinkArtifacts => FlinkArtifacts;

    /// <summary>The <c>flink_deployments</c> operations.</summary>
    public FlinkDeploymentsApi FlinkDeployments { get; }

    IFlinkDeploymentsApi IHyperfluidClient.FlinkDeployments => FlinkDeployments;

    /// <summary>The <c>flink_jobs</c> operations.</summary>
    public FlinkJobsApi FlinkJobs { get; }

    IFlinkJobsApi IHyperfluidClient.FlinkJobs => FlinkJobs;

    /// <summary>The <c>flink_savepoints</c> operations.</summary>
    public FlinkSavepointsApi FlinkSavepoints { get; }

    IFlinkSavepointsApi IHyperfluidClient.FlinkSavepoints => FlinkSavepoints;

    /// <summary>The <c>flink_sql</c> operations.</summary>
    public FlinkSqlApi FlinkSql { get; }

    IFlinkSqlApi IHyperfluidClient.FlinkSql => FlinkSql;

    /// <summary>The <c>forgejo_runners</c> operations.</summary>
    public ForgejoRunnersApi ForgejoRunners { get; }

    IForgejoRunnersApi IHyperfluidClient.ForgejoRunners => ForgejoRunners;

    /// <summary>The <c>get_data_container</c> operations.</summary>
    public GetDataContainerApi GetDataContainer { get; }

    IGetDataContainerApi IHyperfluidClient.GetDataContainer => GetDataContainer;

    /// <summary>The <c>get_invitation_access</c> operations.</summary>
    public GetInvitationAccessApi GetInvitationAccess { get; }

    IGetInvitationAccessApi IHyperfluidClient.GetInvitationAccess => GetInvitationAccess;

    /// <summary>The <c>get_invitation_preview</c> operations.</summary>
    public GetInvitationPreviewApi GetInvitationPreview { get; }

    IGetInvitationPreviewApi IHyperfluidClient.GetInvitationPreview => GetInvitationPreview;

    /// <summary>The <c>get_signup_page_copy</c> operations.</summary>
    public GetSignupPageCopyApi GetSignupPageCopy { get; }

    IGetSignupPageCopyApi IHyperfluidClient.GetSignupPageCopy => GetSignupPageCopy;

    /// <summary>The <c>get_signup_page_settings</c> operations.</summary>
    public GetSignupPageSettingsApi GetSignupPageSettings { get; }

    IGetSignupPageSettingsApi IHyperfluidClient.GetSignupPageSettings => GetSignupPageSettings;

    /// <summary>The <c>git_hub_runners</c> operations.</summary>
    public GitHubRunnersApi GitHubRunners { get; }

    IGitHubRunnersApi IHyperfluidClient.GitHubRunners => GitHubRunners;

    /// <summary>The <c>handlers</c> operations.</summary>
    public HandlersApi Handlers { get; }

    IHandlersApi IHyperfluidClient.Handlers => Handlers;

    /// <summary>The <c>harbors</c> operations.</summary>
    public HarborsApi Harbors { get; }

    IHarborsApi IHyperfluidClient.Harbors => Harbors;

    /// <summary>The <c>helm_conversion</c> operations.</summary>
    public HelmConversionApi HelmConversion { get; }

    IHelmConversionApi IHyperfluidClient.HelmConversion => HelmConversion;

    /// <summary>The <c>hf_key_value_caches</c> operations.</summary>
    public HfKeyValueCachesApi HfKeyValueCaches { get; }

    IHfKeyValueCachesApi IHyperfluidClient.HfKeyValueCaches => HfKeyValueCaches;

    /// <summary>The <c>hf_rabbit_mqs</c> operations.</summary>
    public HfRabbitMqsApi HfRabbitMqs { get; }

    IHfRabbitMqsApi IHyperfluidClient.HfRabbitMqs => HfRabbitMqs;

    /// <summary>The <c>iceberg_create_iceberg_data_container</c> operations.</summary>
    public IcebergCreateIcebergDataContainerApi IcebergCreateIcebergDataContainer { get; }

    IIcebergCreateIcebergDataContainerApi IHyperfluidClient.IcebergCreateIcebergDataContainer =>
        IcebergCreateIcebergDataContainer;

    /// <summary>The <c>iceberg_create_schema</c> operations.</summary>
    public IcebergCreateSchemaApi IcebergCreateSchema { get; }

    IIcebergCreateSchemaApi IHyperfluidClient.IcebergCreateSchema => IcebergCreateSchema;

    /// <summary>The <c>iceberg_create_table</c> operations.</summary>
    public IcebergCreateTableApi IcebergCreateTable { get; }

    IIcebergCreateTableApi IHyperfluidClient.IcebergCreateTable => IcebergCreateTable;

    /// <summary>The <c>iceberg_delete_schema</c> operations.</summary>
    public IcebergDeleteSchemaApi IcebergDeleteSchema { get; }

    IIcebergDeleteSchemaApi IHyperfluidClient.IcebergDeleteSchema => IcebergDeleteSchema;

    /// <summary>The <c>iceberg_delete_table</c> operations.</summary>
    public IcebergDeleteTableApi IcebergDeleteTable { get; }

    IIcebergDeleteTableApi IHyperfluidClient.IcebergDeleteTable => IcebergDeleteTable;

    /// <summary>The <c>iceberg_get_iceberg_data_container</c> operations.</summary>
    public IcebergGetIcebergDataContainerApi IcebergGetIcebergDataContainer { get; }

    IIcebergGetIcebergDataContainerApi IHyperfluidClient.IcebergGetIcebergDataContainer =>
        IcebergGetIcebergDataContainer;

    /// <summary>The <c>iceberg_get_schemas</c> operations.</summary>
    public IcebergGetSchemasApi IcebergGetSchemas { get; }

    IIcebergGetSchemasApi IHyperfluidClient.IcebergGetSchemas => IcebergGetSchemas;

    /// <summary>The <c>iceberg_get_table_columns</c> operations.</summary>
    public IcebergGetTableColumnsApi IcebergGetTableColumns { get; }

    IIcebergGetTableColumnsApi IHyperfluidClient.IcebergGetTableColumns => IcebergGetTableColumns;

    /// <summary>The <c>iceberg_get_tables</c> operations.</summary>
    public IcebergGetTablesApi IcebergGetTables { get; }

    IIcebergGetTablesApi IHyperfluidClient.IcebergGetTables => IcebergGetTables;

    /// <summary>The <c>iceberg_health</c> operations.</summary>
    public IcebergHealthApi IcebergHealth { get; }

    IIcebergHealthApi IHyperfluidClient.IcebergHealth => IcebergHealth;

    /// <summary>The <c>iceberg_optimize</c> operations.</summary>
    public IcebergOptimizeApi IcebergOptimize { get; }

    IIcebergOptimizeApi IHyperfluidClient.IcebergOptimize => IcebergOptimize;

    /// <summary>The <c>identity_providers</c> operations.</summary>
    public IdentityProvidersApi IdentityProviders { get; }

    IIdentityProvidersApi IHyperfluidClient.IdentityProviders => IdentityProviders;

    /// <summary>The <c>image_trust</c> operations.</summary>
    public ImageTrustApi ImageTrust { get; }

    IImageTrustApi IHyperfluidClient.ImageTrust => ImageTrust;

    /// <summary>The <c>inventory</c> operations.</summary>
    public InventoryApi Inventory { get; }

    IInventoryApi IHyperfluidClient.Inventory => Inventory;

    /// <summary>The <c>kafka_accesses</c> operations.</summary>
    public KafkaAccessesApi KafkaAccesses { get; }

    IKafkaAccessesApi IHyperfluidClient.KafkaAccesses => KafkaAccesses;

    /// <summary>The <c>kafka_clients</c> operations.</summary>
    public KafkaClientsApi KafkaClients { get; }

    IKafkaClientsApi IHyperfluidClient.KafkaClients => KafkaClients;

    /// <summary>The <c>kafka_consumer_groups</c> operations.</summary>
    public KafkaConsumerGroupsApi KafkaConsumerGroups { get; }

    IKafkaConsumerGroupsApi IHyperfluidClient.KafkaConsumerGroups => KafkaConsumerGroups;

    /// <summary>The <c>kafka_messages</c> operations.</summary>
    public KafkaMessagesApi KafkaMessages { get; }

    IKafkaMessagesApi IHyperfluidClient.KafkaMessages => KafkaMessages;

    /// <summary>The <c>kafka_replication</c> operations.</summary>
    public KafkaReplicationApi KafkaReplication { get; }

    IKafkaReplicationApi IHyperfluidClient.KafkaReplication => KafkaReplication;

    /// <summary>The <c>kafka_schemas</c> operations.</summary>
    public KafkaSchemasApi KafkaSchemas { get; }

    IKafkaSchemasApi IHyperfluidClient.KafkaSchemas => KafkaSchemas;

    /// <summary>The <c>kafka_services</c> operations.</summary>
    public KafkaServicesApi KafkaServices { get; }

    IKafkaServicesApi IHyperfluidClient.KafkaServices => KafkaServices;

    /// <summary>The <c>kafka_topics</c> operations.</summary>
    public KafkaTopicsApi KafkaTopics { get; }

    IKafkaTopicsApi IHyperfluidClient.KafkaTopics => KafkaTopics;

    /// <summary>The <c>list_identity_providers</c> operations.</summary>
    public ListIdentityProvidersApi ListIdentityProviders { get; }

    IListIdentityProvidersApi IHyperfluidClient.ListIdentityProviders => ListIdentityProviders;

    /// <summary>The <c>list_invitations</c> operations.</summary>
    public ListInvitationsApi ListInvitations { get; }

    IListInvitationsApi IHyperfluidClient.ListInvitations => ListInvitations;

    /// <summary>The <c>llm_credits</c> operations.</summary>
    public LlmCreditsApi LlmCredits { get; }

    ILlmCreditsApi IHyperfluidClient.LlmCredits => LlmCredits;

    /// <summary>The <c>llm_token_budgets</c> operations.</summary>
    public LlmTokenBudgetsApi LlmTokenBudgets { get; }

    ILlmTokenBudgetsApi IHyperfluidClient.LlmTokenBudgets => LlmTokenBudgets;

    /// <summary>The <c>log_investigations</c> operations.</summary>
    public LogInvestigationsApi LogInvestigations { get; }

    ILogInvestigationsApi IHyperfluidClient.LogInvestigations => LogInvestigations;

    /// <summary>The <c>managed_postgre_sq_ls</c> operations.</summary>
    public ManagedPostgreSqLsApi ManagedPostgreSqLs { get; }

    IManagedPostgreSqLsApi IHyperfluidClient.ManagedPostgreSqLs => ManagedPostgreSqLs;

    /// <summary>The <c>managed_postgre_sql_users</c> operations.</summary>
    public ManagedPostgreSqlUsersApi ManagedPostgreSqlUsers { get; }

    IManagedPostgreSqlUsersApi IHyperfluidClient.ManagedPostgreSqlUsers => ManagedPostgreSqlUsers;

    /// <summary>The <c>managed_postgresql_backups</c> operations.</summary>
    public ManagedPostgresqlBackupsApi ManagedPostgresqlBackups { get; }

    IManagedPostgresqlBackupsApi IHyperfluidClient.ManagedPostgresqlBackups => ManagedPostgresqlBackups;

    /// <summary>The <c>managed_postgresql_identity_login</c> operations.</summary>
    public ManagedPostgresqlIdentityLoginApi ManagedPostgresqlIdentityLogin { get; }

    IManagedPostgresqlIdentityLoginApi IHyperfluidClient.ManagedPostgresqlIdentityLogin =>
        ManagedPostgresqlIdentityLogin;

    /// <summary>The <c>managed_postgresql_imports</c> operations.</summary>
    public ManagedPostgresqlImportsApi ManagedPostgresqlImports { get; }

    IManagedPostgresqlImportsApi IHyperfluidClient.ManagedPostgresqlImports => ManagedPostgresqlImports;

    /// <summary>The <c>manifests</c> operations.</summary>
    public ManifestsApi Manifests { get; }

    IManifestsApi IHyperfluidClient.Manifests => Manifests;

    /// <summary>The <c>model_catalog</c> operations.</summary>
    public ModelCatalogApi ModelCatalog { get; }

    IModelCatalogApi IHyperfluidClient.ModelCatalog => ModelCatalog;

    /// <summary>The <c>model_serving</c> operations.</summary>
    public ModelServingApi ModelServing { get; }

    IModelServingApi IHyperfluidClient.ModelServing => ModelServing;

    /// <summary>The <c>monitoring</c> operations.</summary>
    public MonitoringApi Monitoring { get; }

    IMonitoringApi IHyperfluidClient.Monitoring => Monitoring;

    /// <summary>The <c>network_map</c> operations.</summary>
    public NetworkMapApi NetworkMap { get; }

    INetworkMapApi IHyperfluidClient.NetworkMap => NetworkMap;

    /// <summary>The <c>nextflow</c> operations.</summary>
    public NextflowApi Nextflow { get; }

    INextflowApi IHyperfluidClient.Nextflow => Nextflow;

    /// <summary>The <c>ontology</c> operations.</summary>
    public OntologyApi Ontology { get; }

    IOntologyApi IHyperfluidClient.Ontology => Ontology;

    /// <summary>The <c>open_data</c> operations.</summary>
    public OpenDataApi OpenData { get; }

    IOpenDataApi IHyperfluidClient.OpenData => OpenData;

    /// <summary>The <c>org_storage</c> operations.</summary>
    public OrgStorageApi OrgStorage { get; }

    IOrgStorageApi IHyperfluidClient.OrgStorage => OrgStorage;

    /// <summary>The <c>organization_features</c> operations.</summary>
    public OrganizationFeaturesApi OrganizationFeatures { get; }

    IOrganizationFeaturesApi IHyperfluidClient.OrganizationFeatures => OrganizationFeatures;

    /// <summary>The <c>organizations</c> operations.</summary>
    public OrganizationsApi Organizations { get; }

    IOrganizationsApi IHyperfluidClient.Organizations => Organizations;

    /// <summary>The <c>orgs</c> operations.</summary>
    public OrgsApi Orgs { get; }

    IOrgsApi IHyperfluidClient.Orgs => Orgs;

    /// <summary>The <c>petite_requete</c> operations.</summary>
    public PetiteRequeteApi PetiteRequete { get; }

    IPetiteRequeteApi IHyperfluidClient.PetiteRequete => PetiteRequete;

    /// <summary>The <c>pipelines</c> operations.</summary>
    public PipelinesApi Pipelines { get; }

    IPipelinesApi IHyperfluidClient.Pipelines => Pipelines;

    /// <summary>The <c>placement_groups</c> operations.</summary>
    public PlacementGroupsApi PlacementGroups { get; }

    IPlacementGroupsApi IHyperfluidClient.PlacementGroups => PlacementGroups;

    /// <summary>The <c>postgresql_create_postgresql_data_container</c> operations.</summary>
    public PostgresqlCreatePostgresqlDataContainerApi PostgresqlCreatePostgresqlDataContainer { get; }

    IPostgresqlCreatePostgresqlDataContainerApi IHyperfluidClient.PostgresqlCreatePostgresqlDataContainer =>
        PostgresqlCreatePostgresqlDataContainer;

    /// <summary>The <c>postgresql_get_postgresql_data_container</c> operations.</summary>
    public PostgresqlGetPostgresqlDataContainerApi PostgresqlGetPostgresqlDataContainer { get; }

    IPostgresqlGetPostgresqlDataContainerApi IHyperfluidClient.PostgresqlGetPostgresqlDataContainer =>
        PostgresqlGetPostgresqlDataContainer;

    /// <summary>The <c>quotas</c> operations.</summary>
    public QuotasApi Quotas { get; }

    IQuotasApi IHyperfluidClient.Quotas => Quotas;

    /// <summary>The <c>red_team</c> operations.</summary>
    public RedTeamApi RedTeam { get; }

    IRedTeamApi IHyperfluidClient.RedTeam => RedTeam;

    /// <summary>The <c>redeem_invitation</c> operations.</summary>
    public RedeemInvitationApi RedeemInvitation { get; }

    IRedeemInvitationApi IHyperfluidClient.RedeemInvitation => RedeemInvitation;

    /// <summary>The <c>register_invitation</c> operations.</summary>
    public RegisterInvitationApi RegisterInvitation { get; }

    IRegisterInvitationApi IHyperfluidClient.RegisterInvitation => RegisterInvitation;

    /// <summary>The <c>registries</c> operations.</summary>
    public RegistriesApi Registries { get; }

    IRegistriesApi IHyperfluidClient.Registries => Registries;

    /// <summary>The <c>registry_projects</c> operations.</summary>
    public RegistryProjectsApi RegistryProjects { get; }

    IRegistryProjectsApi IHyperfluidClient.RegistryProjects => RegistryProjects;

    /// <summary>The <c>registry_views</c> operations.</summary>
    public RegistryViewsApi RegistryViews { get; }

    IRegistryViewsApi IHyperfluidClient.RegistryViews => RegistryViews;

    /// <summary>The <c>resend_invitation</c> operations.</summary>
    public ResendInvitationApi ResendInvitation { get; }

    IResendInvitationApi IHyperfluidClient.ResendInvitation => ResendInvitation;

    /// <summary>The <c>revoke_invitation</c> operations.</summary>
    public RevokeInvitationApi RevokeInvitation { get; }

    IRevokeInvitationApi IHyperfluidClient.RevokeInvitation => RevokeInvitation;

    /// <summary>The <c>s3_long_lived_keys</c> operations.</summary>
    public S3LongLivedKeysApi S3LongLivedKeys { get; }

    IS3LongLivedKeysApi IHyperfluidClient.S3LongLivedKeys => S3LongLivedKeys;

    /// <summary>The <c>s3_sessions</c> operations.</summary>
    public S3SessionsApi S3Sessions { get; }

    IS3SessionsApi IHyperfluidClient.S3Sessions => S3Sessions;

    /// <summary>The <c>sapience_resources</c> operations.</summary>
    public SapienceResourcesApi SapienceResources { get; }

    ISapienceResourcesApi IHyperfluidClient.SapienceResources => SapienceResources;

    /// <summary>The <c>secrets</c> operations.</summary>
    public SecretsApi Secrets { get; }

    ISecretsApi IHyperfluidClient.Secrets => Secrets;

    /// <summary>The <c>security</c> operations.</summary>
    public SecurityApi Security { get; }

    ISecurityApi IHyperfluidClient.Security => Security;

    /// <summary>The <c>security_policies</c> operations.</summary>
    public SecurityPoliciesApi SecurityPolicies { get; }

    ISecurityPoliciesApi IHyperfluidClient.SecurityPolicies => SecurityPolicies;

    /// <summary>The <c>service_accounts</c> operations.</summary>
    public ServiceAccountsApi ServiceAccounts { get; }

    IServiceAccountsApi IHyperfluidClient.ServiceAccounts => ServiceAccounts;

    /// <summary>The <c>service_links</c> operations.</summary>
    public ServiceLinksApi ServiceLinks { get; }

    IServiceLinksApi IHyperfluidClient.ServiceLinks => ServiceLinks;

    /// <summary>The <c>sftp</c> operations.</summary>
    public SftpApi Sftp { get; }

    ISftpApi IHyperfluidClient.Sftp => Sftp;

    /// <summary>The <c>shared_models</c> operations.</summary>
    public SharedModelsApi SharedModels { get; }

    ISharedModelsApi IHyperfluidClient.SharedModels => SharedModels;

    /// <summary>The <c>stream_connectors</c> operations.</summary>
    public StreamConnectorsApi StreamConnectors { get; }

    IStreamConnectorsApi IHyperfluidClient.StreamConnectors => StreamConnectors;

    /// <summary>The <c>super_catalog_exposure_handlers</c> operations.</summary>
    public SuperCatalogExposureHandlersApi SuperCatalogExposureHandlers { get; }

    ISuperCatalogExposureHandlersApi IHyperfluidClient.SuperCatalogExposureHandlers => SuperCatalogExposureHandlers;

    /// <summary>The <c>super_catalog_handlers</c> operations.</summary>
    public SuperCatalogHandlersApi SuperCatalogHandlers { get; }

    ISuperCatalogHandlersApi IHyperfluidClient.SuperCatalogHandlers => SuperCatalogHandlers;

    /// <summary>The <c>super_data_access_handlers</c> operations.</summary>
    public SuperDataAccessHandlersApi SuperDataAccessHandlers { get; }

    ISuperDataAccessHandlersApi IHyperfluidClient.SuperDataAccessHandlers => SuperDataAccessHandlers;

    /// <summary>The <c>super_internet_exposure_handlers</c> operations.</summary>
    public SuperInternetExposureHandlersApi SuperInternetExposureHandlers { get; }

    ISuperInternetExposureHandlersApi IHyperfluidClient.SuperInternetExposureHandlers => SuperInternetExposureHandlers;

    /// <summary>The <c>super_organizations_list_users</c> operations.</summary>
    public SuperOrganizationsListUsersApi SuperOrganizationsListUsers { get; }

    ISuperOrganizationsListUsersApi IHyperfluidClient.SuperOrganizationsListUsers => SuperOrganizationsListUsers;

    /// <summary>The <c>super_resource_groups_handlers</c> operations.</summary>
    public SuperResourceGroupsHandlersApi SuperResourceGroupsHandlers { get; }

    ISuperResourceGroupsHandlersApi IHyperfluidClient.SuperResourceGroupsHandlers => SuperResourceGroupsHandlers;

    /// <summary>The <c>super_search_handlers</c> operations.</summary>
    public SuperSearchHandlersApi SuperSearchHandlers { get; }

    ISuperSearchHandlersApi IHyperfluidClient.SuperSearchHandlers => SuperSearchHandlers;

    /// <summary>The <c>support</c> operations.</summary>
    public SupportApi Support { get; }

    ISupportApi IHyperfluidClient.Support => Support;

    /// <summary>The <c>table_classifications</c> operations.</summary>
    public TableClassificationsApi TableClassifications { get; }

    ITableClassificationsApi IHyperfluidClient.TableClassifications => TableClassifications;

    /// <summary>The <c>tags</c> operations.</summary>
    public TagsApi Tags { get; }

    ITagsApi IHyperfluidClient.Tags => Tags;

    /// <summary>The <c>terraform_registry</c> operations.</summary>
    public TerraformRegistryApi TerraformRegistry { get; }

    ITerraformRegistryApi IHyperfluidClient.TerraformRegistry => TerraformRegistry;

    /// <summary>The <c>token_usage</c> operations.</summary>
    public TokenUsageApi TokenUsage { get; }

    ITokenUsageApi IHyperfluidClient.TokenUsage => TokenUsage;

    /// <summary>The <c>tool_servers</c> operations.</summary>
    public ToolServersApi ToolServers { get; }

    IToolServersApi IHyperfluidClient.ToolServers => ToolServers;

    /// <summary>The <c>trino_connectors</c> operations.</summary>
    public TrinoConnectorsApi TrinoConnectors { get; }

    ITrinoConnectorsApi IHyperfluidClient.TrinoConnectors => TrinoConnectors;

    /// <summary>The <c>unified_catalog</c> operations.</summary>
    public UnifiedCatalogApi UnifiedCatalog { get; }

    IUnifiedCatalogApi IHyperfluidClient.UnifiedCatalog => UnifiedCatalog;

    /// <summary>The <c>update_invitation_access</c> operations.</summary>
    public UpdateInvitationAccessApi UpdateInvitationAccess { get; }

    IUpdateInvitationAccessApi IHyperfluidClient.UpdateInvitationAccess => UpdateInvitationAccess;

    /// <summary>The <c>user_attributes</c> operations.</summary>
    public UserAttributesApi UserAttributes { get; }

    IUserAttributesApi IHyperfluidClient.UserAttributes => UserAttributes;

    /// <summary>The <c>user_pools</c> operations.</summary>
    public UserPoolsApi UserPools { get; }

    IUserPoolsApi IHyperfluidClient.UserPools => UserPools;

    /// <summary>The <c>verify_signup_request</c> operations.</summary>
    public VerifySignupRequestApi VerifySignupRequest { get; }

    IVerifySignupRequestApi IHyperfluidClient.VerifySignupRequest => VerifySignupRequest;

    /// <summary>The <c>virtual_desktops</c> operations.</summary>
    public VirtualDesktopsApi VirtualDesktops { get; }

    IVirtualDesktopsApi IHyperfluidClient.VirtualDesktops => VirtualDesktops;

    /// <summary>The <c>virtual_machine_users</c> operations.</summary>
    public VirtualMachineUsersApi VirtualMachineUsers { get; }

    IVirtualMachineUsersApi IHyperfluidClient.VirtualMachineUsers => VirtualMachineUsers;

    /// <summary>The <c>virtual_machines</c> operations.</summary>
    public VirtualMachinesApi VirtualMachines { get; }

    IVirtualMachinesApi IHyperfluidClient.VirtualMachines => VirtualMachines;

    /// <summary>The <c>volume_backends</c> operations.</summary>
    public VolumeBackendsApi VolumeBackends { get; }

    IVolumeBackendsApi IHyperfluidClient.VolumeBackends => VolumeBackends;

    /// <summary>The <c>volume_backups</c> operations.</summary>
    public VolumeBackupsApi VolumeBackups { get; }

    IVolumeBackupsApi IHyperfluidClient.VolumeBackups => VolumeBackups;

    /// <summary>The <c>volumes</c> operations.</summary>
    public VolumesApi Volumes { get; }

    IVolumesApi IHyperfluidClient.Volumes => Volumes;

    /// <summary>The <c>workload_security</c> operations.</summary>
    public WorkloadSecurityApi WorkloadSecurity { get; }

    IWorkloadSecurityApi IHyperfluidClient.WorkloadSecurity => WorkloadSecurity;

    /// <summary>The <c>workstation_templates</c> operations.</summary>
    public WorkstationTemplatesApi WorkstationTemplates { get; }

    IWorkstationTemplatesApi IHyperfluidClient.WorkstationTemplates => WorkstationTemplates;

    /// <summary>The <c>yggdrasil</c> operations.</summary>
    public YggdrasilApi Yggdrasil { get; }

    IYggdrasilApi IHyperfluidClient.Yggdrasil => Yggdrasil;

    /// <summary>Releases the connection pool and middleware, unless the caller owns the <see cref="HttpClient"/>.</summary>
    public void Dispose() => _transport.Dispose();
}

/// <summary>The default base URL and the credentials the API's security schemes take.</summary>
public sealed partial class HyperfluidClientOptions
{
    /// <summary>None: the API declares no server.</summary>
    internal const string? DefaultBaseUrl = null;

    /// <summary>Called before each request for a fresh bearer token, e.g. an OAuth2 access token,
    /// instead of the constructor token.</summary>
    public Func<CancellationToken, ValueTask<string>>? TokenProvider { get; set; }
}

/// <summary>The error model of this API.</summary>
public static partial class ApiExceptionExtensions
{
    /// <summary>The body parsed as <see cref="Models.ApiErrorBody"/>, the error model of this API, or <c>null</c>.</summary>
    public static Models.ApiErrorBody? GetError(this ApiException exception) =>
        exception.GetError<Models.ApiErrorBody>();
}
