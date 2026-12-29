// this file is @generated
//! The `Hyperfluid` client and its builder.

use std::{fmt, sync::Arc, time::Duration};

use hyper_util::client::legacy::connect::Connect;

use super::{
    middleware::{Middleware, Middlewares},
    HttpClient,
};
use crate::{error::Error, request::Failure, Configuration};

use super::auth_schemes::{Credentials, Scheme, Security};

const CRATE_VERSION: &str = env!("CARGO_PKG_VERSION");
const DEFAULT_BASE_URL: Option<&str> = None;
const API_KEY_ENV: &str = "HYPERFLUID_API_KEY";
const BASE_URL_ENV: &str = "HYPERFLUID_BASE_URL";
static SECURITY_SCHEMES: &[(&str, Scheme)] = &[("bearer", Scheme::Bearer)];

static DEFAULT_SECURITY: Security = &[&["bearer"]];

/// The `Hyperfluid` API client, cheap to clone: clones share their connections.
///
/// ```no_run
/// use hyperfluid::api::Hyperfluid;
///
/// # async fn example() -> Result<(), hyperfluid::error::Error> {
/// // The token from `HYPERFLUID_API_KEY`, the base URL from `HYPERFLUID_BASE_URL`
/// let client = Hyperfluid::from_env()?;
/// let client = Hyperfluid::builder()
///     .token("your-api-key")
///     .base_url("https://api.example.com")
///     .timeout(std::time::Duration::from_secs(20))
///     .max_retries(3)
///     .build()?;
/// # Ok(())
/// # }
/// ```
#[derive(Clone)]
pub struct Hyperfluid {
    pub(super) cfg: Arc<Configuration>,
}

impl Hyperfluid {
    /// A client sending `token`, with the default settings.
    ///
    /// # Errors
    ///
    /// See [`HyperfluidBuilder::build`].
    pub fn new(token: impl Into<String>) -> Result<Self, Error> {
        Self::builder().token(token).build()
    }

    /// A client configured from the environment: the token from `HYPERFLUID_API_KEY`,
    /// and the base URL from `HYPERFLUID_BASE_URL`.
    ///
    /// # Errors
    ///
    /// See [`HyperfluidBuilder::build`].
    pub fn from_env() -> Result<Self, Error> {
        HyperfluidBuilder::from_env().build()
    }

    /// A builder of a client, to set its token, base URL, timeout, retries, headers or HTTP
    /// client. It reads no environment variable, unlike [`HyperfluidBuilder::from_env`].
    pub fn builder() -> HyperfluidBuilder {
        HyperfluidBuilder::default()
    }

    /// The same client sending another token, sharing its connections.
    #[must_use]
    pub fn with_token(&self, token: impl Into<String>) -> Self {
        let cfg = Arc::new(Configuration {
            base_path: self.cfg.base_path.clone(),
            user_agent: self.cfg.user_agent.clone(),
            bearer_access_token: Some(token.into()),
            client: self.cfg.client.clone(),
            timeout: self.cfg.timeout,
            max_retries: self.cfg.max_retries,
            middleware: self.cfg.middleware.clone(),
            headers: self.cfg.headers.clone(),
            credentials: self.cfg.credentials.clone(),
        });

        Self { cfg }
    }

    /// The accept invitation API.
    #[must_use]
    pub fn accept_invitation(&self) -> super::AcceptInvitation {
        super::AcceptInvitation::new(self.cfg.clone())
    }

    /// The access requests API.
    #[must_use]
    pub fn access_requests(&self) -> super::AccessRequests {
        super::AccessRequests::new(self.cfg.clone())
    }

    /// The account API.
    #[must_use]
    pub fn account(&self) -> super::Account {
        super::Account::new(self.cfg.clone())
    }

    /// The agent verdicts API.
    #[must_use]
    pub fn agent_verdicts(&self) -> super::AgentVerdicts {
        super::AgentVerdicts::new(self.cfg.clone())
    }

    /// The ai agents API.
    #[must_use]
    pub fn ai_agents(&self) -> super::AiAgents {
        super::AiAgents::new(self.cfg.clone())
    }

    /// The airflow connections API.
    #[must_use]
    pub fn airflow_connections(&self) -> super::AirflowConnections {
        super::AirflowConnections::new(self.cfg.clone())
    }

    /// The airflows API.
    #[must_use]
    pub fn airflows(&self) -> super::Airflows {
        super::Airflows::new(self.cfg.clone())
    }

    /// The alert rule templates API.
    #[must_use]
    pub fn alert_rule_templates(&self) -> super::AlertRuleTemplates {
        super::AlertRuleTemplates::new(self.cfg.clone())
    }

    /// The alert rules API.
    #[must_use]
    pub fn alert_rules(&self) -> super::AlertRules {
        super::AlertRules::new(self.cfg.clone())
    }

    /// The alerting matrix bots API.
    #[must_use]
    pub fn alerting_matrix_bots(&self) -> super::AlertingMatrixBots {
        super::AlertingMatrixBots::new(self.cfg.clone())
    }

    /// The alerting settings API.
    #[must_use]
    pub fn alerting_settings(&self) -> super::AlertingSettings {
        super::AlertingSettings::new(self.cfg.clone())
    }

    /// The api keys API.
    #[must_use]
    pub fn api_keys(&self) -> super::ApiKeys {
        super::ApiKeys::new(self.cfg.clone())
    }

    /// The app instances API.
    #[must_use]
    pub fn app_instances(&self) -> super::AppInstances {
        super::AppInstances::new(self.cfg.clone())
    }

    /// The app templates API.
    #[must_use]
    pub fn app_templates(&self) -> super::AppTemplates {
        super::AppTemplates::new(self.cfg.clone())
    }

    /// The argo cd API.
    #[must_use]
    pub fn argo_cd(&self) -> super::ArgoCd {
        super::ArgoCd::new(self.cfg.clone())
    }

    /// The atlas API.
    #[must_use]
    pub fn atlas(&self) -> super::Atlas {
        super::Atlas::new(self.cfg.clone())
    }

    /// The audit logs API.
    #[must_use]
    pub fn audit_logs(&self) -> super::AuditLogs {
        super::AuditLogs::new(self.cfg.clone())
    }

    /// The authorization API.
    #[must_use]
    pub fn authorization(&self) -> super::Authorization {
        super::Authorization::new(self.cfg.clone())
    }

    /// The backup targets API.
    #[must_use]
    pub fn backup_targets(&self) -> super::BackupTargets {
        super::BackupTargets::new(self.cfg.clone())
    }

    /// The bifrost API.
    #[must_use]
    pub fn bifrost(&self) -> super::Bifrost {
        super::Bifrost::new(self.cfg.clone())
    }

    /// The buckets API.
    #[must_use]
    pub fn buckets(&self) -> super::Buckets {
        super::Buckets::new(self.cfg.clone())
    }

    /// The changelogs API.
    #[must_use]
    pub fn changelogs(&self) -> super::Changelogs {
        super::Changelogs::new(self.cfg.clone())
    }

    /// The check name availability API.
    #[must_use]
    pub fn check_name_availability(&self) -> super::CheckNameAvailability {
        super::CheckNameAvailability::new(self.cfg.clone())
    }

    /// The ci runners API.
    #[must_use]
    pub fn ci_runners(&self) -> super::CiRunners {
        super::CiRunners::new(self.cfg.clone())
    }

    /// The cli API.
    #[must_use]
    pub fn cli(&self) -> super::Cli {
        super::Cli::new(self.cfg.clone())
    }

    /// The code API.
    #[must_use]
    pub fn code(&self) -> super::Code {
        super::Code::new(self.cfg.clone())
    }

    /// The compute docks API.
    #[must_use]
    pub fn compute_docks(&self) -> super::ComputeDocks {
        super::ComputeDocks::new(self.cfg.clone())
    }

    /// The console config API.
    #[must_use]
    pub fn console_config(&self) -> super::ConsoleConfig {
        super::ConsoleConfig::new(self.cfg.clone())
    }

    /// The container apps API.
    #[must_use]
    pub fn container_apps(&self) -> super::ContainerApps {
        super::ContainerApps::new(self.cfg.clone())
    }

    /// The container apps git source API.
    #[must_use]
    pub fn container_apps_git_source(&self) -> super::ContainerAppsGitSource {
        super::ContainerAppsGitSource::new(self.cfg.clone())
    }

    /// The converters API.
    #[must_use]
    pub fn converters(&self) -> super::Converters {
        super::Converters::new(self.cfg.clone())
    }

    /// The crate hf console inbound http handlers data containers iceberg clone table API.
    #[must_use]
    pub fn crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table(
        &self,
    ) -> super::CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
        super::CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable::new(
            self.cfg.clone(),
        )
    }

    /// The crate hf console inbound http handlers data docks data containers handlers API.
    #[must_use]
    pub fn crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers(
        &self,
    ) -> super::CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
        super::CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers::new(
            self.cfg.clone(),
        )
    }

    /// The create invitation API.
    #[must_use]
    pub fn create_invitation(&self) -> super::CreateInvitation {
        super::CreateInvitation::new(self.cfg.clone())
    }

    /// The create invitation link API.
    #[must_use]
    pub fn create_invitation_link(&self) -> super::CreateInvitationLink {
        super::CreateInvitationLink::new(self.cfg.clone())
    }

    /// The create signup request API.
    #[must_use]
    pub fn create_signup_request(&self) -> super::CreateSignupRequest {
        super::CreateSignupRequest::new(self.cfg.clone())
    }

    /// The dashboards API.
    #[must_use]
    pub fn dashboards(&self) -> super::Dashboards {
        super::Dashboards::new(self.cfg.clone())
    }

    /// The data docks API.
    #[must_use]
    pub fn data_docks(&self) -> super::DataDocks {
        super::DataDocks::new(self.cfg.clone())
    }

    /// The decisions API.
    #[must_use]
    pub fn decisions(&self) -> super::Decisions {
        super::Decisions::new(self.cfg.clone())
    }

    /// The decline invitation API.
    #[must_use]
    pub fn decline_invitation(&self) -> super::DeclineInvitation {
        super::DeclineInvitation::new(self.cfg.clone())
    }

    /// The deferred inference API.
    #[must_use]
    pub fn deferred_inference(&self) -> super::DeferredInference {
        super::DeferredInference::new(self.cfg.clone())
    }

    /// The dev workstations API.
    #[must_use]
    pub fn dev_workstations(&self) -> super::DevWorkstations {
        super::DevWorkstations::new(self.cfg.clone())
    }

    /// The dev workstations agent chat API.
    #[must_use]
    pub fn dev_workstations_agent_chat(&self) -> super::DevWorkstationsAgentChat {
        super::DevWorkstationsAgentChat::new(self.cfg.clone())
    }

    /// The dev workstations ai API.
    #[must_use]
    pub fn dev_workstations_ai(&self) -> super::DevWorkstationsAi {
        super::DevWorkstationsAi::new(self.cfg.clone())
    }

    /// The dev workstations audit API.
    #[must_use]
    pub fn dev_workstations_audit(&self) -> super::DevWorkstationsAudit {
        super::DevWorkstationsAudit::new(self.cfg.clone())
    }

    /// The dev workstations egress flows API.
    #[must_use]
    pub fn dev_workstations_egress_flows(&self) -> super::DevWorkstationsEgressFlows {
        super::DevWorkstationsEgressFlows::new(self.cfg.clone())
    }

    /// The dev workstations files API.
    #[must_use]
    pub fn dev_workstations_files(&self) -> super::DevWorkstationsFiles {
        super::DevWorkstationsFiles::new(self.cfg.clone())
    }

    /// The dev workstations forgejo API.
    #[must_use]
    pub fn dev_workstations_forgejo(&self) -> super::DevWorkstationsForgejo {
        super::DevWorkstationsForgejo::new(self.cfg.clone())
    }

    /// The dev workstations git ops API.
    #[must_use]
    pub fn dev_workstations_git_ops(&self) -> super::DevWorkstationsGitOps {
        super::DevWorkstationsGitOps::new(self.cfg.clone())
    }

    /// The dev workstations metrics API.
    #[must_use]
    pub fn dev_workstations_metrics(&self) -> super::DevWorkstationsMetrics {
        super::DevWorkstationsMetrics::new(self.cfg.clone())
    }

    /// The dev workstations preview ports API.
    #[must_use]
    pub fn dev_workstations_preview_ports(&self) -> super::DevWorkstationsPreviewPorts {
        super::DevWorkstationsPreviewPorts::new(self.cfg.clone())
    }

    /// The dev workstations preview proxy API.
    #[must_use]
    pub fn dev_workstations_preview_proxy(&self) -> super::DevWorkstationsPreviewProxy {
        super::DevWorkstationsPreviewProxy::new(self.cfg.clone())
    }

    /// The dev workstations repositories API.
    #[must_use]
    pub fn dev_workstations_repositories(&self) -> super::DevWorkstationsRepositories {
        super::DevWorkstationsRepositories::new(self.cfg.clone())
    }

    /// The dev workstations scm API.
    #[must_use]
    pub fn dev_workstations_scm(&self) -> super::DevWorkstationsScm {
        super::DevWorkstationsScm::new(self.cfg.clone())
    }

    /// The dev workstations scm credential API.
    #[must_use]
    pub fn dev_workstations_scm_credential(&self) -> super::DevWorkstationsScmCredential {
        super::DevWorkstationsScmCredential::new(self.cfg.clone())
    }

    /// The dev workstations skill registries API.
    #[must_use]
    pub fn dev_workstations_skill_registries(&self) -> super::DevWorkstationsSkillRegistries {
        super::DevWorkstationsSkillRegistries::new(self.cfg.clone())
    }

    /// The domain verifications API.
    #[must_use]
    pub fn domain_verifications(&self) -> super::DomainVerifications {
        super::DomainVerifications::new(self.cfg.clone())
    }

    /// The egress API.
    #[must_use]
    pub fn egress(&self) -> super::Egress {
        super::Egress::new(self.cfg.clone())
    }

    /// The faker create schema API.
    #[must_use]
    pub fn faker_create_schema(&self) -> super::FakerCreateSchema {
        super::FakerCreateSchema::new(self.cfg.clone())
    }

    /// The faker create table API.
    #[must_use]
    pub fn faker_create_table(&self) -> super::FakerCreateTable {
        super::FakerCreateTable::new(self.cfg.clone())
    }

    /// The faker create table structured API.
    #[must_use]
    pub fn faker_create_table_structured(&self) -> super::FakerCreateTableStructured {
        super::FakerCreateTableStructured::new(self.cfg.clone())
    }

    /// The faker delete schema API.
    #[must_use]
    pub fn faker_delete_schema(&self) -> super::FakerDeleteSchema {
        super::FakerDeleteSchema::new(self.cfg.clone())
    }

    /// The faker delete schema preview API.
    #[must_use]
    pub fn faker_delete_schema_preview(&self) -> super::FakerDeleteSchemaPreview {
        super::FakerDeleteSchemaPreview::new(self.cfg.clone())
    }

    /// The faker delete table API.
    #[must_use]
    pub fn faker_delete_table(&self) -> super::FakerDeleteTable {
        super::FakerDeleteTable::new(self.cfg.clone())
    }

    /// The faker delete table preview API.
    #[must_use]
    pub fn faker_delete_table_preview(&self) -> super::FakerDeleteTablePreview {
        super::FakerDeleteTablePreview::new(self.cfg.clone())
    }

    /// The faker get field types API.
    #[must_use]
    pub fn faker_get_field_types(&self) -> super::FakerGetFieldTypes {
        super::FakerGetFieldTypes::new(self.cfg.clone())
    }

    /// The faker get schemas API.
    #[must_use]
    pub fn faker_get_schemas(&self) -> super::FakerGetSchemas {
        super::FakerGetSchemas::new(self.cfg.clone())
    }

    /// The faker get table API.
    #[must_use]
    pub fn faker_get_table(&self) -> super::FakerGetTable {
        super::FakerGetTable::new(self.cfg.clone())
    }

    /// The faker get tables API.
    #[must_use]
    pub fn faker_get_tables(&self) -> super::FakerGetTables {
        super::FakerGetTables::new(self.cfg.clone())
    }

    /// The faker update table API.
    #[must_use]
    pub fn faker_update_table(&self) -> super::FakerUpdateTable {
        super::FakerUpdateTable::new(self.cfg.clone())
    }

    /// The flink artifacts API.
    #[must_use]
    pub fn flink_artifacts(&self) -> super::FlinkArtifacts {
        super::FlinkArtifacts::new(self.cfg.clone())
    }

    /// The flink deployments API.
    #[must_use]
    pub fn flink_deployments(&self) -> super::FlinkDeployments {
        super::FlinkDeployments::new(self.cfg.clone())
    }

    /// The flink jobs API.
    #[must_use]
    pub fn flink_jobs(&self) -> super::FlinkJobs {
        super::FlinkJobs::new(self.cfg.clone())
    }

    /// The flink savepoints API.
    #[must_use]
    pub fn flink_savepoints(&self) -> super::FlinkSavepoints {
        super::FlinkSavepoints::new(self.cfg.clone())
    }

    /// The flink sql API.
    #[must_use]
    pub fn flink_sql(&self) -> super::FlinkSql {
        super::FlinkSql::new(self.cfg.clone())
    }

    /// The forgejo runners API.
    #[must_use]
    pub fn forgejo_runners(&self) -> super::ForgejoRunners {
        super::ForgejoRunners::new(self.cfg.clone())
    }

    /// The get data container API.
    #[must_use]
    pub fn get_data_container(&self) -> super::GetDataContainer {
        super::GetDataContainer::new(self.cfg.clone())
    }

    /// The get invitation access API.
    #[must_use]
    pub fn get_invitation_access(&self) -> super::GetInvitationAccess {
        super::GetInvitationAccess::new(self.cfg.clone())
    }

    /// The get invitation preview API.
    #[must_use]
    pub fn get_invitation_preview(&self) -> super::GetInvitationPreview {
        super::GetInvitationPreview::new(self.cfg.clone())
    }

    /// The get signup page copy API.
    #[must_use]
    pub fn get_signup_page_copy(&self) -> super::GetSignupPageCopy {
        super::GetSignupPageCopy::new(self.cfg.clone())
    }

    /// The get signup page settings API.
    #[must_use]
    pub fn get_signup_page_settings(&self) -> super::GetSignupPageSettings {
        super::GetSignupPageSettings::new(self.cfg.clone())
    }

    /// The git hub runners API.
    #[must_use]
    pub fn git_hub_runners(&self) -> super::GitHubRunners {
        super::GitHubRunners::new(self.cfg.clone())
    }

    /// The handlers API.
    #[must_use]
    pub fn handlers(&self) -> super::Handlers {
        super::Handlers::new(self.cfg.clone())
    }

    /// The harbors API.
    #[must_use]
    pub fn harbors(&self) -> super::Harbors {
        super::Harbors::new(self.cfg.clone())
    }

    /// The helm conversion API.
    #[must_use]
    pub fn helm_conversion(&self) -> super::HelmConversion {
        super::HelmConversion::new(self.cfg.clone())
    }

    /// The hf key value caches API.
    #[must_use]
    pub fn hf_key_value_caches(&self) -> super::HfKeyValueCaches {
        super::HfKeyValueCaches::new(self.cfg.clone())
    }

    /// The hf rabbit mqs API.
    #[must_use]
    pub fn hf_rabbit_mqs(&self) -> super::HfRabbitMqs {
        super::HfRabbitMqs::new(self.cfg.clone())
    }

    /// The iceberg create iceberg data container API.
    #[must_use]
    pub fn iceberg_create_iceberg_data_container(
        &self,
    ) -> super::IcebergCreateIcebergDataContainer {
        super::IcebergCreateIcebergDataContainer::new(self.cfg.clone())
    }

    /// The iceberg create schema API.
    #[must_use]
    pub fn iceberg_create_schema(&self) -> super::IcebergCreateSchema {
        super::IcebergCreateSchema::new(self.cfg.clone())
    }

    /// The iceberg create table API.
    #[must_use]
    pub fn iceberg_create_table(&self) -> super::IcebergCreateTable {
        super::IcebergCreateTable::new(self.cfg.clone())
    }

    /// The iceberg delete schema API.
    #[must_use]
    pub fn iceberg_delete_schema(&self) -> super::IcebergDeleteSchema {
        super::IcebergDeleteSchema::new(self.cfg.clone())
    }

    /// The iceberg delete table API.
    #[must_use]
    pub fn iceberg_delete_table(&self) -> super::IcebergDeleteTable {
        super::IcebergDeleteTable::new(self.cfg.clone())
    }

    /// The iceberg get iceberg data container API.
    #[must_use]
    pub fn iceberg_get_iceberg_data_container(&self) -> super::IcebergGetIcebergDataContainer {
        super::IcebergGetIcebergDataContainer::new(self.cfg.clone())
    }

    /// The iceberg get schemas API.
    #[must_use]
    pub fn iceberg_get_schemas(&self) -> super::IcebergGetSchemas {
        super::IcebergGetSchemas::new(self.cfg.clone())
    }

    /// The iceberg get table columns API.
    #[must_use]
    pub fn iceberg_get_table_columns(&self) -> super::IcebergGetTableColumns {
        super::IcebergGetTableColumns::new(self.cfg.clone())
    }

    /// The iceberg get tables API.
    #[must_use]
    pub fn iceberg_get_tables(&self) -> super::IcebergGetTables {
        super::IcebergGetTables::new(self.cfg.clone())
    }

    /// The iceberg health API.
    #[must_use]
    pub fn iceberg_health(&self) -> super::IcebergHealth {
        super::IcebergHealth::new(self.cfg.clone())
    }

    /// The iceberg optimize API.
    #[must_use]
    pub fn iceberg_optimize(&self) -> super::IcebergOptimize {
        super::IcebergOptimize::new(self.cfg.clone())
    }

    /// The identity providers API.
    #[must_use]
    pub fn identity_providers(&self) -> super::IdentityProviders {
        super::IdentityProviders::new(self.cfg.clone())
    }

    /// The image trust API.
    #[must_use]
    pub fn image_trust(&self) -> super::ImageTrust {
        super::ImageTrust::new(self.cfg.clone())
    }

    /// The inventory API.
    #[must_use]
    pub fn inventory(&self) -> super::Inventory {
        super::Inventory::new(self.cfg.clone())
    }

    /// The kafka accesses API.
    #[must_use]
    pub fn kafka_accesses(&self) -> super::KafkaAccesses {
        super::KafkaAccesses::new(self.cfg.clone())
    }

    /// The kafka clients API.
    #[must_use]
    pub fn kafka_clients(&self) -> super::KafkaClients {
        super::KafkaClients::new(self.cfg.clone())
    }

    /// The kafka consumer groups API.
    #[must_use]
    pub fn kafka_consumer_groups(&self) -> super::KafkaConsumerGroups {
        super::KafkaConsumerGroups::new(self.cfg.clone())
    }

    /// The kafka messages API.
    #[must_use]
    pub fn kafka_messages(&self) -> super::KafkaMessages {
        super::KafkaMessages::new(self.cfg.clone())
    }

    /// The kafka replication API.
    #[must_use]
    pub fn kafka_replication(&self) -> super::KafkaReplication {
        super::KafkaReplication::new(self.cfg.clone())
    }

    /// The kafka schemas API.
    #[must_use]
    pub fn kafka_schemas(&self) -> super::KafkaSchemas {
        super::KafkaSchemas::new(self.cfg.clone())
    }

    /// The kafka services API.
    #[must_use]
    pub fn kafka_services(&self) -> super::KafkaServices {
        super::KafkaServices::new(self.cfg.clone())
    }

    /// The kafka topics API.
    #[must_use]
    pub fn kafka_topics(&self) -> super::KafkaTopics {
        super::KafkaTopics::new(self.cfg.clone())
    }

    /// The list identity providers API.
    #[must_use]
    pub fn list_identity_providers(&self) -> super::ListIdentityProviders {
        super::ListIdentityProviders::new(self.cfg.clone())
    }

    /// The list invitations API.
    #[must_use]
    pub fn list_invitations(&self) -> super::ListInvitations {
        super::ListInvitations::new(self.cfg.clone())
    }

    /// The llm credits API.
    #[must_use]
    pub fn llm_credits(&self) -> super::LlmCredits {
        super::LlmCredits::new(self.cfg.clone())
    }

    /// The llm token budgets API.
    #[must_use]
    pub fn llm_token_budgets(&self) -> super::LlmTokenBudgets {
        super::LlmTokenBudgets::new(self.cfg.clone())
    }

    /// The log investigations API.
    #[must_use]
    pub fn log_investigations(&self) -> super::LogInvestigations {
        super::LogInvestigations::new(self.cfg.clone())
    }

    /// The managed postgre sq ls API.
    #[must_use]
    pub fn managed_postgre_sq_ls(&self) -> super::ManagedPostgreSqLs {
        super::ManagedPostgreSqLs::new(self.cfg.clone())
    }

    /// The managed postgre sql users API.
    #[must_use]
    pub fn managed_postgre_sql_users(&self) -> super::ManagedPostgreSqlUsers {
        super::ManagedPostgreSqlUsers::new(self.cfg.clone())
    }

    /// The managed postgresql backups API.
    #[must_use]
    pub fn managed_postgresql_backups(&self) -> super::ManagedPostgresqlBackups {
        super::ManagedPostgresqlBackups::new(self.cfg.clone())
    }

    /// The managed postgresql identity login API.
    #[must_use]
    pub fn managed_postgresql_identity_login(&self) -> super::ManagedPostgresqlIdentityLogin {
        super::ManagedPostgresqlIdentityLogin::new(self.cfg.clone())
    }

    /// The managed postgresql imports API.
    #[must_use]
    pub fn managed_postgresql_imports(&self) -> super::ManagedPostgresqlImports {
        super::ManagedPostgresqlImports::new(self.cfg.clone())
    }

    /// The manifests API.
    #[must_use]
    pub fn manifests(&self) -> super::Manifests {
        super::Manifests::new(self.cfg.clone())
    }

    /// The model catalog API.
    #[must_use]
    pub fn model_catalog(&self) -> super::ModelCatalog {
        super::ModelCatalog::new(self.cfg.clone())
    }

    /// The model serving API.
    #[must_use]
    pub fn model_serving(&self) -> super::ModelServing {
        super::ModelServing::new(self.cfg.clone())
    }

    /// The monitoring API.
    #[must_use]
    pub fn monitoring(&self) -> super::Monitoring {
        super::Monitoring::new(self.cfg.clone())
    }

    /// The network map API.
    #[must_use]
    pub fn network_map(&self) -> super::NetworkMap {
        super::NetworkMap::new(self.cfg.clone())
    }

    /// The nextflow API.
    #[must_use]
    pub fn nextflow(&self) -> super::Nextflow {
        super::Nextflow::new(self.cfg.clone())
    }

    /// The ontology API.
    #[must_use]
    pub fn ontology(&self) -> super::Ontology {
        super::Ontology::new(self.cfg.clone())
    }

    /// The open data API.
    #[must_use]
    pub fn open_data(&self) -> super::OpenData {
        super::OpenData::new(self.cfg.clone())
    }

    /// The org storage API.
    #[must_use]
    pub fn org_storage(&self) -> super::OrgStorage {
        super::OrgStorage::new(self.cfg.clone())
    }

    /// The organization features API.
    #[must_use]
    pub fn organization_features(&self) -> super::OrganizationFeatures {
        super::OrganizationFeatures::new(self.cfg.clone())
    }

    /// The organizations API.
    #[must_use]
    pub fn organizations(&self) -> super::Organizations {
        super::Organizations::new(self.cfg.clone())
    }

    /// The orgs API.
    #[must_use]
    pub fn orgs(&self) -> super::Orgs {
        super::Orgs::new(self.cfg.clone())
    }

    /// The petite requete API.
    #[must_use]
    pub fn petite_requete(&self) -> super::PetiteRequete {
        super::PetiteRequete::new(self.cfg.clone())
    }

    /// The pipelines API.
    #[must_use]
    pub fn pipelines(&self) -> super::Pipelines {
        super::Pipelines::new(self.cfg.clone())
    }

    /// The placement groups API.
    #[must_use]
    pub fn placement_groups(&self) -> super::PlacementGroups {
        super::PlacementGroups::new(self.cfg.clone())
    }

    /// The postgresql create postgresql data container API.
    #[must_use]
    pub fn postgresql_create_postgresql_data_container(
        &self,
    ) -> super::PostgresqlCreatePostgresqlDataContainer {
        super::PostgresqlCreatePostgresqlDataContainer::new(self.cfg.clone())
    }

    /// The postgresql get postgresql data container API.
    #[must_use]
    pub fn postgresql_get_postgresql_data_container(
        &self,
    ) -> super::PostgresqlGetPostgresqlDataContainer {
        super::PostgresqlGetPostgresqlDataContainer::new(self.cfg.clone())
    }

    /// The quotas API.
    #[must_use]
    pub fn quotas(&self) -> super::Quotas {
        super::Quotas::new(self.cfg.clone())
    }

    /// The red team API.
    #[must_use]
    pub fn red_team(&self) -> super::RedTeam {
        super::RedTeam::new(self.cfg.clone())
    }

    /// The redeem invitation API.
    #[must_use]
    pub fn redeem_invitation(&self) -> super::RedeemInvitation {
        super::RedeemInvitation::new(self.cfg.clone())
    }

    /// The register invitation API.
    #[must_use]
    pub fn register_invitation(&self) -> super::RegisterInvitation {
        super::RegisterInvitation::new(self.cfg.clone())
    }

    /// The registries API.
    #[must_use]
    pub fn registries(&self) -> super::Registries {
        super::Registries::new(self.cfg.clone())
    }

    /// The registry projects API.
    #[must_use]
    pub fn registry_projects(&self) -> super::RegistryProjects {
        super::RegistryProjects::new(self.cfg.clone())
    }

    /// The registry views API.
    #[must_use]
    pub fn registry_views(&self) -> super::RegistryViews {
        super::RegistryViews::new(self.cfg.clone())
    }

    /// The resend invitation API.
    #[must_use]
    pub fn resend_invitation(&self) -> super::ResendInvitation {
        super::ResendInvitation::new(self.cfg.clone())
    }

    /// The revoke invitation API.
    #[must_use]
    pub fn revoke_invitation(&self) -> super::RevokeInvitation {
        super::RevokeInvitation::new(self.cfg.clone())
    }

    /// The s3 long lived keys API.
    #[must_use]
    pub fn s3_long_lived_keys(&self) -> super::S3LongLivedKeys {
        super::S3LongLivedKeys::new(self.cfg.clone())
    }

    /// The s3 sessions API.
    #[must_use]
    pub fn s3_sessions(&self) -> super::S3Sessions {
        super::S3Sessions::new(self.cfg.clone())
    }

    /// The sapience resources API.
    #[must_use]
    pub fn sapience_resources(&self) -> super::SapienceResources {
        super::SapienceResources::new(self.cfg.clone())
    }

    /// The secrets API.
    #[must_use]
    pub fn secrets(&self) -> super::Secrets {
        super::Secrets::new(self.cfg.clone())
    }

    /// The security api API.
    #[must_use]
    pub fn security_api(&self) -> super::SecurityApi {
        super::SecurityApi::new(self.cfg.clone())
    }

    /// The security policies API.
    #[must_use]
    pub fn security_policies(&self) -> super::SecurityPolicies {
        super::SecurityPolicies::new(self.cfg.clone())
    }

    /// The service accounts API.
    #[must_use]
    pub fn service_accounts(&self) -> super::ServiceAccounts {
        super::ServiceAccounts::new(self.cfg.clone())
    }

    /// The service links API.
    #[must_use]
    pub fn service_links(&self) -> super::ServiceLinks {
        super::ServiceLinks::new(self.cfg.clone())
    }

    /// The sftp API.
    #[must_use]
    pub fn sftp(&self) -> super::Sftp {
        super::Sftp::new(self.cfg.clone())
    }

    /// The shared models API.
    #[must_use]
    pub fn shared_models(&self) -> super::SharedModels {
        super::SharedModels::new(self.cfg.clone())
    }

    /// The stream connectors API.
    #[must_use]
    pub fn stream_connectors(&self) -> super::StreamConnectors {
        super::StreamConnectors::new(self.cfg.clone())
    }

    /// The super catalog exposure handlers API.
    #[must_use]
    pub fn super_catalog_exposure_handlers(&self) -> super::SuperCatalogExposureHandlers {
        super::SuperCatalogExposureHandlers::new(self.cfg.clone())
    }

    /// The super catalog handlers API.
    #[must_use]
    pub fn super_catalog_handlers(&self) -> super::SuperCatalogHandlers {
        super::SuperCatalogHandlers::new(self.cfg.clone())
    }

    /// The super data access handlers API.
    #[must_use]
    pub fn super_data_access_handlers(&self) -> super::SuperDataAccessHandlers {
        super::SuperDataAccessHandlers::new(self.cfg.clone())
    }

    /// The super internet exposure handlers API.
    #[must_use]
    pub fn super_internet_exposure_handlers(&self) -> super::SuperInternetExposureHandlers {
        super::SuperInternetExposureHandlers::new(self.cfg.clone())
    }

    /// The super organizations list users API.
    #[must_use]
    pub fn super_organizations_list_users(&self) -> super::SuperOrganizationsListUsers {
        super::SuperOrganizationsListUsers::new(self.cfg.clone())
    }

    /// The super resource groups handlers API.
    #[must_use]
    pub fn super_resource_groups_handlers(&self) -> super::SuperResourceGroupsHandlers {
        super::SuperResourceGroupsHandlers::new(self.cfg.clone())
    }

    /// The super search handlers API.
    #[must_use]
    pub fn super_search_handlers(&self) -> super::SuperSearchHandlers {
        super::SuperSearchHandlers::new(self.cfg.clone())
    }

    /// The support API.
    #[must_use]
    pub fn support(&self) -> super::Support {
        super::Support::new(self.cfg.clone())
    }

    /// The table classifications API.
    #[must_use]
    pub fn table_classifications(&self) -> super::TableClassifications {
        super::TableClassifications::new(self.cfg.clone())
    }

    /// The tags API.
    #[must_use]
    pub fn tags(&self) -> super::Tags {
        super::Tags::new(self.cfg.clone())
    }

    /// The terraform registry API.
    #[must_use]
    pub fn terraform_registry(&self) -> super::TerraformRegistry {
        super::TerraformRegistry::new(self.cfg.clone())
    }

    /// The token usage API.
    #[must_use]
    pub fn token_usage(&self) -> super::TokenUsage {
        super::TokenUsage::new(self.cfg.clone())
    }

    /// The tool servers API.
    #[must_use]
    pub fn tool_servers(&self) -> super::ToolServers {
        super::ToolServers::new(self.cfg.clone())
    }

    /// The trino connectors API.
    #[must_use]
    pub fn trino_connectors(&self) -> super::TrinoConnectors {
        super::TrinoConnectors::new(self.cfg.clone())
    }

    /// The unified catalog API.
    #[must_use]
    pub fn unified_catalog(&self) -> super::UnifiedCatalog {
        super::UnifiedCatalog::new(self.cfg.clone())
    }

    /// The update invitation access API.
    #[must_use]
    pub fn update_invitation_access(&self) -> super::UpdateInvitationAccess {
        super::UpdateInvitationAccess::new(self.cfg.clone())
    }

    /// The user attributes API.
    #[must_use]
    pub fn user_attributes(&self) -> super::UserAttributes {
        super::UserAttributes::new(self.cfg.clone())
    }

    /// The user pools API.
    #[must_use]
    pub fn user_pools(&self) -> super::UserPools {
        super::UserPools::new(self.cfg.clone())
    }

    /// The verify signup request API.
    #[must_use]
    pub fn verify_signup_request(&self) -> super::VerifySignupRequest {
        super::VerifySignupRequest::new(self.cfg.clone())
    }

    /// The virtual desktops API.
    #[must_use]
    pub fn virtual_desktops(&self) -> super::VirtualDesktops {
        super::VirtualDesktops::new(self.cfg.clone())
    }

    /// The virtual machine users API.
    #[must_use]
    pub fn virtual_machine_users(&self) -> super::VirtualMachineUsers {
        super::VirtualMachineUsers::new(self.cfg.clone())
    }

    /// The virtual machines API.
    #[must_use]
    pub fn virtual_machines(&self) -> super::VirtualMachines {
        super::VirtualMachines::new(self.cfg.clone())
    }

    /// The volume backends API.
    #[must_use]
    pub fn volume_backends(&self) -> super::VolumeBackends {
        super::VolumeBackends::new(self.cfg.clone())
    }

    /// The volume backups API.
    #[must_use]
    pub fn volume_backups(&self) -> super::VolumeBackups {
        super::VolumeBackups::new(self.cfg.clone())
    }

    /// The volumes API.
    #[must_use]
    pub fn volumes(&self) -> super::Volumes {
        super::Volumes::new(self.cfg.clone())
    }

    /// The workload security API.
    #[must_use]
    pub fn workload_security(&self) -> super::WorkloadSecurity {
        super::WorkloadSecurity::new(self.cfg.clone())
    }

    /// The workstation templates API.
    #[must_use]
    pub fn workstation_templates(&self) -> super::WorkstationTemplates {
        super::WorkstationTemplates::new(self.cfg.clone())
    }

    /// The yggdrasil API.
    #[must_use]
    pub fn yggdrasil(&self) -> super::Yggdrasil {
        super::Yggdrasil::new(self.cfg.clone())
    }
}

impl fmt::Debug for Hyperfluid {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.debug_struct("Hyperfluid")
            .field("base_url", &self.cfg.base_path)
            .finish_non_exhaustive()
    }
}

/// Settings of a [`Hyperfluid`]: `Hyperfluid::builder().token("...").build()?`.
#[derive(Clone)]
#[must_use]
pub struct HyperfluidBuilder {
    token: Option<String>,
    base_url: Option<String>,
    timeout: Option<Duration>,
    max_retries: Option<u32>,
    headers: Vec<(String, String)>,
    middleware: Middlewares,
    http_client: Option<Arc<dyn HttpClient>>,
    token_provider: Option<super::TokenProvider>,
    basic_auth: Option<super::BasicAuth>,
    api_keys: std::collections::HashMap<String, String>,
}

impl HyperfluidBuilder {
    /// A builder with the settings the environment holds: the token from `HYPERFLUID_API_KEY`,
    /// the base URL from `HYPERFLUID_BASE_URL`. Empty variables are ignored.
    pub fn from_env() -> Self {
        let env = |name| {
            std::env::var(name)
                .ok()
                .filter(|value: &String| !value.is_empty())
        };
        Self {
            token: env(API_KEY_ENV),
            base_url: env(BASE_URL_ENV),
            ..Self::default()
        }
    }

    /// The token sent to the API.
    pub fn token(mut self, token: impl Into<String>) -> Self {
        self.token = Some(token.into());
        self
    }

    /// The URL the API is served at. The API has no default, so it is required.
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(base_url.into());
        self
    }

    /// Timeout of each attempt, from connecting until the response body is read (for event
    /// streams, until the stream opens). `None` never times out.
    ///
    /// Default: 60 seconds.
    pub fn timeout(mut self, timeout: impl Into<Option<Duration>>) -> Self {
        self.timeout = timeout.into();
        self
    }

    /// How many times a failed request is retried: on connection errors, timeouts, and
    /// 408, 429 and 5xx responses. Only idempotent requests are retried, or those
    /// with an `Idempotency-Key`,
    /// except on a 429, which every request retries.
    /// `Retry-After` is honored up to a minute, otherwise delays grow from 500ms to 8s with jitter.
    ///
    /// Default: 2.
    pub fn max_retries(mut self, max_retries: u32) -> Self {
        self.max_retries = Some(max_retries);
        self
    }

    /// Adds a header to every request. Headers of one call win over it.
    pub fn header(mut self, name: impl Into<String>, value: impl Into<String>) -> Self {
        self.headers.push((name.into(), value.into()));
        self
    }

    /// Wraps every HTTP attempt: caching, logging, custom headers. The first one added is the
    /// outermost.
    pub fn middleware(mut self, middleware: impl Middleware + 'static) -> Self {
        self.middleware.push(middleware);
        self
    }

    /// Sends the requests. Defaults to hyper over rustls, or native-tls with the
    /// `native-tls` feature.
    pub fn http_client(mut self, http_client: Arc<dyn HttpClient>) -> Self {
        self.http_client = Some(http_client);
        self
    }

    /// Sends requests through `connector`, e.g. a `hyper_rustls::HttpsConnector` with its
    /// own `rustls::ClientConfig`, for custom TLS roots, client certificates or a proxy.
    pub fn connector<C>(self, connector: C) -> Self
    where
        C: Connect + Clone + Send + Sync + 'static,
    {
        self.http_client(super::http_client(connector))
    }

    /// Called before each request for a fresh bearer token, e.g. a short-lived access token.
    /// Takes precedence over the token.
    pub fn token_provider(mut self, provider: super::TokenProvider) -> Self {
        self.token_provider = Some(provider);
        self
    }

    /// The client.
    ///
    /// # Errors
    ///
    /// Fails with [`Error::Request`] when the base URL is missing or not an absolute URL.
    pub fn build(self) -> Result<Hyperfluid, Error> {
        let base_path = self
            .base_url
            .or_else(|| DEFAULT_BASE_URL.map(str::to_owned))
            .ok_or_else(|| {
                invalid(format!(
                    "no base URL: call `base_url()` on the builder, or set `{BASE_URL_ENV}` for `from_env()`"
                ))
            })?;
        let absolute = base_path.parse::<http::Uri>().ok().is_some_and(|uri| {
            uri.authority().is_some() && matches!(uri.scheme_str(), Some("http" | "https"))
        });
        if !absolute {
            return Err(invalid(format!(
                "the base URL `{base_path}` is not an absolute http(s) URL"
            )));
        }
        let cfg = Arc::new(Configuration {
            user_agent: Some(format!("hyperfluid-rust/{CRATE_VERSION}")),
            client: self
                .http_client
                .unwrap_or_else(crate::connector::default_client),
            timeout: self.timeout,
            base_path,
            bearer_access_token: self.token,
            max_retries: self.max_retries.unwrap_or(2),
            middleware: self.middleware.0,
            headers: self.headers,
            credentials: Credentials {
                schemes: SECURITY_SCHEMES,
                security: DEFAULT_SECURITY,
                token_provider: self.token_provider,
                oauth: None,
                basic_auth: self.basic_auth,
                api_keys: self.api_keys,
            },
        });
        Ok(Hyperfluid { cfg })
    }
}

fn invalid(message: String) -> Error {
    Error::generic(Failure::Request(message.into()))
}

impl Default for HyperfluidBuilder {
    fn default() -> Self {
        Self {
            token: None,
            base_url: None,
            timeout: Some(Duration::from_secs(60)),
            max_retries: None,
            headers: Vec::new(),
            middleware: Middlewares::default(),
            http_client: None,
            token_provider: None,
            basic_auth: None,
            api_keys: std::collections::HashMap::new(),
        }
    }
}

impl fmt::Debug for HyperfluidBuilder {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.debug_struct("HyperfluidBuilder")
            .field("base_url", &self.base_url)
            .field("timeout", &self.timeout)
            .field("max_retries", &self.max_retries)
            .finish_non_exhaustive()
    }
}

#[cfg(test)]
mod tests {
    use super::Hyperfluid;

    #[test]
    fn test_client_send_sync() {
        fn require_send_sync<T: Send + Sync>() {}

        require_send_sync::<Hyperfluid>();
    }
}
