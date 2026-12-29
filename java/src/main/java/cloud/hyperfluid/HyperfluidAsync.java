// this file is @generated
package cloud.hyperfluid;

import cloud.hyperfluid.api.AcceptInvitationAsync;
import cloud.hyperfluid.api.AccessRequestsAsync;
import cloud.hyperfluid.api.AccountAsync;
import cloud.hyperfluid.api.AgentVerdictsAsync;
import cloud.hyperfluid.api.AiAgentsAsync;
import cloud.hyperfluid.api.AirflowConnectionsAsync;
import cloud.hyperfluid.api.AirflowsAsync;
import cloud.hyperfluid.api.AlertRuleTemplatesAsync;
import cloud.hyperfluid.api.AlertRulesAsync;
import cloud.hyperfluid.api.AlertingMatrixBotsAsync;
import cloud.hyperfluid.api.AlertingSettingsAsync;
import cloud.hyperfluid.api.ApiKeysAsync;
import cloud.hyperfluid.api.AppInstancesAsync;
import cloud.hyperfluid.api.AppTemplatesAsync;
import cloud.hyperfluid.api.ArgoCdAsync;
import cloud.hyperfluid.api.AtlasAsync;
import cloud.hyperfluid.api.AuditLogsAsync;
import cloud.hyperfluid.api.AuthorizationAsync;
import cloud.hyperfluid.api.BackupTargetsAsync;
import cloud.hyperfluid.api.BifrostAsync;
import cloud.hyperfluid.api.BucketsAsync;
import cloud.hyperfluid.api.ChangelogsAsync;
import cloud.hyperfluid.api.CheckNameAvailabilityAsync;
import cloud.hyperfluid.api.CiRunnersAsync;
import cloud.hyperfluid.api.CliAsync;
import cloud.hyperfluid.api.CodeAsync;
import cloud.hyperfluid.api.ComputeDocksAsync;
import cloud.hyperfluid.api.ConsoleConfigAsync;
import cloud.hyperfluid.api.ContainerAppsAsync;
import cloud.hyperfluid.api.ContainerAppsGitSourceAsync;
import cloud.hyperfluid.api.ConvertersAsync;
import cloud.hyperfluid.api.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync;
import cloud.hyperfluid.api.CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync;
import cloud.hyperfluid.api.CreateInvitationAsync;
import cloud.hyperfluid.api.CreateInvitationLinkAsync;
import cloud.hyperfluid.api.CreateSignupRequestAsync;
import cloud.hyperfluid.api.DashboardsAsync;
import cloud.hyperfluid.api.DataDocksAsync;
import cloud.hyperfluid.api.DecisionsAsync;
import cloud.hyperfluid.api.DeclineInvitationAsync;
import cloud.hyperfluid.api.DeferredInferenceAsync;
import cloud.hyperfluid.api.DevWorkstationsAgentChatAsync;
import cloud.hyperfluid.api.DevWorkstationsAiAsync;
import cloud.hyperfluid.api.DevWorkstationsAsync;
import cloud.hyperfluid.api.DevWorkstationsAuditAsync;
import cloud.hyperfluid.api.DevWorkstationsEgressFlowsAsync;
import cloud.hyperfluid.api.DevWorkstationsFilesAsync;
import cloud.hyperfluid.api.DevWorkstationsForgejoAsync;
import cloud.hyperfluid.api.DevWorkstationsGitOpsAsync;
import cloud.hyperfluid.api.DevWorkstationsMetricsAsync;
import cloud.hyperfluid.api.DevWorkstationsPreviewPortsAsync;
import cloud.hyperfluid.api.DevWorkstationsPreviewProxyAsync;
import cloud.hyperfluid.api.DevWorkstationsRepositoriesAsync;
import cloud.hyperfluid.api.DevWorkstationsScmAsync;
import cloud.hyperfluid.api.DevWorkstationsScmCredentialAsync;
import cloud.hyperfluid.api.DevWorkstationsSkillRegistriesAsync;
import cloud.hyperfluid.api.DomainVerificationsAsync;
import cloud.hyperfluid.api.EgressAsync;
import cloud.hyperfluid.api.FakerCreateSchemaAsync;
import cloud.hyperfluid.api.FakerCreateTableAsync;
import cloud.hyperfluid.api.FakerCreateTableStructuredAsync;
import cloud.hyperfluid.api.FakerDeleteSchemaAsync;
import cloud.hyperfluid.api.FakerDeleteSchemaPreviewAsync;
import cloud.hyperfluid.api.FakerDeleteTableAsync;
import cloud.hyperfluid.api.FakerDeleteTablePreviewAsync;
import cloud.hyperfluid.api.FakerGetFieldTypesAsync;
import cloud.hyperfluid.api.FakerGetSchemasAsync;
import cloud.hyperfluid.api.FakerGetTableAsync;
import cloud.hyperfluid.api.FakerGetTablesAsync;
import cloud.hyperfluid.api.FakerUpdateTableAsync;
import cloud.hyperfluid.api.FlinkArtifactsAsync;
import cloud.hyperfluid.api.FlinkDeploymentsAsync;
import cloud.hyperfluid.api.FlinkJobsAsync;
import cloud.hyperfluid.api.FlinkSavepointsAsync;
import cloud.hyperfluid.api.FlinkSqlAsync;
import cloud.hyperfluid.api.ForgejoRunnersAsync;
import cloud.hyperfluid.api.GetDataContainerAsync;
import cloud.hyperfluid.api.GetInvitationAccessAsync;
import cloud.hyperfluid.api.GetInvitationPreviewAsync;
import cloud.hyperfluid.api.GetSignupPageCopyAsync;
import cloud.hyperfluid.api.GetSignupPageSettingsAsync;
import cloud.hyperfluid.api.GitHubRunnersAsync;
import cloud.hyperfluid.api.HandlersAsync;
import cloud.hyperfluid.api.HarborsAsync;
import cloud.hyperfluid.api.HelmConversionAsync;
import cloud.hyperfluid.api.HfKeyValueCachesAsync;
import cloud.hyperfluid.api.HfRabbitMqsAsync;
import cloud.hyperfluid.api.IcebergCreateIcebergDataContainerAsync;
import cloud.hyperfluid.api.IcebergCreateSchemaAsync;
import cloud.hyperfluid.api.IcebergCreateTableAsync;
import cloud.hyperfluid.api.IcebergDeleteSchemaAsync;
import cloud.hyperfluid.api.IcebergDeleteTableAsync;
import cloud.hyperfluid.api.IcebergGetIcebergDataContainerAsync;
import cloud.hyperfluid.api.IcebergGetSchemasAsync;
import cloud.hyperfluid.api.IcebergGetTableColumnsAsync;
import cloud.hyperfluid.api.IcebergGetTablesAsync;
import cloud.hyperfluid.api.IcebergHealthAsync;
import cloud.hyperfluid.api.IcebergOptimizeAsync;
import cloud.hyperfluid.api.IdentityProvidersAsync;
import cloud.hyperfluid.api.ImageTrustAsync;
import cloud.hyperfluid.api.InventoryAsync;
import cloud.hyperfluid.api.KafkaAccessesAsync;
import cloud.hyperfluid.api.KafkaClientsAsync;
import cloud.hyperfluid.api.KafkaConsumerGroupsAsync;
import cloud.hyperfluid.api.KafkaMessagesAsync;
import cloud.hyperfluid.api.KafkaReplicationAsync;
import cloud.hyperfluid.api.KafkaSchemasAsync;
import cloud.hyperfluid.api.KafkaServicesAsync;
import cloud.hyperfluid.api.KafkaTopicsAsync;
import cloud.hyperfluid.api.ListIdentityProvidersAsync;
import cloud.hyperfluid.api.ListInvitationsAsync;
import cloud.hyperfluid.api.LlmCreditsAsync;
import cloud.hyperfluid.api.LlmTokenBudgetsAsync;
import cloud.hyperfluid.api.LogInvestigationsAsync;
import cloud.hyperfluid.api.ManagedPostgreSqLsAsync;
import cloud.hyperfluid.api.ManagedPostgreSqlUsersAsync;
import cloud.hyperfluid.api.ManagedPostgresqlBackupsAsync;
import cloud.hyperfluid.api.ManagedPostgresqlIdentityLoginAsync;
import cloud.hyperfluid.api.ManagedPostgresqlImportsAsync;
import cloud.hyperfluid.api.ManifestsAsync;
import cloud.hyperfluid.api.ModelCatalogAsync;
import cloud.hyperfluid.api.ModelServingAsync;
import cloud.hyperfluid.api.MonitoringAsync;
import cloud.hyperfluid.api.NetworkMapAsync;
import cloud.hyperfluid.api.NextflowAsync;
import cloud.hyperfluid.api.OntologyAsync;
import cloud.hyperfluid.api.OpenDataAsync;
import cloud.hyperfluid.api.OrgStorageAsync;
import cloud.hyperfluid.api.OrganizationFeaturesAsync;
import cloud.hyperfluid.api.OrganizationsAsync;
import cloud.hyperfluid.api.OrgsAsync;
import cloud.hyperfluid.api.PetiteRequeteAsync;
import cloud.hyperfluid.api.PipelinesAsync;
import cloud.hyperfluid.api.PlacementGroupsAsync;
import cloud.hyperfluid.api.PostgresqlCreatePostgresqlDataContainerAsync;
import cloud.hyperfluid.api.PostgresqlGetPostgresqlDataContainerAsync;
import cloud.hyperfluid.api.QuotasAsync;
import cloud.hyperfluid.api.RedTeamAsync;
import cloud.hyperfluid.api.RedeemInvitationAsync;
import cloud.hyperfluid.api.RegisterInvitationAsync;
import cloud.hyperfluid.api.RegistriesAsync;
import cloud.hyperfluid.api.RegistryProjectsAsync;
import cloud.hyperfluid.api.RegistryViewsAsync;
import cloud.hyperfluid.api.ResendInvitationAsync;
import cloud.hyperfluid.api.RevokeInvitationAsync;
import cloud.hyperfluid.api.S3LongLivedKeysAsync;
import cloud.hyperfluid.api.S3SessionsAsync;
import cloud.hyperfluid.api.SapienceResourcesAsync;
import cloud.hyperfluid.api.SecretsAsync;
import cloud.hyperfluid.api.SecurityAsync;
import cloud.hyperfluid.api.SecurityPoliciesAsync;
import cloud.hyperfluid.api.ServiceAccountsAsync;
import cloud.hyperfluid.api.ServiceLinksAsync;
import cloud.hyperfluid.api.SftpAsync;
import cloud.hyperfluid.api.SharedModelsAsync;
import cloud.hyperfluid.api.StreamConnectorsAsync;
import cloud.hyperfluid.api.SuperCatalogExposureHandlersAsync;
import cloud.hyperfluid.api.SuperCatalogHandlersAsync;
import cloud.hyperfluid.api.SuperDataAccessHandlersAsync;
import cloud.hyperfluid.api.SuperInternetExposureHandlersAsync;
import cloud.hyperfluid.api.SuperOrganizationsListUsersAsync;
import cloud.hyperfluid.api.SuperResourceGroupsHandlersAsync;
import cloud.hyperfluid.api.SuperSearchHandlersAsync;
import cloud.hyperfluid.api.SupportAsync;
import cloud.hyperfluid.api.TableClassificationsAsync;
import cloud.hyperfluid.api.TagsAsync;
import cloud.hyperfluid.api.TerraformRegistryAsync;
import cloud.hyperfluid.api.TokenUsageAsync;
import cloud.hyperfluid.api.ToolServersAsync;
import cloud.hyperfluid.api.TrinoConnectorsAsync;
import cloud.hyperfluid.api.UnifiedCatalogAsync;
import cloud.hyperfluid.api.UpdateInvitationAccessAsync;
import cloud.hyperfluid.api.UserAttributesAsync;
import cloud.hyperfluid.api.UserPoolsAsync;
import cloud.hyperfluid.api.VerifySignupRequestAsync;
import cloud.hyperfluid.api.VirtualDesktopsAsync;
import cloud.hyperfluid.api.VirtualMachineUsersAsync;
import cloud.hyperfluid.api.VirtualMachinesAsync;
import cloud.hyperfluid.api.VolumeBackendsAsync;
import cloud.hyperfluid.api.VolumeBackupsAsync;
import cloud.hyperfluid.api.VolumesAsync;
import cloud.hyperfluid.api.WorkloadSecurityAsync;
import cloud.hyperfluid.api.WorkstationTemplatesAsync;
import cloud.hyperfluid.api.YggdrasilAsync;

/**
 * The Hyperfluid client without blocking: every method returns a {@link
 * java.util.concurrent.CompletableFuture}. Obtained from {@link Hyperfluid#async()}, it shares the
 * connections of the blocking client.
 */
public final class HyperfluidAsync implements AutoCloseable {
    private final Hyperfluid sync;
    private final WithRawResponse withRawResponse;
    private final AcceptInvitationAsync acceptInvitation;
    private final AccessRequestsAsync accessRequests;
    private final AccountAsync account;
    private final AgentVerdictsAsync agentVerdicts;
    private final AiAgentsAsync aiAgents;
    private final AirflowConnectionsAsync airflowConnections;
    private final AirflowsAsync airflows;
    private final AlertRuleTemplatesAsync alertRuleTemplates;
    private final AlertRulesAsync alertRules;
    private final AlertingMatrixBotsAsync alertingMatrixBots;
    private final AlertingSettingsAsync alertingSettings;
    private final ApiKeysAsync apiKeys;
    private final AppInstancesAsync appInstances;
    private final AppTemplatesAsync appTemplates;
    private final ArgoCdAsync argoCd;
    private final AtlasAsync atlas;
    private final AuditLogsAsync auditLogs;
    private final AuthorizationAsync authorization;
    private final BackupTargetsAsync backupTargets;
    private final BifrostAsync bifrost;
    private final BucketsAsync buckets;
    private final ChangelogsAsync changelogs;
    private final CheckNameAvailabilityAsync checkNameAvailability;
    private final CiRunnersAsync ciRunners;
    private final CliAsync cli;
    private final CodeAsync code;
    private final ComputeDocksAsync computeDocks;
    private final ConsoleConfigAsync consoleConfig;
    private final ContainerAppsAsync containerApps;
    private final ContainerAppsGitSourceAsync containerAppsGitSource;
    private final ConvertersAsync converters;
    private final CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync
            crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;
    private final CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync
            crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;
    private final CreateInvitationAsync createInvitation;
    private final CreateInvitationLinkAsync createInvitationLink;
    private final CreateSignupRequestAsync createSignupRequest;
    private final DashboardsAsync dashboards;
    private final DataDocksAsync dataDocks;
    private final DecisionsAsync decisions;
    private final DeclineInvitationAsync declineInvitation;
    private final DeferredInferenceAsync deferredInference;
    private final DevWorkstationsAsync devWorkstations;
    private final DevWorkstationsAgentChatAsync devWorkstationsAgentChat;
    private final DevWorkstationsAiAsync devWorkstationsAi;
    private final DevWorkstationsAuditAsync devWorkstationsAudit;
    private final DevWorkstationsEgressFlowsAsync devWorkstationsEgressFlows;
    private final DevWorkstationsFilesAsync devWorkstationsFiles;
    private final DevWorkstationsForgejoAsync devWorkstationsForgejo;
    private final DevWorkstationsGitOpsAsync devWorkstationsGitOps;
    private final DevWorkstationsMetricsAsync devWorkstationsMetrics;
    private final DevWorkstationsPreviewPortsAsync devWorkstationsPreviewPorts;
    private final DevWorkstationsPreviewProxyAsync devWorkstationsPreviewProxy;
    private final DevWorkstationsRepositoriesAsync devWorkstationsRepositories;
    private final DevWorkstationsScmAsync devWorkstationsScm;
    private final DevWorkstationsScmCredentialAsync devWorkstationsScmCredential;
    private final DevWorkstationsSkillRegistriesAsync devWorkstationsSkillRegistries;
    private final DomainVerificationsAsync domainVerifications;
    private final EgressAsync egress;
    private final FakerCreateSchemaAsync fakerCreateSchema;
    private final FakerCreateTableAsync fakerCreateTable;
    private final FakerCreateTableStructuredAsync fakerCreateTableStructured;
    private final FakerDeleteSchemaAsync fakerDeleteSchema;
    private final FakerDeleteSchemaPreviewAsync fakerDeleteSchemaPreview;
    private final FakerDeleteTableAsync fakerDeleteTable;
    private final FakerDeleteTablePreviewAsync fakerDeleteTablePreview;
    private final FakerGetFieldTypesAsync fakerGetFieldTypes;
    private final FakerGetSchemasAsync fakerGetSchemas;
    private final FakerGetTableAsync fakerGetTable;
    private final FakerGetTablesAsync fakerGetTables;
    private final FakerUpdateTableAsync fakerUpdateTable;
    private final FlinkArtifactsAsync flinkArtifacts;
    private final FlinkDeploymentsAsync flinkDeployments;
    private final FlinkJobsAsync flinkJobs;
    private final FlinkSavepointsAsync flinkSavepoints;
    private final FlinkSqlAsync flinkSql;
    private final ForgejoRunnersAsync forgejoRunners;
    private final GetDataContainerAsync getDataContainer;
    private final GetInvitationAccessAsync getInvitationAccess;
    private final GetInvitationPreviewAsync getInvitationPreview;
    private final GetSignupPageCopyAsync getSignupPageCopy;
    private final GetSignupPageSettingsAsync getSignupPageSettings;
    private final GitHubRunnersAsync gitHubRunners;
    private final HandlersAsync handlers;
    private final HarborsAsync harbors;
    private final HelmConversionAsync helmConversion;
    private final HfKeyValueCachesAsync hfKeyValueCaches;
    private final HfRabbitMqsAsync hfRabbitMqs;
    private final IcebergCreateIcebergDataContainerAsync icebergCreateIcebergDataContainer;
    private final IcebergCreateSchemaAsync icebergCreateSchema;
    private final IcebergCreateTableAsync icebergCreateTable;
    private final IcebergDeleteSchemaAsync icebergDeleteSchema;
    private final IcebergDeleteTableAsync icebergDeleteTable;
    private final IcebergGetIcebergDataContainerAsync icebergGetIcebergDataContainer;
    private final IcebergGetSchemasAsync icebergGetSchemas;
    private final IcebergGetTableColumnsAsync icebergGetTableColumns;
    private final IcebergGetTablesAsync icebergGetTables;
    private final IcebergHealthAsync icebergHealth;
    private final IcebergOptimizeAsync icebergOptimize;
    private final IdentityProvidersAsync identityProviders;
    private final ImageTrustAsync imageTrust;
    private final InventoryAsync inventory;
    private final KafkaAccessesAsync kafkaAccesses;
    private final KafkaClientsAsync kafkaClients;
    private final KafkaConsumerGroupsAsync kafkaConsumerGroups;
    private final KafkaMessagesAsync kafkaMessages;
    private final KafkaReplicationAsync kafkaReplication;
    private final KafkaSchemasAsync kafkaSchemas;
    private final KafkaServicesAsync kafkaServices;
    private final KafkaTopicsAsync kafkaTopics;
    private final ListIdentityProvidersAsync listIdentityProviders;
    private final ListInvitationsAsync listInvitations;
    private final LlmCreditsAsync llmCredits;
    private final LlmTokenBudgetsAsync llmTokenBudgets;
    private final LogInvestigationsAsync logInvestigations;
    private final ManagedPostgreSqLsAsync managedPostgreSqLs;
    private final ManagedPostgreSqlUsersAsync managedPostgreSqlUsers;
    private final ManagedPostgresqlBackupsAsync managedPostgresqlBackups;
    private final ManagedPostgresqlIdentityLoginAsync managedPostgresqlIdentityLogin;
    private final ManagedPostgresqlImportsAsync managedPostgresqlImports;
    private final ManifestsAsync manifests;
    private final ModelCatalogAsync modelCatalog;
    private final ModelServingAsync modelServing;
    private final MonitoringAsync monitoring;
    private final NetworkMapAsync networkMap;
    private final NextflowAsync nextflow;
    private final OntologyAsync ontology;
    private final OpenDataAsync openData;
    private final OrgStorageAsync orgStorage;
    private final OrganizationFeaturesAsync organizationFeatures;
    private final OrganizationsAsync organizations;
    private final OrgsAsync orgs;
    private final PetiteRequeteAsync petiteRequete;
    private final PipelinesAsync pipelines;
    private final PlacementGroupsAsync placementGroups;
    private final PostgresqlCreatePostgresqlDataContainerAsync
            postgresqlCreatePostgresqlDataContainer;
    private final PostgresqlGetPostgresqlDataContainerAsync postgresqlGetPostgresqlDataContainer;
    private final QuotasAsync quotas;
    private final RedTeamAsync redTeam;
    private final RedeemInvitationAsync redeemInvitation;
    private final RegisterInvitationAsync registerInvitation;
    private final RegistriesAsync registries;
    private final RegistryProjectsAsync registryProjects;
    private final RegistryViewsAsync registryViews;
    private final ResendInvitationAsync resendInvitation;
    private final RevokeInvitationAsync revokeInvitation;
    private final S3LongLivedKeysAsync s3LongLivedKeys;
    private final S3SessionsAsync s3Sessions;
    private final SapienceResourcesAsync sapienceResources;
    private final SecretsAsync secrets;
    private final SecurityAsync security;
    private final SecurityPoliciesAsync securityPolicies;
    private final ServiceAccountsAsync serviceAccounts;
    private final ServiceLinksAsync serviceLinks;
    private final SftpAsync sftp;
    private final SharedModelsAsync sharedModels;
    private final StreamConnectorsAsync streamConnectors;
    private final SuperCatalogExposureHandlersAsync superCatalogExposureHandlers;
    private final SuperCatalogHandlersAsync superCatalogHandlers;
    private final SuperDataAccessHandlersAsync superDataAccessHandlers;
    private final SuperInternetExposureHandlersAsync superInternetExposureHandlers;
    private final SuperOrganizationsListUsersAsync superOrganizationsListUsers;
    private final SuperResourceGroupsHandlersAsync superResourceGroupsHandlers;
    private final SuperSearchHandlersAsync superSearchHandlers;
    private final SupportAsync support;
    private final TableClassificationsAsync tableClassifications;
    private final TagsAsync tags;
    private final TerraformRegistryAsync terraformRegistry;
    private final TokenUsageAsync tokenUsage;
    private final ToolServersAsync toolServers;
    private final TrinoConnectorsAsync trinoConnectors;
    private final UnifiedCatalogAsync unifiedCatalog;
    private final UpdateInvitationAccessAsync updateInvitationAccess;
    private final UserAttributesAsync userAttributes;
    private final UserPoolsAsync userPools;
    private final VerifySignupRequestAsync verifySignupRequest;
    private final VirtualDesktopsAsync virtualDesktops;
    private final VirtualMachineUsersAsync virtualMachineUsers;
    private final VirtualMachinesAsync virtualMachines;
    private final VolumeBackendsAsync volumeBackends;
    private final VolumeBackupsAsync volumeBackups;
    private final VolumesAsync volumes;
    private final WorkloadSecurityAsync workloadSecurity;
    private final WorkstationTemplatesAsync workstationTemplates;
    private final YggdrasilAsync yggdrasil;

    HyperfluidAsync(Hyperfluid sync) {
        this.sync = sync;
        this.acceptInvitation = new AcceptInvitationAsync(sync.acceptInvitation());
        this.accessRequests = new AccessRequestsAsync(sync.accessRequests());
        this.account = new AccountAsync(sync.account());
        this.agentVerdicts = new AgentVerdictsAsync(sync.agentVerdicts());
        this.aiAgents = new AiAgentsAsync(sync.aiAgents());
        this.airflowConnections = new AirflowConnectionsAsync(sync.airflowConnections());
        this.airflows = new AirflowsAsync(sync.airflows());
        this.alertRuleTemplates = new AlertRuleTemplatesAsync(sync.alertRuleTemplates());
        this.alertRules = new AlertRulesAsync(sync.alertRules());
        this.alertingMatrixBots = new AlertingMatrixBotsAsync(sync.alertingMatrixBots());
        this.alertingSettings = new AlertingSettingsAsync(sync.alertingSettings());
        this.apiKeys = new ApiKeysAsync(sync.apiKeys());
        this.appInstances = new AppInstancesAsync(sync.appInstances());
        this.appTemplates = new AppTemplatesAsync(sync.appTemplates());
        this.argoCd = new ArgoCdAsync(sync.argoCd());
        this.atlas = new AtlasAsync(sync.atlas());
        this.auditLogs = new AuditLogsAsync(sync.auditLogs());
        this.authorization = new AuthorizationAsync(sync.authorization());
        this.backupTargets = new BackupTargetsAsync(sync.backupTargets());
        this.bifrost = new BifrostAsync(sync.bifrost());
        this.buckets = new BucketsAsync(sync.buckets());
        this.changelogs = new ChangelogsAsync(sync.changelogs());
        this.checkNameAvailability = new CheckNameAvailabilityAsync(sync.checkNameAvailability());
        this.ciRunners = new CiRunnersAsync(sync.ciRunners());
        this.cli = new CliAsync(sync.cli());
        this.code = new CodeAsync(sync.code());
        this.computeDocks = new ComputeDocksAsync(sync.computeDocks());
        this.consoleConfig = new ConsoleConfigAsync(sync.consoleConfig());
        this.containerApps = new ContainerAppsAsync(sync.containerApps());
        this.containerAppsGitSource =
                new ContainerAppsGitSourceAsync(sync.containerAppsGitSource());
        this.converters = new ConvertersAsync(sync.converters());
        this.crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable =
                new CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync(
                        sync.crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable());
        this.crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers =
                new CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync(
                        sync.crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers());
        this.createInvitation = new CreateInvitationAsync(sync.createInvitation());
        this.createInvitationLink = new CreateInvitationLinkAsync(sync.createInvitationLink());
        this.createSignupRequest = new CreateSignupRequestAsync(sync.createSignupRequest());
        this.dashboards = new DashboardsAsync(sync.dashboards());
        this.dataDocks = new DataDocksAsync(sync.dataDocks());
        this.decisions = new DecisionsAsync(sync.decisions());
        this.declineInvitation = new DeclineInvitationAsync(sync.declineInvitation());
        this.deferredInference = new DeferredInferenceAsync(sync.deferredInference());
        this.devWorkstations = new DevWorkstationsAsync(sync.devWorkstations());
        this.devWorkstationsAgentChat =
                new DevWorkstationsAgentChatAsync(sync.devWorkstationsAgentChat());
        this.devWorkstationsAi = new DevWorkstationsAiAsync(sync.devWorkstationsAi());
        this.devWorkstationsAudit = new DevWorkstationsAuditAsync(sync.devWorkstationsAudit());
        this.devWorkstationsEgressFlows =
                new DevWorkstationsEgressFlowsAsync(sync.devWorkstationsEgressFlows());
        this.devWorkstationsFiles = new DevWorkstationsFilesAsync(sync.devWorkstationsFiles());
        this.devWorkstationsForgejo =
                new DevWorkstationsForgejoAsync(sync.devWorkstationsForgejo());
        this.devWorkstationsGitOps = new DevWorkstationsGitOpsAsync(sync.devWorkstationsGitOps());
        this.devWorkstationsMetrics =
                new DevWorkstationsMetricsAsync(sync.devWorkstationsMetrics());
        this.devWorkstationsPreviewPorts =
                new DevWorkstationsPreviewPortsAsync(sync.devWorkstationsPreviewPorts());
        this.devWorkstationsPreviewProxy =
                new DevWorkstationsPreviewProxyAsync(sync.devWorkstationsPreviewProxy());
        this.devWorkstationsRepositories =
                new DevWorkstationsRepositoriesAsync(sync.devWorkstationsRepositories());
        this.devWorkstationsScm = new DevWorkstationsScmAsync(sync.devWorkstationsScm());
        this.devWorkstationsScmCredential =
                new DevWorkstationsScmCredentialAsync(sync.devWorkstationsScmCredential());
        this.devWorkstationsSkillRegistries =
                new DevWorkstationsSkillRegistriesAsync(sync.devWorkstationsSkillRegistries());
        this.domainVerifications = new DomainVerificationsAsync(sync.domainVerifications());
        this.egress = new EgressAsync(sync.egress());
        this.fakerCreateSchema = new FakerCreateSchemaAsync(sync.fakerCreateSchema());
        this.fakerCreateTable = new FakerCreateTableAsync(sync.fakerCreateTable());
        this.fakerCreateTableStructured =
                new FakerCreateTableStructuredAsync(sync.fakerCreateTableStructured());
        this.fakerDeleteSchema = new FakerDeleteSchemaAsync(sync.fakerDeleteSchema());
        this.fakerDeleteSchemaPreview =
                new FakerDeleteSchemaPreviewAsync(sync.fakerDeleteSchemaPreview());
        this.fakerDeleteTable = new FakerDeleteTableAsync(sync.fakerDeleteTable());
        this.fakerDeleteTablePreview =
                new FakerDeleteTablePreviewAsync(sync.fakerDeleteTablePreview());
        this.fakerGetFieldTypes = new FakerGetFieldTypesAsync(sync.fakerGetFieldTypes());
        this.fakerGetSchemas = new FakerGetSchemasAsync(sync.fakerGetSchemas());
        this.fakerGetTable = new FakerGetTableAsync(sync.fakerGetTable());
        this.fakerGetTables = new FakerGetTablesAsync(sync.fakerGetTables());
        this.fakerUpdateTable = new FakerUpdateTableAsync(sync.fakerUpdateTable());
        this.flinkArtifacts = new FlinkArtifactsAsync(sync.flinkArtifacts());
        this.flinkDeployments = new FlinkDeploymentsAsync(sync.flinkDeployments());
        this.flinkJobs = new FlinkJobsAsync(sync.flinkJobs());
        this.flinkSavepoints = new FlinkSavepointsAsync(sync.flinkSavepoints());
        this.flinkSql = new FlinkSqlAsync(sync.flinkSql());
        this.forgejoRunners = new ForgejoRunnersAsync(sync.forgejoRunners());
        this.getDataContainer = new GetDataContainerAsync(sync.getDataContainer());
        this.getInvitationAccess = new GetInvitationAccessAsync(sync.getInvitationAccess());
        this.getInvitationPreview = new GetInvitationPreviewAsync(sync.getInvitationPreview());
        this.getSignupPageCopy = new GetSignupPageCopyAsync(sync.getSignupPageCopy());
        this.getSignupPageSettings = new GetSignupPageSettingsAsync(sync.getSignupPageSettings());
        this.gitHubRunners = new GitHubRunnersAsync(sync.gitHubRunners());
        this.handlers = new HandlersAsync(sync.handlers());
        this.harbors = new HarborsAsync(sync.harbors());
        this.helmConversion = new HelmConversionAsync(sync.helmConversion());
        this.hfKeyValueCaches = new HfKeyValueCachesAsync(sync.hfKeyValueCaches());
        this.hfRabbitMqs = new HfRabbitMqsAsync(sync.hfRabbitMqs());
        this.icebergCreateIcebergDataContainer =
                new IcebergCreateIcebergDataContainerAsync(
                        sync.icebergCreateIcebergDataContainer());
        this.icebergCreateSchema = new IcebergCreateSchemaAsync(sync.icebergCreateSchema());
        this.icebergCreateTable = new IcebergCreateTableAsync(sync.icebergCreateTable());
        this.icebergDeleteSchema = new IcebergDeleteSchemaAsync(sync.icebergDeleteSchema());
        this.icebergDeleteTable = new IcebergDeleteTableAsync(sync.icebergDeleteTable());
        this.icebergGetIcebergDataContainer =
                new IcebergGetIcebergDataContainerAsync(sync.icebergGetIcebergDataContainer());
        this.icebergGetSchemas = new IcebergGetSchemasAsync(sync.icebergGetSchemas());
        this.icebergGetTableColumns =
                new IcebergGetTableColumnsAsync(sync.icebergGetTableColumns());
        this.icebergGetTables = new IcebergGetTablesAsync(sync.icebergGetTables());
        this.icebergHealth = new IcebergHealthAsync(sync.icebergHealth());
        this.icebergOptimize = new IcebergOptimizeAsync(sync.icebergOptimize());
        this.identityProviders = new IdentityProvidersAsync(sync.identityProviders());
        this.imageTrust = new ImageTrustAsync(sync.imageTrust());
        this.inventory = new InventoryAsync(sync.inventory());
        this.kafkaAccesses = new KafkaAccessesAsync(sync.kafkaAccesses());
        this.kafkaClients = new KafkaClientsAsync(sync.kafkaClients());
        this.kafkaConsumerGroups = new KafkaConsumerGroupsAsync(sync.kafkaConsumerGroups());
        this.kafkaMessages = new KafkaMessagesAsync(sync.kafkaMessages());
        this.kafkaReplication = new KafkaReplicationAsync(sync.kafkaReplication());
        this.kafkaSchemas = new KafkaSchemasAsync(sync.kafkaSchemas());
        this.kafkaServices = new KafkaServicesAsync(sync.kafkaServices());
        this.kafkaTopics = new KafkaTopicsAsync(sync.kafkaTopics());
        this.listIdentityProviders = new ListIdentityProvidersAsync(sync.listIdentityProviders());
        this.listInvitations = new ListInvitationsAsync(sync.listInvitations());
        this.llmCredits = new LlmCreditsAsync(sync.llmCredits());
        this.llmTokenBudgets = new LlmTokenBudgetsAsync(sync.llmTokenBudgets());
        this.logInvestigations = new LogInvestigationsAsync(sync.logInvestigations());
        this.managedPostgreSqLs = new ManagedPostgreSqLsAsync(sync.managedPostgreSqLs());
        this.managedPostgreSqlUsers =
                new ManagedPostgreSqlUsersAsync(sync.managedPostgreSqlUsers());
        this.managedPostgresqlBackups =
                new ManagedPostgresqlBackupsAsync(sync.managedPostgresqlBackups());
        this.managedPostgresqlIdentityLogin =
                new ManagedPostgresqlIdentityLoginAsync(sync.managedPostgresqlIdentityLogin());
        this.managedPostgresqlImports =
                new ManagedPostgresqlImportsAsync(sync.managedPostgresqlImports());
        this.manifests = new ManifestsAsync(sync.manifests());
        this.modelCatalog = new ModelCatalogAsync(sync.modelCatalog());
        this.modelServing = new ModelServingAsync(sync.modelServing());
        this.monitoring = new MonitoringAsync(sync.monitoring());
        this.networkMap = new NetworkMapAsync(sync.networkMap());
        this.nextflow = new NextflowAsync(sync.nextflow());
        this.ontology = new OntologyAsync(sync.ontology());
        this.openData = new OpenDataAsync(sync.openData());
        this.orgStorage = new OrgStorageAsync(sync.orgStorage());
        this.organizationFeatures = new OrganizationFeaturesAsync(sync.organizationFeatures());
        this.organizations = new OrganizationsAsync(sync.organizations());
        this.orgs = new OrgsAsync(sync.orgs());
        this.petiteRequete = new PetiteRequeteAsync(sync.petiteRequete());
        this.pipelines = new PipelinesAsync(sync.pipelines());
        this.placementGroups = new PlacementGroupsAsync(sync.placementGroups());
        this.postgresqlCreatePostgresqlDataContainer =
                new PostgresqlCreatePostgresqlDataContainerAsync(
                        sync.postgresqlCreatePostgresqlDataContainer());
        this.postgresqlGetPostgresqlDataContainer =
                new PostgresqlGetPostgresqlDataContainerAsync(
                        sync.postgresqlGetPostgresqlDataContainer());
        this.quotas = new QuotasAsync(sync.quotas());
        this.redTeam = new RedTeamAsync(sync.redTeam());
        this.redeemInvitation = new RedeemInvitationAsync(sync.redeemInvitation());
        this.registerInvitation = new RegisterInvitationAsync(sync.registerInvitation());
        this.registries = new RegistriesAsync(sync.registries());
        this.registryProjects = new RegistryProjectsAsync(sync.registryProjects());
        this.registryViews = new RegistryViewsAsync(sync.registryViews());
        this.resendInvitation = new ResendInvitationAsync(sync.resendInvitation());
        this.revokeInvitation = new RevokeInvitationAsync(sync.revokeInvitation());
        this.s3LongLivedKeys = new S3LongLivedKeysAsync(sync.s3LongLivedKeys());
        this.s3Sessions = new S3SessionsAsync(sync.s3Sessions());
        this.sapienceResources = new SapienceResourcesAsync(sync.sapienceResources());
        this.secrets = new SecretsAsync(sync.secrets());
        this.security = new SecurityAsync(sync.security());
        this.securityPolicies = new SecurityPoliciesAsync(sync.securityPolicies());
        this.serviceAccounts = new ServiceAccountsAsync(sync.serviceAccounts());
        this.serviceLinks = new ServiceLinksAsync(sync.serviceLinks());
        this.sftp = new SftpAsync(sync.sftp());
        this.sharedModels = new SharedModelsAsync(sync.sharedModels());
        this.streamConnectors = new StreamConnectorsAsync(sync.streamConnectors());
        this.superCatalogExposureHandlers =
                new SuperCatalogExposureHandlersAsync(sync.superCatalogExposureHandlers());
        this.superCatalogHandlers = new SuperCatalogHandlersAsync(sync.superCatalogHandlers());
        this.superDataAccessHandlers =
                new SuperDataAccessHandlersAsync(sync.superDataAccessHandlers());
        this.superInternetExposureHandlers =
                new SuperInternetExposureHandlersAsync(sync.superInternetExposureHandlers());
        this.superOrganizationsListUsers =
                new SuperOrganizationsListUsersAsync(sync.superOrganizationsListUsers());
        this.superResourceGroupsHandlers =
                new SuperResourceGroupsHandlersAsync(sync.superResourceGroupsHandlers());
        this.superSearchHandlers = new SuperSearchHandlersAsync(sync.superSearchHandlers());
        this.support = new SupportAsync(sync.support());
        this.tableClassifications = new TableClassificationsAsync(sync.tableClassifications());
        this.tags = new TagsAsync(sync.tags());
        this.terraformRegistry = new TerraformRegistryAsync(sync.terraformRegistry());
        this.tokenUsage = new TokenUsageAsync(sync.tokenUsage());
        this.toolServers = new ToolServersAsync(sync.toolServers());
        this.trinoConnectors = new TrinoConnectorsAsync(sync.trinoConnectors());
        this.unifiedCatalog = new UnifiedCatalogAsync(sync.unifiedCatalog());
        this.updateInvitationAccess =
                new UpdateInvitationAccessAsync(sync.updateInvitationAccess());
        this.userAttributes = new UserAttributesAsync(sync.userAttributes());
        this.userPools = new UserPoolsAsync(sync.userPools());
        this.verifySignupRequest = new VerifySignupRequestAsync(sync.verifySignupRequest());
        this.virtualDesktops = new VirtualDesktopsAsync(sync.virtualDesktops());
        this.virtualMachineUsers = new VirtualMachineUsersAsync(sync.virtualMachineUsers());
        this.virtualMachines = new VirtualMachinesAsync(sync.virtualMachines());
        this.volumeBackends = new VolumeBackendsAsync(sync.volumeBackends());
        this.volumeBackups = new VolumeBackupsAsync(sync.volumeBackups());
        this.volumes = new VolumesAsync(sync.volumes());
        this.workloadSecurity = new WorkloadSecurityAsync(sync.workloadSecurity());
        this.workstationTemplates = new WorkstationTemplatesAsync(sync.workstationTemplates());
        this.yggdrasil = new YggdrasilAsync(sync.yggdrasil());
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The blocking client sharing these connections.
     *
     * @return the blocking client
     */
    public Hyperfluid sync() {
        return sync;
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code accept_invitation} operations.
     *
     * @return the operations
     */
    public AcceptInvitationAsync acceptInvitation() {
        return acceptInvitation;
    }

    /**
     * The {@code access_requests} operations.
     *
     * @return the operations
     */
    public AccessRequestsAsync accessRequests() {
        return accessRequests;
    }

    /**
     * The {@code account} operations.
     *
     * @return the operations
     */
    public AccountAsync account() {
        return account;
    }

    /**
     * The {@code agent_verdicts} operations.
     *
     * @return the operations
     */
    public AgentVerdictsAsync agentVerdicts() {
        return agentVerdicts;
    }

    /**
     * The {@code ai_agents} operations.
     *
     * @return the operations
     */
    public AiAgentsAsync aiAgents() {
        return aiAgents;
    }

    /**
     * The {@code airflow_connections} operations.
     *
     * @return the operations
     */
    public AirflowConnectionsAsync airflowConnections() {
        return airflowConnections;
    }

    /**
     * The {@code airflows} operations.
     *
     * @return the operations
     */
    public AirflowsAsync airflows() {
        return airflows;
    }

    /**
     * The {@code alert_rule_templates} operations.
     *
     * @return the operations
     */
    public AlertRuleTemplatesAsync alertRuleTemplates() {
        return alertRuleTemplates;
    }

    /**
     * The {@code alert_rules} operations.
     *
     * @return the operations
     */
    public AlertRulesAsync alertRules() {
        return alertRules;
    }

    /**
     * The {@code alerting_matrix_bots} operations.
     *
     * @return the operations
     */
    public AlertingMatrixBotsAsync alertingMatrixBots() {
        return alertingMatrixBots;
    }

    /**
     * The {@code alerting_settings} operations.
     *
     * @return the operations
     */
    public AlertingSettingsAsync alertingSettings() {
        return alertingSettings;
    }

    /**
     * The {@code api_keys} operations.
     *
     * @return the operations
     */
    public ApiKeysAsync apiKeys() {
        return apiKeys;
    }

    /**
     * The {@code app_instances} operations.
     *
     * @return the operations
     */
    public AppInstancesAsync appInstances() {
        return appInstances;
    }

    /**
     * The {@code app_templates} operations.
     *
     * @return the operations
     */
    public AppTemplatesAsync appTemplates() {
        return appTemplates;
    }

    /**
     * The {@code argo_cd} operations.
     *
     * @return the operations
     */
    public ArgoCdAsync argoCd() {
        return argoCd;
    }

    /**
     * The {@code atlas} operations.
     *
     * @return the operations
     */
    public AtlasAsync atlas() {
        return atlas;
    }

    /**
     * The {@code audit_logs} operations.
     *
     * @return the operations
     */
    public AuditLogsAsync auditLogs() {
        return auditLogs;
    }

    /**
     * The {@code authorization} operations.
     *
     * @return the operations
     */
    public AuthorizationAsync authorization() {
        return authorization;
    }

    /**
     * The {@code backup_targets} operations.
     *
     * @return the operations
     */
    public BackupTargetsAsync backupTargets() {
        return backupTargets;
    }

    /**
     * The {@code bifrost} operations.
     *
     * @return the operations
     */
    public BifrostAsync bifrost() {
        return bifrost;
    }

    /**
     * The {@code buckets} operations.
     *
     * @return the operations
     */
    public BucketsAsync buckets() {
        return buckets;
    }

    /**
     * The {@code changelogs} operations.
     *
     * @return the operations
     */
    public ChangelogsAsync changelogs() {
        return changelogs;
    }

    /**
     * The {@code check_name_availability} operations.
     *
     * @return the operations
     */
    public CheckNameAvailabilityAsync checkNameAvailability() {
        return checkNameAvailability;
    }

    /**
     * The {@code ci_runners} operations.
     *
     * @return the operations
     */
    public CiRunnersAsync ciRunners() {
        return ciRunners;
    }

    /**
     * The {@code cli} operations.
     *
     * @return the operations
     */
    public CliAsync cli() {
        return cli;
    }

    /**
     * The {@code code} operations.
     *
     * @return the operations
     */
    public CodeAsync code() {
        return code;
    }

    /**
     * The {@code compute_docks} operations.
     *
     * @return the operations
     */
    public ComputeDocksAsync computeDocks() {
        return computeDocks;
    }

    /**
     * The {@code console_config} operations.
     *
     * @return the operations
     */
    public ConsoleConfigAsync consoleConfig() {
        return consoleConfig;
    }

    /**
     * The {@code container_apps} operations.
     *
     * @return the operations
     */
    public ContainerAppsAsync containerApps() {
        return containerApps;
    }

    /**
     * The {@code container_apps_git_source} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSourceAsync containerAppsGitSource() {
        return containerAppsGitSource;
    }

    /**
     * The {@code converters} operations.
     *
     * @return the operations
     */
    public ConvertersAsync converters() {
        return converters;
    }

    /**
     * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
     * operations.
     *
     * @return the operations
     */
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync
            crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable() {
        return crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;
    }

    /**
     * The {@code crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers}
     * operations.
     *
     * @return the operations
     */
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync
            crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers() {
        return crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;
    }

    /**
     * The {@code create_invitation} operations.
     *
     * @return the operations
     */
    public CreateInvitationAsync createInvitation() {
        return createInvitation;
    }

    /**
     * The {@code create_invitation_link} operations.
     *
     * @return the operations
     */
    public CreateInvitationLinkAsync createInvitationLink() {
        return createInvitationLink;
    }

    /**
     * The {@code create_signup_request} operations.
     *
     * @return the operations
     */
    public CreateSignupRequestAsync createSignupRequest() {
        return createSignupRequest;
    }

    /**
     * The {@code dashboards} operations.
     *
     * @return the operations
     */
    public DashboardsAsync dashboards() {
        return dashboards;
    }

    /**
     * The {@code data_docks} operations.
     *
     * @return the operations
     */
    public DataDocksAsync dataDocks() {
        return dataDocks;
    }

    /**
     * The {@code decisions} operations.
     *
     * @return the operations
     */
    public DecisionsAsync decisions() {
        return decisions;
    }

    /**
     * The {@code decline_invitation} operations.
     *
     * @return the operations
     */
    public DeclineInvitationAsync declineInvitation() {
        return declineInvitation;
    }

    /**
     * The {@code deferred_inference} operations.
     *
     * @return the operations
     */
    public DeferredInferenceAsync deferredInference() {
        return deferredInference;
    }

    /**
     * The {@code dev_workstations} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAsync devWorkstations() {
        return devWorkstations;
    }

    /**
     * The {@code dev_workstations_agent_chat} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatAsync devWorkstationsAgentChat() {
        return devWorkstationsAgentChat;
    }

    /**
     * The {@code dev_workstations_ai} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAiAsync devWorkstationsAi() {
        return devWorkstationsAi;
    }

    /**
     * The {@code dev_workstations_audit} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAuditAsync devWorkstationsAudit() {
        return devWorkstationsAudit;
    }

    /**
     * The {@code dev_workstations_egress_flows} operations.
     *
     * @return the operations
     */
    public DevWorkstationsEgressFlowsAsync devWorkstationsEgressFlows() {
        return devWorkstationsEgressFlows;
    }

    /**
     * The {@code dev_workstations_files} operations.
     *
     * @return the operations
     */
    public DevWorkstationsFilesAsync devWorkstationsFiles() {
        return devWorkstationsFiles;
    }

    /**
     * The {@code dev_workstations_forgejo} operations.
     *
     * @return the operations
     */
    public DevWorkstationsForgejoAsync devWorkstationsForgejo() {
        return devWorkstationsForgejo;
    }

    /**
     * The {@code dev_workstations_git_ops} operations.
     *
     * @return the operations
     */
    public DevWorkstationsGitOpsAsync devWorkstationsGitOps() {
        return devWorkstationsGitOps;
    }

    /**
     * The {@code dev_workstations_metrics} operations.
     *
     * @return the operations
     */
    public DevWorkstationsMetricsAsync devWorkstationsMetrics() {
        return devWorkstationsMetrics;
    }

    /**
     * The {@code dev_workstations_preview_ports} operations.
     *
     * @return the operations
     */
    public DevWorkstationsPreviewPortsAsync devWorkstationsPreviewPorts() {
        return devWorkstationsPreviewPorts;
    }

    /**
     * The {@code dev_workstations_preview_proxy} operations.
     *
     * @return the operations
     */
    public DevWorkstationsPreviewProxyAsync devWorkstationsPreviewProxy() {
        return devWorkstationsPreviewProxy;
    }

    /**
     * The {@code dev_workstations_repositories} operations.
     *
     * @return the operations
     */
    public DevWorkstationsRepositoriesAsync devWorkstationsRepositories() {
        return devWorkstationsRepositories;
    }

    /**
     * The {@code dev_workstations_scm} operations.
     *
     * @return the operations
     */
    public DevWorkstationsScmAsync devWorkstationsScm() {
        return devWorkstationsScm;
    }

    /**
     * The {@code dev_workstations_scm_credential} operations.
     *
     * @return the operations
     */
    public DevWorkstationsScmCredentialAsync devWorkstationsScmCredential() {
        return devWorkstationsScmCredential;
    }

    /**
     * The {@code dev_workstations_skill_registries} operations.
     *
     * @return the operations
     */
    public DevWorkstationsSkillRegistriesAsync devWorkstationsSkillRegistries() {
        return devWorkstationsSkillRegistries;
    }

    /**
     * The {@code domain_verifications} operations.
     *
     * @return the operations
     */
    public DomainVerificationsAsync domainVerifications() {
        return domainVerifications;
    }

    /**
     * The {@code egress} operations.
     *
     * @return the operations
     */
    public EgressAsync egress() {
        return egress;
    }

    /**
     * The {@code faker_create_schema} operations.
     *
     * @return the operations
     */
    public FakerCreateSchemaAsync fakerCreateSchema() {
        return fakerCreateSchema;
    }

    /**
     * The {@code faker_create_table} operations.
     *
     * @return the operations
     */
    public FakerCreateTableAsync fakerCreateTable() {
        return fakerCreateTable;
    }

    /**
     * The {@code faker_create_table_structured} operations.
     *
     * @return the operations
     */
    public FakerCreateTableStructuredAsync fakerCreateTableStructured() {
        return fakerCreateTableStructured;
    }

    /**
     * The {@code faker_delete_schema} operations.
     *
     * @return the operations
     */
    public FakerDeleteSchemaAsync fakerDeleteSchema() {
        return fakerDeleteSchema;
    }

    /**
     * The {@code faker_delete_schema_preview} operations.
     *
     * @return the operations
     */
    public FakerDeleteSchemaPreviewAsync fakerDeleteSchemaPreview() {
        return fakerDeleteSchemaPreview;
    }

    /**
     * The {@code faker_delete_table} operations.
     *
     * @return the operations
     */
    public FakerDeleteTableAsync fakerDeleteTable() {
        return fakerDeleteTable;
    }

    /**
     * The {@code faker_delete_table_preview} operations.
     *
     * @return the operations
     */
    public FakerDeleteTablePreviewAsync fakerDeleteTablePreview() {
        return fakerDeleteTablePreview;
    }

    /**
     * The {@code faker_get_field_types} operations.
     *
     * @return the operations
     */
    public FakerGetFieldTypesAsync fakerGetFieldTypes() {
        return fakerGetFieldTypes;
    }

    /**
     * The {@code faker_get_schemas} operations.
     *
     * @return the operations
     */
    public FakerGetSchemasAsync fakerGetSchemas() {
        return fakerGetSchemas;
    }

    /**
     * The {@code faker_get_table} operations.
     *
     * @return the operations
     */
    public FakerGetTableAsync fakerGetTable() {
        return fakerGetTable;
    }

    /**
     * The {@code faker_get_tables} operations.
     *
     * @return the operations
     */
    public FakerGetTablesAsync fakerGetTables() {
        return fakerGetTables;
    }

    /**
     * The {@code faker_update_table} operations.
     *
     * @return the operations
     */
    public FakerUpdateTableAsync fakerUpdateTable() {
        return fakerUpdateTable;
    }

    /**
     * The {@code flink_artifacts} operations.
     *
     * @return the operations
     */
    public FlinkArtifactsAsync flinkArtifacts() {
        return flinkArtifacts;
    }

    /**
     * The {@code flink_deployments} operations.
     *
     * @return the operations
     */
    public FlinkDeploymentsAsync flinkDeployments() {
        return flinkDeployments;
    }

    /**
     * The {@code flink_jobs} operations.
     *
     * @return the operations
     */
    public FlinkJobsAsync flinkJobs() {
        return flinkJobs;
    }

    /**
     * The {@code flink_savepoints} operations.
     *
     * @return the operations
     */
    public FlinkSavepointsAsync flinkSavepoints() {
        return flinkSavepoints;
    }

    /**
     * The {@code flink_sql} operations.
     *
     * @return the operations
     */
    public FlinkSqlAsync flinkSql() {
        return flinkSql;
    }

    /**
     * The {@code forgejo_runners} operations.
     *
     * @return the operations
     */
    public ForgejoRunnersAsync forgejoRunners() {
        return forgejoRunners;
    }

    /**
     * The {@code get_data_container} operations.
     *
     * @return the operations
     */
    public GetDataContainerAsync getDataContainer() {
        return getDataContainer;
    }

    /**
     * The {@code get_invitation_access} operations.
     *
     * @return the operations
     */
    public GetInvitationAccessAsync getInvitationAccess() {
        return getInvitationAccess;
    }

    /**
     * The {@code get_invitation_preview} operations.
     *
     * @return the operations
     */
    public GetInvitationPreviewAsync getInvitationPreview() {
        return getInvitationPreview;
    }

    /**
     * The {@code get_signup_page_copy} operations.
     *
     * @return the operations
     */
    public GetSignupPageCopyAsync getSignupPageCopy() {
        return getSignupPageCopy;
    }

    /**
     * The {@code get_signup_page_settings} operations.
     *
     * @return the operations
     */
    public GetSignupPageSettingsAsync getSignupPageSettings() {
        return getSignupPageSettings;
    }

    /**
     * The {@code git_hub_runners} operations.
     *
     * @return the operations
     */
    public GitHubRunnersAsync gitHubRunners() {
        return gitHubRunners;
    }

    /**
     * The {@code handlers} operations.
     *
     * @return the operations
     */
    public HandlersAsync handlers() {
        return handlers;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public HarborsAsync harbors() {
        return harbors;
    }

    /**
     * The {@code helm_conversion} operations.
     *
     * @return the operations
     */
    public HelmConversionAsync helmConversion() {
        return helmConversion;
    }

    /**
     * The {@code hf_key_value_caches} operations.
     *
     * @return the operations
     */
    public HfKeyValueCachesAsync hfKeyValueCaches() {
        return hfKeyValueCaches;
    }

    /**
     * The {@code hf_rabbit_mqs} operations.
     *
     * @return the operations
     */
    public HfRabbitMqsAsync hfRabbitMqs() {
        return hfRabbitMqs;
    }

    /**
     * The {@code iceberg_create_iceberg_data_container} operations.
     *
     * @return the operations
     */
    public IcebergCreateIcebergDataContainerAsync icebergCreateIcebergDataContainer() {
        return icebergCreateIcebergDataContainer;
    }

    /**
     * The {@code iceberg_create_schema} operations.
     *
     * @return the operations
     */
    public IcebergCreateSchemaAsync icebergCreateSchema() {
        return icebergCreateSchema;
    }

    /**
     * The {@code iceberg_create_table} operations.
     *
     * @return the operations
     */
    public IcebergCreateTableAsync icebergCreateTable() {
        return icebergCreateTable;
    }

    /**
     * The {@code iceberg_delete_schema} operations.
     *
     * @return the operations
     */
    public IcebergDeleteSchemaAsync icebergDeleteSchema() {
        return icebergDeleteSchema;
    }

    /**
     * The {@code iceberg_delete_table} operations.
     *
     * @return the operations
     */
    public IcebergDeleteTableAsync icebergDeleteTable() {
        return icebergDeleteTable;
    }

    /**
     * The {@code iceberg_get_iceberg_data_container} operations.
     *
     * @return the operations
     */
    public IcebergGetIcebergDataContainerAsync icebergGetIcebergDataContainer() {
        return icebergGetIcebergDataContainer;
    }

    /**
     * The {@code iceberg_get_schemas} operations.
     *
     * @return the operations
     */
    public IcebergGetSchemasAsync icebergGetSchemas() {
        return icebergGetSchemas;
    }

    /**
     * The {@code iceberg_get_table_columns} operations.
     *
     * @return the operations
     */
    public IcebergGetTableColumnsAsync icebergGetTableColumns() {
        return icebergGetTableColumns;
    }

    /**
     * The {@code iceberg_get_tables} operations.
     *
     * @return the operations
     */
    public IcebergGetTablesAsync icebergGetTables() {
        return icebergGetTables;
    }

    /**
     * The {@code iceberg_health} operations.
     *
     * @return the operations
     */
    public IcebergHealthAsync icebergHealth() {
        return icebergHealth;
    }

    /**
     * The {@code iceberg_optimize} operations.
     *
     * @return the operations
     */
    public IcebergOptimizeAsync icebergOptimize() {
        return icebergOptimize;
    }

    /**
     * The {@code identity_providers} operations.
     *
     * @return the operations
     */
    public IdentityProvidersAsync identityProviders() {
        return identityProviders;
    }

    /**
     * The {@code image_trust} operations.
     *
     * @return the operations
     */
    public ImageTrustAsync imageTrust() {
        return imageTrust;
    }

    /**
     * The {@code inventory} operations.
     *
     * @return the operations
     */
    public InventoryAsync inventory() {
        return inventory;
    }

    /**
     * The {@code kafka_accesses} operations.
     *
     * @return the operations
     */
    public KafkaAccessesAsync kafkaAccesses() {
        return kafkaAccesses;
    }

    /**
     * The {@code kafka_clients} operations.
     *
     * @return the operations
     */
    public KafkaClientsAsync kafkaClients() {
        return kafkaClients;
    }

    /**
     * The {@code kafka_consumer_groups} operations.
     *
     * @return the operations
     */
    public KafkaConsumerGroupsAsync kafkaConsumerGroups() {
        return kafkaConsumerGroups;
    }

    /**
     * The {@code kafka_messages} operations.
     *
     * @return the operations
     */
    public KafkaMessagesAsync kafkaMessages() {
        return kafkaMessages;
    }

    /**
     * The {@code kafka_replication} operations.
     *
     * @return the operations
     */
    public KafkaReplicationAsync kafkaReplication() {
        return kafkaReplication;
    }

    /**
     * The {@code kafka_schemas} operations.
     *
     * @return the operations
     */
    public KafkaSchemasAsync kafkaSchemas() {
        return kafkaSchemas;
    }

    /**
     * The {@code kafka_services} operations.
     *
     * @return the operations
     */
    public KafkaServicesAsync kafkaServices() {
        return kafkaServices;
    }

    /**
     * The {@code kafka_topics} operations.
     *
     * @return the operations
     */
    public KafkaTopicsAsync kafkaTopics() {
        return kafkaTopics;
    }

    /**
     * The {@code list_identity_providers} operations.
     *
     * @return the operations
     */
    public ListIdentityProvidersAsync listIdentityProviders() {
        return listIdentityProviders;
    }

    /**
     * The {@code list_invitations} operations.
     *
     * @return the operations
     */
    public ListInvitationsAsync listInvitations() {
        return listInvitations;
    }

    /**
     * The {@code llm_credits} operations.
     *
     * @return the operations
     */
    public LlmCreditsAsync llmCredits() {
        return llmCredits;
    }

    /**
     * The {@code llm_token_budgets} operations.
     *
     * @return the operations
     */
    public LlmTokenBudgetsAsync llmTokenBudgets() {
        return llmTokenBudgets;
    }

    /**
     * The {@code log_investigations} operations.
     *
     * @return the operations
     */
    public LogInvestigationsAsync logInvestigations() {
        return logInvestigations;
    }

    /**
     * The {@code managed_postgre_sq_ls} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsAsync managedPostgreSqLs() {
        return managedPostgreSqLs;
    }

    /**
     * The {@code managed_postgre_sql_users} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqlUsersAsync managedPostgreSqlUsers() {
        return managedPostgreSqlUsers;
    }

    /**
     * The {@code managed_postgresql_backups} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlBackupsAsync managedPostgresqlBackups() {
        return managedPostgresqlBackups;
    }

    /**
     * The {@code managed_postgresql_identity_login} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlIdentityLoginAsync managedPostgresqlIdentityLogin() {
        return managedPostgresqlIdentityLogin;
    }

    /**
     * The {@code managed_postgresql_imports} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlImportsAsync managedPostgresqlImports() {
        return managedPostgresqlImports;
    }

    /**
     * The {@code manifests} operations.
     *
     * @return the operations
     */
    public ManifestsAsync manifests() {
        return manifests;
    }

    /**
     * The {@code model_catalog} operations.
     *
     * @return the operations
     */
    public ModelCatalogAsync modelCatalog() {
        return modelCatalog;
    }

    /**
     * The {@code model_serving} operations.
     *
     * @return the operations
     */
    public ModelServingAsync modelServing() {
        return modelServing;
    }

    /**
     * The {@code monitoring} operations.
     *
     * @return the operations
     */
    public MonitoringAsync monitoring() {
        return monitoring;
    }

    /**
     * The {@code network_map} operations.
     *
     * @return the operations
     */
    public NetworkMapAsync networkMap() {
        return networkMap;
    }

    /**
     * The {@code nextflow} operations.
     *
     * @return the operations
     */
    public NextflowAsync nextflow() {
        return nextflow;
    }

    /**
     * The {@code ontology} operations.
     *
     * @return the operations
     */
    public OntologyAsync ontology() {
        return ontology;
    }

    /**
     * The {@code open_data} operations.
     *
     * @return the operations
     */
    public OpenDataAsync openData() {
        return openData;
    }

    /**
     * The {@code org_storage} operations.
     *
     * @return the operations
     */
    public OrgStorageAsync orgStorage() {
        return orgStorage;
    }

    /**
     * The {@code organization_features} operations.
     *
     * @return the operations
     */
    public OrganizationFeaturesAsync organizationFeatures() {
        return organizationFeatures;
    }

    /**
     * The {@code organizations} operations.
     *
     * @return the operations
     */
    public OrganizationsAsync organizations() {
        return organizations;
    }

    /**
     * The {@code orgs} operations.
     *
     * @return the operations
     */
    public OrgsAsync orgs() {
        return orgs;
    }

    /**
     * The {@code petite_requete} operations.
     *
     * @return the operations
     */
    public PetiteRequeteAsync petiteRequete() {
        return petiteRequete;
    }

    /**
     * The {@code pipelines} operations.
     *
     * @return the operations
     */
    public PipelinesAsync pipelines() {
        return pipelines;
    }

    /**
     * The {@code placement_groups} operations.
     *
     * @return the operations
     */
    public PlacementGroupsAsync placementGroups() {
        return placementGroups;
    }

    /**
     * The {@code postgresql_create_postgresql_data_container} operations.
     *
     * @return the operations
     */
    public PostgresqlCreatePostgresqlDataContainerAsync postgresqlCreatePostgresqlDataContainer() {
        return postgresqlCreatePostgresqlDataContainer;
    }

    /**
     * The {@code postgresql_get_postgresql_data_container} operations.
     *
     * @return the operations
     */
    public PostgresqlGetPostgresqlDataContainerAsync postgresqlGetPostgresqlDataContainer() {
        return postgresqlGetPostgresqlDataContainer;
    }

    /**
     * The {@code quotas} operations.
     *
     * @return the operations
     */
    public QuotasAsync quotas() {
        return quotas;
    }

    /**
     * The {@code red_team} operations.
     *
     * @return the operations
     */
    public RedTeamAsync redTeam() {
        return redTeam;
    }

    /**
     * The {@code redeem_invitation} operations.
     *
     * @return the operations
     */
    public RedeemInvitationAsync redeemInvitation() {
        return redeemInvitation;
    }

    /**
     * The {@code register_invitation} operations.
     *
     * @return the operations
     */
    public RegisterInvitationAsync registerInvitation() {
        return registerInvitation;
    }

    /**
     * The {@code registries} operations.
     *
     * @return the operations
     */
    public RegistriesAsync registries() {
        return registries;
    }

    /**
     * The {@code registry_projects} operations.
     *
     * @return the operations
     */
    public RegistryProjectsAsync registryProjects() {
        return registryProjects;
    }

    /**
     * The {@code registry_views} operations.
     *
     * @return the operations
     */
    public RegistryViewsAsync registryViews() {
        return registryViews;
    }

    /**
     * The {@code resend_invitation} operations.
     *
     * @return the operations
     */
    public ResendInvitationAsync resendInvitation() {
        return resendInvitation;
    }

    /**
     * The {@code revoke_invitation} operations.
     *
     * @return the operations
     */
    public RevokeInvitationAsync revokeInvitation() {
        return revokeInvitation;
    }

    /**
     * The {@code s3_long_lived_keys} operations.
     *
     * @return the operations
     */
    public S3LongLivedKeysAsync s3LongLivedKeys() {
        return s3LongLivedKeys;
    }

    /**
     * The {@code s3_sessions} operations.
     *
     * @return the operations
     */
    public S3SessionsAsync s3Sessions() {
        return s3Sessions;
    }

    /**
     * The {@code sapience_resources} operations.
     *
     * @return the operations
     */
    public SapienceResourcesAsync sapienceResources() {
        return sapienceResources;
    }

    /**
     * The {@code secrets} operations.
     *
     * @return the operations
     */
    public SecretsAsync secrets() {
        return secrets;
    }

    /**
     * The {@code security} operations.
     *
     * @return the operations
     */
    public SecurityAsync security() {
        return security;
    }

    /**
     * The {@code security_policies} operations.
     *
     * @return the operations
     */
    public SecurityPoliciesAsync securityPolicies() {
        return securityPolicies;
    }

    /**
     * The {@code service_accounts} operations.
     *
     * @return the operations
     */
    public ServiceAccountsAsync serviceAccounts() {
        return serviceAccounts;
    }

    /**
     * The {@code service_links} operations.
     *
     * @return the operations
     */
    public ServiceLinksAsync serviceLinks() {
        return serviceLinks;
    }

    /**
     * The {@code sftp} operations.
     *
     * @return the operations
     */
    public SftpAsync sftp() {
        return sftp;
    }

    /**
     * The {@code shared_models} operations.
     *
     * @return the operations
     */
    public SharedModelsAsync sharedModels() {
        return sharedModels;
    }

    /**
     * The {@code stream_connectors} operations.
     *
     * @return the operations
     */
    public StreamConnectorsAsync streamConnectors() {
        return streamConnectors;
    }

    /**
     * The {@code super_catalog_exposure_handlers} operations.
     *
     * @return the operations
     */
    public SuperCatalogExposureHandlersAsync superCatalogExposureHandlers() {
        return superCatalogExposureHandlers;
    }

    /**
     * The {@code super_catalog_handlers} operations.
     *
     * @return the operations
     */
    public SuperCatalogHandlersAsync superCatalogHandlers() {
        return superCatalogHandlers;
    }

    /**
     * The {@code super_data_access_handlers} operations.
     *
     * @return the operations
     */
    public SuperDataAccessHandlersAsync superDataAccessHandlers() {
        return superDataAccessHandlers;
    }

    /**
     * The {@code super_internet_exposure_handlers} operations.
     *
     * @return the operations
     */
    public SuperInternetExposureHandlersAsync superInternetExposureHandlers() {
        return superInternetExposureHandlers;
    }

    /**
     * The {@code super_organizations_list_users} operations.
     *
     * @return the operations
     */
    public SuperOrganizationsListUsersAsync superOrganizationsListUsers() {
        return superOrganizationsListUsers;
    }

    /**
     * The {@code super_resource_groups_handlers} operations.
     *
     * @return the operations
     */
    public SuperResourceGroupsHandlersAsync superResourceGroupsHandlers() {
        return superResourceGroupsHandlers;
    }

    /**
     * The {@code super_search_handlers} operations.
     *
     * @return the operations
     */
    public SuperSearchHandlersAsync superSearchHandlers() {
        return superSearchHandlers;
    }

    /**
     * The {@code support} operations.
     *
     * @return the operations
     */
    public SupportAsync support() {
        return support;
    }

    /**
     * The {@code table_classifications} operations.
     *
     * @return the operations
     */
    public TableClassificationsAsync tableClassifications() {
        return tableClassifications;
    }

    /**
     * The {@code tags} operations.
     *
     * @return the operations
     */
    public TagsAsync tags() {
        return tags;
    }

    /**
     * The {@code terraform_registry} operations.
     *
     * @return the operations
     */
    public TerraformRegistryAsync terraformRegistry() {
        return terraformRegistry;
    }

    /**
     * The {@code token_usage} operations.
     *
     * @return the operations
     */
    public TokenUsageAsync tokenUsage() {
        return tokenUsage;
    }

    /**
     * The {@code tool_servers} operations.
     *
     * @return the operations
     */
    public ToolServersAsync toolServers() {
        return toolServers;
    }

    /**
     * The {@code trino_connectors} operations.
     *
     * @return the operations
     */
    public TrinoConnectorsAsync trinoConnectors() {
        return trinoConnectors;
    }

    /**
     * The {@code unified_catalog} operations.
     *
     * @return the operations
     */
    public UnifiedCatalogAsync unifiedCatalog() {
        return unifiedCatalog;
    }

    /**
     * The {@code update_invitation_access} operations.
     *
     * @return the operations
     */
    public UpdateInvitationAccessAsync updateInvitationAccess() {
        return updateInvitationAccess;
    }

    /**
     * The {@code user_attributes} operations.
     *
     * @return the operations
     */
    public UserAttributesAsync userAttributes() {
        return userAttributes;
    }

    /**
     * The {@code user_pools} operations.
     *
     * @return the operations
     */
    public UserPoolsAsync userPools() {
        return userPools;
    }

    /**
     * The {@code verify_signup_request} operations.
     *
     * @return the operations
     */
    public VerifySignupRequestAsync verifySignupRequest() {
        return verifySignupRequest;
    }

    /**
     * The {@code virtual_desktops} operations.
     *
     * @return the operations
     */
    public VirtualDesktopsAsync virtualDesktops() {
        return virtualDesktops;
    }

    /**
     * The {@code virtual_machine_users} operations.
     *
     * @return the operations
     */
    public VirtualMachineUsersAsync virtualMachineUsers() {
        return virtualMachineUsers;
    }

    /**
     * The {@code virtual_machines} operations.
     *
     * @return the operations
     */
    public VirtualMachinesAsync virtualMachines() {
        return virtualMachines;
    }

    /**
     * The {@code volume_backends} operations.
     *
     * @return the operations
     */
    public VolumeBackendsAsync volumeBackends() {
        return volumeBackends;
    }

    /**
     * The {@code volume_backups} operations.
     *
     * @return the operations
     */
    public VolumeBackupsAsync volumeBackups() {
        return volumeBackups;
    }

    /**
     * The {@code volumes} operations.
     *
     * @return the operations
     */
    public VolumesAsync volumes() {
        return volumes;
    }

    /**
     * The {@code workload_security} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityAsync workloadSecurity() {
        return workloadSecurity;
    }

    /**
     * The {@code workstation_templates} operations.
     *
     * @return the operations
     */
    public WorkstationTemplatesAsync workstationTemplates() {
        return workstationTemplates;
    }

    /**
     * The {@code yggdrasil} operations.
     *
     * @return the operations
     */
    public YggdrasilAsync yggdrasil() {
        return yggdrasil;
    }

    /** Closes the client shared with {@link #sync()}. */
    @Override
    public void close() {
        sync.close();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code accept_invitation} operations.
         *
         * @return the operations
         */
        public AcceptInvitationAsync.WithRawResponse acceptInvitation() {
            return acceptInvitation.withRawResponse();
        }

        /**
         * The {@code access_requests} operations.
         *
         * @return the operations
         */
        public AccessRequestsAsync.WithRawResponse accessRequests() {
            return accessRequests.withRawResponse();
        }

        /**
         * The {@code account} operations.
         *
         * @return the operations
         */
        public AccountAsync.WithRawResponse account() {
            return account.withRawResponse();
        }

        /**
         * The {@code agent_verdicts} operations.
         *
         * @return the operations
         */
        public AgentVerdictsAsync.WithRawResponse agentVerdicts() {
            return agentVerdicts.withRawResponse();
        }

        /**
         * The {@code ai_agents} operations.
         *
         * @return the operations
         */
        public AiAgentsAsync.WithRawResponse aiAgents() {
            return aiAgents.withRawResponse();
        }

        /**
         * The {@code airflow_connections} operations.
         *
         * @return the operations
         */
        public AirflowConnectionsAsync.WithRawResponse airflowConnections() {
            return airflowConnections.withRawResponse();
        }

        /**
         * The {@code airflows} operations.
         *
         * @return the operations
         */
        public AirflowsAsync.WithRawResponse airflows() {
            return airflows.withRawResponse();
        }

        /**
         * The {@code alert_rule_templates} operations.
         *
         * @return the operations
         */
        public AlertRuleTemplatesAsync.WithRawResponse alertRuleTemplates() {
            return alertRuleTemplates.withRawResponse();
        }

        /**
         * The {@code alert_rules} operations.
         *
         * @return the operations
         */
        public AlertRulesAsync.WithRawResponse alertRules() {
            return alertRules.withRawResponse();
        }

        /**
         * The {@code alerting_matrix_bots} operations.
         *
         * @return the operations
         */
        public AlertingMatrixBotsAsync.WithRawResponse alertingMatrixBots() {
            return alertingMatrixBots.withRawResponse();
        }

        /**
         * The {@code alerting_settings} operations.
         *
         * @return the operations
         */
        public AlertingSettingsAsync.WithRawResponse alertingSettings() {
            return alertingSettings.withRawResponse();
        }

        /**
         * The {@code api_keys} operations.
         *
         * @return the operations
         */
        public ApiKeysAsync.WithRawResponse apiKeys() {
            return apiKeys.withRawResponse();
        }

        /**
         * The {@code app_instances} operations.
         *
         * @return the operations
         */
        public AppInstancesAsync.WithRawResponse appInstances() {
            return appInstances.withRawResponse();
        }

        /**
         * The {@code app_templates} operations.
         *
         * @return the operations
         */
        public AppTemplatesAsync.WithRawResponse appTemplates() {
            return appTemplates.withRawResponse();
        }

        /**
         * The {@code argo_cd} operations.
         *
         * @return the operations
         */
        public ArgoCdAsync.WithRawResponse argoCd() {
            return argoCd.withRawResponse();
        }

        /**
         * The {@code atlas} operations.
         *
         * @return the operations
         */
        public AtlasAsync.WithRawResponse atlas() {
            return atlas.withRawResponse();
        }

        /**
         * The {@code audit_logs} operations.
         *
         * @return the operations
         */
        public AuditLogsAsync.WithRawResponse auditLogs() {
            return auditLogs.withRawResponse();
        }

        /**
         * The {@code authorization} operations.
         *
         * @return the operations
         */
        public AuthorizationAsync.WithRawResponse authorization() {
            return authorization.withRawResponse();
        }

        /**
         * The {@code backup_targets} operations.
         *
         * @return the operations
         */
        public BackupTargetsAsync.WithRawResponse backupTargets() {
            return backupTargets.withRawResponse();
        }

        /**
         * The {@code bifrost} operations.
         *
         * @return the operations
         */
        public BifrostAsync.WithRawResponse bifrost() {
            return bifrost.withRawResponse();
        }

        /**
         * The {@code buckets} operations.
         *
         * @return the operations
         */
        public BucketsAsync.WithRawResponse buckets() {
            return buckets.withRawResponse();
        }

        /**
         * The {@code changelogs} operations.
         *
         * @return the operations
         */
        public ChangelogsAsync.WithRawResponse changelogs() {
            return changelogs.withRawResponse();
        }

        /**
         * The {@code check_name_availability} operations.
         *
         * @return the operations
         */
        public CheckNameAvailabilityAsync.WithRawResponse checkNameAvailability() {
            return checkNameAvailability.withRawResponse();
        }

        /**
         * The {@code ci_runners} operations.
         *
         * @return the operations
         */
        public CiRunnersAsync.WithRawResponse ciRunners() {
            return ciRunners.withRawResponse();
        }

        /**
         * The {@code cli} operations.
         *
         * @return the operations
         */
        public CliAsync.WithRawResponse cli() {
            return cli.withRawResponse();
        }

        /**
         * The {@code code} operations.
         *
         * @return the operations
         */
        public CodeAsync.WithRawResponse code() {
            return code.withRawResponse();
        }

        /**
         * The {@code compute_docks} operations.
         *
         * @return the operations
         */
        public ComputeDocksAsync.WithRawResponse computeDocks() {
            return computeDocks.withRawResponse();
        }

        /**
         * The {@code console_config} operations.
         *
         * @return the operations
         */
        public ConsoleConfigAsync.WithRawResponse consoleConfig() {
            return consoleConfig.withRawResponse();
        }

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public ContainerAppsAsync.WithRawResponse containerApps() {
            return containerApps.withRawResponse();
        }

        /**
         * The {@code container_apps_git_source} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceAsync.WithRawResponse containerAppsGitSource() {
            return containerAppsGitSource.withRawResponse();
        }

        /**
         * The {@code converters} operations.
         *
         * @return the operations
         */
        public ConvertersAsync.WithRawResponse converters() {
            return converters.withRawResponse();
        }

        /**
         * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
         * operations.
         *
         * @return the operations
         */
        public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableAsync.WithRawResponse
                crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable() {
            return crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable
                    .withRawResponse();
        }

        /**
         * The {@code crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers}
         * operations.
         *
         * @return the operations
         */
        public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersAsync.WithRawResponse
                crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers() {
            return crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers
                    .withRawResponse();
        }

        /**
         * The {@code create_invitation} operations.
         *
         * @return the operations
         */
        public CreateInvitationAsync.WithRawResponse createInvitation() {
            return createInvitation.withRawResponse();
        }

        /**
         * The {@code create_invitation_link} operations.
         *
         * @return the operations
         */
        public CreateInvitationLinkAsync.WithRawResponse createInvitationLink() {
            return createInvitationLink.withRawResponse();
        }

        /**
         * The {@code create_signup_request} operations.
         *
         * @return the operations
         */
        public CreateSignupRequestAsync.WithRawResponse createSignupRequest() {
            return createSignupRequest.withRawResponse();
        }

        /**
         * The {@code dashboards} operations.
         *
         * @return the operations
         */
        public DashboardsAsync.WithRawResponse dashboards() {
            return dashboards.withRawResponse();
        }

        /**
         * The {@code data_docks} operations.
         *
         * @return the operations
         */
        public DataDocksAsync.WithRawResponse dataDocks() {
            return dataDocks.withRawResponse();
        }

        /**
         * The {@code decisions} operations.
         *
         * @return the operations
         */
        public DecisionsAsync.WithRawResponse decisions() {
            return decisions.withRawResponse();
        }

        /**
         * The {@code decline_invitation} operations.
         *
         * @return the operations
         */
        public DeclineInvitationAsync.WithRawResponse declineInvitation() {
            return declineInvitation.withRawResponse();
        }

        /**
         * The {@code deferred_inference} operations.
         *
         * @return the operations
         */
        public DeferredInferenceAsync.WithRawResponse deferredInference() {
            return deferredInference.withRawResponse();
        }

        /**
         * The {@code dev_workstations} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAsync.WithRawResponse devWorkstations() {
            return devWorkstations.withRawResponse();
        }

        /**
         * The {@code dev_workstations_agent_chat} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatAsync.WithRawResponse devWorkstationsAgentChat() {
            return devWorkstationsAgentChat.withRawResponse();
        }

        /**
         * The {@code dev_workstations_ai} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAiAsync.WithRawResponse devWorkstationsAi() {
            return devWorkstationsAi.withRawResponse();
        }

        /**
         * The {@code dev_workstations_audit} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAuditAsync.WithRawResponse devWorkstationsAudit() {
            return devWorkstationsAudit.withRawResponse();
        }

        /**
         * The {@code dev_workstations_egress_flows} operations.
         *
         * @return the operations
         */
        public DevWorkstationsEgressFlowsAsync.WithRawResponse devWorkstationsEgressFlows() {
            return devWorkstationsEgressFlows.withRawResponse();
        }

        /**
         * The {@code dev_workstations_files} operations.
         *
         * @return the operations
         */
        public DevWorkstationsFilesAsync.WithRawResponse devWorkstationsFiles() {
            return devWorkstationsFiles.withRawResponse();
        }

        /**
         * The {@code dev_workstations_forgejo} operations.
         *
         * @return the operations
         */
        public DevWorkstationsForgejoAsync.WithRawResponse devWorkstationsForgejo() {
            return devWorkstationsForgejo.withRawResponse();
        }

        /**
         * The {@code dev_workstations_git_ops} operations.
         *
         * @return the operations
         */
        public DevWorkstationsGitOpsAsync.WithRawResponse devWorkstationsGitOps() {
            return devWorkstationsGitOps.withRawResponse();
        }

        /**
         * The {@code dev_workstations_metrics} operations.
         *
         * @return the operations
         */
        public DevWorkstationsMetricsAsync.WithRawResponse devWorkstationsMetrics() {
            return devWorkstationsMetrics.withRawResponse();
        }

        /**
         * The {@code dev_workstations_preview_ports} operations.
         *
         * @return the operations
         */
        public DevWorkstationsPreviewPortsAsync.WithRawResponse devWorkstationsPreviewPorts() {
            return devWorkstationsPreviewPorts.withRawResponse();
        }

        /**
         * The {@code dev_workstations_preview_proxy} operations.
         *
         * @return the operations
         */
        public DevWorkstationsPreviewProxyAsync.WithRawResponse devWorkstationsPreviewProxy() {
            return devWorkstationsPreviewProxy.withRawResponse();
        }

        /**
         * The {@code dev_workstations_repositories} operations.
         *
         * @return the operations
         */
        public DevWorkstationsRepositoriesAsync.WithRawResponse devWorkstationsRepositories() {
            return devWorkstationsRepositories.withRawResponse();
        }

        /**
         * The {@code dev_workstations_scm} operations.
         *
         * @return the operations
         */
        public DevWorkstationsScmAsync.WithRawResponse devWorkstationsScm() {
            return devWorkstationsScm.withRawResponse();
        }

        /**
         * The {@code dev_workstations_scm_credential} operations.
         *
         * @return the operations
         */
        public DevWorkstationsScmCredentialAsync.WithRawResponse devWorkstationsScmCredential() {
            return devWorkstationsScmCredential.withRawResponse();
        }

        /**
         * The {@code dev_workstations_skill_registries} operations.
         *
         * @return the operations
         */
        public DevWorkstationsSkillRegistriesAsync.WithRawResponse
                devWorkstationsSkillRegistries() {
            return devWorkstationsSkillRegistries.withRawResponse();
        }

        /**
         * The {@code domain_verifications} operations.
         *
         * @return the operations
         */
        public DomainVerificationsAsync.WithRawResponse domainVerifications() {
            return domainVerifications.withRawResponse();
        }

        /**
         * The {@code egress} operations.
         *
         * @return the operations
         */
        public EgressAsync.WithRawResponse egress() {
            return egress.withRawResponse();
        }

        /**
         * The {@code faker_create_schema} operations.
         *
         * @return the operations
         */
        public FakerCreateSchemaAsync.WithRawResponse fakerCreateSchema() {
            return fakerCreateSchema.withRawResponse();
        }

        /**
         * The {@code faker_create_table} operations.
         *
         * @return the operations
         */
        public FakerCreateTableAsync.WithRawResponse fakerCreateTable() {
            return fakerCreateTable.withRawResponse();
        }

        /**
         * The {@code faker_create_table_structured} operations.
         *
         * @return the operations
         */
        public FakerCreateTableStructuredAsync.WithRawResponse fakerCreateTableStructured() {
            return fakerCreateTableStructured.withRawResponse();
        }

        /**
         * The {@code faker_delete_schema} operations.
         *
         * @return the operations
         */
        public FakerDeleteSchemaAsync.WithRawResponse fakerDeleteSchema() {
            return fakerDeleteSchema.withRawResponse();
        }

        /**
         * The {@code faker_delete_schema_preview} operations.
         *
         * @return the operations
         */
        public FakerDeleteSchemaPreviewAsync.WithRawResponse fakerDeleteSchemaPreview() {
            return fakerDeleteSchemaPreview.withRawResponse();
        }

        /**
         * The {@code faker_delete_table} operations.
         *
         * @return the operations
         */
        public FakerDeleteTableAsync.WithRawResponse fakerDeleteTable() {
            return fakerDeleteTable.withRawResponse();
        }

        /**
         * The {@code faker_delete_table_preview} operations.
         *
         * @return the operations
         */
        public FakerDeleteTablePreviewAsync.WithRawResponse fakerDeleteTablePreview() {
            return fakerDeleteTablePreview.withRawResponse();
        }

        /**
         * The {@code faker_get_field_types} operations.
         *
         * @return the operations
         */
        public FakerGetFieldTypesAsync.WithRawResponse fakerGetFieldTypes() {
            return fakerGetFieldTypes.withRawResponse();
        }

        /**
         * The {@code faker_get_schemas} operations.
         *
         * @return the operations
         */
        public FakerGetSchemasAsync.WithRawResponse fakerGetSchemas() {
            return fakerGetSchemas.withRawResponse();
        }

        /**
         * The {@code faker_get_table} operations.
         *
         * @return the operations
         */
        public FakerGetTableAsync.WithRawResponse fakerGetTable() {
            return fakerGetTable.withRawResponse();
        }

        /**
         * The {@code faker_get_tables} operations.
         *
         * @return the operations
         */
        public FakerGetTablesAsync.WithRawResponse fakerGetTables() {
            return fakerGetTables.withRawResponse();
        }

        /**
         * The {@code faker_update_table} operations.
         *
         * @return the operations
         */
        public FakerUpdateTableAsync.WithRawResponse fakerUpdateTable() {
            return fakerUpdateTable.withRawResponse();
        }

        /**
         * The {@code flink_artifacts} operations.
         *
         * @return the operations
         */
        public FlinkArtifactsAsync.WithRawResponse flinkArtifacts() {
            return flinkArtifacts.withRawResponse();
        }

        /**
         * The {@code flink_deployments} operations.
         *
         * @return the operations
         */
        public FlinkDeploymentsAsync.WithRawResponse flinkDeployments() {
            return flinkDeployments.withRawResponse();
        }

        /**
         * The {@code flink_jobs} operations.
         *
         * @return the operations
         */
        public FlinkJobsAsync.WithRawResponse flinkJobs() {
            return flinkJobs.withRawResponse();
        }

        /**
         * The {@code flink_savepoints} operations.
         *
         * @return the operations
         */
        public FlinkSavepointsAsync.WithRawResponse flinkSavepoints() {
            return flinkSavepoints.withRawResponse();
        }

        /**
         * The {@code flink_sql} operations.
         *
         * @return the operations
         */
        public FlinkSqlAsync.WithRawResponse flinkSql() {
            return flinkSql.withRawResponse();
        }

        /**
         * The {@code forgejo_runners} operations.
         *
         * @return the operations
         */
        public ForgejoRunnersAsync.WithRawResponse forgejoRunners() {
            return forgejoRunners.withRawResponse();
        }

        /**
         * The {@code get_data_container} operations.
         *
         * @return the operations
         */
        public GetDataContainerAsync.WithRawResponse getDataContainer() {
            return getDataContainer.withRawResponse();
        }

        /**
         * The {@code get_invitation_access} operations.
         *
         * @return the operations
         */
        public GetInvitationAccessAsync.WithRawResponse getInvitationAccess() {
            return getInvitationAccess.withRawResponse();
        }

        /**
         * The {@code get_invitation_preview} operations.
         *
         * @return the operations
         */
        public GetInvitationPreviewAsync.WithRawResponse getInvitationPreview() {
            return getInvitationPreview.withRawResponse();
        }

        /**
         * The {@code get_signup_page_copy} operations.
         *
         * @return the operations
         */
        public GetSignupPageCopyAsync.WithRawResponse getSignupPageCopy() {
            return getSignupPageCopy.withRawResponse();
        }

        /**
         * The {@code get_signup_page_settings} operations.
         *
         * @return the operations
         */
        public GetSignupPageSettingsAsync.WithRawResponse getSignupPageSettings() {
            return getSignupPageSettings.withRawResponse();
        }

        /**
         * The {@code git_hub_runners} operations.
         *
         * @return the operations
         */
        public GitHubRunnersAsync.WithRawResponse gitHubRunners() {
            return gitHubRunners.withRawResponse();
        }

        /**
         * The {@code handlers} operations.
         *
         * @return the operations
         */
        public HandlersAsync.WithRawResponse handlers() {
            return handlers.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public HarborsAsync.WithRawResponse harbors() {
            return harbors.withRawResponse();
        }

        /**
         * The {@code helm_conversion} operations.
         *
         * @return the operations
         */
        public HelmConversionAsync.WithRawResponse helmConversion() {
            return helmConversion.withRawResponse();
        }

        /**
         * The {@code hf_key_value_caches} operations.
         *
         * @return the operations
         */
        public HfKeyValueCachesAsync.WithRawResponse hfKeyValueCaches() {
            return hfKeyValueCaches.withRawResponse();
        }

        /**
         * The {@code hf_rabbit_mqs} operations.
         *
         * @return the operations
         */
        public HfRabbitMqsAsync.WithRawResponse hfRabbitMqs() {
            return hfRabbitMqs.withRawResponse();
        }

        /**
         * The {@code iceberg_create_iceberg_data_container} operations.
         *
         * @return the operations
         */
        public IcebergCreateIcebergDataContainerAsync.WithRawResponse
                icebergCreateIcebergDataContainer() {
            return icebergCreateIcebergDataContainer.withRawResponse();
        }

        /**
         * The {@code iceberg_create_schema} operations.
         *
         * @return the operations
         */
        public IcebergCreateSchemaAsync.WithRawResponse icebergCreateSchema() {
            return icebergCreateSchema.withRawResponse();
        }

        /**
         * The {@code iceberg_create_table} operations.
         *
         * @return the operations
         */
        public IcebergCreateTableAsync.WithRawResponse icebergCreateTable() {
            return icebergCreateTable.withRawResponse();
        }

        /**
         * The {@code iceberg_delete_schema} operations.
         *
         * @return the operations
         */
        public IcebergDeleteSchemaAsync.WithRawResponse icebergDeleteSchema() {
            return icebergDeleteSchema.withRawResponse();
        }

        /**
         * The {@code iceberg_delete_table} operations.
         *
         * @return the operations
         */
        public IcebergDeleteTableAsync.WithRawResponse icebergDeleteTable() {
            return icebergDeleteTable.withRawResponse();
        }

        /**
         * The {@code iceberg_get_iceberg_data_container} operations.
         *
         * @return the operations
         */
        public IcebergGetIcebergDataContainerAsync.WithRawResponse
                icebergGetIcebergDataContainer() {
            return icebergGetIcebergDataContainer.withRawResponse();
        }

        /**
         * The {@code iceberg_get_schemas} operations.
         *
         * @return the operations
         */
        public IcebergGetSchemasAsync.WithRawResponse icebergGetSchemas() {
            return icebergGetSchemas.withRawResponse();
        }

        /**
         * The {@code iceberg_get_table_columns} operations.
         *
         * @return the operations
         */
        public IcebergGetTableColumnsAsync.WithRawResponse icebergGetTableColumns() {
            return icebergGetTableColumns.withRawResponse();
        }

        /**
         * The {@code iceberg_get_tables} operations.
         *
         * @return the operations
         */
        public IcebergGetTablesAsync.WithRawResponse icebergGetTables() {
            return icebergGetTables.withRawResponse();
        }

        /**
         * The {@code iceberg_health} operations.
         *
         * @return the operations
         */
        public IcebergHealthAsync.WithRawResponse icebergHealth() {
            return icebergHealth.withRawResponse();
        }

        /**
         * The {@code iceberg_optimize} operations.
         *
         * @return the operations
         */
        public IcebergOptimizeAsync.WithRawResponse icebergOptimize() {
            return icebergOptimize.withRawResponse();
        }

        /**
         * The {@code identity_providers} operations.
         *
         * @return the operations
         */
        public IdentityProvidersAsync.WithRawResponse identityProviders() {
            return identityProviders.withRawResponse();
        }

        /**
         * The {@code image_trust} operations.
         *
         * @return the operations
         */
        public ImageTrustAsync.WithRawResponse imageTrust() {
            return imageTrust.withRawResponse();
        }

        /**
         * The {@code inventory} operations.
         *
         * @return the operations
         */
        public InventoryAsync.WithRawResponse inventory() {
            return inventory.withRawResponse();
        }

        /**
         * The {@code kafka_accesses} operations.
         *
         * @return the operations
         */
        public KafkaAccessesAsync.WithRawResponse kafkaAccesses() {
            return kafkaAccesses.withRawResponse();
        }

        /**
         * The {@code kafka_clients} operations.
         *
         * @return the operations
         */
        public KafkaClientsAsync.WithRawResponse kafkaClients() {
            return kafkaClients.withRawResponse();
        }

        /**
         * The {@code kafka_consumer_groups} operations.
         *
         * @return the operations
         */
        public KafkaConsumerGroupsAsync.WithRawResponse kafkaConsumerGroups() {
            return kafkaConsumerGroups.withRawResponse();
        }

        /**
         * The {@code kafka_messages} operations.
         *
         * @return the operations
         */
        public KafkaMessagesAsync.WithRawResponse kafkaMessages() {
            return kafkaMessages.withRawResponse();
        }

        /**
         * The {@code kafka_replication} operations.
         *
         * @return the operations
         */
        public KafkaReplicationAsync.WithRawResponse kafkaReplication() {
            return kafkaReplication.withRawResponse();
        }

        /**
         * The {@code kafka_schemas} operations.
         *
         * @return the operations
         */
        public KafkaSchemasAsync.WithRawResponse kafkaSchemas() {
            return kafkaSchemas.withRawResponse();
        }

        /**
         * The {@code kafka_services} operations.
         *
         * @return the operations
         */
        public KafkaServicesAsync.WithRawResponse kafkaServices() {
            return kafkaServices.withRawResponse();
        }

        /**
         * The {@code kafka_topics} operations.
         *
         * @return the operations
         */
        public KafkaTopicsAsync.WithRawResponse kafkaTopics() {
            return kafkaTopics.withRawResponse();
        }

        /**
         * The {@code list_identity_providers} operations.
         *
         * @return the operations
         */
        public ListIdentityProvidersAsync.WithRawResponse listIdentityProviders() {
            return listIdentityProviders.withRawResponse();
        }

        /**
         * The {@code list_invitations} operations.
         *
         * @return the operations
         */
        public ListInvitationsAsync.WithRawResponse listInvitations() {
            return listInvitations.withRawResponse();
        }

        /**
         * The {@code llm_credits} operations.
         *
         * @return the operations
         */
        public LlmCreditsAsync.WithRawResponse llmCredits() {
            return llmCredits.withRawResponse();
        }

        /**
         * The {@code llm_token_budgets} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgetsAsync.WithRawResponse llmTokenBudgets() {
            return llmTokenBudgets.withRawResponse();
        }

        /**
         * The {@code log_investigations} operations.
         *
         * @return the operations
         */
        public LogInvestigationsAsync.WithRawResponse logInvestigations() {
            return logInvestigations.withRawResponse();
        }

        /**
         * The {@code managed_postgre_sq_ls} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsAsync.WithRawResponse managedPostgreSqLs() {
            return managedPostgreSqLs.withRawResponse();
        }

        /**
         * The {@code managed_postgre_sql_users} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqlUsersAsync.WithRawResponse managedPostgreSqlUsers() {
            return managedPostgreSqlUsers.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_backups} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlBackupsAsync.WithRawResponse managedPostgresqlBackups() {
            return managedPostgresqlBackups.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_identity_login} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlIdentityLoginAsync.WithRawResponse
                managedPostgresqlIdentityLogin() {
            return managedPostgresqlIdentityLogin.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_imports} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlImportsAsync.WithRawResponse managedPostgresqlImports() {
            return managedPostgresqlImports.withRawResponse();
        }

        /**
         * The {@code manifests} operations.
         *
         * @return the operations
         */
        public ManifestsAsync.WithRawResponse manifests() {
            return manifests.withRawResponse();
        }

        /**
         * The {@code model_catalog} operations.
         *
         * @return the operations
         */
        public ModelCatalogAsync.WithRawResponse modelCatalog() {
            return modelCatalog.withRawResponse();
        }

        /**
         * The {@code model_serving} operations.
         *
         * @return the operations
         */
        public ModelServingAsync.WithRawResponse modelServing() {
            return modelServing.withRawResponse();
        }

        /**
         * The {@code monitoring} operations.
         *
         * @return the operations
         */
        public MonitoringAsync.WithRawResponse monitoring() {
            return monitoring.withRawResponse();
        }

        /**
         * The {@code network_map} operations.
         *
         * @return the operations
         */
        public NetworkMapAsync.WithRawResponse networkMap() {
            return networkMap.withRawResponse();
        }

        /**
         * The {@code nextflow} operations.
         *
         * @return the operations
         */
        public NextflowAsync.WithRawResponse nextflow() {
            return nextflow.withRawResponse();
        }

        /**
         * The {@code ontology} operations.
         *
         * @return the operations
         */
        public OntologyAsync.WithRawResponse ontology() {
            return ontology.withRawResponse();
        }

        /**
         * The {@code open_data} operations.
         *
         * @return the operations
         */
        public OpenDataAsync.WithRawResponse openData() {
            return openData.withRawResponse();
        }

        /**
         * The {@code org_storage} operations.
         *
         * @return the operations
         */
        public OrgStorageAsync.WithRawResponse orgStorage() {
            return orgStorage.withRawResponse();
        }

        /**
         * The {@code organization_features} operations.
         *
         * @return the operations
         */
        public OrganizationFeaturesAsync.WithRawResponse organizationFeatures() {
            return organizationFeatures.withRawResponse();
        }

        /**
         * The {@code organizations} operations.
         *
         * @return the operations
         */
        public OrganizationsAsync.WithRawResponse organizations() {
            return organizations.withRawResponse();
        }

        /**
         * The {@code orgs} operations.
         *
         * @return the operations
         */
        public OrgsAsync.WithRawResponse orgs() {
            return orgs.withRawResponse();
        }

        /**
         * The {@code petite_requete} operations.
         *
         * @return the operations
         */
        public PetiteRequeteAsync.WithRawResponse petiteRequete() {
            return petiteRequete.withRawResponse();
        }

        /**
         * The {@code pipelines} operations.
         *
         * @return the operations
         */
        public PipelinesAsync.WithRawResponse pipelines() {
            return pipelines.withRawResponse();
        }

        /**
         * The {@code placement_groups} operations.
         *
         * @return the operations
         */
        public PlacementGroupsAsync.WithRawResponse placementGroups() {
            return placementGroups.withRawResponse();
        }

        /**
         * The {@code postgresql_create_postgresql_data_container} operations.
         *
         * @return the operations
         */
        public PostgresqlCreatePostgresqlDataContainerAsync.WithRawResponse
                postgresqlCreatePostgresqlDataContainer() {
            return postgresqlCreatePostgresqlDataContainer.withRawResponse();
        }

        /**
         * The {@code postgresql_get_postgresql_data_container} operations.
         *
         * @return the operations
         */
        public PostgresqlGetPostgresqlDataContainerAsync.WithRawResponse
                postgresqlGetPostgresqlDataContainer() {
            return postgresqlGetPostgresqlDataContainer.withRawResponse();
        }

        /**
         * The {@code quotas} operations.
         *
         * @return the operations
         */
        public QuotasAsync.WithRawResponse quotas() {
            return quotas.withRawResponse();
        }

        /**
         * The {@code red_team} operations.
         *
         * @return the operations
         */
        public RedTeamAsync.WithRawResponse redTeam() {
            return redTeam.withRawResponse();
        }

        /**
         * The {@code redeem_invitation} operations.
         *
         * @return the operations
         */
        public RedeemInvitationAsync.WithRawResponse redeemInvitation() {
            return redeemInvitation.withRawResponse();
        }

        /**
         * The {@code register_invitation} operations.
         *
         * @return the operations
         */
        public RegisterInvitationAsync.WithRawResponse registerInvitation() {
            return registerInvitation.withRawResponse();
        }

        /**
         * The {@code registries} operations.
         *
         * @return the operations
         */
        public RegistriesAsync.WithRawResponse registries() {
            return registries.withRawResponse();
        }

        /**
         * The {@code registry_projects} operations.
         *
         * @return the operations
         */
        public RegistryProjectsAsync.WithRawResponse registryProjects() {
            return registryProjects.withRawResponse();
        }

        /**
         * The {@code registry_views} operations.
         *
         * @return the operations
         */
        public RegistryViewsAsync.WithRawResponse registryViews() {
            return registryViews.withRawResponse();
        }

        /**
         * The {@code resend_invitation} operations.
         *
         * @return the operations
         */
        public ResendInvitationAsync.WithRawResponse resendInvitation() {
            return resendInvitation.withRawResponse();
        }

        /**
         * The {@code revoke_invitation} operations.
         *
         * @return the operations
         */
        public RevokeInvitationAsync.WithRawResponse revokeInvitation() {
            return revokeInvitation.withRawResponse();
        }

        /**
         * The {@code s3_long_lived_keys} operations.
         *
         * @return the operations
         */
        public S3LongLivedKeysAsync.WithRawResponse s3LongLivedKeys() {
            return s3LongLivedKeys.withRawResponse();
        }

        /**
         * The {@code s3_sessions} operations.
         *
         * @return the operations
         */
        public S3SessionsAsync.WithRawResponse s3Sessions() {
            return s3Sessions.withRawResponse();
        }

        /**
         * The {@code sapience_resources} operations.
         *
         * @return the operations
         */
        public SapienceResourcesAsync.WithRawResponse sapienceResources() {
            return sapienceResources.withRawResponse();
        }

        /**
         * The {@code secrets} operations.
         *
         * @return the operations
         */
        public SecretsAsync.WithRawResponse secrets() {
            return secrets.withRawResponse();
        }

        /**
         * The {@code security} operations.
         *
         * @return the operations
         */
        public SecurityAsync.WithRawResponse security() {
            return security.withRawResponse();
        }

        /**
         * The {@code security_policies} operations.
         *
         * @return the operations
         */
        public SecurityPoliciesAsync.WithRawResponse securityPolicies() {
            return securityPolicies.withRawResponse();
        }

        /**
         * The {@code service_accounts} operations.
         *
         * @return the operations
         */
        public ServiceAccountsAsync.WithRawResponse serviceAccounts() {
            return serviceAccounts.withRawResponse();
        }

        /**
         * The {@code service_links} operations.
         *
         * @return the operations
         */
        public ServiceLinksAsync.WithRawResponse serviceLinks() {
            return serviceLinks.withRawResponse();
        }

        /**
         * The {@code sftp} operations.
         *
         * @return the operations
         */
        public SftpAsync.WithRawResponse sftp() {
            return sftp.withRawResponse();
        }

        /**
         * The {@code shared_models} operations.
         *
         * @return the operations
         */
        public SharedModelsAsync.WithRawResponse sharedModels() {
            return sharedModels.withRawResponse();
        }

        /**
         * The {@code stream_connectors} operations.
         *
         * @return the operations
         */
        public StreamConnectorsAsync.WithRawResponse streamConnectors() {
            return streamConnectors.withRawResponse();
        }

        /**
         * The {@code super_catalog_exposure_handlers} operations.
         *
         * @return the operations
         */
        public SuperCatalogExposureHandlersAsync.WithRawResponse superCatalogExposureHandlers() {
            return superCatalogExposureHandlers.withRawResponse();
        }

        /**
         * The {@code super_catalog_handlers} operations.
         *
         * @return the operations
         */
        public SuperCatalogHandlersAsync.WithRawResponse superCatalogHandlers() {
            return superCatalogHandlers.withRawResponse();
        }

        /**
         * The {@code super_data_access_handlers} operations.
         *
         * @return the operations
         */
        public SuperDataAccessHandlersAsync.WithRawResponse superDataAccessHandlers() {
            return superDataAccessHandlers.withRawResponse();
        }

        /**
         * The {@code super_internet_exposure_handlers} operations.
         *
         * @return the operations
         */
        public SuperInternetExposureHandlersAsync.WithRawResponse superInternetExposureHandlers() {
            return superInternetExposureHandlers.withRawResponse();
        }

        /**
         * The {@code super_organizations_list_users} operations.
         *
         * @return the operations
         */
        public SuperOrganizationsListUsersAsync.WithRawResponse superOrganizationsListUsers() {
            return superOrganizationsListUsers.withRawResponse();
        }

        /**
         * The {@code super_resource_groups_handlers} operations.
         *
         * @return the operations
         */
        public SuperResourceGroupsHandlersAsync.WithRawResponse superResourceGroupsHandlers() {
            return superResourceGroupsHandlers.withRawResponse();
        }

        /**
         * The {@code super_search_handlers} operations.
         *
         * @return the operations
         */
        public SuperSearchHandlersAsync.WithRawResponse superSearchHandlers() {
            return superSearchHandlers.withRawResponse();
        }

        /**
         * The {@code support} operations.
         *
         * @return the operations
         */
        public SupportAsync.WithRawResponse support() {
            return support.withRawResponse();
        }

        /**
         * The {@code table_classifications} operations.
         *
         * @return the operations
         */
        public TableClassificationsAsync.WithRawResponse tableClassifications() {
            return tableClassifications.withRawResponse();
        }

        /**
         * The {@code tags} operations.
         *
         * @return the operations
         */
        public TagsAsync.WithRawResponse tags() {
            return tags.withRawResponse();
        }

        /**
         * The {@code terraform_registry} operations.
         *
         * @return the operations
         */
        public TerraformRegistryAsync.WithRawResponse terraformRegistry() {
            return terraformRegistry.withRawResponse();
        }

        /**
         * The {@code token_usage} operations.
         *
         * @return the operations
         */
        public TokenUsageAsync.WithRawResponse tokenUsage() {
            return tokenUsage.withRawResponse();
        }

        /**
         * The {@code tool_servers} operations.
         *
         * @return the operations
         */
        public ToolServersAsync.WithRawResponse toolServers() {
            return toolServers.withRawResponse();
        }

        /**
         * The {@code trino_connectors} operations.
         *
         * @return the operations
         */
        public TrinoConnectorsAsync.WithRawResponse trinoConnectors() {
            return trinoConnectors.withRawResponse();
        }

        /**
         * The {@code unified_catalog} operations.
         *
         * @return the operations
         */
        public UnifiedCatalogAsync.WithRawResponse unifiedCatalog() {
            return unifiedCatalog.withRawResponse();
        }

        /**
         * The {@code update_invitation_access} operations.
         *
         * @return the operations
         */
        public UpdateInvitationAccessAsync.WithRawResponse updateInvitationAccess() {
            return updateInvitationAccess.withRawResponse();
        }

        /**
         * The {@code user_attributes} operations.
         *
         * @return the operations
         */
        public UserAttributesAsync.WithRawResponse userAttributes() {
            return userAttributes.withRawResponse();
        }

        /**
         * The {@code user_pools} operations.
         *
         * @return the operations
         */
        public UserPoolsAsync.WithRawResponse userPools() {
            return userPools.withRawResponse();
        }

        /**
         * The {@code verify_signup_request} operations.
         *
         * @return the operations
         */
        public VerifySignupRequestAsync.WithRawResponse verifySignupRequest() {
            return verifySignupRequest.withRawResponse();
        }

        /**
         * The {@code virtual_desktops} operations.
         *
         * @return the operations
         */
        public VirtualDesktopsAsync.WithRawResponse virtualDesktops() {
            return virtualDesktops.withRawResponse();
        }

        /**
         * The {@code virtual_machine_users} operations.
         *
         * @return the operations
         */
        public VirtualMachineUsersAsync.WithRawResponse virtualMachineUsers() {
            return virtualMachineUsers.withRawResponse();
        }

        /**
         * The {@code virtual_machines} operations.
         *
         * @return the operations
         */
        public VirtualMachinesAsync.WithRawResponse virtualMachines() {
            return virtualMachines.withRawResponse();
        }

        /**
         * The {@code volume_backends} operations.
         *
         * @return the operations
         */
        public VolumeBackendsAsync.WithRawResponse volumeBackends() {
            return volumeBackends.withRawResponse();
        }

        /**
         * The {@code volume_backups} operations.
         *
         * @return the operations
         */
        public VolumeBackupsAsync.WithRawResponse volumeBackups() {
            return volumeBackups.withRawResponse();
        }

        /**
         * The {@code volumes} operations.
         *
         * @return the operations
         */
        public VolumesAsync.WithRawResponse volumes() {
            return volumes.withRawResponse();
        }

        /**
         * The {@code workload_security} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityAsync.WithRawResponse workloadSecurity() {
            return workloadSecurity.withRawResponse();
        }

        /**
         * The {@code workstation_templates} operations.
         *
         * @return the operations
         */
        public WorkstationTemplatesAsync.WithRawResponse workstationTemplates() {
            return workstationTemplates.withRawResponse();
        }

        /**
         * The {@code yggdrasil} operations.
         *
         * @return the operations
         */
        public YggdrasilAsync.WithRawResponse yggdrasil() {
            return yggdrasil.withRawResponse();
        }
    }
}
