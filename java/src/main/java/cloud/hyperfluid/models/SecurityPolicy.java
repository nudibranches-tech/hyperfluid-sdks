// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Security rules the platform sets for an organization.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecurityPolicy implements ToQueryParam {
    /** The value {@code "container_apps_git_auto_sync"}. */
    public static final SecurityPolicy CONTAINER_APPS_GIT_AUTO_SYNC =
            new SecurityPolicy("container_apps_git_auto_sync", Value.CONTAINER_APPS_GIT_AUTO_SYNC);

    /** The value {@code "container_apps_command_override"}. */
    public static final SecurityPolicy CONTAINER_APPS_COMMAND_OVERRIDE =
            new SecurityPolicy(
                    "container_apps_command_override", Value.CONTAINER_APPS_COMMAND_OVERRIDE);

    /** The value {@code "invitation_links"}. */
    public static final SecurityPolicy INVITATION_LINKS =
            new SecurityPolicy("invitation_links", Value.INVITATION_LINKS);

    /** The value {@code "dev_workstations_service_link_consumer"}. */
    public static final SecurityPolicy DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER =
            new SecurityPolicy(
                    "dev_workstations_service_link_consumer",
                    Value.DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER);

    /** The value {@code "port_forward"}. */
    public static final SecurityPolicy PORT_FORWARD =
            new SecurityPolicy("port_forward", Value.PORT_FORWARD);

    /** The value {@code "virtual_machines_port_forward"}. */
    public static final SecurityPolicy VIRTUAL_MACHINES_PORT_FORWARD =
            new SecurityPolicy(
                    "virtual_machines_port_forward", Value.VIRTUAL_MACHINES_PORT_FORWARD);

    /** The value {@code "virtual_machines_udp_under_strict_mesh"}. */
    public static final SecurityPolicy VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH =
            new SecurityPolicy(
                    "virtual_machines_udp_under_strict_mesh",
                    Value.VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH);

    /** The value {@code "container_apps_port_forward"}. */
    public static final SecurityPolicy CONTAINER_APPS_PORT_FORWARD =
            new SecurityPolicy("container_apps_port_forward", Value.CONTAINER_APPS_PORT_FORWARD);

    /** The value {@code "managed_postgresql_port_forward"}. */
    public static final SecurityPolicy MANAGED_POSTGRESQL_PORT_FORWARD =
            new SecurityPolicy(
                    "managed_postgresql_port_forward", Value.MANAGED_POSTGRESQL_PORT_FORWARD);

    /** The value {@code "key_value_caches_port_forward"}. */
    public static final SecurityPolicy KEY_VALUE_CACHES_PORT_FORWARD =
            new SecurityPolicy(
                    "key_value_caches_port_forward", Value.KEY_VALUE_CACHES_PORT_FORWARD);

    /** The value {@code "red_team_allowed_models"}. */
    public static final SecurityPolicy RED_TEAM_ALLOWED_MODELS =
            new SecurityPolicy("red_team_allowed_models", Value.RED_TEAM_ALLOWED_MODELS);

    /** The value {@code "virtual_desktops_clipboard"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_CLIPBOARD =
            new SecurityPolicy("virtual_desktops_clipboard", Value.VIRTUAL_DESKTOPS_CLIPBOARD);

    /** The value {@code "virtual_desktops_file_transfer"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_FILE_TRANSFER =
            new SecurityPolicy(
                    "virtual_desktops_file_transfer", Value.VIRTUAL_DESKTOPS_FILE_TRANSFER);

    /** The value {@code "virtual_desktops_audio"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_AUDIO =
            new SecurityPolicy("virtual_desktops_audio", Value.VIRTUAL_DESKTOPS_AUDIO);

    /** The value {@code "virtual_desktops_microphone"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_MICROPHONE =
            new SecurityPolicy("virtual_desktops_microphone", Value.VIRTUAL_DESKTOPS_MICROPHONE);

    /** The value {@code "virtual_desktops_display_resize"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_DISPLAY_RESIZE =
            new SecurityPolicy(
                    "virtual_desktops_display_resize", Value.VIRTUAL_DESKTOPS_DISPLAY_RESIZE);

    /** The value {@code "virtual_desktops_drive"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_DRIVE =
            new SecurityPolicy("virtual_desktops_drive", Value.VIRTUAL_DESKTOPS_DRIVE);

    /** The value {@code "virtual_desktops_recording_required"}. */
    public static final SecurityPolicy VIRTUAL_DESKTOPS_RECORDING_REQUIRED =
            new SecurityPolicy(
                    "virtual_desktops_recording_required",
                    Value.VIRTUAL_DESKTOPS_RECORDING_REQUIRED);

    /** The value {@code "red_team_max_profile"}. */
    public static final SecurityPolicy RED_TEAM_MAX_PROFILE =
            new SecurityPolicy("red_team_max_profile", Value.RED_TEAM_MAX_PROFILE);

    /** The value {@code "red_team_branch_runs"}. */
    public static final SecurityPolicy RED_TEAM_BRANCH_RUNS =
            new SecurityPolicy("red_team_branch_runs", Value.RED_TEAM_BRANCH_RUNS);

    /** The value {@code "red_team_scheduled_runs"}. */
    public static final SecurityPolicy RED_TEAM_SCHEDULED_RUNS =
            new SecurityPolicy("red_team_scheduled_runs", Value.RED_TEAM_SCHEDULED_RUNS);

    /** The value {@code "red_team_service_account_runs"}. */
    public static final SecurityPolicy RED_TEAM_SERVICE_ACCOUNT_RUNS =
            new SecurityPolicy(
                    "red_team_service_account_runs", Value.RED_TEAM_SERVICE_ACCOUNT_RUNS);

    /** The value {@code "red_team_public_repositories"}. */
    public static final SecurityPolicy RED_TEAM_PUBLIC_REPOSITORIES =
            new SecurityPolicy("red_team_public_repositories", Value.RED_TEAM_PUBLIC_REPOSITORIES);

    /** The value {@code "red_team_findings_export"}. */
    public static final SecurityPolicy RED_TEAM_FINDINGS_EXPORT =
            new SecurityPolicy("red_team_findings_export", Value.RED_TEAM_FINDINGS_EXPORT);

    /** The value {@code "red_team_fix_handoff"}. */
    public static final SecurityPolicy RED_TEAM_FIX_HANDOFF =
            new SecurityPolicy("red_team_fix_handoff", Value.RED_TEAM_FIX_HANDOFF);

    /** The value {@code "volume_backups_required"}. */
    public static final SecurityPolicy VOLUME_BACKUPS_REQUIRED =
            new SecurityPolicy("volume_backups_required", Value.VOLUME_BACKUPS_REQUIRED);

    /** The value {@code "helm_conversion_external_engine"}. */
    public static final SecurityPolicy HELM_CONVERSION_EXTERNAL_ENGINE =
            new SecurityPolicy(
                    "helm_conversion_external_engine", Value.HELM_CONVERSION_EXTERNAL_ENGINE);

    /** The value {@code "helm_conversion_pull_requests"}. */
    public static final SecurityPolicy HELM_CONVERSION_PULL_REQUESTS =
            new SecurityPolicy(
                    "helm_conversion_pull_requests", Value.HELM_CONVERSION_PULL_REQUESTS);

    /** The value {@code "code_external_model_providers"}. */
    public static final SecurityPolicy CODE_EXTERNAL_MODEL_PROVIDERS =
            new SecurityPolicy(
                    "code_external_model_providers", Value.CODE_EXTERNAL_MODEL_PROVIDERS);

    /** The value {@code "code_session_retention_days"}. */
    public static final SecurityPolicy CODE_SESSION_RETENTION_DAYS =
            new SecurityPolicy("code_session_retention_days", Value.CODE_SESSION_RETENTION_DAYS);

    /** The value {@code "access_requests_min_sensitive_approvers"}. */
    public static final SecurityPolicy ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS =
            new SecurityPolicy(
                    "access_requests_min_sensitive_approvers",
                    Value.ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS);

    /** The value {@code "access_requests_approver_names"}. */
    public static final SecurityPolicy ACCESS_REQUESTS_APPROVER_NAMES =
            new SecurityPolicy(
                    "access_requests_approver_names", Value.ACCESS_REQUESTS_APPROVER_NAMES);

    /** The value {@code "access_requests_max_duration_hours"}. */
    public static final SecurityPolicy ACCESS_REQUESTS_MAX_DURATION_HOURS =
            new SecurityPolicy(
                    "access_requests_max_duration_hours", Value.ACCESS_REQUESTS_MAX_DURATION_HOURS);

    /** The value {@code "access_requests_permanent"}. */
    public static final SecurityPolicy ACCESS_REQUESTS_PERMANENT =
            new SecurityPolicy("access_requests_permanent", Value.ACCESS_REQUESTS_PERMANENT);

    /** The value {@code "direct_access_under_dual_approval"}. */
    public static final SecurityPolicy DIRECT_ACCESS_UNDER_DUAL_APPROVAL =
            new SecurityPolicy(
                    "direct_access_under_dual_approval", Value.DIRECT_ACCESS_UNDER_DUAL_APPROVAL);

    /** The value {@code "environment_directory"}. */
    public static final SecurityPolicy ENVIRONMENT_DIRECTORY =
            new SecurityPolicy("environment_directory", Value.ENVIRONMENT_DIRECTORY);

    /** The value {@code "mcp_access"}. */
    public static final SecurityPolicy MCP_ACCESS =
            new SecurityPolicy("mcp_access", Value.MCP_ACCESS);

    /** The value {@code "mcp_write_tools"}. */
    public static final SecurityPolicy MCP_WRITE_TOOLS =
            new SecurityPolicy("mcp_write_tools", Value.MCP_WRITE_TOOLS);

    /** The value {@code "mcp_hosted_agents"}. */
    public static final SecurityPolicy MCP_HOSTED_AGENTS =
            new SecurityPolicy("mcp_hosted_agents", Value.MCP_HOSTED_AGENTS);

    /** The value {@code "databases_internet_exposure"}. */
    public static final SecurityPolicy DATABASES_INTERNET_EXPOSURE =
            new SecurityPolicy("databases_internet_exposure", Value.DATABASES_INTERNET_EXPOSURE);

    /** The value {@code "signed_images_only"}. */
    public static final SecurityPolicy SIGNED_IMAGES_ONLY =
            new SecurityPolicy("signed_images_only", Value.SIGNED_IMAGES_ONLY);

    /** The value {@code "crd_docs"}. */
    public static final SecurityPolicy CRD_DOCS = new SecurityPolicy("crd_docs", Value.CRD_DOCS);

    /** The value {@code "log_investigation_agent"}. */
    public static final SecurityPolicy LOG_INVESTIGATION_AGENT =
            new SecurityPolicy("log_investigation_agent", Value.LOG_INVESTIGATION_AGENT);

    /** The value {@code "allowed_images"}. */
    public static final SecurityPolicy ALLOWED_IMAGES =
            new SecurityPolicy("allowed_images", Value.ALLOWED_IMAGES);

    /** The value {@code "allowed_images_org_additions"}. */
    public static final SecurityPolicy ALLOWED_IMAGES_ORG_ADDITIONS =
            new SecurityPolicy("allowed_images_org_additions", Value.ALLOWED_IMAGES_ORG_ADDITIONS);

    /** The value {@code "user_pools_open_sign_up"}. */
    public static final SecurityPolicy USER_POOLS_OPEN_SIGN_UP =
            new SecurityPolicy("user_pools_open_sign_up", Value.USER_POOLS_OPEN_SIGN_UP);

    /** The value {@code "user_pools_without_mfa"}. */
    public static final SecurityPolicy USER_POOLS_WITHOUT_MFA =
            new SecurityPolicy("user_pools_without_mfa", Value.USER_POOLS_WITHOUT_MFA);

    /** The value {@code "user_pools_social_connections"}. */
    public static final SecurityPolicy USER_POOLS_SOCIAL_CONNECTIONS =
            new SecurityPolicy(
                    "user_pools_social_connections", Value.USER_POOLS_SOCIAL_CONNECTIONS);

    /** The value {@code "user_pools_organization_connections"}. */
    public static final SecurityPolicy USER_POOLS_ORGANIZATION_CONNECTIONS =
            new SecurityPolicy(
                    "user_pools_organization_connections",
                    Value.USER_POOLS_ORGANIZATION_CONNECTIONS);

    /** The value {@code "hfctl_device_login"}. */
    public static final SecurityPolicy HFCTL_DEVICE_LOGIN =
            new SecurityPolicy("hfctl_device_login", Value.HFCTL_DEVICE_LOGIN);

    /** The value {@code "managed_postgresql_identity_login"}. */
    public static final SecurityPolicy MANAGED_POSTGRESQL_IDENTITY_LOGIN =
            new SecurityPolicy(
                    "managed_postgresql_identity_login", Value.MANAGED_POSTGRESQL_IDENTITY_LOGIN);

    /** The value {@code "managed_postgresql_temporary_password_max_minutes"}. */
    public static final SecurityPolicy MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES =
            new SecurityPolicy(
                    "managed_postgresql_temporary_password_max_minutes",
                    Value.MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES);

    /** The value {@code "inference_overflow_federation"}. */
    public static final SecurityPolicy INFERENCE_OVERFLOW_FEDERATION =
            new SecurityPolicy(
                    "inference_overflow_federation", Value.INFERENCE_OVERFLOW_FEDERATION);

    /** The value {@code "inference_overflow_external"}. */
    public static final SecurityPolicy INFERENCE_OVERFLOW_EXTERNAL =
            new SecurityPolicy("inference_overflow_external", Value.INFERENCE_OVERFLOW_EXTERNAL);

    /** The value {@code "inference_required_certifications"}. */
    public static final SecurityPolicy INFERENCE_REQUIRED_CERTIFICATIONS =
            new SecurityPolicy(
                    "inference_required_certifications", Value.INFERENCE_REQUIRED_CERTIFICATIONS);

    /** The value {@code "inference_client_tags"}. */
    public static final SecurityPolicy INFERENCE_CLIENT_TAGS =
            new SecurityPolicy("inference_client_tags", Value.INFERENCE_CLIENT_TAGS);

    /** The value {@code "llm_async_retention_hours"}. */
    public static final SecurityPolicy LLM_ASYNC_RETENTION_HOURS =
            new SecurityPolicy("llm_async_retention_hours", Value.LLM_ASYNC_RETENTION_HOURS);

    /** The value {@code "kafka_external_access"}. */
    public static final SecurityPolicy KAFKA_EXTERNAL_ACCESS =
            new SecurityPolicy("kafka_external_access", Value.KAFKA_EXTERNAL_ACCESS);

    /** The value {@code "stream_connect_external_endpoints"}. */
    public static final SecurityPolicy STREAM_CONNECT_EXTERNAL_ENDPOINTS =
            new SecurityPolicy(
                    "stream_connect_external_endpoints", Value.STREAM_CONNECT_EXTERNAL_ENDPOINTS);

    /** The value {@code "mcp_gateway_write_tools"}. */
    public static final SecurityPolicy MCP_GATEWAY_WRITE_TOOLS =
            new SecurityPolicy("mcp_gateway_write_tools", Value.MCP_GATEWAY_WRITE_TOOLS);

    private static final Map<String, SecurityPolicy> constants =
            Map.ofEntries(
                    Map.entry("container_apps_git_auto_sync", CONTAINER_APPS_GIT_AUTO_SYNC),
                    Map.entry("container_apps_command_override", CONTAINER_APPS_COMMAND_OVERRIDE),
                    Map.entry("invitation_links", INVITATION_LINKS),
                    Map.entry(
                            "dev_workstations_service_link_consumer",
                            DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER),
                    Map.entry("port_forward", PORT_FORWARD),
                    Map.entry("virtual_machines_port_forward", VIRTUAL_MACHINES_PORT_FORWARD),
                    Map.entry(
                            "virtual_machines_udp_under_strict_mesh",
                            VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH),
                    Map.entry("container_apps_port_forward", CONTAINER_APPS_PORT_FORWARD),
                    Map.entry("managed_postgresql_port_forward", MANAGED_POSTGRESQL_PORT_FORWARD),
                    Map.entry("key_value_caches_port_forward", KEY_VALUE_CACHES_PORT_FORWARD),
                    Map.entry("red_team_allowed_models", RED_TEAM_ALLOWED_MODELS),
                    Map.entry("virtual_desktops_clipboard", VIRTUAL_DESKTOPS_CLIPBOARD),
                    Map.entry("virtual_desktops_file_transfer", VIRTUAL_DESKTOPS_FILE_TRANSFER),
                    Map.entry("virtual_desktops_audio", VIRTUAL_DESKTOPS_AUDIO),
                    Map.entry("virtual_desktops_microphone", VIRTUAL_DESKTOPS_MICROPHONE),
                    Map.entry("virtual_desktops_display_resize", VIRTUAL_DESKTOPS_DISPLAY_RESIZE),
                    Map.entry("virtual_desktops_drive", VIRTUAL_DESKTOPS_DRIVE),
                    Map.entry(
                            "virtual_desktops_recording_required",
                            VIRTUAL_DESKTOPS_RECORDING_REQUIRED),
                    Map.entry("red_team_max_profile", RED_TEAM_MAX_PROFILE),
                    Map.entry("red_team_branch_runs", RED_TEAM_BRANCH_RUNS),
                    Map.entry("red_team_scheduled_runs", RED_TEAM_SCHEDULED_RUNS),
                    Map.entry("red_team_service_account_runs", RED_TEAM_SERVICE_ACCOUNT_RUNS),
                    Map.entry("red_team_public_repositories", RED_TEAM_PUBLIC_REPOSITORIES),
                    Map.entry("red_team_findings_export", RED_TEAM_FINDINGS_EXPORT),
                    Map.entry("red_team_fix_handoff", RED_TEAM_FIX_HANDOFF),
                    Map.entry("volume_backups_required", VOLUME_BACKUPS_REQUIRED),
                    Map.entry("helm_conversion_external_engine", HELM_CONVERSION_EXTERNAL_ENGINE),
                    Map.entry("helm_conversion_pull_requests", HELM_CONVERSION_PULL_REQUESTS),
                    Map.entry("code_external_model_providers", CODE_EXTERNAL_MODEL_PROVIDERS),
                    Map.entry("code_session_retention_days", CODE_SESSION_RETENTION_DAYS),
                    Map.entry(
                            "access_requests_min_sensitive_approvers",
                            ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS),
                    Map.entry("access_requests_approver_names", ACCESS_REQUESTS_APPROVER_NAMES),
                    Map.entry(
                            "access_requests_max_duration_hours",
                            ACCESS_REQUESTS_MAX_DURATION_HOURS),
                    Map.entry("access_requests_permanent", ACCESS_REQUESTS_PERMANENT),
                    Map.entry(
                            "direct_access_under_dual_approval", DIRECT_ACCESS_UNDER_DUAL_APPROVAL),
                    Map.entry("environment_directory", ENVIRONMENT_DIRECTORY),
                    Map.entry("mcp_access", MCP_ACCESS),
                    Map.entry("mcp_write_tools", MCP_WRITE_TOOLS),
                    Map.entry("mcp_hosted_agents", MCP_HOSTED_AGENTS),
                    Map.entry("databases_internet_exposure", DATABASES_INTERNET_EXPOSURE),
                    Map.entry("signed_images_only", SIGNED_IMAGES_ONLY),
                    Map.entry("crd_docs", CRD_DOCS),
                    Map.entry("log_investigation_agent", LOG_INVESTIGATION_AGENT),
                    Map.entry("allowed_images", ALLOWED_IMAGES),
                    Map.entry("allowed_images_org_additions", ALLOWED_IMAGES_ORG_ADDITIONS),
                    Map.entry("user_pools_open_sign_up", USER_POOLS_OPEN_SIGN_UP),
                    Map.entry("user_pools_without_mfa", USER_POOLS_WITHOUT_MFA),
                    Map.entry("user_pools_social_connections", USER_POOLS_SOCIAL_CONNECTIONS),
                    Map.entry(
                            "user_pools_organization_connections",
                            USER_POOLS_ORGANIZATION_CONNECTIONS),
                    Map.entry("hfctl_device_login", HFCTL_DEVICE_LOGIN),
                    Map.entry(
                            "managed_postgresql_identity_login", MANAGED_POSTGRESQL_IDENTITY_LOGIN),
                    Map.entry(
                            "managed_postgresql_temporary_password_max_minutes",
                            MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES),
                    Map.entry("inference_overflow_federation", INFERENCE_OVERFLOW_FEDERATION),
                    Map.entry("inference_overflow_external", INFERENCE_OVERFLOW_EXTERNAL),
                    Map.entry(
                            "inference_required_certifications", INFERENCE_REQUIRED_CERTIFICATIONS),
                    Map.entry("inference_client_tags", INFERENCE_CLIENT_TAGS),
                    Map.entry("llm_async_retention_hours", LLM_ASYNC_RETENTION_HOURS),
                    Map.entry("kafka_external_access", KAFKA_EXTERNAL_ACCESS),
                    Map.entry(
                            "stream_connect_external_endpoints", STREAM_CONNECT_EXTERNAL_ENDPOINTS),
                    Map.entry("mcp_gateway_write_tools", MCP_GATEWAY_WRITE_TOOLS));

    private final String value;
    private final Value variant;

    private SecurityPolicy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecurityPolicy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecurityPolicy of(String value) {
        SecurityPolicy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecurityPolicy(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown SecurityPolicy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecurityPolicy && Objects.equals(value, ((SecurityPolicy) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code CONTAINER_APPS_GIT_AUTO_SYNC} constant. */
        CONTAINER_APPS_GIT_AUTO_SYNC,
        /** The {@code CONTAINER_APPS_COMMAND_OVERRIDE} constant. */
        CONTAINER_APPS_COMMAND_OVERRIDE,
        /** The {@code INVITATION_LINKS} constant. */
        INVITATION_LINKS,
        /** The {@code DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER} constant. */
        DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER,
        /** The {@code PORT_FORWARD} constant. */
        PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINES_PORT_FORWARD} constant. */
        VIRTUAL_MACHINES_PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH} constant. */
        VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH,
        /** The {@code CONTAINER_APPS_PORT_FORWARD} constant. */
        CONTAINER_APPS_PORT_FORWARD,
        /** The {@code MANAGED_POSTGRESQL_PORT_FORWARD} constant. */
        MANAGED_POSTGRESQL_PORT_FORWARD,
        /** The {@code KEY_VALUE_CACHES_PORT_FORWARD} constant. */
        KEY_VALUE_CACHES_PORT_FORWARD,
        /** The {@code RED_TEAM_ALLOWED_MODELS} constant. */
        RED_TEAM_ALLOWED_MODELS,
        /** The {@code VIRTUAL_DESKTOPS_CLIPBOARD} constant. */
        VIRTUAL_DESKTOPS_CLIPBOARD,
        /** The {@code VIRTUAL_DESKTOPS_FILE_TRANSFER} constant. */
        VIRTUAL_DESKTOPS_FILE_TRANSFER,
        /** The {@code VIRTUAL_DESKTOPS_AUDIO} constant. */
        VIRTUAL_DESKTOPS_AUDIO,
        /** The {@code VIRTUAL_DESKTOPS_MICROPHONE} constant. */
        VIRTUAL_DESKTOPS_MICROPHONE,
        /** The {@code VIRTUAL_DESKTOPS_DISPLAY_RESIZE} constant. */
        VIRTUAL_DESKTOPS_DISPLAY_RESIZE,
        /** The {@code VIRTUAL_DESKTOPS_DRIVE} constant. */
        VIRTUAL_DESKTOPS_DRIVE,
        /** The {@code VIRTUAL_DESKTOPS_RECORDING_REQUIRED} constant. */
        VIRTUAL_DESKTOPS_RECORDING_REQUIRED,
        /** The {@code RED_TEAM_MAX_PROFILE} constant. */
        RED_TEAM_MAX_PROFILE,
        /** The {@code RED_TEAM_BRANCH_RUNS} constant. */
        RED_TEAM_BRANCH_RUNS,
        /** The {@code RED_TEAM_SCHEDULED_RUNS} constant. */
        RED_TEAM_SCHEDULED_RUNS,
        /** The {@code RED_TEAM_SERVICE_ACCOUNT_RUNS} constant. */
        RED_TEAM_SERVICE_ACCOUNT_RUNS,
        /** The {@code RED_TEAM_PUBLIC_REPOSITORIES} constant. */
        RED_TEAM_PUBLIC_REPOSITORIES,
        /** The {@code RED_TEAM_FINDINGS_EXPORT} constant. */
        RED_TEAM_FINDINGS_EXPORT,
        /** The {@code RED_TEAM_FIX_HANDOFF} constant. */
        RED_TEAM_FIX_HANDOFF,
        /** The {@code VOLUME_BACKUPS_REQUIRED} constant. */
        VOLUME_BACKUPS_REQUIRED,
        /** The {@code HELM_CONVERSION_EXTERNAL_ENGINE} constant. */
        HELM_CONVERSION_EXTERNAL_ENGINE,
        /** The {@code HELM_CONVERSION_PULL_REQUESTS} constant. */
        HELM_CONVERSION_PULL_REQUESTS,
        /** The {@code CODE_EXTERNAL_MODEL_PROVIDERS} constant. */
        CODE_EXTERNAL_MODEL_PROVIDERS,
        /** The {@code CODE_SESSION_RETENTION_DAYS} constant. */
        CODE_SESSION_RETENTION_DAYS,
        /** The {@code ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS} constant. */
        ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS,
        /** The {@code ACCESS_REQUESTS_APPROVER_NAMES} constant. */
        ACCESS_REQUESTS_APPROVER_NAMES,
        /** The {@code ACCESS_REQUESTS_MAX_DURATION_HOURS} constant. */
        ACCESS_REQUESTS_MAX_DURATION_HOURS,
        /** The {@code ACCESS_REQUESTS_PERMANENT} constant. */
        ACCESS_REQUESTS_PERMANENT,
        /** The {@code DIRECT_ACCESS_UNDER_DUAL_APPROVAL} constant. */
        DIRECT_ACCESS_UNDER_DUAL_APPROVAL,
        /** The {@code ENVIRONMENT_DIRECTORY} constant. */
        ENVIRONMENT_DIRECTORY,
        /** The {@code MCP_ACCESS} constant. */
        MCP_ACCESS,
        /** The {@code MCP_WRITE_TOOLS} constant. */
        MCP_WRITE_TOOLS,
        /** The {@code MCP_HOSTED_AGENTS} constant. */
        MCP_HOSTED_AGENTS,
        /** The {@code DATABASES_INTERNET_EXPOSURE} constant. */
        DATABASES_INTERNET_EXPOSURE,
        /** The {@code SIGNED_IMAGES_ONLY} constant. */
        SIGNED_IMAGES_ONLY,
        /** The {@code CRD_DOCS} constant. */
        CRD_DOCS,
        /** The {@code LOG_INVESTIGATION_AGENT} constant. */
        LOG_INVESTIGATION_AGENT,
        /** The {@code ALLOWED_IMAGES} constant. */
        ALLOWED_IMAGES,
        /** The {@code ALLOWED_IMAGES_ORG_ADDITIONS} constant. */
        ALLOWED_IMAGES_ORG_ADDITIONS,
        /** The {@code USER_POOLS_OPEN_SIGN_UP} constant. */
        USER_POOLS_OPEN_SIGN_UP,
        /** The {@code USER_POOLS_WITHOUT_MFA} constant. */
        USER_POOLS_WITHOUT_MFA,
        /** The {@code USER_POOLS_SOCIAL_CONNECTIONS} constant. */
        USER_POOLS_SOCIAL_CONNECTIONS,
        /** The {@code USER_POOLS_ORGANIZATION_CONNECTIONS} constant. */
        USER_POOLS_ORGANIZATION_CONNECTIONS,
        /** The {@code HFCTL_DEVICE_LOGIN} constant. */
        HFCTL_DEVICE_LOGIN,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES,
        /** The {@code INFERENCE_OVERFLOW_FEDERATION} constant. */
        INFERENCE_OVERFLOW_FEDERATION,
        /** The {@code INFERENCE_OVERFLOW_EXTERNAL} constant. */
        INFERENCE_OVERFLOW_EXTERNAL,
        /** The {@code INFERENCE_REQUIRED_CERTIFICATIONS} constant. */
        INFERENCE_REQUIRED_CERTIFICATIONS,
        /** The {@code INFERENCE_CLIENT_TAGS} constant. */
        INFERENCE_CLIENT_TAGS,
        /** The {@code LLM_ASYNC_RETENTION_HOURS} constant. */
        LLM_ASYNC_RETENTION_HOURS,
        /** The {@code KAFKA_EXTERNAL_ACCESS} constant. */
        KAFKA_EXTERNAL_ACCESS,
        /** The {@code STREAM_CONNECT_EXTERNAL_ENDPOINTS} constant. */
        STREAM_CONNECT_EXTERNAL_ENDPOINTS,
        /** The {@code MCP_GATEWAY_WRITE_TOOLS} constant. */
        MCP_GATEWAY_WRITE_TOOLS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APPS_GIT_AUTO_SYNC} constant. */
        CONTAINER_APPS_GIT_AUTO_SYNC,
        /** The {@code CONTAINER_APPS_COMMAND_OVERRIDE} constant. */
        CONTAINER_APPS_COMMAND_OVERRIDE,
        /** The {@code INVITATION_LINKS} constant. */
        INVITATION_LINKS,
        /** The {@code DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER} constant. */
        DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER,
        /** The {@code PORT_FORWARD} constant. */
        PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINES_PORT_FORWARD} constant. */
        VIRTUAL_MACHINES_PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH} constant. */
        VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH,
        /** The {@code CONTAINER_APPS_PORT_FORWARD} constant. */
        CONTAINER_APPS_PORT_FORWARD,
        /** The {@code MANAGED_POSTGRESQL_PORT_FORWARD} constant. */
        MANAGED_POSTGRESQL_PORT_FORWARD,
        /** The {@code KEY_VALUE_CACHES_PORT_FORWARD} constant. */
        KEY_VALUE_CACHES_PORT_FORWARD,
        /** The {@code RED_TEAM_ALLOWED_MODELS} constant. */
        RED_TEAM_ALLOWED_MODELS,
        /** The {@code VIRTUAL_DESKTOPS_CLIPBOARD} constant. */
        VIRTUAL_DESKTOPS_CLIPBOARD,
        /** The {@code VIRTUAL_DESKTOPS_FILE_TRANSFER} constant. */
        VIRTUAL_DESKTOPS_FILE_TRANSFER,
        /** The {@code VIRTUAL_DESKTOPS_AUDIO} constant. */
        VIRTUAL_DESKTOPS_AUDIO,
        /** The {@code VIRTUAL_DESKTOPS_MICROPHONE} constant. */
        VIRTUAL_DESKTOPS_MICROPHONE,
        /** The {@code VIRTUAL_DESKTOPS_DISPLAY_RESIZE} constant. */
        VIRTUAL_DESKTOPS_DISPLAY_RESIZE,
        /** The {@code VIRTUAL_DESKTOPS_DRIVE} constant. */
        VIRTUAL_DESKTOPS_DRIVE,
        /** The {@code VIRTUAL_DESKTOPS_RECORDING_REQUIRED} constant. */
        VIRTUAL_DESKTOPS_RECORDING_REQUIRED,
        /** The {@code RED_TEAM_MAX_PROFILE} constant. */
        RED_TEAM_MAX_PROFILE,
        /** The {@code RED_TEAM_BRANCH_RUNS} constant. */
        RED_TEAM_BRANCH_RUNS,
        /** The {@code RED_TEAM_SCHEDULED_RUNS} constant. */
        RED_TEAM_SCHEDULED_RUNS,
        /** The {@code RED_TEAM_SERVICE_ACCOUNT_RUNS} constant. */
        RED_TEAM_SERVICE_ACCOUNT_RUNS,
        /** The {@code RED_TEAM_PUBLIC_REPOSITORIES} constant. */
        RED_TEAM_PUBLIC_REPOSITORIES,
        /** The {@code RED_TEAM_FINDINGS_EXPORT} constant. */
        RED_TEAM_FINDINGS_EXPORT,
        /** The {@code RED_TEAM_FIX_HANDOFF} constant. */
        RED_TEAM_FIX_HANDOFF,
        /** The {@code VOLUME_BACKUPS_REQUIRED} constant. */
        VOLUME_BACKUPS_REQUIRED,
        /** The {@code HELM_CONVERSION_EXTERNAL_ENGINE} constant. */
        HELM_CONVERSION_EXTERNAL_ENGINE,
        /** The {@code HELM_CONVERSION_PULL_REQUESTS} constant. */
        HELM_CONVERSION_PULL_REQUESTS,
        /** The {@code CODE_EXTERNAL_MODEL_PROVIDERS} constant. */
        CODE_EXTERNAL_MODEL_PROVIDERS,
        /** The {@code CODE_SESSION_RETENTION_DAYS} constant. */
        CODE_SESSION_RETENTION_DAYS,
        /** The {@code ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS} constant. */
        ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS,
        /** The {@code ACCESS_REQUESTS_APPROVER_NAMES} constant. */
        ACCESS_REQUESTS_APPROVER_NAMES,
        /** The {@code ACCESS_REQUESTS_MAX_DURATION_HOURS} constant. */
        ACCESS_REQUESTS_MAX_DURATION_HOURS,
        /** The {@code ACCESS_REQUESTS_PERMANENT} constant. */
        ACCESS_REQUESTS_PERMANENT,
        /** The {@code DIRECT_ACCESS_UNDER_DUAL_APPROVAL} constant. */
        DIRECT_ACCESS_UNDER_DUAL_APPROVAL,
        /** The {@code ENVIRONMENT_DIRECTORY} constant. */
        ENVIRONMENT_DIRECTORY,
        /** The {@code MCP_ACCESS} constant. */
        MCP_ACCESS,
        /** The {@code MCP_WRITE_TOOLS} constant. */
        MCP_WRITE_TOOLS,
        /** The {@code MCP_HOSTED_AGENTS} constant. */
        MCP_HOSTED_AGENTS,
        /** The {@code DATABASES_INTERNET_EXPOSURE} constant. */
        DATABASES_INTERNET_EXPOSURE,
        /** The {@code SIGNED_IMAGES_ONLY} constant. */
        SIGNED_IMAGES_ONLY,
        /** The {@code CRD_DOCS} constant. */
        CRD_DOCS,
        /** The {@code LOG_INVESTIGATION_AGENT} constant. */
        LOG_INVESTIGATION_AGENT,
        /** The {@code ALLOWED_IMAGES} constant. */
        ALLOWED_IMAGES,
        /** The {@code ALLOWED_IMAGES_ORG_ADDITIONS} constant. */
        ALLOWED_IMAGES_ORG_ADDITIONS,
        /** The {@code USER_POOLS_OPEN_SIGN_UP} constant. */
        USER_POOLS_OPEN_SIGN_UP,
        /** The {@code USER_POOLS_WITHOUT_MFA} constant. */
        USER_POOLS_WITHOUT_MFA,
        /** The {@code USER_POOLS_SOCIAL_CONNECTIONS} constant. */
        USER_POOLS_SOCIAL_CONNECTIONS,
        /** The {@code USER_POOLS_ORGANIZATION_CONNECTIONS} constant. */
        USER_POOLS_ORGANIZATION_CONNECTIONS,
        /** The {@code HFCTL_DEVICE_LOGIN} constant. */
        HFCTL_DEVICE_LOGIN,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES,
        /** The {@code INFERENCE_OVERFLOW_FEDERATION} constant. */
        INFERENCE_OVERFLOW_FEDERATION,
        /** The {@code INFERENCE_OVERFLOW_EXTERNAL} constant. */
        INFERENCE_OVERFLOW_EXTERNAL,
        /** The {@code INFERENCE_REQUIRED_CERTIFICATIONS} constant. */
        INFERENCE_REQUIRED_CERTIFICATIONS,
        /** The {@code INFERENCE_CLIENT_TAGS} constant. */
        INFERENCE_CLIENT_TAGS,
        /** The {@code LLM_ASYNC_RETENTION_HOURS} constant. */
        LLM_ASYNC_RETENTION_HOURS,
        /** The {@code KAFKA_EXTERNAL_ACCESS} constant. */
        KAFKA_EXTERNAL_ACCESS,
        /** The {@code STREAM_CONNECT_EXTERNAL_ENDPOINTS} constant. */
        STREAM_CONNECT_EXTERNAL_ENDPOINTS,
        /** The {@code MCP_GATEWAY_WRITE_TOOLS} constant. */
        MCP_GATEWAY_WRITE_TOOLS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
