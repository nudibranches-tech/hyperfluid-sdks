// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Security rules the platform sets for an organization.
 *
 * Unlike an [`OrgFeature`](crate::domain::feature_flags::models::OrgFeature)
 * (a sellable entitlement under a Helm kill switch, with plan defaults), a
 * security policy is posture: it tightens or relaxes how a product behaves,
 * is set by platform admins only, and resolves as
 * `org override ?? platform default ?? built-in default` for an
 * [`Organization`](SecurityPolicyScope::Organization)-scoped rule, or
 * `platform default ?? built-in default` for a
 * [`Platform`](SecurityPolicyScope::Platform)-scoped one. A `Bool` rule is then
 * folded with what it [`requires`](SecurityPolicy::requires) and with whether
 * its path is [available](SecurityPolicy::is_available): it is effective only
 * when all of them allow it.
 */
export const SecurityPolicy = {
  ContainerAppsGitAutoSync: "container_apps_git_auto_sync",
  ContainerAppsCommandOverride: "container_apps_command_override",
  InvitationLinks: "invitation_links",
  DevWorkstationsServiceLinkConsumer: "dev_workstations_service_link_consumer",
  PortForward: "port_forward",
  VirtualMachinesPortForward: "virtual_machines_port_forward",
  VirtualMachinesUdpUnderStrictMesh: "virtual_machines_udp_under_strict_mesh",
  ContainerAppsPortForward: "container_apps_port_forward",
  ManagedPostgresqlPortForward: "managed_postgresql_port_forward",
  KeyValueCachesPortForward: "key_value_caches_port_forward",
  RedTeamAllowedModels: "red_team_allowed_models",
  VirtualDesktopsClipboard: "virtual_desktops_clipboard",
  VirtualDesktopsFileTransfer: "virtual_desktops_file_transfer",
  VirtualDesktopsRecordingRequired: "virtual_desktops_recording_required",
  RedTeamMaxProfile: "red_team_max_profile",
  RedTeamBranchRuns: "red_team_branch_runs",
  RedTeamScheduledRuns: "red_team_scheduled_runs",
  RedTeamServiceAccountRuns: "red_team_service_account_runs",
  RedTeamPublicRepositories: "red_team_public_repositories",
  RedTeamFindingsExport: "red_team_findings_export",
  RedTeamFixHandoff: "red_team_fix_handoff",
  VolumeBackupsRequired: "volume_backups_required",
  HelmConversionExternalEngine: "helm_conversion_external_engine",
  HelmConversionPullRequests: "helm_conversion_pull_requests",
  CodeExternalModelProviders: "code_external_model_providers",
  CodeSessionRetentionDays: "code_session_retention_days",
  AccessRequestsMinSensitiveApprovers: "access_requests_min_sensitive_approvers",
  AccessRequestsApproverNames: "access_requests_approver_names",
  AccessRequestsMaxDurationHours: "access_requests_max_duration_hours",
  AccessRequestsPermanent: "access_requests_permanent",
  DirectAccessUnderDualApproval: "direct_access_under_dual_approval",
  EnvironmentDirectory: "environment_directory",
  McpAccess: "mcp_access",
  McpWriteTools: "mcp_write_tools",
  McpHostedAgents: "mcp_hosted_agents",
  DatabasesInternetExposure: "databases_internet_exposure",
  SignedImagesOnly: "signed_images_only",
  CrdDocs: "crd_docs",
  LogInvestigationAgent: "log_investigation_agent",
  AllowedImages: "allowed_images",
  AllowedImagesOrgAdditions: "allowed_images_org_additions",
  UserPoolsOpenSignUp: "user_pools_open_sign_up",
  UserPoolsWithoutMfa: "user_pools_without_mfa",
  UserPoolsSocialConnections: "user_pools_social_connections",
  UserPoolsOrganizationConnections: "user_pools_organization_connections",
  HfctlDeviceLogin: "hfctl_device_login",
  AirflowCustomEgress: "airflow_custom_egress",
  InferenceOverflowFederation: "inference_overflow_federation",
  InferenceOverflowExternal: "inference_overflow_external",
  InferenceRequiredCertifications: "inference_required_certifications",
  InferenceClientTags: "inference_client_tags",
  LlmAsyncRetentionHours: "llm_async_retention_hours",
} as const;
export type SecurityPolicy = (typeof SecurityPolicy)[keyof typeof SecurityPolicy];

/** Converts `SecurityPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicySerializer = {
  parse(json: any, path = "$"): SecurityPolicy {
    return decodeString(json, path) as SecurityPolicy;
  },

  serialize(value: SecurityPolicy | (string & {})): any {
    return value;
  },
};
