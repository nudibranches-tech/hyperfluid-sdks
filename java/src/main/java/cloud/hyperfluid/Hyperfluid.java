// this file is @generated
package cloud.hyperfluid;

import cloud.hyperfluid.api.AcceptInvitation;
import cloud.hyperfluid.api.AccessRequests;
import cloud.hyperfluid.api.Account;
import cloud.hyperfluid.api.AgentVerdicts;
import cloud.hyperfluid.api.AiAgents;
import cloud.hyperfluid.api.AirflowConnections;
import cloud.hyperfluid.api.Airflows;
import cloud.hyperfluid.api.AlertRuleTemplates;
import cloud.hyperfluid.api.AlertRules;
import cloud.hyperfluid.api.AlertingMatrixBots;
import cloud.hyperfluid.api.AlertingSettings;
import cloud.hyperfluid.api.ApiKeys;
import cloud.hyperfluid.api.AppInstances;
import cloud.hyperfluid.api.AppTemplates;
import cloud.hyperfluid.api.ArgoCd;
import cloud.hyperfluid.api.Atlas;
import cloud.hyperfluid.api.AuditLogs;
import cloud.hyperfluid.api.Authorization;
import cloud.hyperfluid.api.BackupTargets;
import cloud.hyperfluid.api.Bifrost;
import cloud.hyperfluid.api.Buckets;
import cloud.hyperfluid.api.Changelogs;
import cloud.hyperfluid.api.CheckNameAvailability;
import cloud.hyperfluid.api.CiRunners;
import cloud.hyperfluid.api.Cli;
import cloud.hyperfluid.api.Code;
import cloud.hyperfluid.api.ComputeDocks;
import cloud.hyperfluid.api.ConsoleConfig;
import cloud.hyperfluid.api.ContainerApps;
import cloud.hyperfluid.api.ContainerAppsGitSource;
import cloud.hyperfluid.api.Converters;
import cloud.hyperfluid.api.CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;
import cloud.hyperfluid.api.CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;
import cloud.hyperfluid.api.CreateInvitation;
import cloud.hyperfluid.api.CreateInvitationLink;
import cloud.hyperfluid.api.CreateSignupRequest;
import cloud.hyperfluid.api.Dashboards;
import cloud.hyperfluid.api.DataDocks;
import cloud.hyperfluid.api.Decisions;
import cloud.hyperfluid.api.DeclineInvitation;
import cloud.hyperfluid.api.DeferredInference;
import cloud.hyperfluid.api.DevWorkstations;
import cloud.hyperfluid.api.DevWorkstationsAgentChat;
import cloud.hyperfluid.api.DevWorkstationsAi;
import cloud.hyperfluid.api.DevWorkstationsAudit;
import cloud.hyperfluid.api.DevWorkstationsEgressFlows;
import cloud.hyperfluid.api.DevWorkstationsFiles;
import cloud.hyperfluid.api.DevWorkstationsForgejo;
import cloud.hyperfluid.api.DevWorkstationsGitOps;
import cloud.hyperfluid.api.DevWorkstationsMetrics;
import cloud.hyperfluid.api.DevWorkstationsPreviewPorts;
import cloud.hyperfluid.api.DevWorkstationsPreviewProxy;
import cloud.hyperfluid.api.DevWorkstationsRepositories;
import cloud.hyperfluid.api.DevWorkstationsScm;
import cloud.hyperfluid.api.DevWorkstationsScmCredential;
import cloud.hyperfluid.api.DevWorkstationsSkillRegistries;
import cloud.hyperfluid.api.DomainVerifications;
import cloud.hyperfluid.api.Egress;
import cloud.hyperfluid.api.FakerCreateSchema;
import cloud.hyperfluid.api.FakerCreateTable;
import cloud.hyperfluid.api.FakerCreateTableStructured;
import cloud.hyperfluid.api.FakerDeleteSchema;
import cloud.hyperfluid.api.FakerDeleteSchemaPreview;
import cloud.hyperfluid.api.FakerDeleteTable;
import cloud.hyperfluid.api.FakerDeleteTablePreview;
import cloud.hyperfluid.api.FakerGetFieldTypes;
import cloud.hyperfluid.api.FakerGetSchemas;
import cloud.hyperfluid.api.FakerGetTable;
import cloud.hyperfluid.api.FakerGetTables;
import cloud.hyperfluid.api.FakerUpdateTable;
import cloud.hyperfluid.api.FlinkArtifacts;
import cloud.hyperfluid.api.FlinkDeployments;
import cloud.hyperfluid.api.FlinkJobs;
import cloud.hyperfluid.api.FlinkSavepoints;
import cloud.hyperfluid.api.FlinkSql;
import cloud.hyperfluid.api.ForgejoRunners;
import cloud.hyperfluid.api.GetDataContainer;
import cloud.hyperfluid.api.GetInvitationAccess;
import cloud.hyperfluid.api.GetInvitationPreview;
import cloud.hyperfluid.api.GetSignupPageCopy;
import cloud.hyperfluid.api.GetSignupPageSettings;
import cloud.hyperfluid.api.GitHubRunners;
import cloud.hyperfluid.api.Handlers;
import cloud.hyperfluid.api.Harbors;
import cloud.hyperfluid.api.HelmConversion;
import cloud.hyperfluid.api.HfKeyValueCaches;
import cloud.hyperfluid.api.HfRabbitMqs;
import cloud.hyperfluid.api.IcebergCreateIcebergDataContainer;
import cloud.hyperfluid.api.IcebergCreateSchema;
import cloud.hyperfluid.api.IcebergCreateTable;
import cloud.hyperfluid.api.IcebergDeleteSchema;
import cloud.hyperfluid.api.IcebergDeleteTable;
import cloud.hyperfluid.api.IcebergGetIcebergDataContainer;
import cloud.hyperfluid.api.IcebergGetSchemas;
import cloud.hyperfluid.api.IcebergGetTableColumns;
import cloud.hyperfluid.api.IcebergGetTables;
import cloud.hyperfluid.api.IcebergHealth;
import cloud.hyperfluid.api.IcebergOptimize;
import cloud.hyperfluid.api.IdentityProviders;
import cloud.hyperfluid.api.ImageTrust;
import cloud.hyperfluid.api.Inventory;
import cloud.hyperfluid.api.KafkaAccesses;
import cloud.hyperfluid.api.KafkaClients;
import cloud.hyperfluid.api.KafkaConsumerGroups;
import cloud.hyperfluid.api.KafkaMessages;
import cloud.hyperfluid.api.KafkaReplication;
import cloud.hyperfluid.api.KafkaSchemas;
import cloud.hyperfluid.api.KafkaServices;
import cloud.hyperfluid.api.KafkaTopics;
import cloud.hyperfluid.api.ListIdentityProviders;
import cloud.hyperfluid.api.ListInvitations;
import cloud.hyperfluid.api.LlmCredits;
import cloud.hyperfluid.api.LlmTokenBudgets;
import cloud.hyperfluid.api.LogInvestigations;
import cloud.hyperfluid.api.ManagedPostgreSqLs;
import cloud.hyperfluid.api.ManagedPostgreSqlUsers;
import cloud.hyperfluid.api.ManagedPostgresqlBackups;
import cloud.hyperfluid.api.ManagedPostgresqlIdentityLogin;
import cloud.hyperfluid.api.ManagedPostgresqlImports;
import cloud.hyperfluid.api.Manifests;
import cloud.hyperfluid.api.ModelCatalog;
import cloud.hyperfluid.api.ModelServing;
import cloud.hyperfluid.api.Monitoring;
import cloud.hyperfluid.api.NetworkMap;
import cloud.hyperfluid.api.Nextflow;
import cloud.hyperfluid.api.Ontology;
import cloud.hyperfluid.api.OpenData;
import cloud.hyperfluid.api.OrgStorage;
import cloud.hyperfluid.api.OrganizationFeatures;
import cloud.hyperfluid.api.Organizations;
import cloud.hyperfluid.api.Orgs;
import cloud.hyperfluid.api.PetiteRequete;
import cloud.hyperfluid.api.Pipelines;
import cloud.hyperfluid.api.PlacementGroups;
import cloud.hyperfluid.api.PostgresqlCreatePostgresqlDataContainer;
import cloud.hyperfluid.api.PostgresqlGetPostgresqlDataContainer;
import cloud.hyperfluid.api.Quotas;
import cloud.hyperfluid.api.RedTeam;
import cloud.hyperfluid.api.RedeemInvitation;
import cloud.hyperfluid.api.RegisterInvitation;
import cloud.hyperfluid.api.Registries;
import cloud.hyperfluid.api.RegistryProjects;
import cloud.hyperfluid.api.RegistryViews;
import cloud.hyperfluid.api.ResendInvitation;
import cloud.hyperfluid.api.RevokeInvitation;
import cloud.hyperfluid.api.S3LongLivedKeys;
import cloud.hyperfluid.api.S3Sessions;
import cloud.hyperfluid.api.SapienceResources;
import cloud.hyperfluid.api.Secrets;
import cloud.hyperfluid.api.Security;
import cloud.hyperfluid.api.SecurityPolicies;
import cloud.hyperfluid.api.ServiceAccounts;
import cloud.hyperfluid.api.ServiceLinks;
import cloud.hyperfluid.api.Sftp;
import cloud.hyperfluid.api.SharedModels;
import cloud.hyperfluid.api.StreamConnectors;
import cloud.hyperfluid.api.SuperCatalogExposureHandlers;
import cloud.hyperfluid.api.SuperCatalogHandlers;
import cloud.hyperfluid.api.SuperDataAccessHandlers;
import cloud.hyperfluid.api.SuperInternetExposureHandlers;
import cloud.hyperfluid.api.SuperOrganizationsListUsers;
import cloud.hyperfluid.api.SuperResourceGroupsHandlers;
import cloud.hyperfluid.api.SuperSearchHandlers;
import cloud.hyperfluid.api.Support;
import cloud.hyperfluid.api.TableClassifications;
import cloud.hyperfluid.api.Tags;
import cloud.hyperfluid.api.TerraformRegistry;
import cloud.hyperfluid.api.TokenUsage;
import cloud.hyperfluid.api.ToolServers;
import cloud.hyperfluid.api.TrinoConnectors;
import cloud.hyperfluid.api.UnifiedCatalog;
import cloud.hyperfluid.api.UpdateInvitationAccess;
import cloud.hyperfluid.api.UserAttributes;
import cloud.hyperfluid.api.UserPools;
import cloud.hyperfluid.api.VerifySignupRequest;
import cloud.hyperfluid.api.VirtualDesktops;
import cloud.hyperfluid.api.VirtualMachineUsers;
import cloud.hyperfluid.api.VirtualMachines;
import cloud.hyperfluid.api.VolumeBackends;
import cloud.hyperfluid.api.VolumeBackups;
import cloud.hyperfluid.api.Volumes;
import cloud.hyperfluid.api.WorkloadSecurity;
import cloud.hyperfluid.api.WorkstationTemplates;
import cloud.hyperfluid.api.Yggdrasil;
import cloud.hyperfluid.internal.HyperfluidAuth;
import cloud.hyperfluid.internal.HyperfluidHttpClient;

import okhttp3.HttpUrl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The Hyperfluid client, blocking: {@link #async()} has the same methods returning futures, and
 * {@link #withRawResponse()} the same methods returning the status and headers along with the body.
 * Close it to release its threads and connections.
 *
 * <pre>{@code
 * try (Hyperfluid client = Hyperfluid.fromEnv()) {
 *     // client.<resource>().<method>(...)
 * }
 * }</pre>
 *
 * <p>Without an API key, the client reads {@value HyperfluidOptions#API_KEY_ENV}, and {@value
 * HyperfluidOptions#BASE_URL_ENV} overrides the base URL, which the API has no default for: one of
 * them is required.
 */
public final class Hyperfluid implements AutoCloseable {
    private static final Map<String, HyperfluidAuth.Scheme> SECURITY_SCHEMES =
            Map.ofEntries(Map.entry("bearer", new HyperfluidAuth.Scheme("bearer", null, null)));

    private final HyperfluidOptions options;
    private final HyperfluidHttpClient httpClient;
    private final WithRawResponse withRawResponse;
    private final HyperfluidAsync async;
    private final AcceptInvitation acceptInvitation;
    private final AccessRequests accessRequests;
    private final Account account;
    private final AgentVerdicts agentVerdicts;
    private final AiAgents aiAgents;
    private final AirflowConnections airflowConnections;
    private final Airflows airflows;
    private final AlertRuleTemplates alertRuleTemplates;
    private final AlertRules alertRules;
    private final AlertingMatrixBots alertingMatrixBots;
    private final AlertingSettings alertingSettings;
    private final ApiKeys apiKeys;
    private final AppInstances appInstances;
    private final AppTemplates appTemplates;
    private final ArgoCd argoCd;
    private final Atlas atlas;
    private final AuditLogs auditLogs;
    private final Authorization authorization;
    private final BackupTargets backupTargets;
    private final Bifrost bifrost;
    private final Buckets buckets;
    private final Changelogs changelogs;
    private final CheckNameAvailability checkNameAvailability;
    private final CiRunners ciRunners;
    private final Cli cli;
    private final Code code;
    private final ComputeDocks computeDocks;
    private final ConsoleConfig consoleConfig;
    private final ContainerApps containerApps;
    private final ContainerAppsGitSource containerAppsGitSource;
    private final Converters converters;
    private final CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable
            crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;
    private final CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers
            crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;
    private final CreateInvitation createInvitation;
    private final CreateInvitationLink createInvitationLink;
    private final CreateSignupRequest createSignupRequest;
    private final Dashboards dashboards;
    private final DataDocks dataDocks;
    private final Decisions decisions;
    private final DeclineInvitation declineInvitation;
    private final DeferredInference deferredInference;
    private final DevWorkstations devWorkstations;
    private final DevWorkstationsAgentChat devWorkstationsAgentChat;
    private final DevWorkstationsAi devWorkstationsAi;
    private final DevWorkstationsAudit devWorkstationsAudit;
    private final DevWorkstationsEgressFlows devWorkstationsEgressFlows;
    private final DevWorkstationsFiles devWorkstationsFiles;
    private final DevWorkstationsForgejo devWorkstationsForgejo;
    private final DevWorkstationsGitOps devWorkstationsGitOps;
    private final DevWorkstationsMetrics devWorkstationsMetrics;
    private final DevWorkstationsPreviewPorts devWorkstationsPreviewPorts;
    private final DevWorkstationsPreviewProxy devWorkstationsPreviewProxy;
    private final DevWorkstationsRepositories devWorkstationsRepositories;
    private final DevWorkstationsScm devWorkstationsScm;
    private final DevWorkstationsScmCredential devWorkstationsScmCredential;
    private final DevWorkstationsSkillRegistries devWorkstationsSkillRegistries;
    private final DomainVerifications domainVerifications;
    private final Egress egress;
    private final FakerCreateSchema fakerCreateSchema;
    private final FakerCreateTable fakerCreateTable;
    private final FakerCreateTableStructured fakerCreateTableStructured;
    private final FakerDeleteSchema fakerDeleteSchema;
    private final FakerDeleteSchemaPreview fakerDeleteSchemaPreview;
    private final FakerDeleteTable fakerDeleteTable;
    private final FakerDeleteTablePreview fakerDeleteTablePreview;
    private final FakerGetFieldTypes fakerGetFieldTypes;
    private final FakerGetSchemas fakerGetSchemas;
    private final FakerGetTable fakerGetTable;
    private final FakerGetTables fakerGetTables;
    private final FakerUpdateTable fakerUpdateTable;
    private final FlinkArtifacts flinkArtifacts;
    private final FlinkDeployments flinkDeployments;
    private final FlinkJobs flinkJobs;
    private final FlinkSavepoints flinkSavepoints;
    private final FlinkSql flinkSql;
    private final ForgejoRunners forgejoRunners;
    private final GetDataContainer getDataContainer;
    private final GetInvitationAccess getInvitationAccess;
    private final GetInvitationPreview getInvitationPreview;
    private final GetSignupPageCopy getSignupPageCopy;
    private final GetSignupPageSettings getSignupPageSettings;
    private final GitHubRunners gitHubRunners;
    private final Handlers handlers;
    private final Harbors harbors;
    private final HelmConversion helmConversion;
    private final HfKeyValueCaches hfKeyValueCaches;
    private final HfRabbitMqs hfRabbitMqs;
    private final IcebergCreateIcebergDataContainer icebergCreateIcebergDataContainer;
    private final IcebergCreateSchema icebergCreateSchema;
    private final IcebergCreateTable icebergCreateTable;
    private final IcebergDeleteSchema icebergDeleteSchema;
    private final IcebergDeleteTable icebergDeleteTable;
    private final IcebergGetIcebergDataContainer icebergGetIcebergDataContainer;
    private final IcebergGetSchemas icebergGetSchemas;
    private final IcebergGetTableColumns icebergGetTableColumns;
    private final IcebergGetTables icebergGetTables;
    private final IcebergHealth icebergHealth;
    private final IcebergOptimize icebergOptimize;
    private final IdentityProviders identityProviders;
    private final ImageTrust imageTrust;
    private final Inventory inventory;
    private final KafkaAccesses kafkaAccesses;
    private final KafkaClients kafkaClients;
    private final KafkaConsumerGroups kafkaConsumerGroups;
    private final KafkaMessages kafkaMessages;
    private final KafkaReplication kafkaReplication;
    private final KafkaSchemas kafkaSchemas;
    private final KafkaServices kafkaServices;
    private final KafkaTopics kafkaTopics;
    private final ListIdentityProviders listIdentityProviders;
    private final ListInvitations listInvitations;
    private final LlmCredits llmCredits;
    private final LlmTokenBudgets llmTokenBudgets;
    private final LogInvestigations logInvestigations;
    private final ManagedPostgreSqLs managedPostgreSqLs;
    private final ManagedPostgreSqlUsers managedPostgreSqlUsers;
    private final ManagedPostgresqlBackups managedPostgresqlBackups;
    private final ManagedPostgresqlIdentityLogin managedPostgresqlIdentityLogin;
    private final ManagedPostgresqlImports managedPostgresqlImports;
    private final Manifests manifests;
    private final ModelCatalog modelCatalog;
    private final ModelServing modelServing;
    private final Monitoring monitoring;
    private final NetworkMap networkMap;
    private final Nextflow nextflow;
    private final Ontology ontology;
    private final OpenData openData;
    private final OrgStorage orgStorage;
    private final OrganizationFeatures organizationFeatures;
    private final Organizations organizations;
    private final Orgs orgs;
    private final PetiteRequete petiteRequete;
    private final Pipelines pipelines;
    private final PlacementGroups placementGroups;
    private final PostgresqlCreatePostgresqlDataContainer postgresqlCreatePostgresqlDataContainer;
    private final PostgresqlGetPostgresqlDataContainer postgresqlGetPostgresqlDataContainer;
    private final Quotas quotas;
    private final RedTeam redTeam;
    private final RedeemInvitation redeemInvitation;
    private final RegisterInvitation registerInvitation;
    private final Registries registries;
    private final RegistryProjects registryProjects;
    private final RegistryViews registryViews;
    private final ResendInvitation resendInvitation;
    private final RevokeInvitation revokeInvitation;
    private final S3LongLivedKeys s3LongLivedKeys;
    private final S3Sessions s3Sessions;
    private final SapienceResources sapienceResources;
    private final Secrets secrets;
    private final Security security;
    private final SecurityPolicies securityPolicies;
    private final ServiceAccounts serviceAccounts;
    private final ServiceLinks serviceLinks;
    private final Sftp sftp;
    private final SharedModels sharedModels;
    private final StreamConnectors streamConnectors;
    private final SuperCatalogExposureHandlers superCatalogExposureHandlers;
    private final SuperCatalogHandlers superCatalogHandlers;
    private final SuperDataAccessHandlers superDataAccessHandlers;
    private final SuperInternetExposureHandlers superInternetExposureHandlers;
    private final SuperOrganizationsListUsers superOrganizationsListUsers;
    private final SuperResourceGroupsHandlers superResourceGroupsHandlers;
    private final SuperSearchHandlers superSearchHandlers;
    private final Support support;
    private final TableClassifications tableClassifications;
    private final Tags tags;
    private final TerraformRegistry terraformRegistry;
    private final TokenUsage tokenUsage;
    private final ToolServers toolServers;
    private final TrinoConnectors trinoConnectors;
    private final UnifiedCatalog unifiedCatalog;
    private final UpdateInvitationAccess updateInvitationAccess;
    private final UserAttributes userAttributes;
    private final UserPools userPools;
    private final VerifySignupRequest verifySignupRequest;
    private final VirtualDesktops virtualDesktops;
    private final VirtualMachineUsers virtualMachineUsers;
    private final VirtualMachines virtualMachines;
    private final VolumeBackends volumeBackends;
    private final VolumeBackups volumeBackups;
    private final Volumes volumes;
    private final WorkloadSecurity workloadSecurity;
    private final WorkstationTemplates workstationTemplates;
    private final Yggdrasil yggdrasil;

    /**
     * A client with the default options, its API key and base URL read from the environment.
     *
     * @return the client
     */
    public static Hyperfluid fromEnv() {
        return new Hyperfluid(HyperfluidOptions.builder().build());
    }

    /**
     * A client with the default options.
     *
     * @param apiKey your API key, or null to read {@value HyperfluidOptions#API_KEY_ENV}
     */
    public Hyperfluid(String apiKey) {
        this(apiKey, HyperfluidOptions.builder().build());
    }

    /**
     * A client with custom options.
     *
     * @param apiKey your API key, or null for that of the options, else {@value
     *     HyperfluidOptions#API_KEY_ENV}
     * @param options the options
     */
    public Hyperfluid(String apiKey, HyperfluidOptions options) {
        this(apiKey == null ? options : options.toBuilder().apiKey(apiKey).build());
    }

    /**
     * A client with custom options.
     *
     * @param options the options; the environment supplies the API key and base URL they leave out
     * @throws IllegalStateException when neither the options nor the environment set a base URL
     */
    public Hyperfluid(HyperfluidOptions options) {
        this.options = options;
        String baseUrl =
                options.baseUrl().orElseGet(() -> env(HyperfluidOptions.BASE_URL_ENV, null));
        if (baseUrl == null) {
            throw new IllegalStateException(
                    "no base URL: set HyperfluidOptions.builder().baseUrl(...) or the "
                            + HyperfluidOptions.BASE_URL_ENV
                            + " environment variable");
        }
        HttpUrl parsedUrl = HttpUrl.parse(baseUrl);
        if (parsedUrl == null) {
            throw new IllegalArgumentException("Invalid base URL: " + baseUrl);
        }
        String apiKey = options.apiKey().orElseGet(() -> env(HyperfluidOptions.API_KEY_ENV, null));
        Map<String, String> defaultHeaders = new LinkedHashMap<>();
        defaultHeaders.put("User-Agent", "hyperfluid-java/" + Version.VERSION);
        defaultHeaders.putAll(options.headers());
        HyperfluidAuth auth =
                new HyperfluidAuth(SECURITY_SCHEMES, List.of(List.of("bearer")), apiKey, options);
        this.httpClient = new HyperfluidHttpClient(parsedUrl, defaultHeaders, options, auth);
        this.acceptInvitation = new AcceptInvitation(httpClient);
        this.accessRequests = new AccessRequests(httpClient);
        this.account = new Account(httpClient);
        this.agentVerdicts = new AgentVerdicts(httpClient);
        this.aiAgents = new AiAgents(httpClient);
        this.airflowConnections = new AirflowConnections(httpClient);
        this.airflows = new Airflows(httpClient);
        this.alertRuleTemplates = new AlertRuleTemplates(httpClient);
        this.alertRules = new AlertRules(httpClient);
        this.alertingMatrixBots = new AlertingMatrixBots(httpClient);
        this.alertingSettings = new AlertingSettings(httpClient);
        this.apiKeys = new ApiKeys(httpClient);
        this.appInstances = new AppInstances(httpClient);
        this.appTemplates = new AppTemplates(httpClient);
        this.argoCd = new ArgoCd(httpClient);
        this.atlas = new Atlas(httpClient);
        this.auditLogs = new AuditLogs(httpClient);
        this.authorization = new Authorization(httpClient);
        this.backupTargets = new BackupTargets(httpClient);
        this.bifrost = new Bifrost(httpClient);
        this.buckets = new Buckets(httpClient);
        this.changelogs = new Changelogs(httpClient);
        this.checkNameAvailability = new CheckNameAvailability(httpClient);
        this.ciRunners = new CiRunners(httpClient);
        this.cli = new Cli(httpClient);
        this.code = new Code(httpClient);
        this.computeDocks = new ComputeDocks(httpClient);
        this.consoleConfig = new ConsoleConfig(httpClient);
        this.containerApps = new ContainerApps(httpClient);
        this.containerAppsGitSource = new ContainerAppsGitSource(httpClient);
        this.converters = new Converters(httpClient);
        this.crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable =
                new CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(httpClient);
        this.crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers =
                new CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(httpClient);
        this.createInvitation = new CreateInvitation(httpClient);
        this.createInvitationLink = new CreateInvitationLink(httpClient);
        this.createSignupRequest = new CreateSignupRequest(httpClient);
        this.dashboards = new Dashboards(httpClient);
        this.dataDocks = new DataDocks(httpClient);
        this.decisions = new Decisions(httpClient);
        this.declineInvitation = new DeclineInvitation(httpClient);
        this.deferredInference = new DeferredInference(httpClient);
        this.devWorkstations = new DevWorkstations(httpClient);
        this.devWorkstationsAgentChat = new DevWorkstationsAgentChat(httpClient);
        this.devWorkstationsAi = new DevWorkstationsAi(httpClient);
        this.devWorkstationsAudit = new DevWorkstationsAudit(httpClient);
        this.devWorkstationsEgressFlows = new DevWorkstationsEgressFlows(httpClient);
        this.devWorkstationsFiles = new DevWorkstationsFiles(httpClient);
        this.devWorkstationsForgejo = new DevWorkstationsForgejo(httpClient);
        this.devWorkstationsGitOps = new DevWorkstationsGitOps(httpClient);
        this.devWorkstationsMetrics = new DevWorkstationsMetrics(httpClient);
        this.devWorkstationsPreviewPorts = new DevWorkstationsPreviewPorts(httpClient);
        this.devWorkstationsPreviewProxy = new DevWorkstationsPreviewProxy(httpClient);
        this.devWorkstationsRepositories = new DevWorkstationsRepositories(httpClient);
        this.devWorkstationsScm = new DevWorkstationsScm(httpClient);
        this.devWorkstationsScmCredential = new DevWorkstationsScmCredential(httpClient);
        this.devWorkstationsSkillRegistries = new DevWorkstationsSkillRegistries(httpClient);
        this.domainVerifications = new DomainVerifications(httpClient);
        this.egress = new Egress(httpClient);
        this.fakerCreateSchema = new FakerCreateSchema(httpClient);
        this.fakerCreateTable = new FakerCreateTable(httpClient);
        this.fakerCreateTableStructured = new FakerCreateTableStructured(httpClient);
        this.fakerDeleteSchema = new FakerDeleteSchema(httpClient);
        this.fakerDeleteSchemaPreview = new FakerDeleteSchemaPreview(httpClient);
        this.fakerDeleteTable = new FakerDeleteTable(httpClient);
        this.fakerDeleteTablePreview = new FakerDeleteTablePreview(httpClient);
        this.fakerGetFieldTypes = new FakerGetFieldTypes(httpClient);
        this.fakerGetSchemas = new FakerGetSchemas(httpClient);
        this.fakerGetTable = new FakerGetTable(httpClient);
        this.fakerGetTables = new FakerGetTables(httpClient);
        this.fakerUpdateTable = new FakerUpdateTable(httpClient);
        this.flinkArtifacts = new FlinkArtifacts(httpClient);
        this.flinkDeployments = new FlinkDeployments(httpClient);
        this.flinkJobs = new FlinkJobs(httpClient);
        this.flinkSavepoints = new FlinkSavepoints(httpClient);
        this.flinkSql = new FlinkSql(httpClient);
        this.forgejoRunners = new ForgejoRunners(httpClient);
        this.getDataContainer = new GetDataContainer(httpClient);
        this.getInvitationAccess = new GetInvitationAccess(httpClient);
        this.getInvitationPreview = new GetInvitationPreview(httpClient);
        this.getSignupPageCopy = new GetSignupPageCopy(httpClient);
        this.getSignupPageSettings = new GetSignupPageSettings(httpClient);
        this.gitHubRunners = new GitHubRunners(httpClient);
        this.handlers = new Handlers(httpClient);
        this.harbors = new Harbors(httpClient);
        this.helmConversion = new HelmConversion(httpClient);
        this.hfKeyValueCaches = new HfKeyValueCaches(httpClient);
        this.hfRabbitMqs = new HfRabbitMqs(httpClient);
        this.icebergCreateIcebergDataContainer = new IcebergCreateIcebergDataContainer(httpClient);
        this.icebergCreateSchema = new IcebergCreateSchema(httpClient);
        this.icebergCreateTable = new IcebergCreateTable(httpClient);
        this.icebergDeleteSchema = new IcebergDeleteSchema(httpClient);
        this.icebergDeleteTable = new IcebergDeleteTable(httpClient);
        this.icebergGetIcebergDataContainer = new IcebergGetIcebergDataContainer(httpClient);
        this.icebergGetSchemas = new IcebergGetSchemas(httpClient);
        this.icebergGetTableColumns = new IcebergGetTableColumns(httpClient);
        this.icebergGetTables = new IcebergGetTables(httpClient);
        this.icebergHealth = new IcebergHealth(httpClient);
        this.icebergOptimize = new IcebergOptimize(httpClient);
        this.identityProviders = new IdentityProviders(httpClient);
        this.imageTrust = new ImageTrust(httpClient);
        this.inventory = new Inventory(httpClient);
        this.kafkaAccesses = new KafkaAccesses(httpClient);
        this.kafkaClients = new KafkaClients(httpClient);
        this.kafkaConsumerGroups = new KafkaConsumerGroups(httpClient);
        this.kafkaMessages = new KafkaMessages(httpClient);
        this.kafkaReplication = new KafkaReplication(httpClient);
        this.kafkaSchemas = new KafkaSchemas(httpClient);
        this.kafkaServices = new KafkaServices(httpClient);
        this.kafkaTopics = new KafkaTopics(httpClient);
        this.listIdentityProviders = new ListIdentityProviders(httpClient);
        this.listInvitations = new ListInvitations(httpClient);
        this.llmCredits = new LlmCredits(httpClient);
        this.llmTokenBudgets = new LlmTokenBudgets(httpClient);
        this.logInvestigations = new LogInvestigations(httpClient);
        this.managedPostgreSqLs = new ManagedPostgreSqLs(httpClient);
        this.managedPostgreSqlUsers = new ManagedPostgreSqlUsers(httpClient);
        this.managedPostgresqlBackups = new ManagedPostgresqlBackups(httpClient);
        this.managedPostgresqlIdentityLogin = new ManagedPostgresqlIdentityLogin(httpClient);
        this.managedPostgresqlImports = new ManagedPostgresqlImports(httpClient);
        this.manifests = new Manifests(httpClient);
        this.modelCatalog = new ModelCatalog(httpClient);
        this.modelServing = new ModelServing(httpClient);
        this.monitoring = new Monitoring(httpClient);
        this.networkMap = new NetworkMap(httpClient);
        this.nextflow = new Nextflow(httpClient);
        this.ontology = new Ontology(httpClient);
        this.openData = new OpenData(httpClient);
        this.orgStorage = new OrgStorage(httpClient);
        this.organizationFeatures = new OrganizationFeatures(httpClient);
        this.organizations = new Organizations(httpClient);
        this.orgs = new Orgs(httpClient);
        this.petiteRequete = new PetiteRequete(httpClient);
        this.pipelines = new Pipelines(httpClient);
        this.placementGroups = new PlacementGroups(httpClient);
        this.postgresqlCreatePostgresqlDataContainer =
                new PostgresqlCreatePostgresqlDataContainer(httpClient);
        this.postgresqlGetPostgresqlDataContainer =
                new PostgresqlGetPostgresqlDataContainer(httpClient);
        this.quotas = new Quotas(httpClient);
        this.redTeam = new RedTeam(httpClient);
        this.redeemInvitation = new RedeemInvitation(httpClient);
        this.registerInvitation = new RegisterInvitation(httpClient);
        this.registries = new Registries(httpClient);
        this.registryProjects = new RegistryProjects(httpClient);
        this.registryViews = new RegistryViews(httpClient);
        this.resendInvitation = new ResendInvitation(httpClient);
        this.revokeInvitation = new RevokeInvitation(httpClient);
        this.s3LongLivedKeys = new S3LongLivedKeys(httpClient);
        this.s3Sessions = new S3Sessions(httpClient);
        this.sapienceResources = new SapienceResources(httpClient);
        this.secrets = new Secrets(httpClient);
        this.security = new Security(httpClient);
        this.securityPolicies = new SecurityPolicies(httpClient);
        this.serviceAccounts = new ServiceAccounts(httpClient);
        this.serviceLinks = new ServiceLinks(httpClient);
        this.sftp = new Sftp(httpClient);
        this.sharedModels = new SharedModels(httpClient);
        this.streamConnectors = new StreamConnectors(httpClient);
        this.superCatalogExposureHandlers = new SuperCatalogExposureHandlers(httpClient);
        this.superCatalogHandlers = new SuperCatalogHandlers(httpClient);
        this.superDataAccessHandlers = new SuperDataAccessHandlers(httpClient);
        this.superInternetExposureHandlers = new SuperInternetExposureHandlers(httpClient);
        this.superOrganizationsListUsers = new SuperOrganizationsListUsers(httpClient);
        this.superResourceGroupsHandlers = new SuperResourceGroupsHandlers(httpClient);
        this.superSearchHandlers = new SuperSearchHandlers(httpClient);
        this.support = new Support(httpClient);
        this.tableClassifications = new TableClassifications(httpClient);
        this.tags = new Tags(httpClient);
        this.terraformRegistry = new TerraformRegistry(httpClient);
        this.tokenUsage = new TokenUsage(httpClient);
        this.toolServers = new ToolServers(httpClient);
        this.trinoConnectors = new TrinoConnectors(httpClient);
        this.unifiedCatalog = new UnifiedCatalog(httpClient);
        this.updateInvitationAccess = new UpdateInvitationAccess(httpClient);
        this.userAttributes = new UserAttributes(httpClient);
        this.userPools = new UserPools(httpClient);
        this.verifySignupRequest = new VerifySignupRequest(httpClient);
        this.virtualDesktops = new VirtualDesktops(httpClient);
        this.virtualMachineUsers = new VirtualMachineUsers(httpClient);
        this.virtualMachines = new VirtualMachines(httpClient);
        this.volumeBackends = new VolumeBackends(httpClient);
        this.volumeBackups = new VolumeBackups(httpClient);
        this.volumes = new Volumes(httpClient);
        this.workloadSecurity = new WorkloadSecurity(httpClient);
        this.workstationTemplates = new WorkstationTemplates(httpClient);
        this.yggdrasil = new Yggdrasil(httpClient);
        this.withRawResponse = new WithRawResponse();
        this.async = new HyperfluidAsync(this);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }

    /**
     * The options of this client.
     *
     * @return the options
     */
    public HyperfluidOptions options() {
        return options;
    }

    /**
     * The same operations without blocking, sharing this client's connections.
     *
     * @return the async client
     */
    public HyperfluidAsync async() {
        return async;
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
     * Releases the threads and connections of the client, unless they belong to one given in the
     * options.
     */
    @Override
    public void close() {
        httpClient.close();
    }

    /**
     * The {@code accept_invitation} operations.
     *
     * @return the operations
     */
    public AcceptInvitation acceptInvitation() {
        return acceptInvitation;
    }

    /**
     * The {@code access_requests} operations.
     *
     * @return the operations
     */
    public AccessRequests accessRequests() {
        return accessRequests;
    }

    /**
     * The {@code account} operations.
     *
     * @return the operations
     */
    public Account account() {
        return account;
    }

    /**
     * The {@code agent_verdicts} operations.
     *
     * @return the operations
     */
    public AgentVerdicts agentVerdicts() {
        return agentVerdicts;
    }

    /**
     * The {@code ai_agents} operations.
     *
     * @return the operations
     */
    public AiAgents aiAgents() {
        return aiAgents;
    }

    /**
     * The {@code airflow_connections} operations.
     *
     * @return the operations
     */
    public AirflowConnections airflowConnections() {
        return airflowConnections;
    }

    /**
     * The {@code airflows} operations.
     *
     * @return the operations
     */
    public Airflows airflows() {
        return airflows;
    }

    /**
     * The {@code alert_rule_templates} operations.
     *
     * @return the operations
     */
    public AlertRuleTemplates alertRuleTemplates() {
        return alertRuleTemplates;
    }

    /**
     * The {@code alert_rules} operations.
     *
     * @return the operations
     */
    public AlertRules alertRules() {
        return alertRules;
    }

    /**
     * The {@code alerting_matrix_bots} operations.
     *
     * @return the operations
     */
    public AlertingMatrixBots alertingMatrixBots() {
        return alertingMatrixBots;
    }

    /**
     * The {@code alerting_settings} operations.
     *
     * @return the operations
     */
    public AlertingSettings alertingSettings() {
        return alertingSettings;
    }

    /**
     * The {@code api_keys} operations.
     *
     * @return the operations
     */
    public ApiKeys apiKeys() {
        return apiKeys;
    }

    /**
     * The {@code app_instances} operations.
     *
     * @return the operations
     */
    public AppInstances appInstances() {
        return appInstances;
    }

    /**
     * The {@code app_templates} operations.
     *
     * @return the operations
     */
    public AppTemplates appTemplates() {
        return appTemplates;
    }

    /**
     * The {@code argo_cd} operations.
     *
     * @return the operations
     */
    public ArgoCd argoCd() {
        return argoCd;
    }

    /**
     * The {@code atlas} operations.
     *
     * @return the operations
     */
    public Atlas atlas() {
        return atlas;
    }

    /**
     * The {@code audit_logs} operations.
     *
     * @return the operations
     */
    public AuditLogs auditLogs() {
        return auditLogs;
    }

    /**
     * The {@code authorization} operations.
     *
     * @return the operations
     */
    public Authorization authorization() {
        return authorization;
    }

    /**
     * The {@code backup_targets} operations.
     *
     * @return the operations
     */
    public BackupTargets backupTargets() {
        return backupTargets;
    }

    /**
     * The {@code bifrost} operations.
     *
     * @return the operations
     */
    public Bifrost bifrost() {
        return bifrost;
    }

    /**
     * The {@code buckets} operations.
     *
     * @return the operations
     */
    public Buckets buckets() {
        return buckets;
    }

    /**
     * The {@code changelogs} operations.
     *
     * @return the operations
     */
    public Changelogs changelogs() {
        return changelogs;
    }

    /**
     * The {@code check_name_availability} operations.
     *
     * @return the operations
     */
    public CheckNameAvailability checkNameAvailability() {
        return checkNameAvailability;
    }

    /**
     * The {@code ci_runners} operations.
     *
     * @return the operations
     */
    public CiRunners ciRunners() {
        return ciRunners;
    }

    /**
     * The {@code cli} operations.
     *
     * @return the operations
     */
    public Cli cli() {
        return cli;
    }

    /**
     * The {@code code} operations.
     *
     * @return the operations
     */
    public Code code() {
        return code;
    }

    /**
     * The {@code compute_docks} operations.
     *
     * @return the operations
     */
    public ComputeDocks computeDocks() {
        return computeDocks;
    }

    /**
     * The {@code console_config} operations.
     *
     * @return the operations
     */
    public ConsoleConfig consoleConfig() {
        return consoleConfig;
    }

    /**
     * The {@code container_apps} operations.
     *
     * @return the operations
     */
    public ContainerApps containerApps() {
        return containerApps;
    }

    /**
     * The {@code container_apps_git_source} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSource containerAppsGitSource() {
        return containerAppsGitSource;
    }

    /**
     * The {@code converters} operations.
     *
     * @return the operations
     */
    public Converters converters() {
        return converters;
    }

    /**
     * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
     * operations.
     *
     * @return the operations
     */
    public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable
            crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable() {
        return crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable;
    }

    /**
     * The {@code crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers}
     * operations.
     *
     * @return the operations
     */
    public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers
            crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers() {
        return crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers;
    }

    /**
     * The {@code create_invitation} operations.
     *
     * @return the operations
     */
    public CreateInvitation createInvitation() {
        return createInvitation;
    }

    /**
     * The {@code create_invitation_link} operations.
     *
     * @return the operations
     */
    public CreateInvitationLink createInvitationLink() {
        return createInvitationLink;
    }

    /**
     * The {@code create_signup_request} operations.
     *
     * @return the operations
     */
    public CreateSignupRequest createSignupRequest() {
        return createSignupRequest;
    }

    /**
     * The {@code dashboards} operations.
     *
     * @return the operations
     */
    public Dashboards dashboards() {
        return dashboards;
    }

    /**
     * The {@code data_docks} operations.
     *
     * @return the operations
     */
    public DataDocks dataDocks() {
        return dataDocks;
    }

    /**
     * The {@code decisions} operations.
     *
     * @return the operations
     */
    public Decisions decisions() {
        return decisions;
    }

    /**
     * The {@code decline_invitation} operations.
     *
     * @return the operations
     */
    public DeclineInvitation declineInvitation() {
        return declineInvitation;
    }

    /**
     * The {@code deferred_inference} operations.
     *
     * @return the operations
     */
    public DeferredInference deferredInference() {
        return deferredInference;
    }

    /**
     * The {@code dev_workstations} operations.
     *
     * @return the operations
     */
    public DevWorkstations devWorkstations() {
        return devWorkstations;
    }

    /**
     * The {@code dev_workstations_agent_chat} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChat devWorkstationsAgentChat() {
        return devWorkstationsAgentChat;
    }

    /**
     * The {@code dev_workstations_ai} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAi devWorkstationsAi() {
        return devWorkstationsAi;
    }

    /**
     * The {@code dev_workstations_audit} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAudit devWorkstationsAudit() {
        return devWorkstationsAudit;
    }

    /**
     * The {@code dev_workstations_egress_flows} operations.
     *
     * @return the operations
     */
    public DevWorkstationsEgressFlows devWorkstationsEgressFlows() {
        return devWorkstationsEgressFlows;
    }

    /**
     * The {@code dev_workstations_files} operations.
     *
     * @return the operations
     */
    public DevWorkstationsFiles devWorkstationsFiles() {
        return devWorkstationsFiles;
    }

    /**
     * The {@code dev_workstations_forgejo} operations.
     *
     * @return the operations
     */
    public DevWorkstationsForgejo devWorkstationsForgejo() {
        return devWorkstationsForgejo;
    }

    /**
     * The {@code dev_workstations_git_ops} operations.
     *
     * @return the operations
     */
    public DevWorkstationsGitOps devWorkstationsGitOps() {
        return devWorkstationsGitOps;
    }

    /**
     * The {@code dev_workstations_metrics} operations.
     *
     * @return the operations
     */
    public DevWorkstationsMetrics devWorkstationsMetrics() {
        return devWorkstationsMetrics;
    }

    /**
     * The {@code dev_workstations_preview_ports} operations.
     *
     * @return the operations
     */
    public DevWorkstationsPreviewPorts devWorkstationsPreviewPorts() {
        return devWorkstationsPreviewPorts;
    }

    /**
     * The {@code dev_workstations_preview_proxy} operations.
     *
     * @return the operations
     */
    public DevWorkstationsPreviewProxy devWorkstationsPreviewProxy() {
        return devWorkstationsPreviewProxy;
    }

    /**
     * The {@code dev_workstations_repositories} operations.
     *
     * @return the operations
     */
    public DevWorkstationsRepositories devWorkstationsRepositories() {
        return devWorkstationsRepositories;
    }

    /**
     * The {@code dev_workstations_scm} operations.
     *
     * @return the operations
     */
    public DevWorkstationsScm devWorkstationsScm() {
        return devWorkstationsScm;
    }

    /**
     * The {@code dev_workstations_scm_credential} operations.
     *
     * @return the operations
     */
    public DevWorkstationsScmCredential devWorkstationsScmCredential() {
        return devWorkstationsScmCredential;
    }

    /**
     * The {@code dev_workstations_skill_registries} operations.
     *
     * @return the operations
     */
    public DevWorkstationsSkillRegistries devWorkstationsSkillRegistries() {
        return devWorkstationsSkillRegistries;
    }

    /**
     * The {@code domain_verifications} operations.
     *
     * @return the operations
     */
    public DomainVerifications domainVerifications() {
        return domainVerifications;
    }

    /**
     * The {@code egress} operations.
     *
     * @return the operations
     */
    public Egress egress() {
        return egress;
    }

    /**
     * The {@code faker_create_schema} operations.
     *
     * @return the operations
     */
    public FakerCreateSchema fakerCreateSchema() {
        return fakerCreateSchema;
    }

    /**
     * The {@code faker_create_table} operations.
     *
     * @return the operations
     */
    public FakerCreateTable fakerCreateTable() {
        return fakerCreateTable;
    }

    /**
     * The {@code faker_create_table_structured} operations.
     *
     * @return the operations
     */
    public FakerCreateTableStructured fakerCreateTableStructured() {
        return fakerCreateTableStructured;
    }

    /**
     * The {@code faker_delete_schema} operations.
     *
     * @return the operations
     */
    public FakerDeleteSchema fakerDeleteSchema() {
        return fakerDeleteSchema;
    }

    /**
     * The {@code faker_delete_schema_preview} operations.
     *
     * @return the operations
     */
    public FakerDeleteSchemaPreview fakerDeleteSchemaPreview() {
        return fakerDeleteSchemaPreview;
    }

    /**
     * The {@code faker_delete_table} operations.
     *
     * @return the operations
     */
    public FakerDeleteTable fakerDeleteTable() {
        return fakerDeleteTable;
    }

    /**
     * The {@code faker_delete_table_preview} operations.
     *
     * @return the operations
     */
    public FakerDeleteTablePreview fakerDeleteTablePreview() {
        return fakerDeleteTablePreview;
    }

    /**
     * The {@code faker_get_field_types} operations.
     *
     * @return the operations
     */
    public FakerGetFieldTypes fakerGetFieldTypes() {
        return fakerGetFieldTypes;
    }

    /**
     * The {@code faker_get_schemas} operations.
     *
     * @return the operations
     */
    public FakerGetSchemas fakerGetSchemas() {
        return fakerGetSchemas;
    }

    /**
     * The {@code faker_get_table} operations.
     *
     * @return the operations
     */
    public FakerGetTable fakerGetTable() {
        return fakerGetTable;
    }

    /**
     * The {@code faker_get_tables} operations.
     *
     * @return the operations
     */
    public FakerGetTables fakerGetTables() {
        return fakerGetTables;
    }

    /**
     * The {@code faker_update_table} operations.
     *
     * @return the operations
     */
    public FakerUpdateTable fakerUpdateTable() {
        return fakerUpdateTable;
    }

    /**
     * The {@code flink_artifacts} operations.
     *
     * @return the operations
     */
    public FlinkArtifacts flinkArtifacts() {
        return flinkArtifacts;
    }

    /**
     * The {@code flink_deployments} operations.
     *
     * @return the operations
     */
    public FlinkDeployments flinkDeployments() {
        return flinkDeployments;
    }

    /**
     * The {@code flink_jobs} operations.
     *
     * @return the operations
     */
    public FlinkJobs flinkJobs() {
        return flinkJobs;
    }

    /**
     * The {@code flink_savepoints} operations.
     *
     * @return the operations
     */
    public FlinkSavepoints flinkSavepoints() {
        return flinkSavepoints;
    }

    /**
     * The {@code flink_sql} operations.
     *
     * @return the operations
     */
    public FlinkSql flinkSql() {
        return flinkSql;
    }

    /**
     * The {@code forgejo_runners} operations.
     *
     * @return the operations
     */
    public ForgejoRunners forgejoRunners() {
        return forgejoRunners;
    }

    /**
     * The {@code get_data_container} operations.
     *
     * @return the operations
     */
    public GetDataContainer getDataContainer() {
        return getDataContainer;
    }

    /**
     * The {@code get_invitation_access} operations.
     *
     * @return the operations
     */
    public GetInvitationAccess getInvitationAccess() {
        return getInvitationAccess;
    }

    /**
     * The {@code get_invitation_preview} operations.
     *
     * @return the operations
     */
    public GetInvitationPreview getInvitationPreview() {
        return getInvitationPreview;
    }

    /**
     * The {@code get_signup_page_copy} operations.
     *
     * @return the operations
     */
    public GetSignupPageCopy getSignupPageCopy() {
        return getSignupPageCopy;
    }

    /**
     * The {@code get_signup_page_settings} operations.
     *
     * @return the operations
     */
    public GetSignupPageSettings getSignupPageSettings() {
        return getSignupPageSettings;
    }

    /**
     * The {@code git_hub_runners} operations.
     *
     * @return the operations
     */
    public GitHubRunners gitHubRunners() {
        return gitHubRunners;
    }

    /**
     * The {@code handlers} operations.
     *
     * @return the operations
     */
    public Handlers handlers() {
        return handlers;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public Harbors harbors() {
        return harbors;
    }

    /**
     * The {@code helm_conversion} operations.
     *
     * @return the operations
     */
    public HelmConversion helmConversion() {
        return helmConversion;
    }

    /**
     * The {@code hf_key_value_caches} operations.
     *
     * @return the operations
     */
    public HfKeyValueCaches hfKeyValueCaches() {
        return hfKeyValueCaches;
    }

    /**
     * The {@code hf_rabbit_mqs} operations.
     *
     * @return the operations
     */
    public HfRabbitMqs hfRabbitMqs() {
        return hfRabbitMqs;
    }

    /**
     * The {@code iceberg_create_iceberg_data_container} operations.
     *
     * @return the operations
     */
    public IcebergCreateIcebergDataContainer icebergCreateIcebergDataContainer() {
        return icebergCreateIcebergDataContainer;
    }

    /**
     * The {@code iceberg_create_schema} operations.
     *
     * @return the operations
     */
    public IcebergCreateSchema icebergCreateSchema() {
        return icebergCreateSchema;
    }

    /**
     * The {@code iceberg_create_table} operations.
     *
     * @return the operations
     */
    public IcebergCreateTable icebergCreateTable() {
        return icebergCreateTable;
    }

    /**
     * The {@code iceberg_delete_schema} operations.
     *
     * @return the operations
     */
    public IcebergDeleteSchema icebergDeleteSchema() {
        return icebergDeleteSchema;
    }

    /**
     * The {@code iceberg_delete_table} operations.
     *
     * @return the operations
     */
    public IcebergDeleteTable icebergDeleteTable() {
        return icebergDeleteTable;
    }

    /**
     * The {@code iceberg_get_iceberg_data_container} operations.
     *
     * @return the operations
     */
    public IcebergGetIcebergDataContainer icebergGetIcebergDataContainer() {
        return icebergGetIcebergDataContainer;
    }

    /**
     * The {@code iceberg_get_schemas} operations.
     *
     * @return the operations
     */
    public IcebergGetSchemas icebergGetSchemas() {
        return icebergGetSchemas;
    }

    /**
     * The {@code iceberg_get_table_columns} operations.
     *
     * @return the operations
     */
    public IcebergGetTableColumns icebergGetTableColumns() {
        return icebergGetTableColumns;
    }

    /**
     * The {@code iceberg_get_tables} operations.
     *
     * @return the operations
     */
    public IcebergGetTables icebergGetTables() {
        return icebergGetTables;
    }

    /**
     * The {@code iceberg_health} operations.
     *
     * @return the operations
     */
    public IcebergHealth icebergHealth() {
        return icebergHealth;
    }

    /**
     * The {@code iceberg_optimize} operations.
     *
     * @return the operations
     */
    public IcebergOptimize icebergOptimize() {
        return icebergOptimize;
    }

    /**
     * The {@code identity_providers} operations.
     *
     * @return the operations
     */
    public IdentityProviders identityProviders() {
        return identityProviders;
    }

    /**
     * The {@code image_trust} operations.
     *
     * @return the operations
     */
    public ImageTrust imageTrust() {
        return imageTrust;
    }

    /**
     * The {@code inventory} operations.
     *
     * @return the operations
     */
    public Inventory inventory() {
        return inventory;
    }

    /**
     * The {@code kafka_accesses} operations.
     *
     * @return the operations
     */
    public KafkaAccesses kafkaAccesses() {
        return kafkaAccesses;
    }

    /**
     * The {@code kafka_clients} operations.
     *
     * @return the operations
     */
    public KafkaClients kafkaClients() {
        return kafkaClients;
    }

    /**
     * The {@code kafka_consumer_groups} operations.
     *
     * @return the operations
     */
    public KafkaConsumerGroups kafkaConsumerGroups() {
        return kafkaConsumerGroups;
    }

    /**
     * The {@code kafka_messages} operations.
     *
     * @return the operations
     */
    public KafkaMessages kafkaMessages() {
        return kafkaMessages;
    }

    /**
     * The {@code kafka_replication} operations.
     *
     * @return the operations
     */
    public KafkaReplication kafkaReplication() {
        return kafkaReplication;
    }

    /**
     * The {@code kafka_schemas} operations.
     *
     * @return the operations
     */
    public KafkaSchemas kafkaSchemas() {
        return kafkaSchemas;
    }

    /**
     * The {@code kafka_services} operations.
     *
     * @return the operations
     */
    public KafkaServices kafkaServices() {
        return kafkaServices;
    }

    /**
     * The {@code kafka_topics} operations.
     *
     * @return the operations
     */
    public KafkaTopics kafkaTopics() {
        return kafkaTopics;
    }

    /**
     * The {@code list_identity_providers} operations.
     *
     * @return the operations
     */
    public ListIdentityProviders listIdentityProviders() {
        return listIdentityProviders;
    }

    /**
     * The {@code list_invitations} operations.
     *
     * @return the operations
     */
    public ListInvitations listInvitations() {
        return listInvitations;
    }

    /**
     * The {@code llm_credits} operations.
     *
     * @return the operations
     */
    public LlmCredits llmCredits() {
        return llmCredits;
    }

    /**
     * The {@code llm_token_budgets} operations.
     *
     * @return the operations
     */
    public LlmTokenBudgets llmTokenBudgets() {
        return llmTokenBudgets;
    }

    /**
     * The {@code log_investigations} operations.
     *
     * @return the operations
     */
    public LogInvestigations logInvestigations() {
        return logInvestigations;
    }

    /**
     * The {@code managed_postgre_sq_ls} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLs managedPostgreSqLs() {
        return managedPostgreSqLs;
    }

    /**
     * The {@code managed_postgre_sql_users} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqlUsers managedPostgreSqlUsers() {
        return managedPostgreSqlUsers;
    }

    /**
     * The {@code managed_postgresql_backups} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlBackups managedPostgresqlBackups() {
        return managedPostgresqlBackups;
    }

    /**
     * The {@code managed_postgresql_identity_login} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlIdentityLogin managedPostgresqlIdentityLogin() {
        return managedPostgresqlIdentityLogin;
    }

    /**
     * The {@code managed_postgresql_imports} operations.
     *
     * @return the operations
     */
    public ManagedPostgresqlImports managedPostgresqlImports() {
        return managedPostgresqlImports;
    }

    /**
     * The {@code manifests} operations.
     *
     * @return the operations
     */
    public Manifests manifests() {
        return manifests;
    }

    /**
     * The {@code model_catalog} operations.
     *
     * @return the operations
     */
    public ModelCatalog modelCatalog() {
        return modelCatalog;
    }

    /**
     * The {@code model_serving} operations.
     *
     * @return the operations
     */
    public ModelServing modelServing() {
        return modelServing;
    }

    /**
     * The {@code monitoring} operations.
     *
     * @return the operations
     */
    public Monitoring monitoring() {
        return monitoring;
    }

    /**
     * The {@code network_map} operations.
     *
     * @return the operations
     */
    public NetworkMap networkMap() {
        return networkMap;
    }

    /**
     * The {@code nextflow} operations.
     *
     * @return the operations
     */
    public Nextflow nextflow() {
        return nextflow;
    }

    /**
     * The {@code ontology} operations.
     *
     * @return the operations
     */
    public Ontology ontology() {
        return ontology;
    }

    /**
     * The {@code open_data} operations.
     *
     * @return the operations
     */
    public OpenData openData() {
        return openData;
    }

    /**
     * The {@code org_storage} operations.
     *
     * @return the operations
     */
    public OrgStorage orgStorage() {
        return orgStorage;
    }

    /**
     * The {@code organization_features} operations.
     *
     * @return the operations
     */
    public OrganizationFeatures organizationFeatures() {
        return organizationFeatures;
    }

    /**
     * The {@code organizations} operations.
     *
     * @return the operations
     */
    public Organizations organizations() {
        return organizations;
    }

    /**
     * The {@code orgs} operations.
     *
     * @return the operations
     */
    public Orgs orgs() {
        return orgs;
    }

    /**
     * The {@code petite_requete} operations.
     *
     * @return the operations
     */
    public PetiteRequete petiteRequete() {
        return petiteRequete;
    }

    /**
     * The {@code pipelines} operations.
     *
     * @return the operations
     */
    public Pipelines pipelines() {
        return pipelines;
    }

    /**
     * The {@code placement_groups} operations.
     *
     * @return the operations
     */
    public PlacementGroups placementGroups() {
        return placementGroups;
    }

    /**
     * The {@code postgresql_create_postgresql_data_container} operations.
     *
     * @return the operations
     */
    public PostgresqlCreatePostgresqlDataContainer postgresqlCreatePostgresqlDataContainer() {
        return postgresqlCreatePostgresqlDataContainer;
    }

    /**
     * The {@code postgresql_get_postgresql_data_container} operations.
     *
     * @return the operations
     */
    public PostgresqlGetPostgresqlDataContainer postgresqlGetPostgresqlDataContainer() {
        return postgresqlGetPostgresqlDataContainer;
    }

    /**
     * The {@code quotas} operations.
     *
     * @return the operations
     */
    public Quotas quotas() {
        return quotas;
    }

    /**
     * The {@code red_team} operations.
     *
     * @return the operations
     */
    public RedTeam redTeam() {
        return redTeam;
    }

    /**
     * The {@code redeem_invitation} operations.
     *
     * @return the operations
     */
    public RedeemInvitation redeemInvitation() {
        return redeemInvitation;
    }

    /**
     * The {@code register_invitation} operations.
     *
     * @return the operations
     */
    public RegisterInvitation registerInvitation() {
        return registerInvitation;
    }

    /**
     * The {@code registries} operations.
     *
     * @return the operations
     */
    public Registries registries() {
        return registries;
    }

    /**
     * The {@code registry_projects} operations.
     *
     * @return the operations
     */
    public RegistryProjects registryProjects() {
        return registryProjects;
    }

    /**
     * The {@code registry_views} operations.
     *
     * @return the operations
     */
    public RegistryViews registryViews() {
        return registryViews;
    }

    /**
     * The {@code resend_invitation} operations.
     *
     * @return the operations
     */
    public ResendInvitation resendInvitation() {
        return resendInvitation;
    }

    /**
     * The {@code revoke_invitation} operations.
     *
     * @return the operations
     */
    public RevokeInvitation revokeInvitation() {
        return revokeInvitation;
    }

    /**
     * The {@code s3_long_lived_keys} operations.
     *
     * @return the operations
     */
    public S3LongLivedKeys s3LongLivedKeys() {
        return s3LongLivedKeys;
    }

    /**
     * The {@code s3_sessions} operations.
     *
     * @return the operations
     */
    public S3Sessions s3Sessions() {
        return s3Sessions;
    }

    /**
     * The {@code sapience_resources} operations.
     *
     * @return the operations
     */
    public SapienceResources sapienceResources() {
        return sapienceResources;
    }

    /**
     * The {@code secrets} operations.
     *
     * @return the operations
     */
    public Secrets secrets() {
        return secrets;
    }

    /**
     * The {@code security} operations.
     *
     * @return the operations
     */
    public Security security() {
        return security;
    }

    /**
     * The {@code security_policies} operations.
     *
     * @return the operations
     */
    public SecurityPolicies securityPolicies() {
        return securityPolicies;
    }

    /**
     * The {@code service_accounts} operations.
     *
     * @return the operations
     */
    public ServiceAccounts serviceAccounts() {
        return serviceAccounts;
    }

    /**
     * The {@code service_links} operations.
     *
     * @return the operations
     */
    public ServiceLinks serviceLinks() {
        return serviceLinks;
    }

    /**
     * The {@code sftp} operations.
     *
     * @return the operations
     */
    public Sftp sftp() {
        return sftp;
    }

    /**
     * The {@code shared_models} operations.
     *
     * @return the operations
     */
    public SharedModels sharedModels() {
        return sharedModels;
    }

    /**
     * The {@code stream_connectors} operations.
     *
     * @return the operations
     */
    public StreamConnectors streamConnectors() {
        return streamConnectors;
    }

    /**
     * The {@code super_catalog_exposure_handlers} operations.
     *
     * @return the operations
     */
    public SuperCatalogExposureHandlers superCatalogExposureHandlers() {
        return superCatalogExposureHandlers;
    }

    /**
     * The {@code super_catalog_handlers} operations.
     *
     * @return the operations
     */
    public SuperCatalogHandlers superCatalogHandlers() {
        return superCatalogHandlers;
    }

    /**
     * The {@code super_data_access_handlers} operations.
     *
     * @return the operations
     */
    public SuperDataAccessHandlers superDataAccessHandlers() {
        return superDataAccessHandlers;
    }

    /**
     * The {@code super_internet_exposure_handlers} operations.
     *
     * @return the operations
     */
    public SuperInternetExposureHandlers superInternetExposureHandlers() {
        return superInternetExposureHandlers;
    }

    /**
     * The {@code super_organizations_list_users} operations.
     *
     * @return the operations
     */
    public SuperOrganizationsListUsers superOrganizationsListUsers() {
        return superOrganizationsListUsers;
    }

    /**
     * The {@code super_resource_groups_handlers} operations.
     *
     * @return the operations
     */
    public SuperResourceGroupsHandlers superResourceGroupsHandlers() {
        return superResourceGroupsHandlers;
    }

    /**
     * The {@code super_search_handlers} operations.
     *
     * @return the operations
     */
    public SuperSearchHandlers superSearchHandlers() {
        return superSearchHandlers;
    }

    /**
     * The {@code support} operations.
     *
     * @return the operations
     */
    public Support support() {
        return support;
    }

    /**
     * The {@code table_classifications} operations.
     *
     * @return the operations
     */
    public TableClassifications tableClassifications() {
        return tableClassifications;
    }

    /**
     * The {@code tags} operations.
     *
     * @return the operations
     */
    public Tags tags() {
        return tags;
    }

    /**
     * The {@code terraform_registry} operations.
     *
     * @return the operations
     */
    public TerraformRegistry terraformRegistry() {
        return terraformRegistry;
    }

    /**
     * The {@code token_usage} operations.
     *
     * @return the operations
     */
    public TokenUsage tokenUsage() {
        return tokenUsage;
    }

    /**
     * The {@code tool_servers} operations.
     *
     * @return the operations
     */
    public ToolServers toolServers() {
        return toolServers;
    }

    /**
     * The {@code trino_connectors} operations.
     *
     * @return the operations
     */
    public TrinoConnectors trinoConnectors() {
        return trinoConnectors;
    }

    /**
     * The {@code unified_catalog} operations.
     *
     * @return the operations
     */
    public UnifiedCatalog unifiedCatalog() {
        return unifiedCatalog;
    }

    /**
     * The {@code update_invitation_access} operations.
     *
     * @return the operations
     */
    public UpdateInvitationAccess updateInvitationAccess() {
        return updateInvitationAccess;
    }

    /**
     * The {@code user_attributes} operations.
     *
     * @return the operations
     */
    public UserAttributes userAttributes() {
        return userAttributes;
    }

    /**
     * The {@code user_pools} operations.
     *
     * @return the operations
     */
    public UserPools userPools() {
        return userPools;
    }

    /**
     * The {@code verify_signup_request} operations.
     *
     * @return the operations
     */
    public VerifySignupRequest verifySignupRequest() {
        return verifySignupRequest;
    }

    /**
     * The {@code virtual_desktops} operations.
     *
     * @return the operations
     */
    public VirtualDesktops virtualDesktops() {
        return virtualDesktops;
    }

    /**
     * The {@code virtual_machine_users} operations.
     *
     * @return the operations
     */
    public VirtualMachineUsers virtualMachineUsers() {
        return virtualMachineUsers;
    }

    /**
     * The {@code virtual_machines} operations.
     *
     * @return the operations
     */
    public VirtualMachines virtualMachines() {
        return virtualMachines;
    }

    /**
     * The {@code volume_backends} operations.
     *
     * @return the operations
     */
    public VolumeBackends volumeBackends() {
        return volumeBackends;
    }

    /**
     * The {@code volume_backups} operations.
     *
     * @return the operations
     */
    public VolumeBackups volumeBackups() {
        return volumeBackups;
    }

    /**
     * The {@code volumes} operations.
     *
     * @return the operations
     */
    public Volumes volumes() {
        return volumes;
    }

    /**
     * The {@code workload_security} operations.
     *
     * @return the operations
     */
    public WorkloadSecurity workloadSecurity() {
        return workloadSecurity;
    }

    /**
     * The {@code workstation_templates} operations.
     *
     * @return the operations
     */
    public WorkstationTemplates workstationTemplates() {
        return workstationTemplates;
    }

    /**
     * The {@code yggdrasil} operations.
     *
     * @return the operations
     */
    public Yggdrasil yggdrasil() {
        return yggdrasil;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code accept_invitation} operations.
         *
         * @return the operations
         */
        public AcceptInvitation.WithRawResponse acceptInvitation() {
            return acceptInvitation.withRawResponse();
        }

        /**
         * The {@code access_requests} operations.
         *
         * @return the operations
         */
        public AccessRequests.WithRawResponse accessRequests() {
            return accessRequests.withRawResponse();
        }

        /**
         * The {@code account} operations.
         *
         * @return the operations
         */
        public Account.WithRawResponse account() {
            return account.withRawResponse();
        }

        /**
         * The {@code agent_verdicts} operations.
         *
         * @return the operations
         */
        public AgentVerdicts.WithRawResponse agentVerdicts() {
            return agentVerdicts.withRawResponse();
        }

        /**
         * The {@code ai_agents} operations.
         *
         * @return the operations
         */
        public AiAgents.WithRawResponse aiAgents() {
            return aiAgents.withRawResponse();
        }

        /**
         * The {@code airflow_connections} operations.
         *
         * @return the operations
         */
        public AirflowConnections.WithRawResponse airflowConnections() {
            return airflowConnections.withRawResponse();
        }

        /**
         * The {@code airflows} operations.
         *
         * @return the operations
         */
        public Airflows.WithRawResponse airflows() {
            return airflows.withRawResponse();
        }

        /**
         * The {@code alert_rule_templates} operations.
         *
         * @return the operations
         */
        public AlertRuleTemplates.WithRawResponse alertRuleTemplates() {
            return alertRuleTemplates.withRawResponse();
        }

        /**
         * The {@code alert_rules} operations.
         *
         * @return the operations
         */
        public AlertRules.WithRawResponse alertRules() {
            return alertRules.withRawResponse();
        }

        /**
         * The {@code alerting_matrix_bots} operations.
         *
         * @return the operations
         */
        public AlertingMatrixBots.WithRawResponse alertingMatrixBots() {
            return alertingMatrixBots.withRawResponse();
        }

        /**
         * The {@code alerting_settings} operations.
         *
         * @return the operations
         */
        public AlertingSettings.WithRawResponse alertingSettings() {
            return alertingSettings.withRawResponse();
        }

        /**
         * The {@code api_keys} operations.
         *
         * @return the operations
         */
        public ApiKeys.WithRawResponse apiKeys() {
            return apiKeys.withRawResponse();
        }

        /**
         * The {@code app_instances} operations.
         *
         * @return the operations
         */
        public AppInstances.WithRawResponse appInstances() {
            return appInstances.withRawResponse();
        }

        /**
         * The {@code app_templates} operations.
         *
         * @return the operations
         */
        public AppTemplates.WithRawResponse appTemplates() {
            return appTemplates.withRawResponse();
        }

        /**
         * The {@code argo_cd} operations.
         *
         * @return the operations
         */
        public ArgoCd.WithRawResponse argoCd() {
            return argoCd.withRawResponse();
        }

        /**
         * The {@code atlas} operations.
         *
         * @return the operations
         */
        public Atlas.WithRawResponse atlas() {
            return atlas.withRawResponse();
        }

        /**
         * The {@code audit_logs} operations.
         *
         * @return the operations
         */
        public AuditLogs.WithRawResponse auditLogs() {
            return auditLogs.withRawResponse();
        }

        /**
         * The {@code authorization} operations.
         *
         * @return the operations
         */
        public Authorization.WithRawResponse authorization() {
            return authorization.withRawResponse();
        }

        /**
         * The {@code backup_targets} operations.
         *
         * @return the operations
         */
        public BackupTargets.WithRawResponse backupTargets() {
            return backupTargets.withRawResponse();
        }

        /**
         * The {@code bifrost} operations.
         *
         * @return the operations
         */
        public Bifrost.WithRawResponse bifrost() {
            return bifrost.withRawResponse();
        }

        /**
         * The {@code buckets} operations.
         *
         * @return the operations
         */
        public Buckets.WithRawResponse buckets() {
            return buckets.withRawResponse();
        }

        /**
         * The {@code changelogs} operations.
         *
         * @return the operations
         */
        public Changelogs.WithRawResponse changelogs() {
            return changelogs.withRawResponse();
        }

        /**
         * The {@code check_name_availability} operations.
         *
         * @return the operations
         */
        public CheckNameAvailability.WithRawResponse checkNameAvailability() {
            return checkNameAvailability.withRawResponse();
        }

        /**
         * The {@code ci_runners} operations.
         *
         * @return the operations
         */
        public CiRunners.WithRawResponse ciRunners() {
            return ciRunners.withRawResponse();
        }

        /**
         * The {@code cli} operations.
         *
         * @return the operations
         */
        public Cli.WithRawResponse cli() {
            return cli.withRawResponse();
        }

        /**
         * The {@code code} operations.
         *
         * @return the operations
         */
        public Code.WithRawResponse code() {
            return code.withRawResponse();
        }

        /**
         * The {@code compute_docks} operations.
         *
         * @return the operations
         */
        public ComputeDocks.WithRawResponse computeDocks() {
            return computeDocks.withRawResponse();
        }

        /**
         * The {@code console_config} operations.
         *
         * @return the operations
         */
        public ConsoleConfig.WithRawResponse consoleConfig() {
            return consoleConfig.withRawResponse();
        }

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public ContainerApps.WithRawResponse containerApps() {
            return containerApps.withRawResponse();
        }

        /**
         * The {@code container_apps_git_source} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSource.WithRawResponse containerAppsGitSource() {
            return containerAppsGitSource.withRawResponse();
        }

        /**
         * The {@code converters} operations.
         *
         * @return the operations
         */
        public Converters.WithRawResponse converters() {
            return converters.withRawResponse();
        }

        /**
         * The {@code crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table}
         * operations.
         *
         * @return the operations
         */
        public CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable.WithRawResponse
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
        public CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers.WithRawResponse
                crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers() {
            return crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers
                    .withRawResponse();
        }

        /**
         * The {@code create_invitation} operations.
         *
         * @return the operations
         */
        public CreateInvitation.WithRawResponse createInvitation() {
            return createInvitation.withRawResponse();
        }

        /**
         * The {@code create_invitation_link} operations.
         *
         * @return the operations
         */
        public CreateInvitationLink.WithRawResponse createInvitationLink() {
            return createInvitationLink.withRawResponse();
        }

        /**
         * The {@code create_signup_request} operations.
         *
         * @return the operations
         */
        public CreateSignupRequest.WithRawResponse createSignupRequest() {
            return createSignupRequest.withRawResponse();
        }

        /**
         * The {@code dashboards} operations.
         *
         * @return the operations
         */
        public Dashboards.WithRawResponse dashboards() {
            return dashboards.withRawResponse();
        }

        /**
         * The {@code data_docks} operations.
         *
         * @return the operations
         */
        public DataDocks.WithRawResponse dataDocks() {
            return dataDocks.withRawResponse();
        }

        /**
         * The {@code decisions} operations.
         *
         * @return the operations
         */
        public Decisions.WithRawResponse decisions() {
            return decisions.withRawResponse();
        }

        /**
         * The {@code decline_invitation} operations.
         *
         * @return the operations
         */
        public DeclineInvitation.WithRawResponse declineInvitation() {
            return declineInvitation.withRawResponse();
        }

        /**
         * The {@code deferred_inference} operations.
         *
         * @return the operations
         */
        public DeferredInference.WithRawResponse deferredInference() {
            return deferredInference.withRawResponse();
        }

        /**
         * The {@code dev_workstations} operations.
         *
         * @return the operations
         */
        public DevWorkstations.WithRawResponse devWorkstations() {
            return devWorkstations.withRawResponse();
        }

        /**
         * The {@code dev_workstations_agent_chat} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChat.WithRawResponse devWorkstationsAgentChat() {
            return devWorkstationsAgentChat.withRawResponse();
        }

        /**
         * The {@code dev_workstations_ai} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAi.WithRawResponse devWorkstationsAi() {
            return devWorkstationsAi.withRawResponse();
        }

        /**
         * The {@code dev_workstations_audit} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAudit.WithRawResponse devWorkstationsAudit() {
            return devWorkstationsAudit.withRawResponse();
        }

        /**
         * The {@code dev_workstations_egress_flows} operations.
         *
         * @return the operations
         */
        public DevWorkstationsEgressFlows.WithRawResponse devWorkstationsEgressFlows() {
            return devWorkstationsEgressFlows.withRawResponse();
        }

        /**
         * The {@code dev_workstations_files} operations.
         *
         * @return the operations
         */
        public DevWorkstationsFiles.WithRawResponse devWorkstationsFiles() {
            return devWorkstationsFiles.withRawResponse();
        }

        /**
         * The {@code dev_workstations_forgejo} operations.
         *
         * @return the operations
         */
        public DevWorkstationsForgejo.WithRawResponse devWorkstationsForgejo() {
            return devWorkstationsForgejo.withRawResponse();
        }

        /**
         * The {@code dev_workstations_git_ops} operations.
         *
         * @return the operations
         */
        public DevWorkstationsGitOps.WithRawResponse devWorkstationsGitOps() {
            return devWorkstationsGitOps.withRawResponse();
        }

        /**
         * The {@code dev_workstations_metrics} operations.
         *
         * @return the operations
         */
        public DevWorkstationsMetrics.WithRawResponse devWorkstationsMetrics() {
            return devWorkstationsMetrics.withRawResponse();
        }

        /**
         * The {@code dev_workstations_preview_ports} operations.
         *
         * @return the operations
         */
        public DevWorkstationsPreviewPorts.WithRawResponse devWorkstationsPreviewPorts() {
            return devWorkstationsPreviewPorts.withRawResponse();
        }

        /**
         * The {@code dev_workstations_preview_proxy} operations.
         *
         * @return the operations
         */
        public DevWorkstationsPreviewProxy.WithRawResponse devWorkstationsPreviewProxy() {
            return devWorkstationsPreviewProxy.withRawResponse();
        }

        /**
         * The {@code dev_workstations_repositories} operations.
         *
         * @return the operations
         */
        public DevWorkstationsRepositories.WithRawResponse devWorkstationsRepositories() {
            return devWorkstationsRepositories.withRawResponse();
        }

        /**
         * The {@code dev_workstations_scm} operations.
         *
         * @return the operations
         */
        public DevWorkstationsScm.WithRawResponse devWorkstationsScm() {
            return devWorkstationsScm.withRawResponse();
        }

        /**
         * The {@code dev_workstations_scm_credential} operations.
         *
         * @return the operations
         */
        public DevWorkstationsScmCredential.WithRawResponse devWorkstationsScmCredential() {
            return devWorkstationsScmCredential.withRawResponse();
        }

        /**
         * The {@code dev_workstations_skill_registries} operations.
         *
         * @return the operations
         */
        public DevWorkstationsSkillRegistries.WithRawResponse devWorkstationsSkillRegistries() {
            return devWorkstationsSkillRegistries.withRawResponse();
        }

        /**
         * The {@code domain_verifications} operations.
         *
         * @return the operations
         */
        public DomainVerifications.WithRawResponse domainVerifications() {
            return domainVerifications.withRawResponse();
        }

        /**
         * The {@code egress} operations.
         *
         * @return the operations
         */
        public Egress.WithRawResponse egress() {
            return egress.withRawResponse();
        }

        /**
         * The {@code faker_create_schema} operations.
         *
         * @return the operations
         */
        public FakerCreateSchema.WithRawResponse fakerCreateSchema() {
            return fakerCreateSchema.withRawResponse();
        }

        /**
         * The {@code faker_create_table} operations.
         *
         * @return the operations
         */
        public FakerCreateTable.WithRawResponse fakerCreateTable() {
            return fakerCreateTable.withRawResponse();
        }

        /**
         * The {@code faker_create_table_structured} operations.
         *
         * @return the operations
         */
        public FakerCreateTableStructured.WithRawResponse fakerCreateTableStructured() {
            return fakerCreateTableStructured.withRawResponse();
        }

        /**
         * The {@code faker_delete_schema} operations.
         *
         * @return the operations
         */
        public FakerDeleteSchema.WithRawResponse fakerDeleteSchema() {
            return fakerDeleteSchema.withRawResponse();
        }

        /**
         * The {@code faker_delete_schema_preview} operations.
         *
         * @return the operations
         */
        public FakerDeleteSchemaPreview.WithRawResponse fakerDeleteSchemaPreview() {
            return fakerDeleteSchemaPreview.withRawResponse();
        }

        /**
         * The {@code faker_delete_table} operations.
         *
         * @return the operations
         */
        public FakerDeleteTable.WithRawResponse fakerDeleteTable() {
            return fakerDeleteTable.withRawResponse();
        }

        /**
         * The {@code faker_delete_table_preview} operations.
         *
         * @return the operations
         */
        public FakerDeleteTablePreview.WithRawResponse fakerDeleteTablePreview() {
            return fakerDeleteTablePreview.withRawResponse();
        }

        /**
         * The {@code faker_get_field_types} operations.
         *
         * @return the operations
         */
        public FakerGetFieldTypes.WithRawResponse fakerGetFieldTypes() {
            return fakerGetFieldTypes.withRawResponse();
        }

        /**
         * The {@code faker_get_schemas} operations.
         *
         * @return the operations
         */
        public FakerGetSchemas.WithRawResponse fakerGetSchemas() {
            return fakerGetSchemas.withRawResponse();
        }

        /**
         * The {@code faker_get_table} operations.
         *
         * @return the operations
         */
        public FakerGetTable.WithRawResponse fakerGetTable() {
            return fakerGetTable.withRawResponse();
        }

        /**
         * The {@code faker_get_tables} operations.
         *
         * @return the operations
         */
        public FakerGetTables.WithRawResponse fakerGetTables() {
            return fakerGetTables.withRawResponse();
        }

        /**
         * The {@code faker_update_table} operations.
         *
         * @return the operations
         */
        public FakerUpdateTable.WithRawResponse fakerUpdateTable() {
            return fakerUpdateTable.withRawResponse();
        }

        /**
         * The {@code flink_artifacts} operations.
         *
         * @return the operations
         */
        public FlinkArtifacts.WithRawResponse flinkArtifacts() {
            return flinkArtifacts.withRawResponse();
        }

        /**
         * The {@code flink_deployments} operations.
         *
         * @return the operations
         */
        public FlinkDeployments.WithRawResponse flinkDeployments() {
            return flinkDeployments.withRawResponse();
        }

        /**
         * The {@code flink_jobs} operations.
         *
         * @return the operations
         */
        public FlinkJobs.WithRawResponse flinkJobs() {
            return flinkJobs.withRawResponse();
        }

        /**
         * The {@code flink_savepoints} operations.
         *
         * @return the operations
         */
        public FlinkSavepoints.WithRawResponse flinkSavepoints() {
            return flinkSavepoints.withRawResponse();
        }

        /**
         * The {@code flink_sql} operations.
         *
         * @return the operations
         */
        public FlinkSql.WithRawResponse flinkSql() {
            return flinkSql.withRawResponse();
        }

        /**
         * The {@code forgejo_runners} operations.
         *
         * @return the operations
         */
        public ForgejoRunners.WithRawResponse forgejoRunners() {
            return forgejoRunners.withRawResponse();
        }

        /**
         * The {@code get_data_container} operations.
         *
         * @return the operations
         */
        public GetDataContainer.WithRawResponse getDataContainer() {
            return getDataContainer.withRawResponse();
        }

        /**
         * The {@code get_invitation_access} operations.
         *
         * @return the operations
         */
        public GetInvitationAccess.WithRawResponse getInvitationAccess() {
            return getInvitationAccess.withRawResponse();
        }

        /**
         * The {@code get_invitation_preview} operations.
         *
         * @return the operations
         */
        public GetInvitationPreview.WithRawResponse getInvitationPreview() {
            return getInvitationPreview.withRawResponse();
        }

        /**
         * The {@code get_signup_page_copy} operations.
         *
         * @return the operations
         */
        public GetSignupPageCopy.WithRawResponse getSignupPageCopy() {
            return getSignupPageCopy.withRawResponse();
        }

        /**
         * The {@code get_signup_page_settings} operations.
         *
         * @return the operations
         */
        public GetSignupPageSettings.WithRawResponse getSignupPageSettings() {
            return getSignupPageSettings.withRawResponse();
        }

        /**
         * The {@code git_hub_runners} operations.
         *
         * @return the operations
         */
        public GitHubRunners.WithRawResponse gitHubRunners() {
            return gitHubRunners.withRawResponse();
        }

        /**
         * The {@code handlers} operations.
         *
         * @return the operations
         */
        public Handlers.WithRawResponse handlers() {
            return handlers.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public Harbors.WithRawResponse harbors() {
            return harbors.withRawResponse();
        }

        /**
         * The {@code helm_conversion} operations.
         *
         * @return the operations
         */
        public HelmConversion.WithRawResponse helmConversion() {
            return helmConversion.withRawResponse();
        }

        /**
         * The {@code hf_key_value_caches} operations.
         *
         * @return the operations
         */
        public HfKeyValueCaches.WithRawResponse hfKeyValueCaches() {
            return hfKeyValueCaches.withRawResponse();
        }

        /**
         * The {@code hf_rabbit_mqs} operations.
         *
         * @return the operations
         */
        public HfRabbitMqs.WithRawResponse hfRabbitMqs() {
            return hfRabbitMqs.withRawResponse();
        }

        /**
         * The {@code iceberg_create_iceberg_data_container} operations.
         *
         * @return the operations
         */
        public IcebergCreateIcebergDataContainer.WithRawResponse
                icebergCreateIcebergDataContainer() {
            return icebergCreateIcebergDataContainer.withRawResponse();
        }

        /**
         * The {@code iceberg_create_schema} operations.
         *
         * @return the operations
         */
        public IcebergCreateSchema.WithRawResponse icebergCreateSchema() {
            return icebergCreateSchema.withRawResponse();
        }

        /**
         * The {@code iceberg_create_table} operations.
         *
         * @return the operations
         */
        public IcebergCreateTable.WithRawResponse icebergCreateTable() {
            return icebergCreateTable.withRawResponse();
        }

        /**
         * The {@code iceberg_delete_schema} operations.
         *
         * @return the operations
         */
        public IcebergDeleteSchema.WithRawResponse icebergDeleteSchema() {
            return icebergDeleteSchema.withRawResponse();
        }

        /**
         * The {@code iceberg_delete_table} operations.
         *
         * @return the operations
         */
        public IcebergDeleteTable.WithRawResponse icebergDeleteTable() {
            return icebergDeleteTable.withRawResponse();
        }

        /**
         * The {@code iceberg_get_iceberg_data_container} operations.
         *
         * @return the operations
         */
        public IcebergGetIcebergDataContainer.WithRawResponse icebergGetIcebergDataContainer() {
            return icebergGetIcebergDataContainer.withRawResponse();
        }

        /**
         * The {@code iceberg_get_schemas} operations.
         *
         * @return the operations
         */
        public IcebergGetSchemas.WithRawResponse icebergGetSchemas() {
            return icebergGetSchemas.withRawResponse();
        }

        /**
         * The {@code iceberg_get_table_columns} operations.
         *
         * @return the operations
         */
        public IcebergGetTableColumns.WithRawResponse icebergGetTableColumns() {
            return icebergGetTableColumns.withRawResponse();
        }

        /**
         * The {@code iceberg_get_tables} operations.
         *
         * @return the operations
         */
        public IcebergGetTables.WithRawResponse icebergGetTables() {
            return icebergGetTables.withRawResponse();
        }

        /**
         * The {@code iceberg_health} operations.
         *
         * @return the operations
         */
        public IcebergHealth.WithRawResponse icebergHealth() {
            return icebergHealth.withRawResponse();
        }

        /**
         * The {@code iceberg_optimize} operations.
         *
         * @return the operations
         */
        public IcebergOptimize.WithRawResponse icebergOptimize() {
            return icebergOptimize.withRawResponse();
        }

        /**
         * The {@code identity_providers} operations.
         *
         * @return the operations
         */
        public IdentityProviders.WithRawResponse identityProviders() {
            return identityProviders.withRawResponse();
        }

        /**
         * The {@code image_trust} operations.
         *
         * @return the operations
         */
        public ImageTrust.WithRawResponse imageTrust() {
            return imageTrust.withRawResponse();
        }

        /**
         * The {@code inventory} operations.
         *
         * @return the operations
         */
        public Inventory.WithRawResponse inventory() {
            return inventory.withRawResponse();
        }

        /**
         * The {@code kafka_accesses} operations.
         *
         * @return the operations
         */
        public KafkaAccesses.WithRawResponse kafkaAccesses() {
            return kafkaAccesses.withRawResponse();
        }

        /**
         * The {@code kafka_clients} operations.
         *
         * @return the operations
         */
        public KafkaClients.WithRawResponse kafkaClients() {
            return kafkaClients.withRawResponse();
        }

        /**
         * The {@code kafka_consumer_groups} operations.
         *
         * @return the operations
         */
        public KafkaConsumerGroups.WithRawResponse kafkaConsumerGroups() {
            return kafkaConsumerGroups.withRawResponse();
        }

        /**
         * The {@code kafka_messages} operations.
         *
         * @return the operations
         */
        public KafkaMessages.WithRawResponse kafkaMessages() {
            return kafkaMessages.withRawResponse();
        }

        /**
         * The {@code kafka_replication} operations.
         *
         * @return the operations
         */
        public KafkaReplication.WithRawResponse kafkaReplication() {
            return kafkaReplication.withRawResponse();
        }

        /**
         * The {@code kafka_schemas} operations.
         *
         * @return the operations
         */
        public KafkaSchemas.WithRawResponse kafkaSchemas() {
            return kafkaSchemas.withRawResponse();
        }

        /**
         * The {@code kafka_services} operations.
         *
         * @return the operations
         */
        public KafkaServices.WithRawResponse kafkaServices() {
            return kafkaServices.withRawResponse();
        }

        /**
         * The {@code kafka_topics} operations.
         *
         * @return the operations
         */
        public KafkaTopics.WithRawResponse kafkaTopics() {
            return kafkaTopics.withRawResponse();
        }

        /**
         * The {@code list_identity_providers} operations.
         *
         * @return the operations
         */
        public ListIdentityProviders.WithRawResponse listIdentityProviders() {
            return listIdentityProviders.withRawResponse();
        }

        /**
         * The {@code list_invitations} operations.
         *
         * @return the operations
         */
        public ListInvitations.WithRawResponse listInvitations() {
            return listInvitations.withRawResponse();
        }

        /**
         * The {@code llm_credits} operations.
         *
         * @return the operations
         */
        public LlmCredits.WithRawResponse llmCredits() {
            return llmCredits.withRawResponse();
        }

        /**
         * The {@code llm_token_budgets} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgets.WithRawResponse llmTokenBudgets() {
            return llmTokenBudgets.withRawResponse();
        }

        /**
         * The {@code log_investigations} operations.
         *
         * @return the operations
         */
        public LogInvestigations.WithRawResponse logInvestigations() {
            return logInvestigations.withRawResponse();
        }

        /**
         * The {@code managed_postgre_sq_ls} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLs.WithRawResponse managedPostgreSqLs() {
            return managedPostgreSqLs.withRawResponse();
        }

        /**
         * The {@code managed_postgre_sql_users} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqlUsers.WithRawResponse managedPostgreSqlUsers() {
            return managedPostgreSqlUsers.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_backups} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlBackups.WithRawResponse managedPostgresqlBackups() {
            return managedPostgresqlBackups.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_identity_login} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlIdentityLogin.WithRawResponse managedPostgresqlIdentityLogin() {
            return managedPostgresqlIdentityLogin.withRawResponse();
        }

        /**
         * The {@code managed_postgresql_imports} operations.
         *
         * @return the operations
         */
        public ManagedPostgresqlImports.WithRawResponse managedPostgresqlImports() {
            return managedPostgresqlImports.withRawResponse();
        }

        /**
         * The {@code manifests} operations.
         *
         * @return the operations
         */
        public Manifests.WithRawResponse manifests() {
            return manifests.withRawResponse();
        }

        /**
         * The {@code model_catalog} operations.
         *
         * @return the operations
         */
        public ModelCatalog.WithRawResponse modelCatalog() {
            return modelCatalog.withRawResponse();
        }

        /**
         * The {@code model_serving} operations.
         *
         * @return the operations
         */
        public ModelServing.WithRawResponse modelServing() {
            return modelServing.withRawResponse();
        }

        /**
         * The {@code monitoring} operations.
         *
         * @return the operations
         */
        public Monitoring.WithRawResponse monitoring() {
            return monitoring.withRawResponse();
        }

        /**
         * The {@code network_map} operations.
         *
         * @return the operations
         */
        public NetworkMap.WithRawResponse networkMap() {
            return networkMap.withRawResponse();
        }

        /**
         * The {@code nextflow} operations.
         *
         * @return the operations
         */
        public Nextflow.WithRawResponse nextflow() {
            return nextflow.withRawResponse();
        }

        /**
         * The {@code ontology} operations.
         *
         * @return the operations
         */
        public Ontology.WithRawResponse ontology() {
            return ontology.withRawResponse();
        }

        /**
         * The {@code open_data} operations.
         *
         * @return the operations
         */
        public OpenData.WithRawResponse openData() {
            return openData.withRawResponse();
        }

        /**
         * The {@code org_storage} operations.
         *
         * @return the operations
         */
        public OrgStorage.WithRawResponse orgStorage() {
            return orgStorage.withRawResponse();
        }

        /**
         * The {@code organization_features} operations.
         *
         * @return the operations
         */
        public OrganizationFeatures.WithRawResponse organizationFeatures() {
            return organizationFeatures.withRawResponse();
        }

        /**
         * The {@code organizations} operations.
         *
         * @return the operations
         */
        public Organizations.WithRawResponse organizations() {
            return organizations.withRawResponse();
        }

        /**
         * The {@code orgs} operations.
         *
         * @return the operations
         */
        public Orgs.WithRawResponse orgs() {
            return orgs.withRawResponse();
        }

        /**
         * The {@code petite_requete} operations.
         *
         * @return the operations
         */
        public PetiteRequete.WithRawResponse petiteRequete() {
            return petiteRequete.withRawResponse();
        }

        /**
         * The {@code pipelines} operations.
         *
         * @return the operations
         */
        public Pipelines.WithRawResponse pipelines() {
            return pipelines.withRawResponse();
        }

        /**
         * The {@code placement_groups} operations.
         *
         * @return the operations
         */
        public PlacementGroups.WithRawResponse placementGroups() {
            return placementGroups.withRawResponse();
        }

        /**
         * The {@code postgresql_create_postgresql_data_container} operations.
         *
         * @return the operations
         */
        public PostgresqlCreatePostgresqlDataContainer.WithRawResponse
                postgresqlCreatePostgresqlDataContainer() {
            return postgresqlCreatePostgresqlDataContainer.withRawResponse();
        }

        /**
         * The {@code postgresql_get_postgresql_data_container} operations.
         *
         * @return the operations
         */
        public PostgresqlGetPostgresqlDataContainer.WithRawResponse
                postgresqlGetPostgresqlDataContainer() {
            return postgresqlGetPostgresqlDataContainer.withRawResponse();
        }

        /**
         * The {@code quotas} operations.
         *
         * @return the operations
         */
        public Quotas.WithRawResponse quotas() {
            return quotas.withRawResponse();
        }

        /**
         * The {@code red_team} operations.
         *
         * @return the operations
         */
        public RedTeam.WithRawResponse redTeam() {
            return redTeam.withRawResponse();
        }

        /**
         * The {@code redeem_invitation} operations.
         *
         * @return the operations
         */
        public RedeemInvitation.WithRawResponse redeemInvitation() {
            return redeemInvitation.withRawResponse();
        }

        /**
         * The {@code register_invitation} operations.
         *
         * @return the operations
         */
        public RegisterInvitation.WithRawResponse registerInvitation() {
            return registerInvitation.withRawResponse();
        }

        /**
         * The {@code registries} operations.
         *
         * @return the operations
         */
        public Registries.WithRawResponse registries() {
            return registries.withRawResponse();
        }

        /**
         * The {@code registry_projects} operations.
         *
         * @return the operations
         */
        public RegistryProjects.WithRawResponse registryProjects() {
            return registryProjects.withRawResponse();
        }

        /**
         * The {@code registry_views} operations.
         *
         * @return the operations
         */
        public RegistryViews.WithRawResponse registryViews() {
            return registryViews.withRawResponse();
        }

        /**
         * The {@code resend_invitation} operations.
         *
         * @return the operations
         */
        public ResendInvitation.WithRawResponse resendInvitation() {
            return resendInvitation.withRawResponse();
        }

        /**
         * The {@code revoke_invitation} operations.
         *
         * @return the operations
         */
        public RevokeInvitation.WithRawResponse revokeInvitation() {
            return revokeInvitation.withRawResponse();
        }

        /**
         * The {@code s3_long_lived_keys} operations.
         *
         * @return the operations
         */
        public S3LongLivedKeys.WithRawResponse s3LongLivedKeys() {
            return s3LongLivedKeys.withRawResponse();
        }

        /**
         * The {@code s3_sessions} operations.
         *
         * @return the operations
         */
        public S3Sessions.WithRawResponse s3Sessions() {
            return s3Sessions.withRawResponse();
        }

        /**
         * The {@code sapience_resources} operations.
         *
         * @return the operations
         */
        public SapienceResources.WithRawResponse sapienceResources() {
            return sapienceResources.withRawResponse();
        }

        /**
         * The {@code secrets} operations.
         *
         * @return the operations
         */
        public Secrets.WithRawResponse secrets() {
            return secrets.withRawResponse();
        }

        /**
         * The {@code security} operations.
         *
         * @return the operations
         */
        public Security.WithRawResponse security() {
            return security.withRawResponse();
        }

        /**
         * The {@code security_policies} operations.
         *
         * @return the operations
         */
        public SecurityPolicies.WithRawResponse securityPolicies() {
            return securityPolicies.withRawResponse();
        }

        /**
         * The {@code service_accounts} operations.
         *
         * @return the operations
         */
        public ServiceAccounts.WithRawResponse serviceAccounts() {
            return serviceAccounts.withRawResponse();
        }

        /**
         * The {@code service_links} operations.
         *
         * @return the operations
         */
        public ServiceLinks.WithRawResponse serviceLinks() {
            return serviceLinks.withRawResponse();
        }

        /**
         * The {@code sftp} operations.
         *
         * @return the operations
         */
        public Sftp.WithRawResponse sftp() {
            return sftp.withRawResponse();
        }

        /**
         * The {@code shared_models} operations.
         *
         * @return the operations
         */
        public SharedModels.WithRawResponse sharedModels() {
            return sharedModels.withRawResponse();
        }

        /**
         * The {@code stream_connectors} operations.
         *
         * @return the operations
         */
        public StreamConnectors.WithRawResponse streamConnectors() {
            return streamConnectors.withRawResponse();
        }

        /**
         * The {@code super_catalog_exposure_handlers} operations.
         *
         * @return the operations
         */
        public SuperCatalogExposureHandlers.WithRawResponse superCatalogExposureHandlers() {
            return superCatalogExposureHandlers.withRawResponse();
        }

        /**
         * The {@code super_catalog_handlers} operations.
         *
         * @return the operations
         */
        public SuperCatalogHandlers.WithRawResponse superCatalogHandlers() {
            return superCatalogHandlers.withRawResponse();
        }

        /**
         * The {@code super_data_access_handlers} operations.
         *
         * @return the operations
         */
        public SuperDataAccessHandlers.WithRawResponse superDataAccessHandlers() {
            return superDataAccessHandlers.withRawResponse();
        }

        /**
         * The {@code super_internet_exposure_handlers} operations.
         *
         * @return the operations
         */
        public SuperInternetExposureHandlers.WithRawResponse superInternetExposureHandlers() {
            return superInternetExposureHandlers.withRawResponse();
        }

        /**
         * The {@code super_organizations_list_users} operations.
         *
         * @return the operations
         */
        public SuperOrganizationsListUsers.WithRawResponse superOrganizationsListUsers() {
            return superOrganizationsListUsers.withRawResponse();
        }

        /**
         * The {@code super_resource_groups_handlers} operations.
         *
         * @return the operations
         */
        public SuperResourceGroupsHandlers.WithRawResponse superResourceGroupsHandlers() {
            return superResourceGroupsHandlers.withRawResponse();
        }

        /**
         * The {@code super_search_handlers} operations.
         *
         * @return the operations
         */
        public SuperSearchHandlers.WithRawResponse superSearchHandlers() {
            return superSearchHandlers.withRawResponse();
        }

        /**
         * The {@code support} operations.
         *
         * @return the operations
         */
        public Support.WithRawResponse support() {
            return support.withRawResponse();
        }

        /**
         * The {@code table_classifications} operations.
         *
         * @return the operations
         */
        public TableClassifications.WithRawResponse tableClassifications() {
            return tableClassifications.withRawResponse();
        }

        /**
         * The {@code tags} operations.
         *
         * @return the operations
         */
        public Tags.WithRawResponse tags() {
            return tags.withRawResponse();
        }

        /**
         * The {@code terraform_registry} operations.
         *
         * @return the operations
         */
        public TerraformRegistry.WithRawResponse terraformRegistry() {
            return terraformRegistry.withRawResponse();
        }

        /**
         * The {@code token_usage} operations.
         *
         * @return the operations
         */
        public TokenUsage.WithRawResponse tokenUsage() {
            return tokenUsage.withRawResponse();
        }

        /**
         * The {@code tool_servers} operations.
         *
         * @return the operations
         */
        public ToolServers.WithRawResponse toolServers() {
            return toolServers.withRawResponse();
        }

        /**
         * The {@code trino_connectors} operations.
         *
         * @return the operations
         */
        public TrinoConnectors.WithRawResponse trinoConnectors() {
            return trinoConnectors.withRawResponse();
        }

        /**
         * The {@code unified_catalog} operations.
         *
         * @return the operations
         */
        public UnifiedCatalog.WithRawResponse unifiedCatalog() {
            return unifiedCatalog.withRawResponse();
        }

        /**
         * The {@code update_invitation_access} operations.
         *
         * @return the operations
         */
        public UpdateInvitationAccess.WithRawResponse updateInvitationAccess() {
            return updateInvitationAccess.withRawResponse();
        }

        /**
         * The {@code user_attributes} operations.
         *
         * @return the operations
         */
        public UserAttributes.WithRawResponse userAttributes() {
            return userAttributes.withRawResponse();
        }

        /**
         * The {@code user_pools} operations.
         *
         * @return the operations
         */
        public UserPools.WithRawResponse userPools() {
            return userPools.withRawResponse();
        }

        /**
         * The {@code verify_signup_request} operations.
         *
         * @return the operations
         */
        public VerifySignupRequest.WithRawResponse verifySignupRequest() {
            return verifySignupRequest.withRawResponse();
        }

        /**
         * The {@code virtual_desktops} operations.
         *
         * @return the operations
         */
        public VirtualDesktops.WithRawResponse virtualDesktops() {
            return virtualDesktops.withRawResponse();
        }

        /**
         * The {@code virtual_machine_users} operations.
         *
         * @return the operations
         */
        public VirtualMachineUsers.WithRawResponse virtualMachineUsers() {
            return virtualMachineUsers.withRawResponse();
        }

        /**
         * The {@code virtual_machines} operations.
         *
         * @return the operations
         */
        public VirtualMachines.WithRawResponse virtualMachines() {
            return virtualMachines.withRawResponse();
        }

        /**
         * The {@code volume_backends} operations.
         *
         * @return the operations
         */
        public VolumeBackends.WithRawResponse volumeBackends() {
            return volumeBackends.withRawResponse();
        }

        /**
         * The {@code volume_backups} operations.
         *
         * @return the operations
         */
        public VolumeBackups.WithRawResponse volumeBackups() {
            return volumeBackups.withRawResponse();
        }

        /**
         * The {@code volumes} operations.
         *
         * @return the operations
         */
        public Volumes.WithRawResponse volumes() {
            return volumes.withRawResponse();
        }

        /**
         * The {@code workload_security} operations.
         *
         * @return the operations
         */
        public WorkloadSecurity.WithRawResponse workloadSecurity() {
            return workloadSecurity.withRawResponse();
        }

        /**
         * The {@code workstation_templates} operations.
         *
         * @return the operations
         */
        public WorkstationTemplates.WithRawResponse workstationTemplates() {
            return workstationTemplates.withRawResponse();
        }

        /**
         * The {@code yggdrasil} operations.
         *
         * @return the operations
         */
        public Yggdrasil.WithRawResponse yggdrasil() {
            return yggdrasil.withRawResponse();
        }
    }
}
