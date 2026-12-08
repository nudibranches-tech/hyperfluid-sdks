# this file is @generated
"""Models for the Hyperfluid API.

Each model's module is imported the first time the model is used.
"""

from __future__ import annotations

# Importing a submodule (`list.py`, `t.py`) binds its name here, so this module's own names
# are kept clear of them.
import builtins as _builtins
import importlib as _importlib
import typing as _t

from ..serialization import UNSET, UnknownVariant, Unset

if _t.TYPE_CHECKING:
    from .abort_incomplete_multipart_upload_input import (
        AbortIncompleteMultipartUploadInput,
        AbortIncompleteMultipartUploadInputParam,
    )
    from .abort_managed_postgresql_import_upload_request_body import (
        AbortManagedPostgresqlImportUploadRequestBody,
        AbortManagedPostgresqlImportUploadRequestBodyParam,
    )
    from .abort_multipart_upload_request import (
        AbortMultipartUploadRequest,
        AbortMultipartUploadRequestParam,
    )
    from .accept_invitation_body import AcceptInvitationBody, AcceptInvitationBodyParam
    from .access_binding import AccessBinding
    from .access_check_item import AccessCheckItem, AccessCheckItemParam
    from .access_check_request_body import (
        AccessCheckRequestBody,
        AccessCheckRequestBodyParam,
    )
    from .access_check_result import AccessCheckResult
    from .access_explanation import AccessExplanation
    from .access_inventory_page import AccessInventoryPage
    from .access_line import AccessLine
    from .access_origin import AccessOrigin
    from .access_origin_direct_variant import AccessOriginDirectVariant
    from .access_origin_invitation_variant import AccessOriginInvitationVariant
    from .access_origin_request_variant import AccessOriginRequestVariant
    from .access_origin_system_variant import AccessOriginSystemVariant
    from .access_origin_unknown_variant import AccessOriginUnknownVariant
    from .access_relinquished_log import AccessRelinquishedLog
    from .access_request_applied_log import AccessRequestAppliedLog
    from .access_request_apply_failed_log import AccessRequestApplyFailedLog
    from .access_request_approval_invalidated_log import (
        AccessRequestApprovalInvalidatedLog,
    )
    from .access_request_approved_log import AccessRequestApprovedLog
    from .access_request_cancelled_log import AccessRequestCancelledLog
    from .access_request_created_log import AccessRequestCreatedLog
    from .access_request_escalated_log import AccessRequestEscalatedLog
    from .access_request_expired_log import AccessRequestExpiredLog
    from .access_request_impact import AccessRequestImpact
    from .access_request_list_response import AccessRequestListResponse
    from .access_request_narrowed_log import AccessRequestNarrowedLog
    from .access_request_platform_approved_log import AccessRequestPlatformApprovedLog
    from .access_request_preview import AccessRequestPreview
    from .access_request_register_item import AccessRequestRegisterItem
    from .access_request_register_page import AccessRequestRegisterPage
    from .access_request_rejected_log import AccessRequestRejectedLog
    from .access_request_replaced_log import AccessRequestReplacedLog
    from .access_request_response import AccessRequestResponse
    from .access_request_retried_log import AccessRequestRetriedLog
    from .access_request_summary import AccessRequestSummary
    from .access_through import AccessThrough, AccessThroughLiteral
    from .account_credential import AccountCredential
    from .account_identity_provider import AccountIdentityProvider
    from .account_overview import AccountOverview
    from .account_password import AccountPassword
    from .account_session import AccountSession
    from .acknowledge_changelogs_request import (
        AcknowledgeChangelogsRequest,
        AcknowledgeChangelogsRequestParam,
    )
    from .acknowledge_direct_access_change_body import (
        AcknowledgeDirectAccessChangeBody,
        AcknowledgeDirectAccessChangeBodyParam,
    )
    from .acknowledgement import Acknowledgement
    from .action_parameter import ActionParameter, ActionParameterParam
    from .action_result import ActionResult
    from .action_type import ActionType
    from .add_group_member_request_body import (
        AddGroupMemberRequestBody,
        AddGroupMemberRequestBodyParam,
    )
    from .add_service_account_attribute_request import (
        AddServiceAccountAttributeRequest,
        AddServiceAccountAttributeRequestParam,
    )
    from .add_user import AddUser, AddUserParam
    from .add_user_attribute_request import (
        AddUserAttributeRequest,
        AddUserAttributeRequestParam,
    )
    from .add_workstation_repository_response import AddWorkstationRepositoryResponse
    from .agent_decision_use_dto import AgentDecisionUseDto, AgentDecisionUseDtoParam
    from .agent_mode import AgentMode
    from .agent_request_kind import AgentRequestKind, AgentRequestKindLiteral
    from .agent_verdict_dto import AgentVerdictDto
    from .agent_workspaces import AgentWorkspaces
    from .agent_worktree import AgentWorktree
    from .ai_agent_budgets_dto import AiAgentBudgetsDto, AiAgentBudgetsDtoParam
    from .ai_agent_capabilities_response import AiAgentCapabilitiesResponse
    from .ai_agent_capability_response import AiAgentCapabilityResponse
    from .ai_agent_channel_limits_dto import (
        AiAgentChannelLimitsDto,
        AiAgentChannelLimitsDtoParam,
    )
    from .ai_agent_channel_phase_dto import (
        AiAgentChannelPhaseDto,
        AiAgentChannelPhaseDtoLiteral,
    )
    from .ai_agent_channel_state_dto import AiAgentChannelStateDto
    from .ai_agent_channels_response import AiAgentChannelsResponse
    from .ai_agent_data_source_dto import (
        AiAgentDataSourceDto,
        AiAgentDataSourceDtoParam,
    )
    from .ai_agent_decisions_dto import AiAgentDecisionsDto, AiAgentDecisionsDtoParam
    from .ai_agent_desired_state_dto import (
        AiAgentDesiredStateDto,
        AiAgentDesiredStateDtoLiteral,
    )
    from .ai_agent_discord_channel_config import (
        AiAgentDiscordChannelConfig,
        AiAgentDiscordChannelConfigParam,
    )
    from .ai_agent_discord_channel_view import AiAgentDiscordChannelView
    from .ai_agent_inference_dto import AiAgentInferenceDto, AiAgentInferenceDtoParam
    from .ai_agent_mail_dto import AiAgentMailDto, AiAgentMailDtoParam
    from .ai_agent_mail_mode_dto import AiAgentMailModeDto, AiAgentMailModeDtoLiteral
    from .ai_agent_mail_stats_response import AiAgentMailStatsResponse
    from .ai_agent_mail_status_dto import AiAgentMailStatusDto
    from .ai_agent_mailbox_phase_dto import (
        AiAgentMailboxPhaseDto,
        AiAgentMailboxPhaseDtoLiteral,
    )
    from .ai_agent_matrix_channel_config import (
        AiAgentMatrixChannelConfig,
        AiAgentMatrixChannelConfigParam,
    )
    from .ai_agent_matrix_channel_view import AiAgentMatrixChannelView
    from .ai_agent_matrix_relogin_requested_log import AiAgentMatrixReloginRequestedLog
    from .ai_agent_memory_response import AiAgentMemoryResponse
    from .ai_agent_response import AiAgentResponse
    from .ai_agent_session_summary import AiAgentSessionSummary
    from .ai_agent_session_turn import AiAgentSessionTurn
    from .ai_agent_session_turns_response import AiAgentSessionTurnsResponse
    from .ai_agent_sessions_response import AiAgentSessionsResponse
    from .ai_agent_slack_channel_config import (
        AiAgentSlackChannelConfig,
        AiAgentSlackChannelConfigParam,
    )
    from .ai_agent_slack_channel_view import AiAgentSlackChannelView
    from .ai_agent_slack_manifest_response import AiAgentSlackManifestResponse
    from .ai_agent_status_response import AiAgentStatusResponse
    from .ai_agent_widget_config import AiAgentWidgetConfig, AiAgentWidgetConfigParam
    from .ai_agent_widget_phase_dto import (
        AiAgentWidgetPhaseDto,
        AiAgentWidgetPhaseDtoLiteral,
    )
    from .ai_agent_widget_response import AiAgentWidgetResponse
    from .ai_agent_widget_script import AiAgentWidgetScript
    from .ai_classification_result_response import AiClassificationResultResponse
    from .ai_classify_request_body import (
        AiClassifyRequestBody,
        AiClassifyRequestBodyParam,
    )
    from .ai_classify_response_body import AiClassifyResponseBody
    from .ai_edit_request import AiEditRequest, AiEditRequestParam
    from .ai_edit_response import AiEditResponse
    from .ai_usage_breakdown_response import AiUsageBreakdownResponse
    from .ai_usage_breakdown_row import AiUsageBreakdownRow
    from .ai_usage_model_kind import AiUsageModelKind, AiUsageModelKindLiteral
    from .ai_usage_point import AiUsagePoint
    from .ai_usage_principal_type import (
        AiUsagePrincipalType,
        AiUsagePrincipalTypeLiteral,
    )
    from .ai_usage_series import AiUsageSeries
    from .ai_usage_summary_response import AiUsageSummaryResponse
    from .ai_usage_timeseries_response import AiUsageTimeseriesResponse
    from .ai_usage_totals import AiUsageTotals
    from .airflow_connection_condition_response import (
        AirflowConnectionConditionResponse,
    )
    from .airflow_connection_response import AirflowConnectionResponse
    from .airflow_connection_s3_session import AirflowConnectionS3Session
    from .airflow_crd_spec_response import AirflowCrdSpecResponse
    from .airflow_crd_status_response import AirflowCrdStatusResponse
    from .airflow_egress_request import AirflowEgressRequest, AirflowEgressRequestParam
    from .airflow_in_cluster_link_request import (
        AirflowInClusterLinkRequest,
        AirflowInClusterLinkRequestParam,
    )
    from .airflow_link_kind import AirflowLinkKind, AirflowLinkKindLiteral
    from .airflow_node_tier import AirflowNodeTier, AirflowNodeTierLiteral
    from .airflow_pod_response import AirflowPodResponse
    from .airflow_response import AirflowResponse
    from .airflow_ui_permissions_response import AirflowUiPermissionsResponse
    from .alert_event_dto import AlertEventDto
    from .alert_level import AlertLevel, AlertLevelLiteral
    from .alert_rule_body import AlertRuleBody, AlertRuleBodyParam
    from .alert_rule_dto import AlertRuleDto
    from .alertable_panel_dto import AlertablePanelDto
    from .analytics_summary import AnalyticsSummary
    from .analytics_trend_point import AnalyticsTrendPoint
    from .analytics_trends import AnalyticsTrends
    from .antivirus_config import AntivirusConfig, AntivirusConfigParam
    from .api_error_body import ApiErrorBody
    from .api_key_response import ApiKeyResponse
    from .app_instance_custom_domain import (
        AppInstanceCustomDomain,
        AppInstanceCustomDomainParam,
    )
    from .app_instance_response import AppInstanceResponse
    from .app_protocol import AppProtocol, AppProtocolLiteral
    from .app_template_response import AppTemplateResponse
    from .app_usage_ref import AppUsageRef
    from .applied_effect import AppliedEffect, AppliedEffectLiteral
    from .applied_proposal import AppliedProposal
    from .apply_approval_preset_response import ApplyApprovalPresetResponse
    from .apply_manifests_request import (
        ApplyManifestsRequest,
        ApplyManifestsRequestParam,
    )
    from .apply_manifests_response import ApplyManifestsResponse
    from .apply_ontology_proposal_request import (
        ApplyOntologyProposalRequest,
        ApplyOntologyProposalRequestParam,
    )
    from .approval_comment_view import ApprovalCommentView
    from .approval_kind import ApprovalKind, ApprovalKindLiteral
    from .approval_rule import ApprovalRule
    from .approval_rule_change_request import (
        ApprovalRuleChangeRequest,
        ApprovalRuleChangeRequestParam,
    )
    from .approval_rule_changed_log import ApprovalRuleChangedLog
    from .approval_rule_history_entry import ApprovalRuleHistoryEntry
    from .approval_rule_key import ApprovalRuleKey, ApprovalRuleKeyLiteral
    from .approval_rules_response import ApprovalRulesResponse
    from .approval_view import ApprovalView
    from .approver_group import ApproverGroup, ApproverGroupLiteral
    from .archive_download_response import ArchiveDownloadResponse
    from .archive_export_request import ArchiveExportRequest, ArchiveExportRequestParam
    from .archive_file_type import ArchiveFileType, ArchiveFileTypeLiteral
    from .archive_import_request import ArchiveImportRequest, ArchiveImportRequestParam
    from .archive_operation_status import (
        ArchiveOperationStatus,
        ArchiveOperationStatusLiteral,
    )
    from .archive_operation_type import (
        ArchiveOperationType,
        ArchiveOperationTypeLiteral,
    )
    from .argocd_application_deleted_log import ArgocdApplicationDeletedLog
    from .argocd_application_detail import ArgocdApplicationDetail
    from .argocd_application_list_response import ArgocdApplicationListResponse
    from .argocd_application_summary import ArgocdApplicationSummary
    from .argocd_auto_sync import ArgocdAutoSync
    from .argocd_auto_sync_paused_log import ArgocdAutoSyncPausedLog
    from .argocd_auto_sync_resumed_log import ArgocdAutoSyncResumedLog
    from .argocd_auto_sync_state import ArgocdAutoSyncState, ArgocdAutoSyncStateLiteral
    from .argocd_change_revision_request import (
        ArgocdChangeRevisionRequest,
        ArgocdChangeRevisionRequestParam,
    )
    from .argocd_connection_action import (
        ArgocdConnectionAction,
        ArgocdConnectionActionLiteral,
    )
    from .argocd_connection_changed_log import ArgocdConnectionChangedLog
    from .argocd_connection_response import ArgocdConnectionResponse
    from .argocd_connection_summary import ArgocdConnectionSummary
    from .argocd_connection_test_response import ArgocdConnectionTestResponse
    from .argocd_counters import ArgocdCounters
    from .argocd_deployed_container_app import ArgocdDeployedContainerApp
    from .argocd_error_code import ArgocdErrorCode, ArgocdErrorCodeLiteral
    from .argocd_field_change import ArgocdFieldChange
    from .argocd_generator_kind import ArgocdGeneratorKind, ArgocdGeneratorKindLiteral
    from .argocd_health_status import ArgocdHealthStatus, ArgocdHealthStatusLiteral
    from .argocd_last_sync import ArgocdLastSync
    from .argocd_live_diff_response import ArgocdLiveDiffResponse
    from .argocd_notice import ArgocdNotice
    from .argocd_notice_auto_sync_reenabled_outside_variant import (
        ArgocdNoticeAutoSyncReenabledOutsideVariant,
    )
    from .argocd_notice_paused_outside_hyperfluid_variant import (
        ArgocdNoticePausedOutsideHyperfluidVariant,
    )
    from .argocd_notice_revision_reverted_variant import (
        ArgocdNoticeRevisionRevertedVariant,
    )
    from .argocd_notice_sync_deferred_variant import ArgocdNoticeSyncDeferredVariant
    from .argocd_open_record import ArgocdOpenRecord
    from .argocd_open_record_kind import (
        ArgocdOpenRecordKind,
        ArgocdOpenRecordKindLiteral,
    )
    from .argocd_operation_info import ArgocdOperationInfo
    from .argocd_operation_phase import (
        ArgocdOperationPhase,
        ArgocdOperationPhaseLiteral,
    )
    from .argocd_origin import ArgocdOrigin
    from .argocd_origin_app_of_apps_variant import ArgocdOriginAppOfAppsVariant
    from .argocd_origin_application_set_variant import ArgocdOriginApplicationSetVariant
    from .argocd_origin_standalone_variant import ArgocdOriginStandaloneVariant
    from .argocd_pause_info import ArgocdPauseInfo
    from .argocd_pause_request import ArgocdPauseRequest, ArgocdPauseRequestParam
    from .argocd_project_warning import ArgocdProjectWarning
    from .argocd_project_warning_cluster_resources_allowed_variant import (
        ArgocdProjectWarningClusterResourcesAllowedVariant,
    )
    from .argocd_project_warning_destination_outside_environments_variant import (
        ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
    )
    from .argocd_project_warning_project_unreadable_variant import (
        ArgocdProjectWarningProjectUnreadableVariant,
    )
    from .argocd_read_only_reason import (
        ArgocdReadOnlyReason,
        ArgocdReadOnlyReasonLiteral,
    )
    from .argocd_refresh_request import ArgocdRefreshRequest, ArgocdRefreshRequestParam
    from .argocd_resource_diff import ArgocdResourceDiff
    from .argocd_resume_request import ArgocdResumeRequest, ArgocdResumeRequestParam
    from .argocd_revision_changed_log import ArgocdRevisionChangedLog
    from .argocd_revision_locked_reason import (
        ArgocdRevisionLockedReason,
        ArgocdRevisionLockedReasonLiteral,
    )
    from .argocd_revision_options_response import ArgocdRevisionOptionsResponse
    from .argocd_revision_override import ArgocdRevisionOverride
    from .argocd_source_info import ArgocdSourceInfo
    from .argocd_source_kind import ArgocdSourceKind, ArgocdSourceKindLiteral
    from .argocd_sync_request import ArgocdSyncRequest, ArgocdSyncRequestParam
    from .argocd_sync_requested_log import ArgocdSyncRequestedLog
    from .argocd_sync_status import ArgocdSyncStatus, ArgocdSyncStatusLiteral
    from .argocd_unresolved_reason import (
        ArgocdUnresolvedReason,
        ArgocdUnresolvedReasonLiteral,
    )
    from .argocd_version_warning import (
        ArgocdVersionWarning,
        ArgocdVersionWarningLiteral,
    )
    from .ask_ai_agent_request import AskAiAgentRequest, AskAiAgentRequestParam
    from .ask_ai_agent_response import AskAiAgentResponse
    from .assistant_answer import AssistantAnswer
    from .assistant_request import AssistantRequest, AssistantRequestParam
    from .atlas_article import AtlasArticle
    from .atlas_article_summary import AtlasArticleSummary
    from .atlas_assistant_request import (
        AtlasAssistantRequest,
        AtlasAssistantRequestParam,
    )
    from .atlas_assistant_response import AtlasAssistantResponse
    from .atlas_assistant_source import AtlasAssistantSource
    from .atlas_assistant_status import (
        AtlasAssistantStatus,
        AtlasAssistantStatusLiteral,
    )
    from .atlas_entry import AtlasEntry
    from .atlas_entry_kind import AtlasEntryKind, AtlasEntryKindLiteral
    from .atlas_localized_text import AtlasLocalizedText
    from .atlas_manifest import AtlasManifest
    from .atlas_persona import AtlasPersona
    from .atlas_procedure_revision import AtlasProcedureRevision
    from .atlas_save_entry import AtlasSaveEntry, AtlasSaveEntryParam
    from .atlas_search_request import AtlasSearchRequest, AtlasSearchRequestParam
    from .atlas_search_response import AtlasSearchResponse
    from .atlas_search_result import AtlasSearchResult
    from .atlas_status import AtlasStatus, AtlasStatusLiteral
    from .atlas_verification import AtlasVerification
    from .atlas_visibility import AtlasVisibility, AtlasVisibilityLiteral
    from .atlas_workspace import AtlasWorkspace
    from .attach_virtual_machine_disk_request_body import (
        AttachVirtualMachineDiskRequestBody,
        AttachVirtualMachineDiskRequestBodyParam,
    )
    from .attempt_status import AttemptStatus, AttemptStatusLiteral
    from .audit_actor import AuditActor
    from .audit_actor_kind import AuditActorKind, AuditActorKindLiteral
    from .audit_entry_kind import AuditEntryKind, AuditEntryKindLiteral
    from .audit_log_event import AuditLogEvent
    from .audit_log_event_access_relinquished_variant import (
        AuditLogEventAccessRelinquishedVariant,
    )
    from .audit_log_event_access_request_applied_variant import (
        AuditLogEventAccessRequestAppliedVariant,
    )
    from .audit_log_event_access_request_apply_failed_variant import (
        AuditLogEventAccessRequestApplyFailedVariant,
    )
    from .audit_log_event_access_request_approval_invalidated_variant import (
        AuditLogEventAccessRequestApprovalInvalidatedVariant,
    )
    from .audit_log_event_access_request_approved_variant import (
        AuditLogEventAccessRequestApprovedVariant,
    )
    from .audit_log_event_access_request_cancelled_variant import (
        AuditLogEventAccessRequestCancelledVariant,
    )
    from .audit_log_event_access_request_created_variant import (
        AuditLogEventAccessRequestCreatedVariant,
    )
    from .audit_log_event_access_request_escalated_variant import (
        AuditLogEventAccessRequestEscalatedVariant,
    )
    from .audit_log_event_access_request_expired_variant import (
        AuditLogEventAccessRequestExpiredVariant,
    )
    from .audit_log_event_access_request_narrowed_variant import (
        AuditLogEventAccessRequestNarrowedVariant,
    )
    from .audit_log_event_access_request_platform_approved_variant import (
        AuditLogEventAccessRequestPlatformApprovedVariant,
    )
    from .audit_log_event_access_request_rejected_variant import (
        AuditLogEventAccessRequestRejectedVariant,
    )
    from .audit_log_event_access_request_replaced_variant import (
        AuditLogEventAccessRequestReplacedVariant,
    )
    from .audit_log_event_access_request_retried_variant import (
        AuditLogEventAccessRequestRetriedVariant,
    )
    from .audit_log_event_ai_agent_matrix_relogin_requested_variant import (
        AuditLogEventAiAgentMatrixReloginRequestedVariant,
    )
    from .audit_log_event_approval_rule_changed_variant import (
        AuditLogEventApprovalRuleChangedVariant,
    )
    from .audit_log_event_argocd_application_deleted_variant import (
        AuditLogEventArgocdApplicationDeletedVariant,
    )
    from .audit_log_event_argocd_auto_sync_paused_variant import (
        AuditLogEventArgocdAutoSyncPausedVariant,
    )
    from .audit_log_event_argocd_auto_sync_resumed_variant import (
        AuditLogEventArgocdAutoSyncResumedVariant,
    )
    from .audit_log_event_argocd_connection_changed_variant import (
        AuditLogEventArgocdConnectionChangedVariant,
    )
    from .audit_log_event_argocd_revision_changed_variant import (
        AuditLogEventArgocdRevisionChangedVariant,
    )
    from .audit_log_event_argocd_sync_requested_variant import (
        AuditLogEventArgocdSyncRequestedVariant,
    )
    from .audit_log_event_authz_break_glass_used_variant import (
        AuditLogEventAuthzBreakGlassUsedVariant,
    )
    from .audit_log_event_authz_organization_policy_revoked_variant import (
        AuditLogEventAuthzOrganizationPolicyRevokedVariant,
    )
    from .audit_log_event_bucket_created_variant import (
        AuditLogEventBucketCreatedVariant,
    )
    from .audit_log_event_bucket_lifecycle_updated_variant import (
        AuditLogEventBucketLifecycleUpdatedVariant,
    )
    from .audit_log_event_bucket_object_lock_updated_variant import (
        AuditLogEventBucketObjectLockUpdatedVariant,
    )
    from .audit_log_event_code_session_action_variant import (
        AuditLogEventCodeSessionActionVariant,
    )
    from .audit_log_event_console_authz_decision_variant import (
        AuditLogEventConsoleAuthzDecisionVariant,
    )
    from .audit_log_event_container_app_image_synced_variant import (
        AuditLogEventContainerAppImageSyncedVariant,
    )
    from .audit_log_event_data_dock_opa_evaluation_variant import (
        AuditLogEventDataDockOpaEvaluationVariant,
    )
    from .audit_log_event_direct_access_change_acknowledged_variant import (
        AuditLogEventDirectAccessChangeAcknowledgedVariant,
    )
    from .audit_log_event_direct_access_change_bypassed_rule_variant import (
        AuditLogEventDirectAccessChangeBypassedRuleVariant,
    )
    from .audit_log_event_direct_access_changed_variant import (
        AuditLogEventDirectAccessChangedVariant,
    )
    from .audit_log_event_environment_classified_variant import (
        AuditLogEventEnvironmentClassifiedVariant,
    )
    from .audit_log_event_helm_conversion_branch_pushed_variant import (
        AuditLogEventHelmConversionBranchPushedVariant,
    )
    from .audit_log_event_helm_conversion_delivery_attempted_variant import (
        AuditLogEventHelmConversionDeliveryAttemptedVariant,
    )
    from .audit_log_event_helm_conversion_delivery_failed_variant import (
        AuditLogEventHelmConversionDeliveryFailedVariant,
    )
    from .audit_log_event_helm_conversion_pull_request_opened_variant import (
        AuditLogEventHelmConversionPullRequestOpenedVariant,
    )
    from .audit_log_event_helm_conversion_pull_requests_consent_variant import (
        AuditLogEventHelmConversionPullRequestsConsentVariant,
    )
    from .audit_log_event_helm_conversion_repository_deleted_variant import (
        AuditLogEventHelmConversionRepositoryDeletedVariant,
    )
    from .audit_log_event_helm_conversion_repository_registered_variant import (
        AuditLogEventHelmConversionRepositoryRegisteredVariant,
    )
    from .audit_log_event_helm_conversion_run_cancelled_variant import (
        AuditLogEventHelmConversionRunCancelledVariant,
    )
    from .audit_log_event_helm_conversion_run_started_variant import (
        AuditLogEventHelmConversionRunStartedVariant,
    )
    from .audit_log_event_helm_conversion_settings_updated_variant import (
        AuditLogEventHelmConversionSettingsUpdatedVariant,
    )
    from .audit_log_event_log_investigation_variant import (
        AuditLogEventLogInvestigationVariant,
    )
    from .audit_log_event_managed_postgresql_import_created_variant import (
        AuditLogEventManagedPostgresqlImportCreatedVariant,
    )
    from .audit_log_event_manifests_applied_variant import (
        AuditLogEventManifestsAppliedVariant,
    )
    from .audit_log_event_matrix_bot_relogin_requested_variant import (
        AuditLogEventMatrixBotReloginRequestedVariant,
    )
    from .audit_log_event_mcp_tool_call_variant import AuditLogEventMcpToolCallVariant
    from .audit_log_event_network_edge_cut_variant import (
        AuditLogEventNetworkEdgeCutVariant,
    )
    from .audit_log_event_network_edge_restored_variant import (
        AuditLogEventNetworkEdgeRestoredVariant,
    )
    from .audit_log_event_object_storage_owner_key_revealed_variant import (
        AuditLogEventObjectStorageOwnerKeyRevealedVariant,
    )
    from .audit_log_event_object_storage_replicated_variant import (
        AuditLogEventObjectStorageReplicatedVariant,
    )
    from .audit_log_event_object_storage_usage_collected_variant import (
        AuditLogEventObjectStorageUsageCollectedVariant,
    )
    from .audit_log_event_platform_admin_action_variant import (
        AuditLogEventPlatformAdminActionVariant,
    )
    from .audit_log_event_platform_uplink_event_variant import (
        AuditLogEventPlatformUplinkEventVariant,
    )
    from .audit_log_event_port_forward_variant import AuditLogEventPortForwardVariant
    from .audit_log_event_quota_temporary_raise_reverted_variant import (
        AuditLogEventQuotaTemporaryRaiseRevertedVariant,
    )
    from .audit_log_event_red_team_finding_handed_off_variant import (
        AuditLogEventRedTeamFindingHandedOffVariant,
    )
    from .audit_log_event_red_team_finding_triaged_variant import (
        AuditLogEventRedTeamFindingTriagedVariant,
    )
    from .audit_log_event_red_team_findings_exported_variant import (
        AuditLogEventRedTeamFindingsExportedVariant,
    )
    from .audit_log_event_red_team_repository_registered_variant import (
        AuditLogEventRedTeamRepositoryRegisteredVariant,
    )
    from .audit_log_event_red_team_run_cancelled_variant import (
        AuditLogEventRedTeamRunCancelledVariant,
    )
    from .audit_log_event_red_team_run_requested_variant import (
        AuditLogEventRedTeamRunRequestedVariant,
    )
    from .audit_log_event_red_team_schedule_disabled_variant import (
        AuditLogEventRedTeamScheduleDisabledVariant,
    )
    from .audit_log_event_red_team_settings_changed_variant import (
        AuditLogEventRedTeamSettingsChangedVariant,
    )
    from .audit_log_event_runtime_security_alert_variant import (
        AuditLogEventRuntimeSecurityAlertVariant,
    )
    from .audit_log_event_s3_gateway_access_summary_variant import (
        AuditLogEventS3GatewayAccessSummaryVariant,
    )
    from .audit_log_event_s3_gateway_decision_variant import (
        AuditLogEventS3GatewayDecisionVariant,
    )
    from .audit_log_event_s3_gateway_delegated_variant import (
        AuditLogEventS3GatewayDelegatedVariant,
    )
    from .audit_log_event_s3_gateway_gate_denied_variant import (
        AuditLogEventS3GatewayGateDeniedVariant,
    )
    from .audit_log_event_s3_gateway_session_issued_variant import (
        AuditLogEventS3GatewaySessionIssuedVariant,
    )
    from .audit_log_event_scm_credential_changed_variant import (
        AuditLogEventScmCredentialChangedVariant,
    )
    from .audit_log_event_security_decision_variant import (
        AuditLogEventSecurityDecisionVariant,
    )
    from .audit_log_event_service_account_credentials_issued_variant import (
        AuditLogEventServiceAccountCredentialsIssuedVariant,
    )
    from .audit_log_event_service_account_sponsor_changed_variant import (
        AuditLogEventServiceAccountSponsorChangedVariant,
    )
    from .audit_log_event_service_account_sponsor_lost_variant import (
        AuditLogEventServiceAccountSponsorLostVariant,
    )
    from .audit_log_event_service_link_created_variant import (
        AuditLogEventServiceLinkCreatedVariant,
    )
    from .audit_log_event_service_link_deleted_variant import (
        AuditLogEventServiceLinkDeletedVariant,
    )
    from .audit_log_event_sftp_account_created_variant import (
        AuditLogEventSftpAccountCreatedVariant,
    )
    from .audit_log_event_sftp_account_deleted_variant import (
        AuditLogEventSftpAccountDeletedVariant,
    )
    from .audit_log_event_sftp_account_updated_variant import (
        AuditLogEventSftpAccountUpdatedVariant,
    )
    from .audit_log_event_sftp_exposure_changed_variant import (
        AuditLogEventSftpExposureChangedVariant,
    )
    from .audit_log_event_sftp_key_added_variant import AuditLogEventSftpKeyAddedVariant
    from .audit_log_event_sftp_key_revoked_variant import (
        AuditLogEventSftpKeyRevokedVariant,
    )
    from .audit_log_event_sftp_session_variant import AuditLogEventSftpSessionVariant
    from .audit_log_event_sponsored_access_removed_variant import (
        AuditLogEventSponsoredAccessRemovedVariant,
    )
    from .audit_log_event_temporary_grant_expired_variant import (
        AuditLogEventTemporaryGrantExpiredVariant,
    )
    from .audit_log_event_trino_query_completed_variant import (
        AuditLogEventTrinoQueryCompletedVariant,
    )
    from .audit_log_event_type import AuditLogEventType, AuditLogEventTypeLiteral
    from .audit_log_event_virtual_desktop_session_variant import (
        AuditLogEventVirtualDesktopSessionVariant,
    )
    from .audit_log_event_virtual_machine_change_variant import (
        AuditLogEventVirtualMachineChangeVariant,
    )
    from .audit_log_event_virtual_machine_console_session_variant import (
        AuditLogEventVirtualMachineConsoleSessionVariant,
    )
    from .audit_log_event_volume_backup_action_variant import (
        AuditLogEventVolumeBackupActionVariant,
    )
    from .audit_log_event_volume_backup_workspace_accessed_variant import (
        AuditLogEventVolumeBackupWorkspaceAccessedVariant,
    )
    from .audit_log_event_volume_lifecycle_variant import (
        AuditLogEventVolumeLifecycleVariant,
    )
    from .audit_log_event_workstation_agent_request_variant import (
        AuditLogEventWorkstationAgentRequestVariant,
    )
    from .audit_log_event_workstation_file_access_variant import (
        AuditLogEventWorkstationFileAccessVariant,
    )
    from .audit_log_event_workstation_preview_session_variant import (
        AuditLogEventWorkstationPreviewSessionVariant,
    )
    from .audit_log_event_workstation_terminal_command_variant import (
        AuditLogEventWorkstationTerminalCommandVariant,
    )
    from .audit_log_freshness import AuditLogFreshness
    from .audit_log_page_audit_entry import AuditLogPageAuditEntry
    from .audit_log_page_audit_entry_data_item import AuditLogPageAuditEntryDataItem
    from .audit_log_page_list_audit_log_item import AuditLogPageListAuditLogItem
    from .audit_log_page_list_audit_log_item_data_item import (
        AuditLogPageListAuditLogItemDataItem,
    )
    from .audit_log_protocol import AuditLogProtocol, AuditLogProtocolLiteral
    from .authorize_preview_response import AuthorizePreviewResponse
    from .authz_break_glass_used_log import AuthzBreakGlassUsedLog
    from .authz_organization_policy_revoked_log import AuthzOrganizationPolicyRevokedLog
    from .auto_suspend_input import AutoSuspendInput, AutoSuspendInputParam
    from .autoscaling_spec import AutoscalingSpec, AutoscalingSpecParam
    from .availability import Availability
    from .availability_state import AvailabilityState, AvailabilityStateLiteral
    from .available_image import AvailableImage
    from .backend_driver import BackendDriver, BackendDriverLiteral
    from .backup_origin import BackupOrigin, BackupOriginLiteral
    from .backup_placement import BackupPlacement, BackupPlacementLiteral
    from .backup_policy import BackupPolicy, BackupPolicyLiteral
    from .backup_target_crd_spec_response import BackupTargetCrdSpecResponse
    from .backup_target_instance import (
        BackupTargetInstance,
        BackupTargetInstanceLiteral,
    )
    from .backup_target_response import BackupTargetResponse
    from .backup_target_source_request import (
        BackupTargetSourceRequest,
        BackupTargetSourceRequestParam,
    )
    from .backup_target_source_request_external_variant import (
        BackupTargetSourceRequestExternalVariant,
        BackupTargetSourceRequestExternalVariantParam,
    )
    from .backup_target_source_request_internal_variant import (
        BackupTargetSourceRequestInternalVariant,
        BackupTargetSourceRequestInternalVariantParam,
    )
    from .backup_target_volume_points_response import BackupTargetVolumePointsResponse
    from .bifrost_event_dto import BifrostEventDto
    from .bifrost_event_status import BifrostEventStatus, BifrostEventStatusLiteral
    from .bifrost_events_response import BifrostEventsResponse
    from .bifrost_feature_status_response import BifrostFeatureStatusResponse
    from .bifrost_info_response import BifrostInfoResponse
    from .bifrost_overview_response import BifrostOverviewResponse
    from .bifrost_protocol import BifrostProtocol, BifrostProtocolLiteral
    from .bifrost_timeseries_point_dto import BifrostTimeseriesPointDto
    from .bifrost_timeseries_response import BifrostTimeseriesResponse
    from .bifrost_top_response import BifrostTopResponse
    from .bifrost_top_row_dto import BifrostTopRowDto
    from .branch_list import BranchList
    from .bucket_archive_operation import BucketArchiveOperation
    from .bucket_created_log import BucketCreatedLog
    from .bucket_credentials import BucketCredentials
    from .bucket_field import BucketField, BucketFieldLiteral
    from .bucket_lifecycle_response import BucketLifecycleResponse
    from .bucket_lifecycle_updated_log import BucketLifecycleUpdatedLog
    from .bucket_object import BucketObject
    from .bucket_object_listing import BucketObjectListing
    from .bucket_object_lock_response import BucketObjectLockResponse
    from .bucket_object_lock_status import (
        BucketObjectLockStatus,
        BucketObjectLockStatusLiteral,
    )
    from .bucket_object_lock_updated_log import BucketObjectLockUpdatedLog
    from .bucket_object_version import BucketObjectVersion
    from .bucket_object_version_listing import BucketObjectVersionListing
    from .bucket_option_unavailable import (
        BucketOptionUnavailable,
        BucketOptionUnavailableLiteral,
    )
    from .bucket_ref_spec_response import BucketRefSpecResponse
    from .bucket_tag_input import BucketTagInput, BucketTagInputParam
    from .bucket_tags_view import BucketTagsView
    from .bucket_versioning_request_status import (
        BucketVersioningRequestStatus,
        BucketVersioningRequestStatusLiteral,
    )
    from .bucket_versioning_response import BucketVersioningResponse
    from .bucket_versioning_setting import (
        BucketVersioningSetting,
        BucketVersioningSettingLiteral,
    )
    from .bucket_versioning_status import (
        BucketVersioningStatus,
        BucketVersioningStatusLiteral,
    )
    from .budget_author import BudgetAuthor, BudgetAuthorLiteral
    from .budget_window import BudgetWindow, BudgetWindowLiteral
    from .budgets_overview import BudgetsOverview
    from .canonical_refs import CanonicalRefs
    from .capacity_usage_item_response import CapacityUsageItemResponse
    from .catalog_exposure_response import CatalogExposureResponse
    from .catalog_exposure_table_entry import CatalogExposureTableEntry
    from .catalog_failure_kind import CatalogFailureKind, CatalogFailureKindLiteral
    from .catalog_introspection_failure import CatalogIntrospectionFailure
    from .catalog_item import CatalogItem
    from .catalog_model import CatalogModel
    from .catalog_repository_response import CatalogRepositoryResponse
    from .catalog_response import CatalogResponse
    from .catalogue_mode import CatalogueMode, CatalogueModeLiteral
    from .ceph_zone_response import CephZoneResponse
    from .changelog_entry_response import ChangelogEntryResponse
    from .channel_body import ChannelBody, ChannelBodyParam
    from .channel_kind import ChannelKind, ChannelKindLiteral
    from .channel_test_dto import ChannelTestDto
    from .chart_encodings import ChartEncodings, ChartEncodingsParam
    from .chart_options import ChartOptions, ChartOptionsParam
    from .chart_type import ChartType, ChartTypeLiteral
    from .check_image_source_response import CheckImageSourceResponse
    from .check_method import CheckMethod, CheckMethodLiteral
    from .check_name_availability_response_data import CheckNameAvailabilityResponseData
    from .check_organization_name_availability_response_data import (
        CheckOrganizationNameAvailabilityResponseData,
    )
    from .checkout_request import CheckoutRequest, CheckoutRequestParam
    from .class_source import ClassSource, ClassSourceLiteral
    from .classification_config import ClassificationConfig, ClassificationConfigParam
    from .classification_stats_response import ClassificationStatsResponse
    from .cli_version_response import CliVersionResponse
    from .clone_iceberg_table_request_body import (
        CloneIcebergTableRequestBody,
        CloneIcebergTableRequestBodyParam,
    )
    from .code_abort_response import CodeAbortResponse
    from .code_always_allowed_dto import (
        CodeAlwaysAllowedDto,
        CodeAlwaysAllowedDtoLiteral,
    )
    from .code_blocked_destination import CodeBlockedDestination
    from .code_change import CodeChange
    from .code_changed_file import CodeChangedFile
    from .code_changes import CodeChanges
    from .code_command_kind import CodeCommandKind, CodeCommandKindLiteral
    from .code_context_usage import CodeContextUsage
    from .code_edit_queued_message_request import (
        CodeEditQueuedMessageRequest,
        CodeEditQueuedMessageRequestParam,
    )
    from .code_file_content import CodeFileContent
    from .code_file_entry import CodeFileEntry
    from .code_handoff_input import CodeHandoffInput, CodeHandoffInputParam
    from .code_message import CodeMessage
    from .code_message_author import CodeMessageAuthor
    from .code_network_access_dto import (
        CodeNetworkAccessDto,
        CodeNetworkAccessDtoLiteral,
    )
    from .code_network_dto import CodeNetworkDto, CodeNetworkDtoParam
    from .code_owner_dto import CodeOwnerDto
    from .code_permission_mode_dto import (
        CodePermissionModeDto,
        CodePermissionModeDtoLiteral,
    )
    from .code_principal_kind_dto import (
        CodePrincipalKindDto,
        CodePrincipalKindDtoLiteral,
    )
    from .code_profile_response import CodeProfileResponse
    from .code_profile_sharing_dto import (
        CodeProfileSharingDto,
        CodeProfileSharingDtoLiteral,
    )
    from .code_pull_request_request import (
        CodePullRequestRequest,
        CodePullRequestRequestParam,
    )
    from .code_pull_request_response import CodePullRequestResponse
    from .code_queue_wait import CodeQueueWait, CodeQueueWaitLiteral
    from .code_queued_attachment import CodeQueuedAttachment
    from .code_queued_message import CodeQueuedMessage
    from .code_repository_dto import CodeRepositoryDto
    from .code_repository_input import CodeRepositoryInput, CodeRepositoryInputParam
    from .code_repository_provider_dto import (
        CodeRepositoryProviderDto,
        CodeRepositoryProviderDtoLiteral,
    )
    from .code_sandbox_size_dto import CodeSandboxSizeDto, CodeSandboxSizeDtoLiteral
    from .code_secret_ref_dto import CodeSecretRefDto, CodeSecretRefDtoParam
    from .code_secret_scope_dto import CodeSecretScopeDto, CodeSecretScopeDtoLiteral
    from .code_secret_variable_dto import (
        CodeSecretVariableDto,
        CodeSecretVariableDtoParam,
    )
    from .code_send_message_request import (
        CodeSendMessageRequest,
        CodeSendMessageRequestParam,
    )
    from .code_send_message_response import CodeSendMessageResponse
    from .code_session_access_dto import CodeSessionAccessDto
    from .code_session_action_log import CodeSessionActionLog
    from .code_session_activity_dto import (
        CodeSessionActivityDto,
        CodeSessionActivityDtoLiteral,
    )
    from .code_session_condition_dto import CodeSessionConditionDto
    from .code_session_network import CodeSessionNetwork
    from .code_session_phase_dto import CodeSessionPhaseDto, CodeSessionPhaseDtoLiteral
    from .code_session_purpose_dto import (
        CodeSessionPurposeDto,
        CodeSessionPurposeDtoLiteral,
    )
    from .code_session_resources import CodeSessionResources
    from .code_session_response import CodeSessionResponse
    from .code_session_scope import CodeSessionScope, CodeSessionScopeLiteral
    from .code_session_summary import CodeSessionSummary
    from .code_setup_dto import CodeSetupDto
    from .code_setup_state_dto import CodeSetupStateDto, CodeSetupStateDtoLiteral
    from .code_slash_command import CodeSlashCommand
    from .code_title_source_dto import CodeTitleSourceDto, CodeTitleSourceDtoLiteral
    from .code_unregistered_dto import CodeUnregisteredDto
    from .code_unregistered_state import (
        CodeUnregisteredState,
        CodeUnregisteredStateLiteral,
    )
    from .code_variable_dto import CodeVariableDto, CodeVariableDtoParam
    from .code_visibility_dto import CodeVisibilityDto, CodeVisibilityDtoLiteral
    from .collector_state import CollectorState, CollectorStateLiteral
    from .collector_status import CollectorStatus
    from .commit_request import CommitRequest, CommitRequestParam
    from .commit_response import CommitResponse
    from .comparator import Comparator, ComparatorLiteral
    from .complete_managed_postgresql_import_upload_request_body import (
        CompleteManagedPostgresqlImportUploadRequestBody,
        CompleteManagedPostgresqlImportUploadRequestBodyParam,
    )
    from .complete_multipart_upload_request import (
        CompleteMultipartUploadRequest,
        CompleteMultipartUploadRequestParam,
    )
    from .completed_part_info import CompletedPartInfo, CompletedPartInfoParam
    from .compute_dock_crd_partition import ComputeDockCrdPartition
    from .compute_dock_crd_spec_response import ComputeDockCrdSpecResponse
    from .compute_dock_partition_status import ComputeDockPartitionStatus
    from .compute_dock_response import ComputeDockResponse
    from .compute_engine_input import ComputeEngineInput, ComputeEngineInputLiteral
    from .condition import Condition, ConditionParam
    from .condition_kind import ConditionKind, ConditionKindLiteral
    from .condition_principal_attribute_equals_variant import (
        ConditionPrincipalAttributeEqualsVariant,
        ConditionPrincipalAttributeEqualsVariantParam,
    )
    from .condition_request_attribute_equals_variant import (
        ConditionRequestAttributeEqualsVariant,
        ConditionRequestAttributeEqualsVariantParam,
    )
    from .condition_view import ConditionView
    from .confidence import Confidence, ConfidenceLiteral
    from .confidence_assessment import ConfidenceAssessment
    from .config_applied_state import ConfigAppliedState, ConfigAppliedStateLiteral
    from .config_applied_view import ConfigAppliedView
    from .configuration_model import ConfigurationModel, ConfigurationModelLiteral
    from .connector_descriptor_response import ConnectorDescriptorResponse
    from .console_authz_decision_log import ConsoleAuthzDecisionLog
    from .console_config_feature_flag import (
        ConsoleConfigFeatureFlag,
        ConsoleConfigFeatureFlagLiteral,
    )
    from .console_session_phase import ConsoleSessionPhase, ConsoleSessionPhaseLiteral
    from .container_app_argocd_response import ContainerAppArgocdResponse
    from .container_app_argocd_state import (
        ContainerAppArgocdState,
        ContainerAppArgocdStateLiteral,
    )
    from .container_app_crd_spec_response import ContainerAppCrdSpecResponse
    from .container_app_image_synced_log import ContainerAppImageSyncedLog
    from .container_app_metrics import ContainerAppMetrics, ContainerAppMetricsParam
    from .container_app_platform_url_response import ContainerAppPlatformUrlResponse
    from .container_app_pod_info import ContainerAppPodInfo
    from .container_app_port_input import (
        ContainerAppPortInput,
        ContainerAppPortInputParam,
    )
    from .container_app_port_response import ContainerAppPortResponse
    from .container_app_response import ContainerAppResponse
    from .container_app_usage_dto import ContainerAppUsageDto
    from .container_app_volume_usage_dto import ContainerAppVolumeUsageDto
    from .container_app_volumes_response import ContainerAppVolumesResponse
    from .container_apps_usage_response import ContainerAppsUsageResponse
    from .container_row import ContainerRow
    from .context_provider_response import ContextProviderResponse
    from .contextual_restriction_response import ContextualRestrictionResponse
    from .copilot_generate_request import (
        CopilotGenerateRequest,
        CopilotGenerateRequestParam,
    )
    from .copilot_generate_response import CopilotGenerateResponse
    from .copilot_repair_context import CopilotRepairContext, CopilotRepairContextParam
    from .copilot_turn import CopilotTurn, CopilotTurnParam
    from .copilot_widget_proposal import CopilotWidgetProposal
    from .copy_destination_config import (
        CopyDestinationConfig,
        CopyDestinationConfigParam,
    )
    from .copy_destination_config_data_container_variant import (
        CopyDestinationConfigDataContainerVariant,
        CopyDestinationConfigDataContainerVariantParam,
    )
    from .copy_destination_config_external_s3_variant import (
        CopyDestinationConfigExternalS3Variant,
        CopyDestinationConfigExternalS3VariantParam,
    )
    from .copy_destination_config_harbor_bucket_variant import (
        CopyDestinationConfigHarborBucketVariant,
        CopyDestinationConfigHarborBucketVariantParam,
    )
    from .copy_s3_source_config import CopyS3SourceConfig, CopyS3SourceConfigParam
    from .copy_s3_source_config_data_container_variant import (
        CopyS3SourceConfigDataContainerVariant,
        CopyS3SourceConfigDataContainerVariantParam,
    )
    from .copy_s3_source_config_external_s3_variant import (
        CopyS3SourceConfigExternalS3Variant,
        CopyS3SourceConfigExternalS3VariantParam,
    )
    from .copy_s3_source_config_harbor_bucket_variant import (
        CopyS3SourceConfigHarborBucketVariant,
        CopyS3SourceConfigHarborBucketVariantParam,
    )
    from .copy_source_config import CopySourceConfig, CopySourceConfigParam
    from .count_ref_request import CountRefRequest, CountRefRequestParam
    from .count_secrets_response import CountSecretsResponse
    from .coverage_attempt import CoverageAttempt
    from .coverage_status import CoverageStatus, CoverageStatusLiteral
    from .coverage_unit import CoverageUnit
    from .crd_owner import CrdOwner
    from .crd_owner_gitops_variant import CrdOwnerGitopsVariant
    from .crd_owner_pipeline_variant import CrdOwnerPipelineVariant
    from .crd_owner_ui_variant import CrdOwnerUiVariant
    from .crd_owner_unknown_variant import CrdOwnerUnknownVariant
    from .crd_status_snapshot import CrdStatusSnapshot
    from .create_access_request_body import (
        CreateAccessRequestBody,
        CreateAccessRequestBodyParam,
    )
    from .create_action_type_request import (
        CreateActionTypeRequest,
        CreateActionTypeRequestParam,
    )
    from .create_ai_agent_request import CreateAiAgentRequest, CreateAiAgentRequestParam
    from .create_airflow_connection_request import (
        CreateAirflowConnectionRequest,
        CreateAirflowConnectionRequestParam,
    )
    from .create_airflow_crd_request_body import (
        CreateAirflowCrdRequestBody,
        CreateAirflowCrdRequestBodyParam,
    )
    from .create_api_key_request import CreateApiKeyRequest, CreateApiKeyRequestParam
    from .create_api_key_response import CreateApiKeyResponse
    from .create_app_instance_crd_request_body import (
        CreateAppInstanceCrdRequestBody,
        CreateAppInstanceCrdRequestBodyParam,
    )
    from .create_backup_target_crd_request_body import (
        CreateBackupTargetCrdRequestBody,
        CreateBackupTargetCrdRequestBodyParam,
    )
    from .create_code_session_request import (
        CreateCodeSessionRequest,
        CreateCodeSessionRequestParam,
    )
    from .create_compute_dock_crd_request_body import (
        CreateComputeDockCrdRequestBody,
        CreateComputeDockCrdRequestBodyParam,
    )
    from .create_connector_ingest_request import (
        CreateConnectorIngestRequest,
        CreateConnectorIngestRequestParam,
    )
    from .create_container_app_crd_request_body import (
        CreateContainerAppCrdRequestBody,
        CreateContainerAppCrdRequestBodyParam,
    )
    from .create_context_enricher_pipeline_request import (
        CreateContextEnricherPipelineRequest,
    )
    from .create_context_provider_body import (
        CreateContextProviderBody,
        CreateContextProviderBodyParam,
    )
    from .create_contextual_restriction_body import (
        CreateContextualRestrictionBody,
        CreateContextualRestrictionBodyParam,
    )
    from .create_copy_pipeline_request import CreateCopyPipelineRequest
    from .create_dashboard_request import (
        CreateDashboardRequest,
        CreateDashboardRequestParam,
    )
    from .create_data_dock_catalog_request import (
        CreateDataDockCatalogRequest,
        CreateDataDockCatalogRequestParam,
    )
    from .create_data_dock_catalog_response import CreateDataDockCatalogResponse
    from .create_data_dock_request_body import (
        CreateDataDockRequestBody,
        CreateDataDockRequestBodyParam,
    )
    from .create_decision_scan_pipeline_request import CreateDecisionScanPipelineRequest
    from .create_dev_workstation_request import (
        CreateDevWorkstationRequest,
        CreateDevWorkstationRequestParam,
    )
    from .create_domain_verification_request_body import (
        CreateDomainVerificationRequestBody,
        CreateDomainVerificationRequestBodyParam,
    )
    from .create_faker_schema_request import (
        CreateFakerSchemaRequest,
        CreateFakerSchemaRequestParam,
    )
    from .create_faker_table_request import (
        CreateFakerTableRequest,
        CreateFakerTableRequestParam,
    )
    from .create_faker_table_structured_request import (
        CreateFakerTableStructuredRequest,
        CreateFakerTableStructuredRequestParam,
    )
    from .create_file_router_pipeline_request import CreateFileRouterPipelineRequest
    from .create_file_sorter_request import CreateFileSorterRequest
    from .create_folder_request import CreateFolderRequest, CreateFolderRequestParam
    from .create_forgejo_runner_request import (
        CreateForgejoRunnerRequest,
        CreateForgejoRunnerRequestParam,
    )
    from .create_g_drive_pipeline_request import CreateGDrivePipelineRequest
    from .create_github_connection_request import (
        CreateGithubConnectionRequest,
        CreateGithubConnectionRequestParam,
    )
    from .create_github_runner_request import (
        CreateGithubRunnerRequest,
        CreateGithubRunnerRequestParam,
    )
    from .create_grant_request_body import (
        CreateGrantRequestBody,
        CreateGrantRequestBodyParam,
    )
    from .create_group_request_body import (
        CreateGroupRequestBody,
        CreateGroupRequestBodyParam,
    )
    from .create_harbor_crd_request_body import (
        CreateHarborCrdRequestBody,
        CreateHarborCrdRequestBodyParam,
    )
    from .create_hf_bucket_request import (
        CreateHfBucketRequest,
        CreateHfBucketRequestParam,
    )
    from .create_hf_key_value_cache_crd_request_body import (
        CreateHfKeyValueCacheCrdRequestBody,
        CreateHfKeyValueCacheCrdRequestBodyParam,
    )
    from .create_hf_rabbit_mq_crd_request_body import (
        CreateHfRabbitMqCrdRequestBody,
        CreateHfRabbitMqCrdRequestBodyParam,
    )
    from .create_iceberg_data_container_request_body import (
        CreateIcebergDataContainerRequestBody,
        CreateIcebergDataContainerRequestBodyParam,
    )
    from .create_iceberg_table_metadata_request import (
        CreateIcebergTableMetadataRequest,
        CreateIcebergTableMetadataRequestParam,
    )
    from .create_identity_provider_request import (
        CreateIdentityProviderRequest,
        CreateIdentityProviderRequestParam,
    )
    from .create_inbound_email_pipeline_request import CreateInboundEmailPipelineRequest
    from .create_invitation_request import (
        CreateInvitationRequest,
        CreateInvitationRequestParam,
    )
    from .create_kafka_hf_service_request import (
        CreateKafkaHfServiceRequest,
        CreateKafkaHfServiceRequestParam,
    )
    from .create_kafka_hf_topic_request import (
        CreateKafkaHfTopicRequest,
        CreateKafkaHfTopicRequestParam,
    )
    from .create_link_type_request import (
        CreateLinkTypeRequest,
        CreateLinkTypeRequestParam,
    )
    from .create_log_investigation_request import (
        CreateLogInvestigationRequest,
        CreateLogInvestigationRequestParam,
    )
    from .create_managed_postgresql_backup_crd_request_body import (
        CreateManagedPostgresqlBackupCrdRequestBody,
        CreateManagedPostgresqlBackupCrdRequestBodyParam,
    )
    from .create_managed_postgresql_crd_request_body import (
        CreateManagedPostgresqlCrdRequestBody,
        CreateManagedPostgresqlCrdRequestBodyParam,
    )
    from .create_managed_postgresql_import_crd_request_body import (
        CreateManagedPostgresqlImportCrdRequestBody,
        CreateManagedPostgresqlImportCrdRequestBodyParam,
    )
    from .create_managed_postgresql_user_crd_request_body import (
        CreateManagedPostgresqlUserCrdRequestBody,
        CreateManagedPostgresqlUserCrdRequestBodyParam,
    )
    from .create_medallion_schema_request import (
        CreateMedallionSchemaRequest,
        CreateMedallionSchemaRequestParam,
    )
    from .create_model_serving_request import (
        CreateModelServingRequest,
        CreateModelServingRequestParam,
    )
    from .create_nextflow_crd_request_body import (
        CreateNextflowCrdRequestBody,
        CreateNextflowCrdRequestBodyParam,
    )
    from .create_object_type_request import (
        CreateObjectTypeRequest,
        CreateObjectTypeRequestParam,
    )
    from .create_open_data_pipeline_request import CreateOpenDataPipelineRequest
    from .create_or_update_egress_allowlist_request import (
        CreateOrUpdateEgressAllowlistRequest,
        CreateOrUpdateEgressAllowlistRequestParam,
    )
    from .create_organization_policy_request_body import (
        CreateOrganizationPolicyRequestBody,
        CreateOrganizationPolicyRequestBodyParam,
    )
    from .create_organization_request_body import (
        CreateOrganizationRequestBody,
        CreateOrganizationRequestBodyParam,
    )
    from .create_page_splitter_pipeline_request import CreatePageSplitterPipelineRequest
    from .create_pipeline_request_v2 import (
        CreatePipelineRequestV2,
        CreatePipelineRequestV2Param,
    )
    from .create_pipeline_request_v2_context_enricher_variant import (
        CreatePipelineRequestV2ContextEnricherVariant,
        CreatePipelineRequestV2ContextEnricherVariantParam,
    )
    from .create_pipeline_request_v2_copy_variant import (
        CreatePipelineRequestV2CopyVariant,
        CreatePipelineRequestV2CopyVariantParam,
    )
    from .create_pipeline_request_v2_decision_scan_variant import (
        CreatePipelineRequestV2DecisionScanVariant,
        CreatePipelineRequestV2DecisionScanVariantParam,
    )
    from .create_pipeline_request_v2_file_router_variant import (
        CreatePipelineRequestV2FileRouterVariant,
        CreatePipelineRequestV2FileRouterVariantParam,
    )
    from .create_pipeline_request_v2_file_sorter_variant import (
        CreatePipelineRequestV2FileSorterVariant,
        CreatePipelineRequestV2FileSorterVariantParam,
    )
    from .create_pipeline_request_v2_inbound_email_variant import (
        CreatePipelineRequestV2InboundEmailVariant,
        CreatePipelineRequestV2InboundEmailVariantParam,
    )
    from .create_pipeline_request_v2_open_data_variant import (
        CreatePipelineRequestV2OpenDataVariant,
        CreatePipelineRequestV2OpenDataVariantParam,
    )
    from .create_pipeline_request_v2_page_splitter_variant import (
        CreatePipelineRequestV2PageSplitterVariant,
        CreatePipelineRequestV2PageSplitterVariantParam,
    )
    from .create_pipeline_request_v2_share_point_variant import (
        CreatePipelineRequestV2SharePointVariant,
        CreatePipelineRequestV2SharePointVariantParam,
    )
    from .create_pipeline_request_v2_trino_variant import (
        CreatePipelineRequestV2TrinoVariant,
        CreatePipelineRequestV2TrinoVariantParam,
    )
    from .create_pipeline_request_v2g_drive_variant import (
        CreatePipelineRequestV2gDriveVariant,
        CreatePipelineRequestV2gDriveVariantParam,
    )
    from .create_pipeline_request_v2s3_copy_variant import (
        CreatePipelineRequestV2s3CopyVariant,
        CreatePipelineRequestV2s3CopyVariantParam,
    )
    from .create_postgresql_data_container_request_body import (
        CreatePostgresqlDataContainerRequestBody,
        CreatePostgresqlDataContainerRequestBodyParam,
    )
    from .create_property_definition_request import (
        CreatePropertyDefinitionRequest,
        CreatePropertyDefinitionRequestParam,
    )
    from .create_red_team_schedule_request import (
        CreateRedTeamScheduleRequest,
        CreateRedTeamScheduleRequestParam,
    )
    from .create_ref_request import CreateRefRequest, CreateRefRequestParam
    from .create_registry_project_request_body import (
        CreateRegistryProjectRequestBody,
        CreateRegistryProjectRequestBodyParam,
    )
    from .create_registry_proxy_request_body import (
        CreateRegistryProxyRequestBody,
        CreateRegistryProxyRequestBodyParam,
    )
    from .create_role_request_body import (
        CreateRoleRequestBody,
        CreateRoleRequestBodyParam,
    )
    from .create_s3_copy_pipeline_request import CreateS3CopyPipelineRequest
    from .create_saved_query_request import (
        CreateSavedQueryRequest,
        CreateSavedQueryRequestParam,
    )
    from .create_secret_request_body import (
        CreateSecretRequestBody,
        CreateSecretRequestBodyParam,
    )
    from .create_service_account_crd_request_body import (
        CreateServiceAccountCrdRequestBody,
        CreateServiceAccountCrdRequestBodyParam,
    )
    from .create_service_link_request_body import (
        CreateServiceLinkRequestBody,
        CreateServiceLinkRequestBodyParam,
    )
    from .create_session_request import CreateSessionRequest, CreateSessionRequestParam
    from .create_session_response import CreateSessionResponse
    from .create_sftp_account_request import (
        CreateSftpAccountRequest,
        CreateSftpAccountRequestParam,
    )
    from .create_share_point_pipeline_request import CreateSharePointPipelineRequest
    from .create_signup_request_body import (
        CreateSignupRequestBody,
        CreateSignupRequestBodyParam,
    )
    from .create_signup_request_response import CreateSignupRequestResponse
    from .create_skill_registry_request import (
        CreateSkillRegistryRequest,
        CreateSkillRegistryRequestParam,
    )
    from .create_skill_request import CreateSkillRequest, CreateSkillRequestParam
    from .create_support_message_request import (
        CreateSupportMessageRequest,
        CreateSupportMessageRequestParam,
    )
    from .create_support_ticket_request import (
        CreateSupportTicketRequest,
        CreateSupportTicketRequestParam,
    )
    from .create_table_classification_body import (
        CreateTableClassificationBody,
        CreateTableClassificationBodyParam,
    )
    from .create_trino_pipeline_request import CreateTrinoPipelineRequest
    from .create_user import CreateUser, CreateUserParam
    from .create_virtual_machine_crd_request_body import (
        CreateVirtualMachineCrdRequestBody,
        CreateVirtualMachineCrdRequestBodyParam,
    )
    from .create_virtual_machine_desktop_body import (
        CreateVirtualMachineDesktopBody,
        CreateVirtualMachineDesktopBodyParam,
    )
    from .create_virtual_machine_user_crd_request_body import (
        CreateVirtualMachineUserCrdRequestBody,
        CreateVirtualMachineUserCrdRequestBodyParam,
    )
    from .create_volume_backup_request import (
        CreateVolumeBackupRequest,
        CreateVolumeBackupRequestParam,
    )
    from .create_volume_crd_request_body import (
        CreateVolumeCrdRequestBody,
        CreateVolumeCrdRequestBodyParam,
    )
    from .create_volume_restore_request import (
        CreateVolumeRestoreRequest,
        CreateVolumeRestoreRequestParam,
    )
    from .create_workstation_template_request import (
        CreateWorkstationTemplateRequest,
        CreateWorkstationTemplateRequestParam,
    )
    from .credential_location import CredentialLocation, CredentialLocationLiteral
    from .credit_balance import CreditBalance
    from .credit_budgets_response import CreditBudgetsResponse
    from .credit_ledger_line import CreditLedgerLine
    from .credit_ledger_response import CreditLedgerResponse
    from .credit_spend_by_model import CreditSpendByModel
    from .credit_spend_by_model_response import CreditSpendByModelResponse
    from .custom_domain_availability_response import CustomDomainAvailabilityResponse
    from .custom_domain_dns_record import CustomDomainDnsRecord
    from .custom_domain_holder import CustomDomainHolder
    from .custom_domain_input import CustomDomainInput, CustomDomainInputParam
    from .custom_domain_response import CustomDomainResponse
    from .custom_domain_target_response import CustomDomainTargetResponse
    from .custom_domain_tls_mode_input import (
        CustomDomainTlsModeInput,
        CustomDomainTlsModeInputLiteral,
    )
    from .custom_flavor_bounds_dto import CustomFlavorBoundsDto
    from .custom_limit_field import CustomLimitField, CustomLimitFieldLiteral
    from .custom_metric_names_response import CustomMetricNamesResponse
    from .custom_metric_series_dto import CustomMetricSeriesDto
    from .custom_metrics_query_request import (
        CustomMetricsQueryRequest,
        CustomMetricsQueryRequestParam,
    )
    from .custom_metrics_query_response import CustomMetricsQueryResponse
    from .custom_resource_input import CustomResourceInput, CustomResourceInputParam
    from .cut_owner import CutOwner, CutOwnerLiteral
    from .cve_action import CveAction, CveActionLiteral
    from .cve_enforcement import CveEnforcement
    from .cve_platform_policy import CvePlatformPolicy
    from .cve_policy_preset import CvePolicyPreset, CvePolicyPresetLiteral
    from .cve_rule import CveRule
    from .cve_rule_input import CveRuleInput, CveRuleInputParam
    from .dashboard import Dashboard
    from .dashboard_status import DashboardStatus, DashboardStatusLiteral
    from .dashboard_summary import DashboardSummary
    from .dashboard_variable import DashboardVariable, DashboardVariableParam
    from .dashboard_version_summary import DashboardVersionSummary
    from .dashboard_widget import DashboardWidget, DashboardWidgetParam
    from .data_access_baseline import DataAccessBaseline, DataAccessBaselineLiteral
    from .data_container_overview import DataContainerOverview
    from .data_dock import DataDock
    from .data_dock_catalog_info import DataDockCatalogInfo
    from .data_dock_catalog_kind import DataDockCatalogKind, DataDockCatalogKindLiteral
    from .data_dock_external_response_data import DataDockExternalResponseData
    from .data_dock_internet_exposure_response import DataDockInternetExposureResponse
    from .data_dock_kind import DataDockKind
    from .data_dock_kind_external_response import DataDockKindExternalResponse
    from .data_dock_kind_external_response_trino_internal_variant import (
        DataDockKindExternalResponseTrinoInternalVariant,
    )
    from .data_dock_kind_request import DataDockKindRequest, DataDockKindRequestParam
    from .data_dock_kind_request_trino_internal_variant import (
        DataDockKindRequestTrinoInternalVariant,
        DataDockKindRequestTrinoInternalVariantParam,
    )
    from .data_dock_kind_trino_internal_variant import DataDockKindTrinoInternalVariant
    from .data_dock_resource_groups_response import DataDockResourceGroupsResponse
    from .data_dock_search_request import (
        DataDockSearchRequest,
        DataDockSearchRequestParam,
    )
    from .data_dock_search_response import DataDockSearchResponse
    from .data_dock_search_result_item import DataDockSearchResultItem
    from .data_dock_security_settings_response import DataDockSecuritySettingsResponse
    from .data_dock_status import DataDockStatus, DataDockStatusLiteral
    from .data_dock_type import DataDockType, DataDockTypeLiteral
    from .data_verb import DataVerb, DataVerbLiteral
    from .data_verb_decision import DataVerbDecision
    from .decide_access_request_body import (
        DecideAccessRequestBody,
        DecideAccessRequestBodyParam,
    )
    from .decide_sensitivity import DecideSensitivity, DecideSensitivityParam
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
    from .decision_runner import DecisionRunner, DecisionRunnerLiteral
    from .decision_serving_config import (
        DecisionServingConfig,
        DecisionServingConfigParam,
    )
    from .decision_surface import DecisionSurface, DecisionSurfaceLiteral
    from .declared_by import DeclaredBy
    from .declared_extension import DeclaredExtension
    from .declared_kind import DeclaredKind, DeclaredKindLiteral
    from .declared_link import DeclaredLink
    from .declared_network import DeclaredNetwork
    from .deduping_strategy import DedupingStrategy, DedupingStrategyParam
    from .default_retention_input import (
        DefaultRetentionInput,
        DefaultRetentionInputParam,
    )
    from .delete_directory_response import DeleteDirectoryResponse
    from .delete_prefix_result import DeletePrefixResult
    from .delete_preview_downstream import DeletePreviewDownstream
    from .delete_preview_response import DeletePreviewResponse
    from .delete_warning import DeleteWarning
    from .destination_config import DestinationConfig, DestinationConfigParam
    from .detach_image_source_request import (
        DetachImageSourceRequest,
        DetachImageSourceRequestParam,
    )
    from .dev_workstation_audit_status import DevWorkstationAuditStatus
    from .dev_workstation_egress_flows_response import DevWorkstationEgressFlowsResponse
    from .dev_workstation_egress_response import DevWorkstationEgressResponse
    from .dev_workstation_metrics import DevWorkstationMetrics
    from .dev_workstation_network_response import DevWorkstationNetworkResponse
    from .dev_workstation_response import DevWorkstationResponse
    from .dev_workstation_setup_report_response import DevWorkstationSetupReportResponse
    from .dev_workstation_status_response import DevWorkstationStatusResponse
    from .dev_workstation_transcript_entry import DevWorkstationTranscriptEntry
    from .digest_signature import DigestSignature
    from .digest_signatures_request import (
        DigestSignaturesRequest,
        DigestSignaturesRequestParam,
    )
    from .digest_signatures_response import DigestSignaturesResponse
    from .direct_access_change_acknowledged_log import DirectAccessChangeAcknowledgedLog
    from .direct_access_change_bypassed_rule_log import (
        DirectAccessChangeBypassedRuleLog,
    )
    from .direct_access_change_page import DirectAccessChangePage
    from .direct_access_change_response import DirectAccessChangeResponse
    from .direct_access_changed_log import DirectAccessChangedLog
    from .direct_change_text import DirectChangeText
    from .discard_request import DiscardRequest, DiscardRequestParam
    from .disk_apply_mode import DiskApplyMode, DiskApplyModeLiteral
    from .document_kind import DocumentKind, DocumentKindLiteral
    from .domain_verification_response import DomainVerificationResponse
    from .domain_verification_state_dto import (
        DomainVerificationStateDto,
        DomainVerificationStateDtoLiteral,
    )
    from .downgrade_offer import DowngradeOffer
    from .download_service_account_response import DownloadServiceAccountResponse
    from .drop_reason_count import DropReasonCount
    from .duplicate_dashboard_request import (
        DuplicateDashboardRequest,
        DuplicateDashboardRequestParam,
    )
    from .dynamic_label import DynamicLabel
    from .dynamic_label_placeholder import (
        DynamicLabelPlaceholder,
        DynamicLabelPlaceholderParam,
    )
    from .earlier_recovery_window import EarlierRecoveryWindow
    from .edge_action_body import EdgeActionBody, EdgeActionBodyParam
    from .edge_action_response import EdgeActionResponse
    from .edge_class import EdgeClass, EdgeClassLiteral
    from .edge_cut import EdgeCut
    from .edge_link import EdgeLink
    from .edge_traffic_response import EdgeTrafficResponse
    from .effect import Effect, EffectLiteral
    from .effective_data_access_response import EffectiveDataAccessResponse
    from .effective_security_settings_response import EffectiveSecuritySettingsResponse
    from .effective_volume_backend import EffectiveVolumeBackend
    from .egress_allowlist_response import EgressAllowlistResponse
    from .egress_destination_kind_dto import (
        EgressDestinationKindDto,
        EgressDestinationKindDtoLiteral,
    )
    from .egress_flow_summary_dto import EgressFlowSummaryDto
    from .egress_verdict_dto import EgressVerdictDto, EgressVerdictDtoLiteral
    from .eligibility_basis import EligibilityBasis
    from .eligibility_source import EligibilitySource
    from .eligibility_via import EligibilityVia, EligibilityViaLiteral
    from .email_auth_policy import EmailAuthPolicy, EmailAuthPolicyLiteral
    from .enable_sql_engine_request import (
        EnableSqlEngineRequest,
        EnableSqlEngineRequestParam,
    )
    from .enable_sql_engine_response import EnableSqlEngineResponse
    from .encryption_at_rest import EncryptionAtRest, EncryptionAtRestLiteral
    from .ending_access_ref import EndingAccessRef
    from .enforcement_status import EnforcementStatus, EnforcementStatusLiteral
    from .engine import Engine, EngineLiteral
    from .env_var_input import EnvVarInput, EnvVarInputParam
    from .env_var_spec_response import EnvVarSpecResponse
    from .environment_classification import (
        EnvironmentClassification,
        EnvironmentClassificationLiteral,
    )
    from .environment_classified_log import EnvironmentClassifiedLog
    from .environment_directory_entry import EnvironmentDirectoryEntry
    from .environment_governance import (
        EnvironmentGovernance,
        EnvironmentGovernanceParam,
    )
    from .environment_label import EnvironmentLabel, EnvironmentLabelLiteral
    from .environment_map_node import EnvironmentMapNode
    from .environment_map_response import EnvironmentMapResponse
    from .environment_ref import EnvironmentRef
    from .evidence import Evidence
    from .evidence_item import EvidenceItem
    from .evidence_link import EvidenceLink
    from .evidence_link_kind import EvidenceLinkKind, EvidenceLinkKindLiteral
    from .excluded_block import ExcludedBlock
    from .execute_action_request import ExecuteActionRequest, ExecuteActionRequestParam
    from .execute_request import ExecuteRequest, ExecuteRequestParam
    from .execution import Execution
    from .explain_access_body import ExplainAccessBody, ExplainAccessBodyParam
    from .explain_reason import ExplainReason, ExplainReasonLiteral
    from .exposed_table_ref import ExposedTableRef, ExposedTableRefParam
    from .exposure_mode import ExposureMode, ExposureModeLiteral
    from .extension_catalog_item import ExtensionCatalogItem
    from .extension_chain import ExtensionChain
    from .extension_ensure import ExtensionEnsure, ExtensionEnsureLiteral
    from .extension_phase import ExtensionPhase, ExtensionPhaseLiteral
    from .extension_request_item import ExtensionRequestItem, ExtensionRequestItemParam
    from .extension_status import ExtensionStatus
    from .external_s3_bucket import ExternalS3Bucket, ExternalS3BucketParam
    from .faker_field_type import FakerFieldType
    from .faker_schema_overview import FakerSchemaOverview
    from .faker_table_field_options import (
        FakerTableFieldOptions,
        FakerTableFieldOptionsParam,
    )
    from .faker_table_fields import FakerTableFields, FakerTableFieldsParam
    from .faker_table_overview import FakerTableOverview
    from .faker_table_template import FakerTableTemplate
    from .feature_request import FeatureRequest, FeatureRequestParam
    from .file_content import FileContent
    from .file_import_result import FileImportResult
    from .file_mount_input import FileMountInput, FileMountInputParam
    from .file_mount_response import FileMountResponse
    from .file_mount_source_input import FileMountSourceInput, FileMountSourceInputParam
    from .file_mount_source_input_inline_variant import (
        FileMountSourceInputInlineVariant,
        FileMountSourceInputInlineVariantParam,
    )
    from .file_mount_source_input_secret_manager_variant import (
        FileMountSourceInputSecretManagerVariant,
        FileMountSourceInputSecretManagerVariantParam,
    )
    from .file_mount_source_response import FileMountSourceResponse
    from .file_mount_source_response_inline_variant import (
        FileMountSourceResponseInlineVariant,
    )
    from .file_mount_source_response_secret_manager_variant import (
        FileMountSourceResponseSecretManagerVariant,
    )
    from .file_preview import FilePreview
    from .file_sorter_destination_config import (
        FileSorterDestinationConfig,
        FileSorterDestinationConfigParam,
    )
    from .file_sorter_routing_config import (
        FileSorterRoutingConfig,
        FileSorterRoutingConfigParam,
    )
    from .file_sorter_source_config import (
        FileSorterSourceConfig,
        FileSorterSourceConfigParam,
    )
    from .file_sorter_source_config_data_container_variant import (
        FileSorterSourceConfigDataContainerVariant,
        FileSorterSourceConfigDataContainerVariantParam,
    )
    from .file_sorter_source_config_external_s3_variant import (
        FileSorterSourceConfigExternalS3Variant,
        FileSorterSourceConfigExternalS3VariantParam,
    )
    from .file_sorter_source_config_harbor_bucket_variant import (
        FileSorterSourceConfigHarborBucketVariant,
        FileSorterSourceConfigHarborBucketVariantParam,
    )
    from .finding import Finding
    from .finding_filter import FindingFilter, FindingFilterParam
    from .fix_target import FixTarget, FixTargetLiteral
    from .fixable_counts import FixableCounts
    from .flow_direction import FlowDirection, FlowDirectionLiteral
    from .flow_verdict import FlowVerdict, FlowVerdictLiteral
    from .follow_up_log_investigation_request import (
        FollowUpLogInvestigationRequest,
        FollowUpLogInvestigationRequestParam,
    )
    from .forge_alignment_response import ForgeAlignmentResponse
    from .forgejo_repo_entry import ForgejoRepoEntry
    from .forgejo_runner_response import ForgejoRunnerResponse
    from .forgejo_runner_status_response import ForgejoRunnerStatusResponse
    from .fork_code_session_request import (
        ForkCodeSessionRequest,
        ForkCodeSessionRequestParam,
    )
    from .g_drive_extraction_config import (
        GDriveExtractionConfig,
        GDriveExtractionConfigParam,
    )
    from .g_drive_extraction_type import (
        GDriveExtractionType,
        GDriveExtractionTypeLiteral,
    )
    from .g_drive_source_config import GDriveSourceConfig, GDriveSourceConfigParam
    from .gc_status_response import GcStatusResponse
    from .generate_ontology_request import (
        GenerateOntologyRequest,
        GenerateOntologyRequestParam,
    )
    from .get_console_config_response import GetConsoleConfigResponse
    from .get_faker_field_types_response import GetFakerFieldTypesResponse
    from .get_faker_schema_response import GetFakerSchemaResponse
    from .get_faker_table_response import GetFakerTableResponse
    from .get_faker_tables_response import GetFakerTablesResponse
    from .get_run_response import GetRunResponse
    from .git_diff import GitDiff
    from .git_file_status import GitFileStatus
    from .git_image_source import GitImageSource, GitImageSourceParam
    from .git_provider import GitProvider, GitProviderLiteral
    from .git_ref import GitRef, GitRefParam
    from .git_ref_branch_variant import GitRefBranchVariant, GitRefBranchVariantParam
    from .git_ref_tag_variant import GitRefTagVariant, GitRefTagVariantParam
    from .git_repo_status import GitRepoStatus
    from .github_connection_credential_dto import (
        GithubConnectionCredentialDto,
        GithubConnectionCredentialDtoParam,
    )
    from .github_connection_credential_dto_github_app_variant import (
        GithubConnectionCredentialDtoGithubAppVariant,
        GithubConnectionCredentialDtoGithubAppVariantParam,
    )
    from .github_connection_credential_dto_pat_variant import (
        GithubConnectionCredentialDtoPatVariant,
        GithubConnectionCredentialDtoPatVariantParam,
    )
    from .github_connection_response import GithubConnectionResponse
    from .github_connection_target import GithubConnectionTarget
    from .github_connection_target_kind import (
        GithubConnectionTargetKind,
        GithubConnectionTargetKindLiteral,
    )
    from .github_runner_egress_mode_dto import (
        GithubRunnerEgressModeDto,
        GithubRunnerEgressModeDtoLiteral,
    )
    from .github_runner_pool_egress_flows_response import (
        GithubRunnerPoolEgressFlowsResponse,
    )
    from .github_runner_response import GithubRunnerResponse
    from .github_runner_scope import GithubRunnerScope, GithubRunnerScopeParam
    from .github_runner_scope_org_variant import (
        GithubRunnerScopeOrgVariant,
        GithubRunnerScopeOrgVariantParam,
    )
    from .github_runner_scope_repo_variant import (
        GithubRunnerScopeRepoVariant,
        GithubRunnerScopeRepoVariantParam,
    )
    from .github_runner_status_response import GithubRunnerStatusResponse
    from .gpu_availability_response import GpuAvailabilityResponse
    from .gpu_consumer_view import GpuConsumerView
    from .gpu_fleet_summary import GpuFleetSummary
    from .gpu_node_view import GpuNodeView
    from .gpu_resources_response import GpuResourcesResponse
    from .grant import Grant
    from .group import Group
    from .group_member import GroupMember
    from .group_ref import GroupRef
    from .harbor import Harbor
    from .harbor_budget_cell import HarborBudgetCell
    from .harbor_budget_response import HarborBudgetResponse
    from .harbor_budget_view import HarborBudgetView
    from .harbor_budgets_response import HarborBudgetsResponse
    from .harbor_network_isolation_response import HarborNetworkIsolationResponse
    from .harbor_posture import HarborPosture
    from .harbor_ref import HarborRef
    from .harbor_storage_binding_view import HarborStorageBindingView
    from .harbor_storage_budget import HarborStorageBudget, HarborStorageBudgetParam
    from .health_thresholds import HealthThresholds
    from .helm_conversion_branch_pushed_log import HelmConversionBranchPushedLog
    from .helm_conversion_delivery_attempted_log import (
        HelmConversionDeliveryAttemptedLog,
    )
    from .helm_conversion_delivery_failed_log import HelmConversionDeliveryFailedLog
    from .helm_conversion_delivery_outcome import (
        HelmConversionDeliveryOutcome,
        HelmConversionDeliveryOutcomeLiteral,
    )
    from .helm_conversion_delivery_response import HelmConversionDeliveryResponse
    from .helm_conversion_engine import (
        HelmConversionEngine,
        HelmConversionEngineLiteral,
    )
    from .helm_conversion_inference_key_kind import (
        HelmConversionInferenceKeyKind,
        HelmConversionInferenceKeyKindLiteral,
    )
    from .helm_conversion_ledger_entry import HelmConversionLedgerEntry
    from .helm_conversion_ledger_response import HelmConversionLedgerResponse
    from .helm_conversion_ledger_secret import HelmConversionLedgerSecret
    from .helm_conversion_masked_value import HelmConversionMaskedValue
    from .helm_conversion_object_ref import HelmConversionObjectRef
    from .helm_conversion_pull_request_opened_log import (
        HelmConversionPullRequestOpenedLog,
    )
    from .helm_conversion_pull_requests_consent_log import (
        HelmConversionPullRequestsConsentLog,
    )
    from .helm_conversion_pull_requests_request import (
        HelmConversionPullRequestsRequest,
        HelmConversionPullRequestsRequestParam,
    )
    from .helm_conversion_render_response import HelmConversionRenderResponse
    from .helm_conversion_repository_deleted_log import (
        HelmConversionRepositoryDeletedLog,
    )
    from .helm_conversion_repository_registered_log import (
        HelmConversionRepositoryRegisteredLog,
    )
    from .helm_conversion_repository_response import HelmConversionRepositoryResponse
    from .helm_conversion_run_cancelled_log import HelmConversionRunCancelledLog
    from .helm_conversion_run_failure_reason import (
        HelmConversionRunFailureReason,
        HelmConversionRunFailureReasonLiteral,
    )
    from .helm_conversion_run_file_response import HelmConversionRunFileResponse
    from .helm_conversion_run_response import HelmConversionRunResponse
    from .helm_conversion_run_started_log import HelmConversionRunStartedLog
    from .helm_conversion_run_state import (
        HelmConversionRunState,
        HelmConversionRunStateLiteral,
    )
    from .helm_conversion_settings_response import HelmConversionSettingsResponse
    from .helm_conversion_settings_updated_log import HelmConversionSettingsUpdatedLog
    from .helm_conversion_usage_response import HelmConversionUsageResponse
    from .helm_conversion_validation_error import HelmConversionValidationError
    from .helm_conversion_validation_errors import HelmConversionValidationErrors
    from .hf_bucket_detail import HfBucketDetail
    from .hf_bucket_view import HfBucketView
    from .hf_collumn import HfCollumn
    from .hf_data_type import HfDataType, HfDataTypeLiteral
    from .hf_key_value_cache_crd_spec_response import HfKeyValueCacheCrdSpecResponse
    from .hf_key_value_cache_response import HfKeyValueCacheResponse
    from .hf_rabbit_mq_crd_spec_response import HfRabbitMqCrdSpecResponse
    from .hf_rabbit_mq_response import HfRabbitMqResponse
    from .hf_table import HfTable
    from .hf_volume_attachment_state import (
        HfVolumeAttachmentState,
        HfVolumeAttachmentStateLiteral,
    )
    from .hf_volume_phase import HfVolumePhase, HfVolumePhaseLiteral
    from .histogram_bucket_dto import HistogramBucketDto
    from .holders_summary import HoldersSummary
    from .iceberg_column_definition import (
        IcebergColumnDefinition,
        IcebergColumnDefinitionParam,
    )
    from .iceberg_connector_data_container import IcebergConnectorDataContainer
    from .iceberg_health_report import IcebergHealthReport
    from .iceberg_health_scan import IcebergHealthScan
    from .iceberg_health_summary import IcebergHealthSummary
    from .iceberg_optimize_config import IcebergOptimizeConfig
    from .iceberg_optimize_run import IcebergOptimizeRun
    from .iceberg_optimize_runs_page import IcebergOptimizeRunsPage
    from .iceberg_optimize_summary import IcebergOptimizeSummary
    from .iceberg_schema_metadata import IcebergSchemaMetadata
    from .iceberg_table_health import IcebergTableHealth
    from .iceberg_table_metadata import IcebergTableMetadata
    from .iceberg_table_response_data import IcebergTableResponseData
    from .identity_provider import IdentityProvider
    from .identity_provider_kind import (
        IdentityProviderKind,
        IdentityProviderKindLiteral,
    )
    from .identity_provider_list import IdentityProviderList
    from .image_posture import ImagePosture
    from .image_ref import ImageRef
    from .image_scan import ImageScan
    from .image_scan_detail import ImageScanDetail
    from .image_source import ImageSource, ImageSourceParam
    from .image_source_error import ImageSourceError
    from .image_source_status import ImageSourceStatus
    from .image_source_syncs_page import ImageSourceSyncsPage
    from .imap_transport_config import ImapTransportConfig
    from .impact_key import ImpactKey
    from .impact_scope import ImpactScope
    from .import_api_extra_filter import ImportApiExtraFilter, ImportApiExtraFilterParam
    from .import_column_type import ImportColumnType, ImportColumnTypeLiteral
    from .import_file_format import ImportFileFormat, ImportFileFormatLiteral
    from .import_saml_metadata_request import (
        ImportSamlMetadataRequest,
        ImportSamlMetadataRequestParam,
    )
    from .imported_column import ImportedColumn
    from .inbound_email_destination_config import (
        InboundEmailDestinationConfig,
        InboundEmailDestinationConfigParam,
    )
    from .inbound_email_destination_config_data_container_variant import (
        InboundEmailDestinationConfigDataContainerVariant,
        InboundEmailDestinationConfigDataContainerVariantParam,
    )
    from .inbound_email_destination_config_external_s3_variant import (
        InboundEmailDestinationConfigExternalS3Variant,
        InboundEmailDestinationConfigExternalS3VariantParam,
    )
    from .inbound_email_destination_config_harbor_bucket_variant import (
        InboundEmailDestinationConfigHarborBucketVariant,
        InboundEmailDestinationConfigHarborBucketVariantParam,
    )
    from .inbound_email_extraction_config import (
        InboundEmailExtractionConfig,
        InboundEmailExtractionConfigParam,
    )
    from .inbound_email_security_config import (
        InboundEmailSecurityConfig,
        InboundEmailSecurityConfigParam,
    )
    from .inbound_email_source_config import (
        InboundEmailSourceConfig,
        InboundEmailSourceConfigParam,
    )
    from .inbound_email_source_config_imap_variant import (
        InboundEmailSourceConfigImapVariant,
        InboundEmailSourceConfigImapVariantParam,
    )
    from .init_container_input import InitContainerInput, InitContainerInputParam
    from .init_container_response import InitContainerResponse
    from .install_media import InstallMedia, InstallMediaLiteral
    from .instance_page import InstancePage
    from .instance_usage_dto import InstanceUsageDto
    from .internet_exposure_state import (
        InternetExposureState,
        InternetExposureStateLiteral,
    )
    from .invalidated_approval_view import InvalidatedApprovalView
    from .invalidation_reason import InvalidationReason, InvalidationReasonLiteral
    from .inventory_counts import InventoryCounts
    from .inventory_filter import InventoryFilter, InventoryFilterLiteral
    from .investigation_confidence import (
        InvestigationConfidence,
        InvestigationConfidenceLiteral,
    )
    from .investigation_resource_kind import (
        InvestigationResourceKind,
        InvestigationResourceKindLiteral,
    )
    from .investigation_subject import InvestigationSubject, InvestigationSubjectParam
    from .investigation_subject_container_app_variant import (
        InvestigationSubjectContainerAppVariant,
        InvestigationSubjectContainerAppVariantParam,
    )
    from .investigation_subject_managed_postgresql_variant import (
        InvestigationSubjectManagedPostgresqlVariant,
        InvestigationSubjectManagedPostgresqlVariantParam,
    )
    from .investigation_subject_organization_variant import (
        InvestigationSubjectOrganizationVariant,
        InvestigationSubjectOrganizationVariantParam,
    )
    from .investigation_subject_view import InvestigationSubjectView
    from .invitation_delivery import InvitationDelivery, InvitationDeliveryLiteral
    from .invitation_email_status import (
        InvitationEmailStatus,
        InvitationEmailStatusLiteral,
    )
    from .invitation_identity_provider import InvitationIdentityProvider
    from .invitation_kind import InvitationKind, InvitationKindLiteral
    from .invitation_link import InvitationLink
    from .invitation_preview import InvitationPreview
    from .issue_s3_key_request import IssueS3KeyRequest, IssueS3KeyRequestParam
    from .issue_scoped_s3_key_request import (
        IssueScopedS3KeyRequest,
        IssueScopedS3KeyRequestParam,
    )
    from .issued_invitation import IssuedInvitation
    from .issued_s3_key import IssuedS3Key
    from .issued_scoped_s3_key import IssuedScopedS3Key
    from .kafka_consumer_group import KafkaConsumerGroup
    from .kafka_hf_service_response import KafkaHfServiceResponse
    from .kafka_hf_topic_response import KafkaHfTopicResponse
    from .kafka_metadata import KafkaMetadata
    from .kafka_topic_info import KafkaTopicInfo
    from .kpi_threshold import KpiThreshold, KpiThresholdParam
    from .label import Label
    from .label_type_dynamic_variant import (
        LabelTypeDynamicVariant,
        LabelTypeDynamicVariantParam,
    )
    from .label_type_static_variant import (
        LabelTypeStaticVariant,
        LabelTypeStaticVariantParam,
    )
    from .launch_nextflow_run_request_body import (
        LaunchNextflowRunRequestBody,
        LaunchNextflowRunRequestBodyParam,
    )
    from .lifecycle_expiration_input import (
        LifecycleExpirationInput,
        LifecycleExpirationInputParam,
    )
    from .lifecycle_filter_input import LifecycleFilterInput, LifecycleFilterInputParam
    from .lifecycle_rule_audit import LifecycleRuleAudit
    from .lifecycle_rule_input import LifecycleRuleInput, LifecycleRuleInputParam
    from .lifecycle_rule_status_input import (
        LifecycleRuleStatusInput,
        LifecycleRuleStatusInputLiteral,
    )
    from .lifecycle_transition_input import (
        LifecycleTransitionInput,
        LifecycleTransitionInputParam,
    )
    from .lift_agent_verdict_body import LiftAgentVerdictBody, LiftAgentVerdictBodyParam
    from .limit_source import LimitSource, LimitSourceLiteral
    from .link_forgejo_credential_request import (
        LinkForgejoCredentialRequest,
        LinkForgejoCredentialRequestParam,
    )
    from .link_forgejo_credential_response import LinkForgejoCredentialResponse
    from .link_port import LinkPort
    from .link_type import LinkType
    from .list_audit_log_item import ListAuditLogItem
    from .list_changelogs_response import ListChangelogsResponse
    from .list_connectors_response import ListConnectorsResponse
    from .list_context_providers_response import ListContextProvidersResponse
    from .list_contextual_restrictions_response import (
        ListContextualRestrictionsResponse,
    )
    from .list_my_virtual_desktops_response import ListMyVirtualDesktopsResponse
    from .list_quota_profiles_response import ListQuotaProfilesResponse
    from .list_roles_response_data import ListRolesResponseData
    from .list_runs_response import ListRunsResponse
    from .list_secrets_response import ListSecretsResponse
    from .list_security_decisions_response import ListSecurityDecisionsResponse
    from .list_service_accounts_response_data import ListServiceAccountsResponseData
    from .list_table_classifications_response import ListTableClassificationsResponse
    from .list_user_attributes_response import ListUserAttributesResponse
    from .live_audit_log import LiveAuditLog
    from .llm_key_limit import LlmKeyLimit, LlmKeyLimitParam
    from .llm_key_limit_budget_variant import (
        LlmKeyLimitBudgetVariant,
        LlmKeyLimitBudgetVariantParam,
    )
    from .llm_key_limit_rate_variant import (
        LlmKeyLimitRateVariant,
        LlmKeyLimitRateVariantParam,
    )
    from .llm_key_limit_request import LlmKeyLimitRequest, LlmKeyLimitRequestParam
    from .load_cell import LoadCell
    from .local_check import LocalCheck
    from .log_entry_dto import LogEntryDto
    from .log_investigation_action import (
        LogInvestigationAction,
        LogInvestigationActionLiteral,
    )
    from .log_investigation_event import LogInvestigationEvent
    from .log_investigation_event_masked_total_variant import (
        LogInvestigationEventMaskedTotalVariant,
    )
    from .log_investigation_event_reconnect_variant import (
        LogInvestigationEventReconnectVariant,
    )
    from .log_investigation_event_result_variant import (
        LogInvestigationEventResultVariant,
    )
    from .log_investigation_event_run_status_variant import (
        LogInvestigationEventRunStatusVariant,
    )
    from .log_investigation_event_step_finished_variant import (
        LogInvestigationEventStepFinishedVariant,
    )
    from .log_investigation_event_step_started_variant import (
        LogInvestigationEventStepStartedVariant,
    )
    from .log_investigation_event_user_message_variant import (
        LogInvestigationEventUserMessageVariant,
    )
    from .log_investigation_feedback_request import (
        LogInvestigationFeedbackRequest,
        LogInvestigationFeedbackRequestParam,
    )
    from .log_investigation_log import LogInvestigationLog
    from .log_investigation_response import LogInvestigationResponse
    from .log_investigation_result import LogInvestigationResult
    from .log_investigation_result_found_variant import (
        LogInvestigationResultFoundVariant,
    )
    from .log_investigation_result_inconclusive_variant import (
        LogInvestigationResultInconclusiveVariant,
    )
    from .log_investigation_summary import LogInvestigationSummary
    from .log_level import LogLevel, LogLevelLiteral
    from .log_source_dto import LogSourceDto
    from .log_stream import LogStream, LogStreamLiteral
    from .log_view import LogView, LogViewParam
    from .logs_include import LogsInclude, LogsIncludeLiteral
    from .logs_parts_dto import LogsPartsDto
    from .managed_mail_config_response import ManagedMailConfigResponse
    from .managed_postgresql_backup_crd_response import (
        ManagedPostgresqlBackupCrdResponse,
    )
    from .managed_postgresql_backup_response import ManagedPostgresqlBackupResponse
    from .managed_postgresql_backups_page import ManagedPostgresqlBackupsPage
    from .managed_postgresql_crd_spec_response import ManagedPostgresqlCrdSpecResponse
    from .managed_postgresql_extensions_response import (
        ManagedPostgresqlExtensionsResponse,
    )
    from .managed_postgresql_import_compression import (
        ManagedPostgresqlImportCompression,
        ManagedPostgresqlImportCompressionLiteral,
    )
    from .managed_postgresql_import_condition import ManagedPostgresqlImportCondition
    from .managed_postgresql_import_crd_response import (
        ManagedPostgresqlImportCrdResponse,
    )
    from .managed_postgresql_import_created_log import ManagedPostgresqlImportCreatedLog
    from .managed_postgresql_import_format import (
        ManagedPostgresqlImportFormat,
        ManagedPostgresqlImportFormatLiteral,
    )
    from .managed_postgresql_import_phase import (
        ManagedPostgresqlImportPhase,
        ManagedPostgresqlImportPhaseLiteral,
    )
    from .managed_postgresql_import_response import ManagedPostgresqlImportResponse
    from .managed_postgresql_import_upload import ManagedPostgresqlImportUpload
    from .managed_postgresql_import_upload_multipart_variant import (
        ManagedPostgresqlImportUploadMultipartVariant,
    )
    from .managed_postgresql_import_upload_simple_variant import (
        ManagedPostgresqlImportUploadSimpleVariant,
    )
    from .managed_postgresql_imports_page import ManagedPostgresqlImportsPage
    from .managed_postgresql_response import ManagedPostgresqlResponse
    from .managed_postgresql_user_crd_spec_response import (
        ManagedPostgresqlUserCrdSpecResponse,
    )
    from .managed_postgresql_user_response import ManagedPostgresqlUserResponse
    from .manifest_outcome import ManifestOutcome, ManifestOutcomeLiteral
    from .manifest_result import ManifestResult
    from .manifests_applied_log import ManifestsAppliedLog
    from .map_badge import MapBadge
    from .masked_count import MaskedCount
    from .matched_finding import MatchedFinding
    from .matching_tag import MatchingTag
    from .matrix_auto_join_dto import MatrixAutoJoinDto, MatrixAutoJoinDtoLiteral
    from .matrix_bot_body import MatrixBotBody, MatrixBotBodyParam
    from .matrix_bot_dto import MatrixBotDto
    from .matrix_bot_phase import MatrixBotPhase, MatrixBotPhaseLiteral
    from .matrix_bot_preset import MatrixBotPreset, MatrixBotPresetLiteral
    from .matrix_bot_relogin_requested_log import MatrixBotReloginRequestedLog
    from .matrix_bot_room_dto import MatrixBotRoomDto
    from .matrix_bot_room_state import MatrixBotRoomState, MatrixBotRoomStateLiteral
    from .matrix_bot_status_dto import MatrixBotStatusDto
    from .matrix_channel_body import MatrixChannelBody, MatrixChannelBodyParam
    from .matrix_channel_dto import MatrixChannelDto
    from .matrix_preset_dto import MatrixPresetDto, MatrixPresetDtoLiteral
    from .matrix_unencrypted_rooms_dto import (
        MatrixUnencryptedRoomsDto,
        MatrixUnencryptedRoomsDtoLiteral,
    )
    from .mcp_tool_call_log import McpToolCallLog
    from .mcp_tool_call_outcome import McpToolCallOutcome, McpToolCallOutcomeLiteral
    from .medallion_tier import MedallionTier, MedallionTierLiteral
    from .message_attachment import MessageAttachment, MessageAttachmentParam
    from .message_author_kind import MessageAuthorKind, MessageAuthorKindLiteral
    from .message_part import MessagePart
    from .message_part_file_variant import MessagePartFileVariant
    from .message_part_patch_variant import MessagePartPatchVariant
    from .message_part_reasoning_variant import MessagePartReasoningVariant
    from .message_part_text_variant import MessagePartTextVariant
    from .message_part_tool_variant import MessagePartToolVariant
    from .message_retry import MessageRetry
    from .message_role import MessageRole, MessageRoleLiteral
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .metric_panel_dto import MetricPanelDto
    from .metric_point_dto import MetricPointDto
    from .metric_series_dto import MetricSeriesDto
    from .metrics_range import MetricsRange, MetricsRangeLiteral
    from .mirror_body import MirrorBody, MirrorBodyParam
    from .mirror_image_body import MirrorImageBody, MirrorImageBodyParam
    from .mirror_run_response import MirrorRunResponse
    from .mirror_state_response import MirrorStateResponse
    from .model_catalog_response import ModelCatalogResponse
    from .model_config import ModelConfig
    from .model_option import ModelOption
    from .model_owner import ModelOwner, ModelOwnerLiteral
    from .model_protocol import ModelProtocol, ModelProtocolLiteral
    from .model_resources import ModelResources
    from .model_runtime import ModelRuntime, ModelRuntimeLiteral
    from .model_service_class import ModelServiceClass
    from .model_serving_phase import ModelServingPhase, ModelServingPhaseLiteral
    from .model_serving_response import ModelServingResponse
    from .model_type import ModelType, ModelTypeLiteral
    from .model_usage import ModelUsage
    from .model_usage_time_point import ModelUsageTimePoint
    from .move_workstation_path_request import (
        MoveWorkstationPathRequest,
        MoveWorkstationPathRequestParam,
    )
    from .multipart_part_url import MultipartPartUrl
    from .narrow_access_request_body import (
        NarrowAccessRequestBody,
        NarrowAccessRequestBodyParam,
    )
    from .network_condition import NetworkCondition, NetworkConditionLiteral
    from .network_direction import NetworkDirection, NetworkDirectionLiteral
    from .network_edge import NetworkEdge
    from .network_edge_audit_log import NetworkEdgeAuditLog
    from .network_isolation_view import (
        NetworkIsolationView,
        NetworkIsolationViewLiteral,
    )
    from .network_map_response import NetworkMapResponse
    from .network_node import NetworkNode
    from .network_node_kind import NetworkNodeKind, NetworkNodeKindLiteral
    from .network_protocol import NetworkProtocol, NetworkProtocolLiteral
    from .network_verdict import NetworkVerdict, NetworkVerdictLiteral
    from .next_action import NextAction
    from .next_action_keep_digging_variant import NextActionKeepDiggingVariant
    from .next_action_widen_window_variant import NextActionWidenWindowVariant
    from .nextflow_crd_response import NextflowCrdResponse
    from .nextflow_crd_status_response import NextflowCrdStatusResponse
    from .nextflow_defaults_response import NextflowDefaultsResponse
    from .nextflow_egress_request import (
        NextflowEgressRequest,
        NextflowEgressRequestParam,
    )
    from .nextflow_head_request import NextflowHeadRequest, NextflowHeadRequestParam
    from .nextflow_pod_role import NextflowPodRole, NextflowPodRoleLiteral
    from .nextflow_response import NextflowResponse
    from .nextflow_run_counts_response import NextflowRunCountsResponse
    from .nextflow_run_detail_response import NextflowRunDetailResponse
    from .nextflow_run_response import NextflowRunResponse
    from .nextflow_run_task_response import NextflowRunTaskResponse
    from .nextflow_scm_platform import NextflowScmPlatform, NextflowScmPlatformLiteral
    from .nextflow_scm_request import NextflowScmRequest, NextflowScmRequestParam
    from .nextflow_storage_request import (
        NextflowStorageRequest,
        NextflowStorageRequestParam,
    )
    from .nextflow_task_quota_request import (
        NextflowTaskQuotaRequest,
        NextflowTaskQuotaRequestParam,
    )
    from .node_tier import NodeTier, NodeTierLiteral
    from .noncurrent_version_expiration_input import (
        NoncurrentVersionExpirationInput,
        NoncurrentVersionExpirationInputParam,
    )
    from .noncurrent_version_transition_input import (
        NoncurrentVersionTransitionInput,
        NoncurrentVersionTransitionInputParam,
    )
    from .normalized_message import NormalizedMessage
    from .notification_channel_dto import NotificationChannelDto
    from .noul_criteria import NoulCriteria, NoulCriteriaParam
    from .object_delete_failure import ObjectDeleteFailure
    from .object_instance import ObjectInstance
    from .object_lock_input import ObjectLockInput, ObjectLockInputParam
    from .object_lock_mode_input import ObjectLockModeInput, ObjectLockModeInputLiteral
    from .object_storage_owner_key_revealed_log import ObjectStorageOwnerKeyRevealedLog
    from .object_storage_replicated_log import ObjectStorageReplicatedLog
    from .object_storage_usage_collected_log import ObjectStorageUsageCollectedLog
    from .object_type import ObjectType
    from .object_type_with_properties import ObjectTypeWithProperties
    from .observed_flow import ObservedFlow
    from .observed_flows import ObservedFlows
    from .oci_registry_auth import OciRegistryAuth
    from .oci_registry_config_value import OciRegistryConfigValue
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam
    from .ocr_provider_config_local_variant import (
        OcrProviderConfigLocalVariant,
        OcrProviderConfigLocalVariantParam,
    )
    from .ocr_provider_config_mistral_variant import (
        OcrProviderConfigMistralVariant,
        OcrProviderConfigMistralVariantParam,
    )
    from .off_peak_mode import OffPeakMode, OffPeakModeLiteral
    from .off_peak_state import OffPeakState
    from .off_peak_window import OffPeakWindow
    from .ontology_proposal import OntologyProposal, OntologyProposalParam
    from .opa_decision_log import OpaDecisionLog
    from .open_data_catalog_response import OpenDataCatalogResponse
    from .open_data_column_response import OpenDataColumnResponse
    from .open_data_dataset_response import OpenDataDatasetResponse
    from .open_data_source_config import OpenDataSourceConfig, OpenDataSourceConfigParam
    from .open_request_ref_view import OpenRequestRefView
    from .open_virtual_desktop_session_response import OpenVirtualDesktopSessionResponse
    from .option_availability import OptionAvailability
    from .org import Org
    from .org_ai_usage_group_by import OrgAiUsageGroupBy, OrgAiUsageGroupByLiteral
    from .org_cve_policy_view import OrgCvePolicyView
    from .org_feature import OrgFeature, OrgFeatureLiteral
    from .org_feature_state import OrgFeatureState
    from .org_features_response import OrgFeaturesResponse
    from .org_posture import OrgPosture
    from .org_ref import OrgRef
    from .org_rescan_request_body import OrgRescanRequestBody, OrgRescanRequestBodyParam
    from .org_security_policies_response import OrgSecurityPoliciesResponse
    from .org_security_policy_state import OrgSecurityPolicyState
    from .org_security_settings_response import OrgSecuritySettingsResponse
    from .org_storage_view import OrgStorageView
    from .org_user_attributes_response import OrgUserAttributesResponse
    from .org_workload_scan_settings_response import OrgWorkloadScanSettingsResponse
    from .organization_invitation import OrganizationInvitation
    from .organization_overview_response import OrganizationOverviewResponse
    from .organization_policy import OrganizationPolicy
    from .organization_quota_response import OrganizationQuotaResponse
    from .organization_workload_view import OrganizationWorkloadView
    from .own_usage_cell import OwnUsageCell
    from .panel_kind import PanelKind, PanelKindLiteral
    from .part_status import PartStatus, PartStatusLiteral
    from .partition_input import PartitionInput, PartitionInputParam
    from .patch_airflow_connection_request import (
        PatchAirflowConnectionRequest,
        PatchAirflowConnectionRequestParam,
    )
    from .patch_airflow_crd_request_body import (
        PatchAirflowCrdRequestBody,
        PatchAirflowCrdRequestBodyParam,
    )
    from .patch_app_instance_request_body import (
        PatchAppInstanceRequestBody,
        PatchAppInstanceRequestBodyParam,
    )
    from .patch_backup_target_crd_request_body import (
        PatchBackupTargetCrdRequestBody,
        PatchBackupTargetCrdRequestBodyParam,
    )
    from .patch_compute_dock_crd_request_body import (
        PatchComputeDockCrdRequestBody,
        PatchComputeDockCrdRequestBodyParam,
    )
    from .patch_compute_dock_crd_response import PatchComputeDockCrdResponse
    from .patch_container_app_crd_request_body import (
        PatchContainerAppCrdRequestBody,
        PatchContainerAppCrdRequestBodyParam,
    )
    from .patch_container_app_request_body import (
        PatchContainerAppRequestBody,
        PatchContainerAppRequestBodyParam,
    )
    from .patch_harbor_storage_binding_request import (
        PatchHarborStorageBindingRequest,
        PatchHarborStorageBindingRequestParam,
    )
    from .patch_hf_bucket_request import PatchHfBucketRequest, PatchHfBucketRequestParam
    from .patch_hf_key_value_cache_crd_request_body import (
        PatchHfKeyValueCacheCrdRequestBody,
        PatchHfKeyValueCacheCrdRequestBodyParam,
    )
    from .patch_hf_rabbit_mq_crd_request_body import (
        PatchHfRabbitMqCrdRequestBody,
        PatchHfRabbitMqCrdRequestBodyParam,
    )
    from .patch_managed_postgresql_crd_request_body import (
        PatchManagedPostgresqlCrdRequestBody,
        PatchManagedPostgresqlCrdRequestBodyParam,
    )
    from .patch_managed_postgresql_user_crd_request_body import (
        PatchManagedPostgresqlUserCrdRequestBody,
        PatchManagedPostgresqlUserCrdRequestBodyParam,
    )
    from .patch_model_serving_request import (
        PatchModelServingRequest,
        PatchModelServingRequestParam,
    )
    from .patch_nextflow_crd_request_body import (
        PatchNextflowCrdRequestBody,
        PatchNextflowCrdRequestBodyParam,
    )
    from .patch_org_storage_request import (
        PatchOrgStorageRequest,
        PatchOrgStorageRequestParam,
    )
    from .patch_sftp_account_request import (
        PatchSftpAccountRequest,
        PatchSftpAccountRequestParam,
    )
    from .patch_sftp_settings_request import (
        PatchSftpSettingsRequest,
        PatchSftpSettingsRequestParam,
    )
    from .patch_virtual_machine_crd_request_body import (
        PatchVirtualMachineCrdRequestBody,
        PatchVirtualMachineCrdRequestBodyParam,
    )
    from .patch_volume_crd_request_body import (
        PatchVolumeCrdRequestBody,
        PatchVolumeCrdRequestBodyParam,
    )
    from .pause_reason import PauseReason, PauseReasonLiteral
    from .pending_permission import PendingPermission
    from .pending_question import PendingQuestion
    from .permission_action import PermissionAction, PermissionActionLiteral
    from .permission_catalog_entry import PermissionCatalogEntry
    from .permission_key import PermissionKey, PermissionKeyLiteral
    from .permission_level import PermissionLevel, PermissionLevelLiteral
    from .permission_policy_view import PermissionPolicyView
    from .permission_reply import PermissionReply, PermissionReplyLiteral
    from .permission_reply_request import (
        PermissionReplyRequest,
        PermissionReplyRequestParam,
    )
    from .permission_request import PermissionRequest, PermissionRequestParam
    from .permission_target import PermissionTarget, PermissionTargetParam
    from .permission_target_permission_variant import (
        PermissionTargetPermissionVariant,
        PermissionTargetPermissionVariantParam,
    )
    from .permission_target_role_variant import (
        PermissionTargetRoleVariant,
        PermissionTargetRoleVariantParam,
    )
    from .persistence_access import PersistenceAccess, PersistenceAccessLiteral
    from .persistence_input import PersistenceInput, PersistenceInputParam
    from .persistence_response import PersistenceResponse
    from .person_name import PersonName
    from .person_ref import PersonRef
    from .person_view import PersonView
    from .pipeline_detail_field import PipelineDetailField
    from .pipeline_detail_group import PipelineDetailGroup
    from .pipeline_detail_response import PipelineDetailResponse
    from .pipeline_field_reference import PipelineFieldReference
    from .pipeline_field_reference_bucket_variant import (
        PipelineFieldReferenceBucketVariant,
    )
    from .pipeline_field_reference_credential_variant import (
        PipelineFieldReferenceCredentialVariant,
    )
    from .pipeline_field_reference_shared_model_variant import (
        PipelineFieldReferenceSharedModelVariant,
    )
    from .pipeline_field_reference_table_variant import (
        PipelineFieldReferenceTableVariant,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam
    from .pipeline_response_data import PipelineResponseData
    from .pipeline_run import PipelineRun
    from .pipeline_run_status import PipelineRunStatus, PipelineRunStatusLiteral
    from .pipeline_stats import PipelineStats
    from .pipeline_status_filter import (
        PipelineStatusFilter,
        PipelineStatusFilterLiteral,
    )
    from .pipeline_type import PipelineType, PipelineTypeLiteral
    from .pipeline_type_count import PipelineTypeCount
    from .pipelines_page import PipelinesPage
    from .pipelines_stats import PipelinesStats
    from .pitr_request import PitrRequest, PitrRequestParam
    from .placement_default_item import PlacementDefaultItem
    from .placement_defaults import PlacementDefaults
    from .placement_edit_dto import PlacementEditDto, PlacementEditDtoParam
    from .placement_group_default import PlacementGroupDefault
    from .placement_group_listing import PlacementGroupListing
    from .placement_group_option import PlacementGroupOption
    from .placement_product import PlacementProduct, PlacementProductLiteral
    from .placement_source import PlacementSource, PlacementSourceLiteral
    from .planned_effect import PlannedEffect, PlannedEffectLiteral
    from .planned_write import PlannedWrite
    from .platform import Platform
    from .platform_admin_action_log import PlatformAdminActionLog
    from .platform_role import PlatformRole, PlatformRoleLiteral
    from .platform_uplink_action import (
        PlatformUplinkAction,
        PlatformUplinkActionLiteral,
    )
    from .platform_uplink_actor_kind import (
        PlatformUplinkActorKind,
        PlatformUplinkActorKindLiteral,
    )
    from .platform_uplink_event_log import PlatformUplinkEventLog
    from .policy_mode import PolicyMode, PolicyModeLiteral
    from .policy_preset import PolicyPreset, PolicyPresetLiteral
    from .port_forward_end_reason import (
        PortForwardEndReason,
        PortForwardEndReasonLiteral,
    )
    from .port_forward_log import PortForwardLog
    from .port_forward_phase import PortForwardPhase, PortForwardPhaseLiteral
    from .port_forward_principal_kind import (
        PortForwardPrincipalKind,
        PortForwardPrincipalKindLiteral,
    )
    from .port_protocol import PortProtocol, PortProtocolLiteral
    from .post_message_request import PostMessageRequest, PostMessageRequestParam
    from .postgresql_connector_detail import PostgresqlConnectorDetail
    from .pr_checks import PrChecks, PrChecksLiteral
    from .pr_request import PrRequest, PrRequestParam
    from .pr_response import PrResponse
    from .pr_summary import PrSummary
    from .prepare_archive_import_request import (
        PrepareArchiveImportRequest,
        PrepareArchiveImportRequestParam,
    )
    from .prepare_archive_import_response import PrepareArchiveImportResponse
    from .prepare_archive_import_response_multipart_variant import (
        PrepareArchiveImportResponseMultipartVariant,
    )
    from .prepare_archive_import_response_simple_variant import (
        PrepareArchiveImportResponseSimpleVariant,
    )
    from .prepare_managed_postgresql_import_upload_request_body import (
        PrepareManagedPostgresqlImportUploadRequestBody,
        PrepareManagedPostgresqlImportUploadRequestBodyParam,
    )
    from .prepare_managed_postgresql_import_upload_response import (
        PrepareManagedPostgresqlImportUploadResponse,
    )
    from .preview_image_source_request import (
        PreviewImageSourceRequest,
        PreviewImageSourceRequestParam,
    )
    from .preview_image_source_response import PreviewImageSourceResponse
    from .preview_outcome import PreviewOutcome, PreviewOutcomeLiteral
    from .preview_port import PreviewPort
    from .preview_ports_response import PreviewPortsResponse
    from .preview_posture import PreviewPosture, PreviewPostureLiteral
    from .principal_ref import PrincipalRef
    from .principal_usage import PrincipalUsage
    from .principal_usage_time_point import PrincipalUsageTimePoint
    from .prior_status import PriorStatus, PriorStatusLiteral
    from .property_definition import PropertyDefinition
    from .proposed_link_type import ProposedLinkType, ProposedLinkTypeParam
    from .proposed_object_type import ProposedObjectType, ProposedObjectTypeParam
    from .proposed_property import ProposedProperty, ProposedPropertyParam
    from .public_signup_page_copy import PublicSignupPageCopy
    from .public_signup_page_settings import PublicSignupPageSettings
    from .public_signup_size_option import PublicSignupSizeOption
    from .purge_log_investigations_response import PurgeLogInvestigationsResponse
    from .put_argocd_connection_request import (
        PutArgocdConnectionRequest,
        PutArgocdConnectionRequestParam,
    )
    from .query_history_entry import QueryHistoryEntry
    from .query_history_page import QueryHistoryPage
    from .query_result import QueryResult
    from .query_result_column import QueryResultColumn
    from .query_run import QueryRun
    from .query_run_error import QueryRunError
    from .query_run_status import QueryRunStatus, QueryRunStatusLiteral
    from .question_info import QuestionInfo
    from .question_option import QuestionOption
    from .question_reply_request import QuestionReplyRequest, QuestionReplyRequestParam
    from .quota_capacity_dimension import (
        QuotaCapacityDimension,
        QuotaCapacityDimensionLiteral,
    )
    from .quota_profile_response import QuotaProfileResponse
    from .quota_request import QuotaRequest, QuotaRequestParam
    from .quota_resource_type import QuotaResourceType, QuotaResourceTypeLiteral
    from .quota_status import QuotaStatus, QuotaStatusLiteral
    from .quota_temporary_raise_reverted_log import QuotaTemporaryRaiseRevertedLog
    from .quota_usage_item_response import QuotaUsageItemResponse
    from .rabbit_mq_plugin import RabbitMqPlugin, RabbitMqPluginLiteral
    from .rate_axis import RateAxis, RateAxisLiteral
    from .reasoning_kind import ReasoningKind, ReasoningKindLiteral
    from .red_team_activity_event_response import RedTeamActivityEventResponse
    from .red_team_code_handoff_response import RedTeamCodeHandoffResponse
    from .red_team_condition import RedTeamCondition
    from .red_team_coverage_counts import RedTeamCoverageCounts
    from .red_team_coverage_summary_response import RedTeamCoverageSummaryResponse
    from .red_team_coverage_unit_response import RedTeamCoverageUnitResponse
    from .red_team_document_response import RedTeamDocumentResponse
    from .red_team_environment_overview import RedTeamEnvironmentOverview
    from .red_team_exported_run import RedTeamExportedRun
    from .red_team_finding import RedTeamFinding
    from .red_team_finding_confirmed_variant import RedTeamFindingConfirmedVariant
    from .red_team_finding_handed_off_log import RedTeamFindingHandedOffLog
    from .red_team_finding_needs_validation_variant import (
        RedTeamFindingNeedsValidationVariant,
    )
    from .red_team_finding_rejected_variant import RedTeamFindingRejectedVariant
    from .red_team_finding_response import RedTeamFindingResponse
    from .red_team_finding_triaged_log import RedTeamFindingTriagedLog
    from .red_team_findings_export import RedTeamFindingsExport
    from .red_team_findings_exported_log import RedTeamFindingsExportedLog
    from .red_team_handoff_prompt_response import RedTeamHandoffPromptResponse
    from .red_team_identity_detail_response import RedTeamIdentityDetailResponse
    from .red_team_identity_response import RedTeamIdentityResponse
    from .red_team_incomplete_reason import (
        RedTeamIncompleteReason,
        RedTeamIncompleteReasonLiteral,
    )
    from .red_team_lineage import RedTeamLineage, RedTeamLineageLiteral
    from .red_team_organization_overview import RedTeamOrganizationOverview
    from .red_team_owner_validation_request import (
        RedTeamOwnerValidationRequest,
        RedTeamOwnerValidationRequestParam,
    )
    from .red_team_principal_kind import (
        RedTeamPrincipalKind,
        RedTeamPrincipalKindLiteral,
    )
    from .red_team_prior_context import RedTeamPriorContext, RedTeamPriorContextLiteral
    from .red_team_profile import RedTeamProfile, RedTeamProfileLiteral
    from .red_team_repository_registered_log import RedTeamRepositoryRegisteredLog
    from .red_team_repository_response import RedTeamRepositoryResponse
    from .red_team_repository_trend_response import RedTeamRepositoryTrendResponse
    from .red_team_run_activity_response import RedTeamRunActivityResponse
    from .red_team_run_cancelled_log import RedTeamRunCancelledLog
    from .red_team_run_failure import RedTeamRunFailure, RedTeamRunFailureLiteral
    from .red_team_run_progress_response import RedTeamRunProgressResponse
    from .red_team_run_requested_log import RedTeamRunRequestedLog
    from .red_team_run_response import RedTeamRunResponse
    from .red_team_run_state import RedTeamRunState, RedTeamRunStateLiteral
    from .red_team_run_summary import RedTeamRunSummary
    from .red_team_run_trigger import RedTeamRunTrigger, RedTeamRunTriggerLiteral
    from .red_team_schedule_disabled_log import RedTeamScheduleDisabledLog
    from .red_team_schedule_refusal import (
        RedTeamScheduleRefusal,
        RedTeamScheduleRefusalLiteral,
    )
    from .red_team_schedule_response import RedTeamScheduleResponse
    from .red_team_scm_provider import RedTeamScmProvider, RedTeamScmProviderLiteral
    from .red_team_settings_changed_log import RedTeamSettingsChangedLog
    from .red_team_settings_response import RedTeamSettingsResponse
    from .red_team_severity import RedTeamSeverity, RedTeamSeverityLiteral
    from .red_team_severity_counts import RedTeamSeverityCounts
    from .red_team_trend_point import RedTeamTrendPoint
    from .red_team_triage_actor_kind import (
        RedTeamTriageActorKind,
        RedTeamTriageActorKindLiteral,
    )
    from .red_team_triage_event_kind import (
        RedTeamTriageEventKind,
        RedTeamTriageEventKindLiteral,
    )
    from .red_team_triage_event_response import RedTeamTriageEventResponse
    from .red_team_triage_request import RedTeamTriageRequest, RedTeamTriageRequestParam
    from .red_team_triage_state import RedTeamTriageState, RedTeamTriageStateLiteral
    from .red_team_validation_errors_response import RedTeamValidationErrorsResponse
    from .red_team_verdict_counts import RedTeamVerdictCounts
    from .ref import Ref
    from .ref_status import RefStatus, RefStatusLiteral
    from .refresh_credentials_summary import RefreshCredentialsSummary
    from .refresh_data_docks_response import RefreshDataDocksResponse
    from .refresh_workstation_scm_credential_request import (
        RefreshWorkstationScmCredentialRequest,
        RefreshWorkstationScmCredentialRequestParam,
    )
    from .refusal_reason import RefusalReason, RefusalReasonLiteral
    from .register_helm_conversion_repository_request import (
        RegisterHelmConversionRepositoryRequest,
        RegisterHelmConversionRepositoryRequestParam,
    )
    from .register_invitation_request import (
        RegisterInvitationRequest,
        RegisterInvitationRequestParam,
    )
    from .register_person import RegisterPerson
    from .register_red_team_repository_request import (
        RegisterRedTeamRepositoryRequest,
        RegisterRedTeamRepositoryRequestParam,
    )
    from .register_route import RegisterRoute, RegisterRouteLiteral
    from .registry_project_response import RegistryProjectResponse
    from .registry_project_usage_response import RegistryProjectUsageResponse
    from .registry_proxies_response import RegistryProxiesResponse
    from .registry_proxy_image_response import RegistryProxyImageResponse
    from .registry_proxy_images_response import RegistryProxyImagesResponse
    from .registry_proxy_response import RegistryProxyResponse
    from .registry_response import RegistryResponse
    from .registry_usage_response import RegistryUsageResponse
    from .reject_access_request_body import (
        RejectAccessRequestBody,
        RejectAccessRequestBodyParam,
    )
    from .release_root_disk_request_body import (
        ReleaseRootDiskRequestBody,
        ReleaseRootDiskRequestBodyParam,
    )
    from .release_root_disk_response import ReleaseRootDiskResponse
    from .remediation import Remediation
    from .rename_terminal_request import (
        RenameTerminalRequest,
        RenameTerminalRequestParam,
    )
    from .renew_access_request_body import (
        RenewAccessRequestBody,
        RenewAccessRequestBodyParam,
    )
    from .replace_workstation_scm_credential_request import (
        ReplaceWorkstationScmCredentialRequest,
        ReplaceWorkstationScmCredentialRequestParam,
    )
    from .request_channel import RequestChannel, RequestChannelLiteral
    from .request_closure import RequestClosure, RequestClosureLiteral
    from .request_kind import RequestKind, RequestKindLiteral
    from .request_payload import RequestPayload, RequestPayloadParam
    from .request_payload_approval_rule_change_variant import (
        RequestPayloadApprovalRuleChangeVariant,
        RequestPayloadApprovalRuleChangeVariantParam,
    )
    from .request_payload_feature_variant import (
        RequestPayloadFeatureVariant,
        RequestPayloadFeatureVariantParam,
    )
    from .request_payload_llm_key_limit_variant import (
        RequestPayloadLlmKeyLimitVariant,
        RequestPayloadLlmKeyLimitVariantParam,
    )
    from .request_payload_permission_variant import (
        RequestPayloadPermissionVariant,
        RequestPayloadPermissionVariantParam,
    )
    from .request_payload_quota_variant import (
        RequestPayloadQuotaVariant,
        RequestPayloadQuotaVariantParam,
    )
    from .request_payload_role_change_variant import (
        RequestPayloadRoleChangeVariant,
        RequestPayloadRoleChangeVariantParam,
    )
    from .request_payload_service_account_access_variant import (
        RequestPayloadServiceAccountAccessVariant,
        RequestPayloadServiceAccountAccessVariantParam,
    )
    from .request_state import RequestState, RequestStateLiteral
    from .rescan_response import RescanResponse
    from .rescan_scope import RescanScope, RescanScopeLiteral
    from .resolution_source import ResolutionSource, ResolutionSourceLiteral
    from .resolve_failure_reason import (
        ResolveFailureReason,
        ResolveFailureReasonLiteral,
    )
    from .resolved_grant import ResolvedGrant
    from .resolved_image import ResolvedImage
    from .resource_denial_count import ResourceDenialCount
    from .resource_family import ResourceFamily
    from .resource_kind import ResourceKind, ResourceKindLiteral
    from .resource_logs_response import ResourceLogsResponse
    from .resource_metrics_response import ResourceMetricsResponse
    from .resource_mode import ResourceMode, ResourceModeLiteral
    from .resource_origin import ResourceOrigin
    from .resource_overview_response import ResourceOverviewResponse
    from .resource_ref import ResourceRef
    from .resource_requirements_spec import (
        ResourceRequirementsSpec,
        ResourceRequirementsSpecParam,
    )
    from .resource_source import ResourceSource, ResourceSourceLiteral
    from .resource_spec import ResourceSpec, ResourceSpecParam
    from .resource_tier import ResourceTier, ResourceTierLiteral
    from .resource_tier_catalog_entry import ResourceTierCatalogEntry
    from .resource_tier_catalog_response import ResourceTierCatalogResponse
    from .restart_row import RestartRow
    from .restart_virtual_machine_response import RestartVirtualMachineResponse
    from .restore_from_backup import RestoreFromBackup, RestoreFromBackupParam
    from .restriction_evaluation_result import RestrictionEvaluationResult
    from .results_page import ResultsPage
    from .retention_audit import RetentionAudit
    from .revoke_sessions_response import RevokeSessionsResponse
    from .revoked_s3_key import RevokedS3Key
    from .rightsizing_direction import RightsizingDirection, RightsizingDirectionLiteral
    from .rightsizing_suggestion_response import RightsizingSuggestionResponse
    from .risk_class import RiskClass, RiskClassLiteral
    from .risk_tag import RiskTag, RiskTagLiteral
    from .role import Role
    from .role_change_preview import RoleChangePreview
    from .role_change_request import RoleChangeRequest, RoleChangeRequestParam
    from .role_holders import RoleHolders
    from .role_ref import RoleRef
    from .rule_conditions import RuleConditions, RuleConditionsParam
    from .rule_id import RuleId, RuleIdLiteral
    from .rule_match import RuleMatch
    from .rule_origin import RuleOrigin, RuleOriginLiteral
    from .rule_summary import RuleSummary
    from .ruled_out import RuledOut
    from .run_outcome import RunOutcome, RunOutcomeLiteral
    from .run_status import RunStatus, RunStatusLiteral
    from .runner_flavor_catalog_entry import RunnerFlavorCatalogEntry
    from .runner_flavor_catalog_response import RunnerFlavorCatalogResponse
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam
    from .runner_flavor_dto_c2_variant import (
        RunnerFlavorDtoC2Variant,
        RunnerFlavorDtoC2VariantParam,
    )
    from .runner_flavor_dto_c3_variant import (
        RunnerFlavorDtoC3Variant,
        RunnerFlavorDtoC3VariantParam,
    )
    from .runner_flavor_dto_c4_variant import (
        RunnerFlavorDtoC4Variant,
        RunnerFlavorDtoC4VariantParam,
    )
    from .runner_flavor_dto_c8_variant import (
        RunnerFlavorDtoC8Variant,
        RunnerFlavorDtoC8VariantParam,
    )
    from .runner_flavor_dto_custom_variant import (
        RunnerFlavorDtoCustomVariant,
        RunnerFlavorDtoCustomVariantParam,
    )
    from .runner_flavor_dto_l_variant import (
        RunnerFlavorDtoLVariant,
        RunnerFlavorDtoLVariantParam,
    )
    from .runner_flavor_dto_m_variant import (
        RunnerFlavorDtoMVariant,
        RunnerFlavorDtoMVariantParam,
    )
    from .runner_flavor_dto_s_variant import (
        RunnerFlavorDtoSVariant,
        RunnerFlavorDtoSVariantParam,
    )
    from .runner_flavor_dto_xl_variant import (
        RunnerFlavorDtoXlVariant,
        RunnerFlavorDtoXlVariantParam,
    )
    from .runner_flavor_name import RunnerFlavorName, RunnerFlavorNameLiteral
    from .runner_resources_dto import RunnerResourcesDto
    from .runtime_alert_priority import (
        RuntimeAlertPriority,
        RuntimeAlertPriorityLiteral,
    )
    from .runtime_security_alert_log import RuntimeSecurityAlertLog
    from .s3_gateway_access_summary_log import S3GatewayAccessSummaryLog
    from .s3_gateway_decision_log import S3GatewayDecisionLog
    from .s3_gateway_delegated_log import S3GatewayDelegatedLog
    from .s3_gateway_gate_denied_log import S3GatewayGateDeniedLog
    from .s3_gateway_session_issued_log import S3GatewaySessionIssuedLog
    from .s3_key_list_entry import S3KeyListEntry
    from .s3_session_credentials import S3SessionCredentials
    from .s3_versioned_key import S3VersionedKey
    from .saml_metadata import SamlMetadata
    from .saml_name_id_format import SamlNameIdFormat, SamlNameIdFormatLiteral
    from .saml_settings import SamlSettings, SamlSettingsParam
    from .saved_queries_page import SavedQueriesPage
    from .saved_query import SavedQuery
    from .saved_query_sort import SavedQuerySort, SavedQuerySortLiteral
    from .scan_pipeline_health import ScanPipelineHealth
    from .scan_state import ScanState, ScanStateLiteral
    from .scan_status import ScanStatus, ScanStatusLiteral
    from .scan_summary import ScanSummary
    from .scan_trigger import ScanTrigger, ScanTriggerLiteral
    from .schedule_state import ScheduleState
    from .scheduled_run_status import ScheduledRunStatus, ScheduledRunStatusLiteral
    from .scheduling_policy import SchedulingPolicy, SchedulingPolicyLiteral
    from .scm_branch import ScmBranch
    from .scm_credential_change_action import (
        ScmCredentialChangeAction,
        ScmCredentialChangeActionLiteral,
    )
    from .scm_credential_changed_log import ScmCredentialChangedLog
    from .scm_credential_check import ScmCredentialCheck
    from .scm_credential_source import ScmCredentialSource, ScmCredentialSourceLiteral
    from .scm_credential_state import ScmCredentialState, ScmCredentialStateLiteral
    from .scm_pod_check import ScmPodCheck
    from .scm_pod_repo_check import ScmPodRepoCheck
    from .scm_pod_state import ScmPodState, ScmPodStateLiteral
    from .scm_repo_access import ScmRepoAccess, ScmRepoAccessLiteral
    from .scm_repository import ScmRepository
    from .scm_repository_access import ScmRepositoryAccess
    from .scm_secret_scope import ScmSecretScope, ScmSecretScopeLiteral
    from .scm_token_verification import ScmTokenVerification
    from .scope_budget import ScopeBudget
    from .scoped_bucket_request import ScopedBucketRequest, ScopedBucketRequestParam
    from .scored_reason import ScoredReason
    from .search_mode import SearchMode, SearchModeLiteral
    from .secret_manager_ref import SecretManagerRef, SecretManagerRefParam
    from .secret_manager_type import SecretManagerType, SecretManagerTypeLiteral
    from .secret_metadata_response import SecretMetadataResponse
    from .secret_origin import SecretOrigin, SecretOriginLiteral
    from .secret_ref import SecretRef, SecretRefParam
    from .secret_ref_input import SecretRefInput, SecretRefInputParam
    from .secret_ref_spec_response import SecretRefSpecResponse
    from .secret_scope import SecretScope, SecretScopeLiteral
    from .secret_type import SecretType, SecretTypeLiteral
    from .secret_value import SecretValue
    from .secret_value_json_variant import SecretValueJsonVariant
    from .secret_value_oci_registry_config_variant import (
        SecretValueOciRegistryConfigVariant,
    )
    from .secret_value_plaintext_variant import SecretValuePlaintextVariant
    from .secret_value_response import SecretValueResponse
    from .security_decision import SecurityDecision, SecurityDecisionLiteral
    from .security_decision_log import SecurityDecisionLog
    from .security_decision_log_response import SecurityDecisionLogResponse
    from .security_policy import SecurityPolicy, SecurityPolicyLiteral
    from .security_policy_value import SecurityPolicyValue
    from .security_policy_value_bool_variant import SecurityPolicyValueBoolVariant
    from .security_policy_value_choice_variant import SecurityPolicyValueChoiceVariant
    from .security_policy_value_integer_variant import SecurityPolicyValueIntegerVariant
    from .security_policy_value_string_list_variant import (
        SecurityPolicyValueStringListVariant,
    )
    from .security_resource_type import (
        SecurityResourceType,
        SecurityResourceTypeLiteral,
    )
    from .security_summary_response import SecuritySummaryResponse
    from .selected_log_line import SelectedLogLine, SelectedLogLineParam
    from .self_limit import SelfLimit
    from .self_limit_input import SelfLimitInput, SelfLimitInputParam
    from .self_limits import SelfLimits
    from .sender_pattern import SenderPattern, SenderPatternParam
    from .sensitivity_level import SensitivityLevel, SensitivityLevelLiteral
    from .service_account import ServiceAccount
    from .service_account_access import ServiceAccountAccess
    from .service_account_access_request import (
        ServiceAccountAccessRequest,
        ServiceAccountAccessRequestParam,
    )
    from .service_account_attributes_response import ServiceAccountAttributesResponse
    from .service_account_crd_config import ServiceAccountCrdConfig
    from .service_account_credentials_action import (
        ServiceAccountCredentialsAction,
        ServiceAccountCredentialsActionLiteral,
    )
    from .service_account_credentials_issued_log import (
        ServiceAccountCredentialsIssuedLog,
    )
    from .service_account_impact import ServiceAccountImpact
    from .service_account_sponsor import ServiceAccountSponsor
    from .service_account_sponsor_changed_log import ServiceAccountSponsorChangedLog
    from .service_account_sponsor_lost_log import ServiceAccountSponsorLostLog
    from .service_link_audit_endpoint import ServiceLinkAuditEndpoint
    from .service_link_audit_log import ServiceLinkAuditLog
    from .service_link_kind import ServiceLinkKind, ServiceLinkKindLiteral
    from .service_link_port import ServiceLinkPort, ServiceLinkPortParam
    from .service_link_response import ServiceLinkResponse
    from .service_ref import ServiceRef, ServiceRefParam
    from .session_summary import SessionSummary
    from .session_workspace import SessionWorkspace
    from .session_workspace_request import (
        SessionWorkspaceRequest,
        SessionWorkspaceRequestParam,
    )
    from .set_api_key_rate_limits_request import (
        SetApiKeyRateLimitsRequest,
        SetApiKeyRateLimitsRequestParam,
    )
    from .set_bindings_body import SetBindingsBody, SetBindingsBodyParam
    from .set_bucket_lifecycle_request import (
        SetBucketLifecycleRequest,
        SetBucketLifecycleRequestParam,
    )
    from .set_bucket_object_lock_request import (
        SetBucketObjectLockRequest,
        SetBucketObjectLockRequestParam,
    )
    from .set_bucket_versioning_request import (
        SetBucketVersioningRequest,
        SetBucketVersioningRequestParam,
    )
    from .set_harbor_network_isolation_request import (
        SetHarborNetworkIsolationRequest,
        SetHarborNetworkIsolationRequestParam,
    )
    from .set_key_budget_body import SetKeyBudgetBody, SetKeyBudgetBodyParam
    from .set_managed_postgresql_extensions_request_body import (
        SetManagedPostgresqlExtensionsRequestBody,
        SetManagedPostgresqlExtensionsRequestBodyParam,
    )
    from .set_org_settings_body import SetOrgSettingsBody, SetOrgSettingsBodyParam
    from .set_organization_logs_retention_request_body import (
        SetOrganizationLogsRetentionRequestBody,
        SetOrganizationLogsRetentionRequestBodyParam,
    )
    from .set_pipeline_off_peak_request import (
        SetPipelineOffPeakRequest,
        SetPipelineOffPeakRequestParam,
    )
    from .set_placement_default_request import (
        SetPlacementDefaultRequest,
        SetPlacementDefaultRequestParam,
    )
    from .set_role_permissions_request_body import (
        SetRolePermissionsRequestBody,
        SetRolePermissionsRequestBodyParam,
    )
    from .set_self_limits_request import SetSelfLimitsRequest, SetSelfLimitsRequestParam
    from .set_service_account_attributes_request import (
        SetServiceAccountAttributesRequest,
        SetServiceAccountAttributesRequestParam,
    )
    from .set_service_account_sponsor_request import (
        SetServiceAccountSponsorRequest,
        SetServiceAccountSponsorRequestParam,
    )
    from .set_thresholds_body import SetThresholdsBody, SetThresholdsBodyParam
    from .set_user_attributes_request import (
        SetUserAttributesRequest,
        SetUserAttributesRequestParam,
    )
    from .setup_outcome import SetupOutcome, SetupOutcomeLiteral
    from .severity import Severity, SeverityLiteral
    from .severity_assessment import SeverityAssessment
    from .sftp_access import SftpAccess, SftpAccessLiteral
    from .sftp_access_change import SftpAccessChange
    from .sftp_access_setting import SftpAccessSetting, SftpAccessSettingLiteral
    from .sftp_account_created_log import SftpAccountCreatedLog
    from .sftp_account_deleted_log import SftpAccountDeletedLog
    from .sftp_account_updated_log import SftpAccountUpdatedLog
    from .sftp_account_view import SftpAccountView
    from .sftp_bucket_view import SftpBucketView
    from .sftp_client_address import SftpClientAddress, SftpClientAddressLiteral
    from .sftp_condition_view import SftpConditionView
    from .sftp_exposure import SftpExposure, SftpExposureLiteral
    from .sftp_exposure_changed_log import SftpExposureChangedLog
    from .sftp_exposure_setting import SftpExposureSetting, SftpExposureSettingLiteral
    from .sftp_key_added_log import SftpKeyAddedLog
    from .sftp_key_input import SftpKeyInput, SftpKeyInputParam
    from .sftp_key_revoked_log import SftpKeyRevokedLog
    from .sftp_key_view import SftpKeyView
    from .sftp_session_event_kind import (
        SftpSessionEventKind,
        SftpSessionEventKindLiteral,
    )
    from .sftp_session_event_log import SftpSessionEventLog
    from .sftp_settings_view import SftpSettingsView
    from .sftp_source_cidrs_change import SftpSourceCidrsChange
    from .sftp_text_change import SftpTextChange
    from .sftp_zone_exposure_change import SftpZoneExposureChange
    from .sftp_zone_view import SftpZoneView
    from .sha256_hash_deduping_strategy import (
        Sha256HashDedupingStrategy,
        Sha256HashDedupingStrategyParam,
    )
    from .share_point_source_config import (
        SharePointSourceConfig,
        SharePointSourceConfigParam,
    )
    from .shared_model_response import SharedModelResponse
    from .sheet_preview import SheetPreview
    from .sign_compute_dock_ssh_key_request import (
        SignComputeDockSshKeyRequest,
        SignComputeDockSshKeyRequestParam,
    )
    from .sign_compute_dock_ssh_key_response import SignComputeDockSshKeyResponse
    from .signal_bindings_dto import SignalBindingsDto
    from .signal_thresholds_dto import SignalThresholdsDto
    from .signup_field_mode import SignupFieldMode, SignupFieldModeLiteral
    from .signup_intended_use_option import SignupIntendedUseOption
    from .signup_requester_kind_option import SignupRequesterKindOption
    from .skill_file_dto import SkillFileDto, SkillFileDtoParam
    from .skill_registry_catalog_entry import SkillRegistryCatalogEntry
    from .skill_registry_ref_dto import SkillRegistryRefDto, SkillRegistryRefDtoParam
    from .skill_registry_response import SkillRegistryResponse
    from .skill_registry_scope_dto import (
        SkillRegistryScopeDto,
        SkillRegistryScopeDtoLiteral,
    )
    from .skill_response import SkillResponse
    from .skipped_preview_port import SkippedPreviewPort
    from .slot_history import SlotHistory
    from .slot_usage import SlotUsage
    from .sort_dir import SortDir, SortDirLiteral
    from .source_sync_event import SourceSyncEvent
    from .source_sync_kind import SourceSyncKind, SourceSyncKindLiteral
    from .spend_budget import SpendBudget
    from .spend_window import SpendWindow, SpendWindowLiteral
    from .sponsored_access_removed_log import SponsoredAccessRemovedLog
    from .spread_level import SpreadLevel, SpreadLevelLiteral
    from .sql_copilot_repair_context import (
        SqlCopilotRepairContext,
        SqlCopilotRepairContextParam,
    )
    from .sql_copilot_request import SqlCopilotRequest, SqlCopilotRequestParam
    from .sql_copilot_response import SqlCopilotResponse
    from .start_health_scan_response import StartHealthScanResponse
    from .start_helm_conversion_run_request import (
        StartHelmConversionRunRequest,
        StartHelmConversionRunRequestParam,
    )
    from .start_red_team_run_request import (
        StartRedTeamRunRequest,
        StartRedTeamRunRequestParam,
    )
    from .steer_log_investigation_request import (
        SteerLogInvestigationRequest,
        SteerLogInvestigationRequestParam,
    )
    from .storage_limit_cell import StorageLimitCell
    from .storage_limit_matrix import StorageLimitMatrix
    from .storage_limit_scope import StorageLimitScope, StorageLimitScopeLiteral
    from .storage_limits import StorageLimits
    from .storage_zone_view import StorageZoneView
    from .stored_validation_error import StoredValidationError
    from .suggested_fix import SuggestedFix
    from .support_ticket_event_response import SupportTicketEventResponse
    from .support_ticket_message_response import SupportTicketMessageResponse
    from .support_ticket_response import SupportTicketResponse
    from .sync_image_source_request import (
        SyncImageSourceRequest,
        SyncImageSourceRequestParam,
    )
    from .sync_image_source_response import SyncImageSourceResponse
    from .sync_policy import SyncPolicy, SyncPolicyLiteral
    from .system_one_answer import SystemOneAnswer
    from .system_one_answer_choice_variant import SystemOneAnswerChoiceVariant
    from .system_one_answer_noul_variant import SystemOneAnswerNoulVariant
    from .system_one_answer_score_variant import SystemOneAnswerScoreVariant
    from .system_one_question import SystemOneQuestion, SystemOneQuestionParam
    from .system_one_question_choice_variant import (
        SystemOneQuestionChoiceVariant,
        SystemOneQuestionChoiceVariantParam,
    )
    from .system_one_question_noul_variant import (
        SystemOneQuestionNoulVariant,
        SystemOneQuestionNoulVariantParam,
    )
    from .system_one_question_score_variant import (
        SystemOneQuestionScoreVariant,
        SystemOneQuestionScoreVariantParam,
    )
    from .system_one_request import SystemOneRequest, SystemOneRequestParam
    from .system_one_response import SystemOneResponse
    from .system_one_usage import SystemOneUsage
    from .system_role import SystemRole, SystemRoleLiteral
    from .table_classification_response import TableClassificationResponse
    from .table_column_response import TableColumnResponse
    from .table_data_product_response import TableDataProductResponse
    from .table_health_finding import TableHealthFinding
    from .table_health_finding_kind import (
        TableHealthFindingKind,
        TableHealthFindingKindLiteral,
    )
    from .table_health_severity import TableHealthSeverity, TableHealthSeverityLiteral
    from .tag_report import TagReport
    from .tag_response import TagResponse
    from .tags_response import TagsResponse
    from .target_line import TargetLine
    from .target_summary import TargetSummary
    from .template_faker_field import TemplateFakerField
    from .temporary_grant_expired_log import TemporaryGrantExpiredLog
    from .test_argocd_connection_request import (
        TestArgocdConnectionRequest,
        TestArgocdConnectionRequestParam,
    )
    from .test_git_credential_request import (
        TestGitCredentialRequest,
        TestGitCredentialRequestParam,
    )
    from .test_git_credential_response import TestGitCredentialResponse
    from .test_image_pull_failure import TestImagePullFailure
    from .test_image_pull_failure_reason import (
        TestImagePullFailureReason,
        TestImagePullFailureReasonLiteral,
    )
    from .test_image_pull_request_body import (
        TestImagePullRequestBody,
        TestImagePullRequestBodyParam,
    )
    from .test_image_pull_response import TestImagePullResponse
    from .test_imap_connection_request import (
        TestImapConnectionRequest,
        TestImapConnectionRequestParam,
    )
    from .test_imap_connection_response import TestImapConnectionResponse
    from .test_oci_login_failure import TestOciLoginFailure
    from .test_oci_login_failure_reason import (
        TestOciLoginFailureReason,
        TestOciLoginFailureReasonLiteral,
    )
    from .test_oci_login_request_body import (
        TestOciLoginRequestBody,
        TestOciLoginRequestBodyParam,
    )
    from .test_oci_login_response import TestOciLoginResponse
    from .test_oci_login_verdict import TestOciLoginVerdict, TestOciLoginVerdictLiteral
    from .test_s3_connection_request import (
        TestS3ConnectionRequest,
        TestS3ConnectionRequestParam,
    )
    from .test_s3_connection_response import TestS3ConnectionResponse
    from .ticket_category import TicketCategory, TicketCategoryLiteral
    from .ticket_priority import TicketPriority, TicketPriorityLiteral
    from .ticket_status import TicketStatus, TicketStatusLiteral
    from .timeseries_metric import TimeseriesMetric, TimeseriesMetricLiteral
    from .tiny_query_limits_response import TinyQueryLimitsResponse
    from .tool_error_code import ToolErrorCode, ToolErrorCodeLiteral
    from .tool_name import ToolName, ToolNameLiteral
    from .tool_permission import ToolPermission, ToolPermissionParam
    from .top_dimension import TopDimension, TopDimensionLiteral
    from .trace_kind import TraceKind, TraceKindLiteral
    from .trace_step import TraceStep
    from .traffic_point import TrafficPoint
    from .traffic_scope import TrafficScope, TrafficScopeLiteral
    from .transfer_dashboard_request import (
        TransferDashboardRequest,
        TransferDashboardRequestParam,
    )
    from .trigger_at import TriggerAt, TriggerAtLiteral
    from .trino_catalog import TrinoCatalog
    from .trino_connector_descriptor_response import TrinoConnectorDescriptorResponse
    from .trino_internal_config import TrinoInternalConfig, TrinoInternalConfigParam
    from .trino_internal_config_response import TrinoInternalConfigResponse
    from .trino_metadata import TrinoMetadata
    from .trino_query_completed_log import TrinoQueryCompletedLog
    from .trino_resource_group import TrinoResourceGroup, TrinoResourceGroupParam
    from .trino_resource_group_selector import (
        TrinoResourceGroupSelector,
        TrinoResourceGroupSelectorParam,
    )
    from .trino_resource_groups import TrinoResourceGroups, TrinoResourceGroupsParam
    from .trino_schema import TrinoSchema
    from .unified_catalog_response import UnifiedCatalogResponse
    from .unit import Unit, UnitLiteral
    from .untrusted_text import UntrustedText
    from .update_account_profile import UpdateAccountProfile, UpdateAccountProfileParam
    from .update_action_type_request import (
        UpdateActionTypeRequest,
        UpdateActionTypeRequestParam,
    )
    from .update_ai_agent_request import UpdateAiAgentRequest, UpdateAiAgentRequestParam
    from .update_catalog_exposure_request_body import (
        UpdateCatalogExposureRequestBody,
        UpdateCatalogExposureRequestBodyParam,
    )
    from .update_code_session_request import (
        UpdateCodeSessionRequest,
        UpdateCodeSessionRequestParam,
    )
    from .update_context_provider_body import (
        UpdateContextProviderBody,
        UpdateContextProviderBodyParam,
    )
    from .update_contextual_restriction_body import (
        UpdateContextualRestrictionBody,
        UpdateContextualRestrictionBodyParam,
    )
    from .update_dashboard_request import (
        UpdateDashboardRequest,
        UpdateDashboardRequestParam,
    )
    from .update_data_dock_internet_exposure_request_body import (
        UpdateDataDockInternetExposureRequestBody,
        UpdateDataDockInternetExposureRequestBodyParam,
    )
    from .update_data_dock_request import (
        UpdateDataDockRequest,
        UpdateDataDockRequestParam,
    )
    from .update_data_dock_request_kind import (
        UpdateDataDockRequestKind,
        UpdateDataDockRequestKindParam,
    )
    from .update_data_dock_request_kind_trino_internal_variant import (
        UpdateDataDockRequestKindTrinoInternalVariant,
        UpdateDataDockRequestKindTrinoInternalVariantParam,
    )
    from .update_data_dock_resource_groups_request_body import (
        UpdateDataDockResourceGroupsRequestBody,
        UpdateDataDockResourceGroupsRequestBodyParam,
    )
    from .update_data_dock_security_settings_body import (
        UpdateDataDockSecuritySettingsBody,
        UpdateDataDockSecuritySettingsBodyParam,
    )
    from .update_dev_workstation_network_request import (
        UpdateDevWorkstationNetworkRequest,
        UpdateDevWorkstationNetworkRequestParam,
    )
    from .update_dev_workstation_request import (
        UpdateDevWorkstationRequest,
        UpdateDevWorkstationRequestParam,
    )
    from .update_faker_table_request import (
        UpdateFakerTableRequest,
        UpdateFakerTableRequestParam,
    )
    from .update_forgejo_runner_request import (
        UpdateForgejoRunnerRequest,
        UpdateForgejoRunnerRequestParam,
    )
    from .update_g_drive_pipeline_request import UpdateGDrivePipelineRequest
    from .update_g_drive_source_config import (
        UpdateGDriveSourceConfig,
        UpdateGDriveSourceConfigParam,
    )
    from .update_github_connection_request import (
        UpdateGithubConnectionRequest,
        UpdateGithubConnectionRequestParam,
    )
    from .update_github_runner_request import (
        UpdateGithubRunnerRequest,
        UpdateGithubRunnerRequestParam,
    )
    from .update_group_request_body import (
        UpdateGroupRequestBody,
        UpdateGroupRequestBodyParam,
    )
    from .update_helm_conversion_settings_request import (
        UpdateHelmConversionSettingsRequest,
        UpdateHelmConversionSettingsRequestParam,
    )
    from .update_identity_provider_request import (
        UpdateIdentityProviderRequest,
        UpdateIdentityProviderRequestParam,
    )
    from .update_kafka_hf_service_request import (
        UpdateKafkaHfServiceRequest,
        UpdateKafkaHfServiceRequestParam,
    )
    from .update_kafka_hf_topic_request import (
        UpdateKafkaHfTopicRequest,
        UpdateKafkaHfTopicRequestParam,
    )
    from .update_link_type_request import (
        UpdateLinkTypeRequest,
        UpdateLinkTypeRequestParam,
    )
    from .update_object_type_request import (
        UpdateObjectTypeRequest,
        UpdateObjectTypeRequestParam,
    )
    from .update_org_security_settings_body import (
        UpdateOrgSecuritySettingsBody,
        UpdateOrgSecuritySettingsBodyParam,
    )
    from .update_permission_policy_request import (
        UpdatePermissionPolicyRequest,
        UpdatePermissionPolicyRequestParam,
    )
    from .update_pipeline_config_request import (
        UpdatePipelineConfigRequest,
        UpdatePipelineConfigRequestParam,
    )
    from .update_pipeline_config_request_g_drive_variant import (
        UpdatePipelineConfigRequestGDriveVariant,
        UpdatePipelineConfigRequestGDriveVariantParam,
    )
    from .update_pipeline_config_request_share_point_variant import (
        UpdatePipelineConfigRequestSharePointVariant,
        UpdatePipelineConfigRequestSharePointVariantParam,
    )
    from .update_pipeline_request import (
        UpdatePipelineRequest,
        UpdatePipelineRequestParam,
    )
    from .update_property_definition_request import (
        UpdatePropertyDefinitionRequest,
        UpdatePropertyDefinitionRequestParam,
    )
    from .update_red_team_schedule_request import (
        UpdateRedTeamScheduleRequest,
        UpdateRedTeamScheduleRequestParam,
    )
    from .update_red_team_settings_request import (
        UpdateRedTeamSettingsRequest,
        UpdateRedTeamSettingsRequestParam,
    )
    from .update_ref_request import UpdateRefRequest, UpdateRefRequestParam
    from .update_role_request_body import (
        UpdateRoleRequestBody,
        UpdateRoleRequestBodyParam,
    )
    from .update_saved_query_request import (
        UpdateSavedQueryRequest,
        UpdateSavedQueryRequestParam,
    )
    from .update_secret_request_body import (
        UpdateSecretRequestBody,
        UpdateSecretRequestBodyParam,
    )
    from .update_service_account_crd_request_body import (
        UpdateServiceAccountCrdRequestBody,
        UpdateServiceAccountCrdRequestBodyParam,
    )
    from .update_share_point_pipeline_request import UpdateSharePointPipelineRequest
    from .update_share_point_source_config import (
        UpdateSharePointSourceConfig,
        UpdateSharePointSourceConfigParam,
    )
    from .update_skill_registry_request import (
        UpdateSkillRegistryRequest,
        UpdateSkillRegistryRequestParam,
    )
    from .update_skill_request import UpdateSkillRequest, UpdateSkillRequestParam
    from .update_table_classification_body import (
        UpdateTableClassificationBody,
        UpdateTableClassificationBodyParam,
    )
    from .update_ticket_status_request import (
        UpdateTicketStatusRequest,
        UpdateTicketStatusRequestParam,
    )
    from .update_workstation_skill_registries_request import (
        UpdateWorkstationSkillRegistriesRequest,
        UpdateWorkstationSkillRegistriesRequestParam,
    )
    from .update_workstation_template_request import (
        UpdateWorkstationTemplateRequest,
        UpdateWorkstationTemplateRequestParam,
    )
    from .upload_managed_postgresql_import_response import (
        UploadManagedPostgresqlImportResponse,
    )
    from .upsert_code_profile_request import (
        UpsertCodeProfileRequest,
        UpsertCodeProfileRequestParam,
    )
    from .upsert_optimize_config_request import (
        UpsertOptimizeConfigRequest,
        UpsertOptimizeConfigRequestParam,
    )
    from .usage_source import UsageSource, UsageSourceLiteral
    from .usage_summary import UsageSummary
    from .user import User
    from .user_attributes_entry import UserAttributesEntry
    from .user_context_response import UserContextResponse
    from .user_denial_count import UserDenialCount
    from .user_message_kind import UserMessageKind, UserMessageKindLiteral
    from .user_with_roles import UserWithRoles
    from .validation_plan import ValidationPlan
    from .value import Value
    from .value_format import ValueFormat, ValueFormatLiteral
    from .verdict import Verdict, VerdictLiteral
    from .verdict_evidence import VerdictEvidence
    from .verdict_evidence_catalogue_sweep_variant import (
        VerdictEvidenceCatalogueSweepVariant,
    )
    from .verdict_evidence_looping_agent_variant import (
        VerdictEvidenceLoopingAgentVariant,
    )
    from .verdict_rule import VerdictRule, VerdictRuleLiteral
    from .verify_scm_token_request import (
        VerifyScmTokenRequest,
        VerifyScmTokenRequestParam,
    )
    from .verify_signup_request_body import (
        VerifySignupRequestBody,
        VerifySignupRequestBodyParam,
    )
    from .version_entry import VersionEntry
    from .versions_response import VersionsResponse
    from .vetted_base_response import VettedBaseResponse
    from .virtual_desktop_end_reason import (
        VirtualDesktopEndReason,
        VirtualDesktopEndReasonLiteral,
    )
    from .virtual_desktop_response import VirtualDesktopResponse
    from .virtual_desktop_session_log import VirtualDesktopSessionLog
    from .virtual_desktop_session_phase import (
        VirtualDesktopSessionPhase,
        VirtualDesktopSessionPhaseLiteral,
    )
    from .virtual_machine_applied_disk_dto import VirtualMachineAppliedDiskDto
    from .virtual_machine_applied_dto import VirtualMachineAppliedDto
    from .virtual_machine_boot_disk_patch import (
        VirtualMachineBootDiskPatch,
        VirtualMachineBootDiskPatchParam,
    )
    from .virtual_machine_change_action import (
        VirtualMachineChangeAction,
        VirtualMachineChangeActionLiteral,
    )
    from .virtual_machine_change_log import VirtualMachineChangeLog
    from .virtual_machine_console_session_log import VirtualMachineConsoleSessionLog
    from .virtual_machine_desktop_response import VirtualMachineDesktopResponse
    from .virtual_machine_disk_dto import VirtualMachineDiskDto
    from .virtual_machine_disk_state import (
        VirtualMachineDiskState,
        VirtualMachineDiskStateLiteral,
    )
    from .virtual_machine_image_catalog import VirtualMachineImageCatalog
    from .virtual_machine_image_catalog_image import VirtualMachineImageCatalogImage
    from .virtual_machine_image_catalog_source import VirtualMachineImageCatalogSource
    from .virtual_machine_media_dto import (
        VirtualMachineMediaDto,
        VirtualMachineMediaDtoParam,
    )
    from .virtual_machine_network_response import VirtualMachineNetworkResponse
    from .virtual_machine_port_dto import (
        VirtualMachinePortDto,
        VirtualMachinePortDtoParam,
    )
    from .virtual_machine_port_protocol import (
        VirtualMachinePortProtocol,
        VirtualMachinePortProtocolLiteral,
    )
    from .virtual_machine_resources_patch import (
        VirtualMachineResourcesPatch,
        VirtualMachineResourcesPatchParam,
    )
    from .virtual_machine_response import VirtualMachineResponse
    from .virtual_machine_service_state import (
        VirtualMachineServiceState,
        VirtualMachineServiceStateLiteral,
    )
    from .virtual_machine_usage_dto import VirtualMachineUsageDto
    from .virtual_machine_user_response import VirtualMachineUserResponse
    from .virtual_machine_users_page import VirtualMachineUsersPage
    from .virtual_machines_page import VirtualMachinesPage
    from .virtual_machines_usage_response import VirtualMachinesUsageResponse
    from .vm_image_kind import VmImageKind, VmImageKindLiteral
    from .volume_access_mode import VolumeAccessMode, VolumeAccessModeLiteral
    from .volume_attachment_dto import VolumeAttachmentDto
    from .volume_backend_default import VolumeBackendDefault
    from .volume_backend_listing import VolumeBackendListing
    from .volume_backend_view import VolumeBackendView
    from .volume_backup_action_log import VolumeBackupActionLog
    from .volume_backup_coverage_response import VolumeBackupCoverageResponse
    from .volume_backup_coverage_state import (
        VolumeBackupCoverageState,
        VolumeBackupCoverageStateLiteral,
    )
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam
    from .volume_backup_location_kind import (
        VolumeBackupLocationKind,
        VolumeBackupLocationKindLiteral,
    )
    from .volume_backup_point_origin import (
        VolumeBackupPointOrigin,
        VolumeBackupPointOriginLiteral,
    )
    from .volume_backup_point_phase import (
        VolumeBackupPointPhase,
        VolumeBackupPointPhaseLiteral,
    )
    from .volume_backup_response import VolumeBackupResponse
    from .volume_backup_source_kind import (
        VolumeBackupSourceKind,
        VolumeBackupSourceKindLiteral,
    )
    from .volume_backup_uncovered_reason import (
        VolumeBackupUncoveredReason,
        VolumeBackupUncoveredReasonLiteral,
    )
    from .volume_backup_workspace_accessed_log import VolumeBackupWorkspaceAccessedLog
    from .volume_default_level import VolumeDefaultLevel, VolumeDefaultLevelLiteral
    from .volume_fill_dto import VolumeFillDto
    from .volume_lifecycle_action import (
        VolumeLifecycleAction,
        VolumeLifecycleActionLiteral,
    )
    from .volume_lifecycle_log import VolumeLifecycleLog
    from .volume_mode import VolumeMode, VolumeModeLiteral
    from .volume_product import VolumeProduct, VolumeProductLiteral
    from .volume_response import VolumeResponse
    from .volume_restore_mode import VolumeRestoreMode, VolumeRestoreModeLiteral
    from .volume_restore_phase import VolumeRestorePhase, VolumeRestorePhaseLiteral
    from .volume_restore_response import VolumeRestoreResponse
    from .volumes_page import VolumesPage
    from .volumes_usage_response import VolumesUsageResponse
    from .vulnerability_counts import VulnerabilityCounts
    from .warning_severity import WarningSeverity, WarningSeverityLiteral
    from .widen_window_request import WidenWindowRequest, WidenWindowRequestParam
    from .widget_chart import WidgetChart, WidgetChartParam
    from .widget_health import WidgetHealth
    from .widget_layout import WidgetLayout, WidgetLayoutParam
    from .worker_auto_scaling import WorkerAutoScaling, WorkerAutoScalingParam
    from .worker_auto_scaling_response import WorkerAutoScalingResponse
    from .workload_detail import WorkloadDetail
    from .workload_kind import WorkloadKind, WorkloadKindLiteral
    from .workload_placement_group_ref import WorkloadPlacementGroupRef
    from .workload_placement_view import WorkloadPlacementView
    from .workload_ref import WorkloadRef
    from .workload_row import WorkloadRow
    from .workload_scan_trigger import WorkloadScanTrigger, WorkloadScanTriggerLiteral
    from .workload_spread_view import WorkloadSpreadView
    from .workspace_mode import WorkspaceMode, WorkspaceModeLiteral
    from .workstation_agent_request_log import WorkstationAgentRequestLog
    from .workstation_file import WorkstationFile
    from .workstation_file_access_log import WorkstationFileAccessLog
    from .workstation_file_find_response import WorkstationFileFindResponse
    from .workstation_file_op import WorkstationFileOp, WorkstationFileOpLiteral
    from .workstation_preview_session_log import WorkstationPreviewSessionLog
    from .workstation_repository_input import (
        WorkstationRepositoryInput,
        WorkstationRepositoryInputParam,
    )
    from .workstation_repository_response import WorkstationRepositoryResponse
    from .workstation_scm_credential_health import WorkstationScmCredentialHealth
    from .workstation_scm_credential_refresh_response import (
        WorkstationScmCredentialRefreshResponse,
    )
    from .workstation_search_match import WorkstationSearchMatch
    from .workstation_search_response import WorkstationSearchResponse
    from .workstation_skill_registries_response import (
        WorkstationSkillRegistriesResponse,
    )
    from .workstation_template_response import WorkstationTemplateResponse
    from .workstation_template_scope_dto import (
        WorkstationTemplateScopeDto,
        WorkstationTemplateScopeDtoLiteral,
    )
    from .workstation_terminal_command_log import WorkstationTerminalCommandLog
    from .workstation_tool_dto import WorkstationToolDto, WorkstationToolDtoParam
    from .write_file_request import WriteFileRequest, WriteFileRequestParam
    from .write_file_response import WriteFileResponse
    from .zone_bucket_options import ZoneBucketOptions

_MODULES: _builtins.dict[_builtins.str, _builtins.str] = {
    "AbortIncompleteMultipartUploadInput": "abort_incomplete_multipart_upload_input",
    "AbortIncompleteMultipartUploadInputParam": "abort_incomplete_multipart_upload_input",
    "AbortManagedPostgresqlImportUploadRequestBody": "abort_managed_postgresql_import_upload_request_body",
    "AbortManagedPostgresqlImportUploadRequestBodyParam": "abort_managed_postgresql_import_upload_request_body",
    "AbortMultipartUploadRequest": "abort_multipart_upload_request",
    "AbortMultipartUploadRequestParam": "abort_multipart_upload_request",
    "AcceptInvitationBody": "accept_invitation_body",
    "AcceptInvitationBodyParam": "accept_invitation_body",
    "AccessBinding": "access_binding",
    "AccessCheckItem": "access_check_item",
    "AccessCheckItemParam": "access_check_item",
    "AccessCheckRequestBody": "access_check_request_body",
    "AccessCheckRequestBodyParam": "access_check_request_body",
    "AccessCheckResult": "access_check_result",
    "AccessExplanation": "access_explanation",
    "AccessInventoryPage": "access_inventory_page",
    "AccessLine": "access_line",
    "AccessOrigin": "access_origin",
    "AccessOriginDirectVariant": "access_origin_direct_variant",
    "AccessOriginInvitationVariant": "access_origin_invitation_variant",
    "AccessOriginRequestVariant": "access_origin_request_variant",
    "AccessOriginSystemVariant": "access_origin_system_variant",
    "AccessOriginUnknownVariant": "access_origin_unknown_variant",
    "AccessRelinquishedLog": "access_relinquished_log",
    "AccessRequestAppliedLog": "access_request_applied_log",
    "AccessRequestApplyFailedLog": "access_request_apply_failed_log",
    "AccessRequestApprovalInvalidatedLog": "access_request_approval_invalidated_log",
    "AccessRequestApprovedLog": "access_request_approved_log",
    "AccessRequestCancelledLog": "access_request_cancelled_log",
    "AccessRequestCreatedLog": "access_request_created_log",
    "AccessRequestEscalatedLog": "access_request_escalated_log",
    "AccessRequestExpiredLog": "access_request_expired_log",
    "AccessRequestImpact": "access_request_impact",
    "AccessRequestListResponse": "access_request_list_response",
    "AccessRequestNarrowedLog": "access_request_narrowed_log",
    "AccessRequestPlatformApprovedLog": "access_request_platform_approved_log",
    "AccessRequestPreview": "access_request_preview",
    "AccessRequestRegisterItem": "access_request_register_item",
    "AccessRequestRegisterPage": "access_request_register_page",
    "AccessRequestRejectedLog": "access_request_rejected_log",
    "AccessRequestReplacedLog": "access_request_replaced_log",
    "AccessRequestResponse": "access_request_response",
    "AccessRequestRetriedLog": "access_request_retried_log",
    "AccessRequestSummary": "access_request_summary",
    "AccessThrough": "access_through",
    "AccessThroughLiteral": "access_through",
    "AccountCredential": "account_credential",
    "AccountIdentityProvider": "account_identity_provider",
    "AccountOverview": "account_overview",
    "AccountPassword": "account_password",
    "AccountSession": "account_session",
    "AcknowledgeChangelogsRequest": "acknowledge_changelogs_request",
    "AcknowledgeChangelogsRequestParam": "acknowledge_changelogs_request",
    "AcknowledgeDirectAccessChangeBody": "acknowledge_direct_access_change_body",
    "AcknowledgeDirectAccessChangeBodyParam": "acknowledge_direct_access_change_body",
    "Acknowledgement": "acknowledgement",
    "ActionParameter": "action_parameter",
    "ActionParameterParam": "action_parameter",
    "ActionResult": "action_result",
    "ActionType": "action_type",
    "AddGroupMemberRequestBody": "add_group_member_request_body",
    "AddGroupMemberRequestBodyParam": "add_group_member_request_body",
    "AddServiceAccountAttributeRequest": "add_service_account_attribute_request",
    "AddServiceAccountAttributeRequestParam": "add_service_account_attribute_request",
    "AddUser": "add_user",
    "AddUserParam": "add_user",
    "AddUserAttributeRequest": "add_user_attribute_request",
    "AddUserAttributeRequestParam": "add_user_attribute_request",
    "AddWorkstationRepositoryResponse": "add_workstation_repository_response",
    "AgentDecisionUseDto": "agent_decision_use_dto",
    "AgentDecisionUseDtoParam": "agent_decision_use_dto",
    "AgentMode": "agent_mode",
    "AgentRequestKind": "agent_request_kind",
    "AgentRequestKindLiteral": "agent_request_kind",
    "AgentVerdictDto": "agent_verdict_dto",
    "AgentWorkspaces": "agent_workspaces",
    "AgentWorktree": "agent_worktree",
    "AiAgentBudgetsDto": "ai_agent_budgets_dto",
    "AiAgentBudgetsDtoParam": "ai_agent_budgets_dto",
    "AiAgentCapabilitiesResponse": "ai_agent_capabilities_response",
    "AiAgentCapabilityResponse": "ai_agent_capability_response",
    "AiAgentChannelLimitsDto": "ai_agent_channel_limits_dto",
    "AiAgentChannelLimitsDtoParam": "ai_agent_channel_limits_dto",
    "AiAgentChannelPhaseDto": "ai_agent_channel_phase_dto",
    "AiAgentChannelPhaseDtoLiteral": "ai_agent_channel_phase_dto",
    "AiAgentChannelStateDto": "ai_agent_channel_state_dto",
    "AiAgentChannelsResponse": "ai_agent_channels_response",
    "AiAgentDataSourceDto": "ai_agent_data_source_dto",
    "AiAgentDataSourceDtoParam": "ai_agent_data_source_dto",
    "AiAgentDecisionsDto": "ai_agent_decisions_dto",
    "AiAgentDecisionsDtoParam": "ai_agent_decisions_dto",
    "AiAgentDesiredStateDto": "ai_agent_desired_state_dto",
    "AiAgentDesiredStateDtoLiteral": "ai_agent_desired_state_dto",
    "AiAgentDiscordChannelConfig": "ai_agent_discord_channel_config",
    "AiAgentDiscordChannelConfigParam": "ai_agent_discord_channel_config",
    "AiAgentDiscordChannelView": "ai_agent_discord_channel_view",
    "AiAgentInferenceDto": "ai_agent_inference_dto",
    "AiAgentInferenceDtoParam": "ai_agent_inference_dto",
    "AiAgentMailDto": "ai_agent_mail_dto",
    "AiAgentMailDtoParam": "ai_agent_mail_dto",
    "AiAgentMailModeDto": "ai_agent_mail_mode_dto",
    "AiAgentMailModeDtoLiteral": "ai_agent_mail_mode_dto",
    "AiAgentMailStatsResponse": "ai_agent_mail_stats_response",
    "AiAgentMailStatusDto": "ai_agent_mail_status_dto",
    "AiAgentMailboxPhaseDto": "ai_agent_mailbox_phase_dto",
    "AiAgentMailboxPhaseDtoLiteral": "ai_agent_mailbox_phase_dto",
    "AiAgentMatrixChannelConfig": "ai_agent_matrix_channel_config",
    "AiAgentMatrixChannelConfigParam": "ai_agent_matrix_channel_config",
    "AiAgentMatrixChannelView": "ai_agent_matrix_channel_view",
    "AiAgentMatrixReloginRequestedLog": "ai_agent_matrix_relogin_requested_log",
    "AiAgentMemoryResponse": "ai_agent_memory_response",
    "AiAgentResponse": "ai_agent_response",
    "AiAgentSessionSummary": "ai_agent_session_summary",
    "AiAgentSessionTurn": "ai_agent_session_turn",
    "AiAgentSessionTurnsResponse": "ai_agent_session_turns_response",
    "AiAgentSessionsResponse": "ai_agent_sessions_response",
    "AiAgentSlackChannelConfig": "ai_agent_slack_channel_config",
    "AiAgentSlackChannelConfigParam": "ai_agent_slack_channel_config",
    "AiAgentSlackChannelView": "ai_agent_slack_channel_view",
    "AiAgentSlackManifestResponse": "ai_agent_slack_manifest_response",
    "AiAgentStatusResponse": "ai_agent_status_response",
    "AiAgentWidgetConfig": "ai_agent_widget_config",
    "AiAgentWidgetConfigParam": "ai_agent_widget_config",
    "AiAgentWidgetPhaseDto": "ai_agent_widget_phase_dto",
    "AiAgentWidgetPhaseDtoLiteral": "ai_agent_widget_phase_dto",
    "AiAgentWidgetResponse": "ai_agent_widget_response",
    "AiAgentWidgetScript": "ai_agent_widget_script",
    "AiClassificationResultResponse": "ai_classification_result_response",
    "AiClassifyRequestBody": "ai_classify_request_body",
    "AiClassifyRequestBodyParam": "ai_classify_request_body",
    "AiClassifyResponseBody": "ai_classify_response_body",
    "AiEditRequest": "ai_edit_request",
    "AiEditRequestParam": "ai_edit_request",
    "AiEditResponse": "ai_edit_response",
    "AiUsageBreakdownResponse": "ai_usage_breakdown_response",
    "AiUsageBreakdownRow": "ai_usage_breakdown_row",
    "AiUsageModelKind": "ai_usage_model_kind",
    "AiUsageModelKindLiteral": "ai_usage_model_kind",
    "AiUsagePoint": "ai_usage_point",
    "AiUsagePrincipalType": "ai_usage_principal_type",
    "AiUsagePrincipalTypeLiteral": "ai_usage_principal_type",
    "AiUsageSeries": "ai_usage_series",
    "AiUsageSummaryResponse": "ai_usage_summary_response",
    "AiUsageTimeseriesResponse": "ai_usage_timeseries_response",
    "AiUsageTotals": "ai_usage_totals",
    "AirflowConnectionConditionResponse": "airflow_connection_condition_response",
    "AirflowConnectionResponse": "airflow_connection_response",
    "AirflowConnectionS3Session": "airflow_connection_s3_session",
    "AirflowCrdSpecResponse": "airflow_crd_spec_response",
    "AirflowCrdStatusResponse": "airflow_crd_status_response",
    "AirflowEgressRequest": "airflow_egress_request",
    "AirflowEgressRequestParam": "airflow_egress_request",
    "AirflowInClusterLinkRequest": "airflow_in_cluster_link_request",
    "AirflowInClusterLinkRequestParam": "airflow_in_cluster_link_request",
    "AirflowLinkKind": "airflow_link_kind",
    "AirflowLinkKindLiteral": "airflow_link_kind",
    "AirflowNodeTier": "airflow_node_tier",
    "AirflowNodeTierLiteral": "airflow_node_tier",
    "AirflowPodResponse": "airflow_pod_response",
    "AirflowResponse": "airflow_response",
    "AirflowUiPermissionsResponse": "airflow_ui_permissions_response",
    "AlertEventDto": "alert_event_dto",
    "AlertLevel": "alert_level",
    "AlertLevelLiteral": "alert_level",
    "AlertRuleBody": "alert_rule_body",
    "AlertRuleBodyParam": "alert_rule_body",
    "AlertRuleDto": "alert_rule_dto",
    "AlertablePanelDto": "alertable_panel_dto",
    "AnalyticsSummary": "analytics_summary",
    "AnalyticsTrendPoint": "analytics_trend_point",
    "AnalyticsTrends": "analytics_trends",
    "AntivirusConfig": "antivirus_config",
    "AntivirusConfigParam": "antivirus_config",
    "ApiErrorBody": "api_error_body",
    "ApiKeyResponse": "api_key_response",
    "AppInstanceCustomDomain": "app_instance_custom_domain",
    "AppInstanceCustomDomainParam": "app_instance_custom_domain",
    "AppInstanceResponse": "app_instance_response",
    "AppProtocol": "app_protocol",
    "AppProtocolLiteral": "app_protocol",
    "AppTemplateResponse": "app_template_response",
    "AppUsageRef": "app_usage_ref",
    "AppliedEffect": "applied_effect",
    "AppliedEffectLiteral": "applied_effect",
    "AppliedProposal": "applied_proposal",
    "ApplyApprovalPresetResponse": "apply_approval_preset_response",
    "ApplyManifestsRequest": "apply_manifests_request",
    "ApplyManifestsRequestParam": "apply_manifests_request",
    "ApplyManifestsResponse": "apply_manifests_response",
    "ApplyOntologyProposalRequest": "apply_ontology_proposal_request",
    "ApplyOntologyProposalRequestParam": "apply_ontology_proposal_request",
    "ApprovalCommentView": "approval_comment_view",
    "ApprovalKind": "approval_kind",
    "ApprovalKindLiteral": "approval_kind",
    "ApprovalRule": "approval_rule",
    "ApprovalRuleChangeRequest": "approval_rule_change_request",
    "ApprovalRuleChangeRequestParam": "approval_rule_change_request",
    "ApprovalRuleChangedLog": "approval_rule_changed_log",
    "ApprovalRuleHistoryEntry": "approval_rule_history_entry",
    "ApprovalRuleKey": "approval_rule_key",
    "ApprovalRuleKeyLiteral": "approval_rule_key",
    "ApprovalRulesResponse": "approval_rules_response",
    "ApprovalView": "approval_view",
    "ApproverGroup": "approver_group",
    "ApproverGroupLiteral": "approver_group",
    "ArchiveDownloadResponse": "archive_download_response",
    "ArchiveExportRequest": "archive_export_request",
    "ArchiveExportRequestParam": "archive_export_request",
    "ArchiveFileType": "archive_file_type",
    "ArchiveFileTypeLiteral": "archive_file_type",
    "ArchiveImportRequest": "archive_import_request",
    "ArchiveImportRequestParam": "archive_import_request",
    "ArchiveOperationStatus": "archive_operation_status",
    "ArchiveOperationStatusLiteral": "archive_operation_status",
    "ArchiveOperationType": "archive_operation_type",
    "ArchiveOperationTypeLiteral": "archive_operation_type",
    "ArgocdApplicationDeletedLog": "argocd_application_deleted_log",
    "ArgocdApplicationDetail": "argocd_application_detail",
    "ArgocdApplicationListResponse": "argocd_application_list_response",
    "ArgocdApplicationSummary": "argocd_application_summary",
    "ArgocdAutoSync": "argocd_auto_sync",
    "ArgocdAutoSyncPausedLog": "argocd_auto_sync_paused_log",
    "ArgocdAutoSyncResumedLog": "argocd_auto_sync_resumed_log",
    "ArgocdAutoSyncState": "argocd_auto_sync_state",
    "ArgocdAutoSyncStateLiteral": "argocd_auto_sync_state",
    "ArgocdChangeRevisionRequest": "argocd_change_revision_request",
    "ArgocdChangeRevisionRequestParam": "argocd_change_revision_request",
    "ArgocdConnectionAction": "argocd_connection_action",
    "ArgocdConnectionActionLiteral": "argocd_connection_action",
    "ArgocdConnectionChangedLog": "argocd_connection_changed_log",
    "ArgocdConnectionResponse": "argocd_connection_response",
    "ArgocdConnectionSummary": "argocd_connection_summary",
    "ArgocdConnectionTestResponse": "argocd_connection_test_response",
    "ArgocdCounters": "argocd_counters",
    "ArgocdDeployedContainerApp": "argocd_deployed_container_app",
    "ArgocdErrorCode": "argocd_error_code",
    "ArgocdErrorCodeLiteral": "argocd_error_code",
    "ArgocdFieldChange": "argocd_field_change",
    "ArgocdGeneratorKind": "argocd_generator_kind",
    "ArgocdGeneratorKindLiteral": "argocd_generator_kind",
    "ArgocdHealthStatus": "argocd_health_status",
    "ArgocdHealthStatusLiteral": "argocd_health_status",
    "ArgocdLastSync": "argocd_last_sync",
    "ArgocdLiveDiffResponse": "argocd_live_diff_response",
    "ArgocdNotice": "argocd_notice",
    "ArgocdNoticeAutoSyncReenabledOutsideVariant": "argocd_notice_auto_sync_reenabled_outside_variant",
    "ArgocdNoticePausedOutsideHyperfluidVariant": "argocd_notice_paused_outside_hyperfluid_variant",
    "ArgocdNoticeRevisionRevertedVariant": "argocd_notice_revision_reverted_variant",
    "ArgocdNoticeSyncDeferredVariant": "argocd_notice_sync_deferred_variant",
    "ArgocdOpenRecord": "argocd_open_record",
    "ArgocdOpenRecordKind": "argocd_open_record_kind",
    "ArgocdOpenRecordKindLiteral": "argocd_open_record_kind",
    "ArgocdOperationInfo": "argocd_operation_info",
    "ArgocdOperationPhase": "argocd_operation_phase",
    "ArgocdOperationPhaseLiteral": "argocd_operation_phase",
    "ArgocdOrigin": "argocd_origin",
    "ArgocdOriginAppOfAppsVariant": "argocd_origin_app_of_apps_variant",
    "ArgocdOriginApplicationSetVariant": "argocd_origin_application_set_variant",
    "ArgocdOriginStandaloneVariant": "argocd_origin_standalone_variant",
    "ArgocdPauseInfo": "argocd_pause_info",
    "ArgocdPauseRequest": "argocd_pause_request",
    "ArgocdPauseRequestParam": "argocd_pause_request",
    "ArgocdProjectWarning": "argocd_project_warning",
    "ArgocdProjectWarningClusterResourcesAllowedVariant": "argocd_project_warning_cluster_resources_allowed_variant",
    "ArgocdProjectWarningDestinationOutsideEnvironmentsVariant": "argocd_project_warning_destination_outside_environments_variant",
    "ArgocdProjectWarningProjectUnreadableVariant": "argocd_project_warning_project_unreadable_variant",
    "ArgocdReadOnlyReason": "argocd_read_only_reason",
    "ArgocdReadOnlyReasonLiteral": "argocd_read_only_reason",
    "ArgocdRefreshRequest": "argocd_refresh_request",
    "ArgocdRefreshRequestParam": "argocd_refresh_request",
    "ArgocdResourceDiff": "argocd_resource_diff",
    "ArgocdResumeRequest": "argocd_resume_request",
    "ArgocdResumeRequestParam": "argocd_resume_request",
    "ArgocdRevisionChangedLog": "argocd_revision_changed_log",
    "ArgocdRevisionLockedReason": "argocd_revision_locked_reason",
    "ArgocdRevisionLockedReasonLiteral": "argocd_revision_locked_reason",
    "ArgocdRevisionOptionsResponse": "argocd_revision_options_response",
    "ArgocdRevisionOverride": "argocd_revision_override",
    "ArgocdSourceInfo": "argocd_source_info",
    "ArgocdSourceKind": "argocd_source_kind",
    "ArgocdSourceKindLiteral": "argocd_source_kind",
    "ArgocdSyncRequest": "argocd_sync_request",
    "ArgocdSyncRequestParam": "argocd_sync_request",
    "ArgocdSyncRequestedLog": "argocd_sync_requested_log",
    "ArgocdSyncStatus": "argocd_sync_status",
    "ArgocdSyncStatusLiteral": "argocd_sync_status",
    "ArgocdUnresolvedReason": "argocd_unresolved_reason",
    "ArgocdUnresolvedReasonLiteral": "argocd_unresolved_reason",
    "ArgocdVersionWarning": "argocd_version_warning",
    "ArgocdVersionWarningLiteral": "argocd_version_warning",
    "AskAiAgentRequest": "ask_ai_agent_request",
    "AskAiAgentRequestParam": "ask_ai_agent_request",
    "AskAiAgentResponse": "ask_ai_agent_response",
    "AssistantAnswer": "assistant_answer",
    "AssistantRequest": "assistant_request",
    "AssistantRequestParam": "assistant_request",
    "AtlasArticle": "atlas_article",
    "AtlasArticleSummary": "atlas_article_summary",
    "AtlasAssistantRequest": "atlas_assistant_request",
    "AtlasAssistantRequestParam": "atlas_assistant_request",
    "AtlasAssistantResponse": "atlas_assistant_response",
    "AtlasAssistantSource": "atlas_assistant_source",
    "AtlasAssistantStatus": "atlas_assistant_status",
    "AtlasAssistantStatusLiteral": "atlas_assistant_status",
    "AtlasEntry": "atlas_entry",
    "AtlasEntryKind": "atlas_entry_kind",
    "AtlasEntryKindLiteral": "atlas_entry_kind",
    "AtlasLocalizedText": "atlas_localized_text",
    "AtlasManifest": "atlas_manifest",
    "AtlasPersona": "atlas_persona",
    "AtlasProcedureRevision": "atlas_procedure_revision",
    "AtlasSaveEntry": "atlas_save_entry",
    "AtlasSaveEntryParam": "atlas_save_entry",
    "AtlasSearchRequest": "atlas_search_request",
    "AtlasSearchRequestParam": "atlas_search_request",
    "AtlasSearchResponse": "atlas_search_response",
    "AtlasSearchResult": "atlas_search_result",
    "AtlasStatus": "atlas_status",
    "AtlasStatusLiteral": "atlas_status",
    "AtlasVerification": "atlas_verification",
    "AtlasVisibility": "atlas_visibility",
    "AtlasVisibilityLiteral": "atlas_visibility",
    "AtlasWorkspace": "atlas_workspace",
    "AttachVirtualMachineDiskRequestBody": "attach_virtual_machine_disk_request_body",
    "AttachVirtualMachineDiskRequestBodyParam": "attach_virtual_machine_disk_request_body",
    "AttemptStatus": "attempt_status",
    "AttemptStatusLiteral": "attempt_status",
    "AuditActor": "audit_actor",
    "AuditActorKind": "audit_actor_kind",
    "AuditActorKindLiteral": "audit_actor_kind",
    "AuditEntryKind": "audit_entry_kind",
    "AuditEntryKindLiteral": "audit_entry_kind",
    "AuditLogEvent": "audit_log_event",
    "AuditLogEventAccessRelinquishedVariant": "audit_log_event_access_relinquished_variant",
    "AuditLogEventAccessRequestAppliedVariant": "audit_log_event_access_request_applied_variant",
    "AuditLogEventAccessRequestApplyFailedVariant": "audit_log_event_access_request_apply_failed_variant",
    "AuditLogEventAccessRequestApprovalInvalidatedVariant": "audit_log_event_access_request_approval_invalidated_variant",
    "AuditLogEventAccessRequestApprovedVariant": "audit_log_event_access_request_approved_variant",
    "AuditLogEventAccessRequestCancelledVariant": "audit_log_event_access_request_cancelled_variant",
    "AuditLogEventAccessRequestCreatedVariant": "audit_log_event_access_request_created_variant",
    "AuditLogEventAccessRequestEscalatedVariant": "audit_log_event_access_request_escalated_variant",
    "AuditLogEventAccessRequestExpiredVariant": "audit_log_event_access_request_expired_variant",
    "AuditLogEventAccessRequestNarrowedVariant": "audit_log_event_access_request_narrowed_variant",
    "AuditLogEventAccessRequestPlatformApprovedVariant": "audit_log_event_access_request_platform_approved_variant",
    "AuditLogEventAccessRequestRejectedVariant": "audit_log_event_access_request_rejected_variant",
    "AuditLogEventAccessRequestReplacedVariant": "audit_log_event_access_request_replaced_variant",
    "AuditLogEventAccessRequestRetriedVariant": "audit_log_event_access_request_retried_variant",
    "AuditLogEventAiAgentMatrixReloginRequestedVariant": "audit_log_event_ai_agent_matrix_relogin_requested_variant",
    "AuditLogEventApprovalRuleChangedVariant": "audit_log_event_approval_rule_changed_variant",
    "AuditLogEventArgocdApplicationDeletedVariant": "audit_log_event_argocd_application_deleted_variant",
    "AuditLogEventArgocdAutoSyncPausedVariant": "audit_log_event_argocd_auto_sync_paused_variant",
    "AuditLogEventArgocdAutoSyncResumedVariant": "audit_log_event_argocd_auto_sync_resumed_variant",
    "AuditLogEventArgocdConnectionChangedVariant": "audit_log_event_argocd_connection_changed_variant",
    "AuditLogEventArgocdRevisionChangedVariant": "audit_log_event_argocd_revision_changed_variant",
    "AuditLogEventArgocdSyncRequestedVariant": "audit_log_event_argocd_sync_requested_variant",
    "AuditLogEventAuthzBreakGlassUsedVariant": "audit_log_event_authz_break_glass_used_variant",
    "AuditLogEventAuthzOrganizationPolicyRevokedVariant": "audit_log_event_authz_organization_policy_revoked_variant",
    "AuditLogEventBucketCreatedVariant": "audit_log_event_bucket_created_variant",
    "AuditLogEventBucketLifecycleUpdatedVariant": "audit_log_event_bucket_lifecycle_updated_variant",
    "AuditLogEventBucketObjectLockUpdatedVariant": "audit_log_event_bucket_object_lock_updated_variant",
    "AuditLogEventCodeSessionActionVariant": "audit_log_event_code_session_action_variant",
    "AuditLogEventConsoleAuthzDecisionVariant": "audit_log_event_console_authz_decision_variant",
    "AuditLogEventContainerAppImageSyncedVariant": "audit_log_event_container_app_image_synced_variant",
    "AuditLogEventDataDockOpaEvaluationVariant": "audit_log_event_data_dock_opa_evaluation_variant",
    "AuditLogEventDirectAccessChangeAcknowledgedVariant": "audit_log_event_direct_access_change_acknowledged_variant",
    "AuditLogEventDirectAccessChangeBypassedRuleVariant": "audit_log_event_direct_access_change_bypassed_rule_variant",
    "AuditLogEventDirectAccessChangedVariant": "audit_log_event_direct_access_changed_variant",
    "AuditLogEventEnvironmentClassifiedVariant": "audit_log_event_environment_classified_variant",
    "AuditLogEventHelmConversionBranchPushedVariant": "audit_log_event_helm_conversion_branch_pushed_variant",
    "AuditLogEventHelmConversionDeliveryAttemptedVariant": "audit_log_event_helm_conversion_delivery_attempted_variant",
    "AuditLogEventHelmConversionDeliveryFailedVariant": "audit_log_event_helm_conversion_delivery_failed_variant",
    "AuditLogEventHelmConversionPullRequestOpenedVariant": "audit_log_event_helm_conversion_pull_request_opened_variant",
    "AuditLogEventHelmConversionPullRequestsConsentVariant": "audit_log_event_helm_conversion_pull_requests_consent_variant",
    "AuditLogEventHelmConversionRepositoryDeletedVariant": "audit_log_event_helm_conversion_repository_deleted_variant",
    "AuditLogEventHelmConversionRepositoryRegisteredVariant": "audit_log_event_helm_conversion_repository_registered_variant",
    "AuditLogEventHelmConversionRunCancelledVariant": "audit_log_event_helm_conversion_run_cancelled_variant",
    "AuditLogEventHelmConversionRunStartedVariant": "audit_log_event_helm_conversion_run_started_variant",
    "AuditLogEventHelmConversionSettingsUpdatedVariant": "audit_log_event_helm_conversion_settings_updated_variant",
    "AuditLogEventLogInvestigationVariant": "audit_log_event_log_investigation_variant",
    "AuditLogEventManagedPostgresqlImportCreatedVariant": "audit_log_event_managed_postgresql_import_created_variant",
    "AuditLogEventManifestsAppliedVariant": "audit_log_event_manifests_applied_variant",
    "AuditLogEventMatrixBotReloginRequestedVariant": "audit_log_event_matrix_bot_relogin_requested_variant",
    "AuditLogEventMcpToolCallVariant": "audit_log_event_mcp_tool_call_variant",
    "AuditLogEventNetworkEdgeCutVariant": "audit_log_event_network_edge_cut_variant",
    "AuditLogEventNetworkEdgeRestoredVariant": "audit_log_event_network_edge_restored_variant",
    "AuditLogEventObjectStorageOwnerKeyRevealedVariant": "audit_log_event_object_storage_owner_key_revealed_variant",
    "AuditLogEventObjectStorageReplicatedVariant": "audit_log_event_object_storage_replicated_variant",
    "AuditLogEventObjectStorageUsageCollectedVariant": "audit_log_event_object_storage_usage_collected_variant",
    "AuditLogEventPlatformAdminActionVariant": "audit_log_event_platform_admin_action_variant",
    "AuditLogEventPlatformUplinkEventVariant": "audit_log_event_platform_uplink_event_variant",
    "AuditLogEventPortForwardVariant": "audit_log_event_port_forward_variant",
    "AuditLogEventQuotaTemporaryRaiseRevertedVariant": "audit_log_event_quota_temporary_raise_reverted_variant",
    "AuditLogEventRedTeamFindingHandedOffVariant": "audit_log_event_red_team_finding_handed_off_variant",
    "AuditLogEventRedTeamFindingTriagedVariant": "audit_log_event_red_team_finding_triaged_variant",
    "AuditLogEventRedTeamFindingsExportedVariant": "audit_log_event_red_team_findings_exported_variant",
    "AuditLogEventRedTeamRepositoryRegisteredVariant": "audit_log_event_red_team_repository_registered_variant",
    "AuditLogEventRedTeamRunCancelledVariant": "audit_log_event_red_team_run_cancelled_variant",
    "AuditLogEventRedTeamRunRequestedVariant": "audit_log_event_red_team_run_requested_variant",
    "AuditLogEventRedTeamScheduleDisabledVariant": "audit_log_event_red_team_schedule_disabled_variant",
    "AuditLogEventRedTeamSettingsChangedVariant": "audit_log_event_red_team_settings_changed_variant",
    "AuditLogEventRuntimeSecurityAlertVariant": "audit_log_event_runtime_security_alert_variant",
    "AuditLogEventS3GatewayAccessSummaryVariant": "audit_log_event_s3_gateway_access_summary_variant",
    "AuditLogEventS3GatewayDecisionVariant": "audit_log_event_s3_gateway_decision_variant",
    "AuditLogEventS3GatewayDelegatedVariant": "audit_log_event_s3_gateway_delegated_variant",
    "AuditLogEventS3GatewayGateDeniedVariant": "audit_log_event_s3_gateway_gate_denied_variant",
    "AuditLogEventS3GatewaySessionIssuedVariant": "audit_log_event_s3_gateway_session_issued_variant",
    "AuditLogEventScmCredentialChangedVariant": "audit_log_event_scm_credential_changed_variant",
    "AuditLogEventSecurityDecisionVariant": "audit_log_event_security_decision_variant",
    "AuditLogEventServiceAccountCredentialsIssuedVariant": "audit_log_event_service_account_credentials_issued_variant",
    "AuditLogEventServiceAccountSponsorChangedVariant": "audit_log_event_service_account_sponsor_changed_variant",
    "AuditLogEventServiceAccountSponsorLostVariant": "audit_log_event_service_account_sponsor_lost_variant",
    "AuditLogEventServiceLinkCreatedVariant": "audit_log_event_service_link_created_variant",
    "AuditLogEventServiceLinkDeletedVariant": "audit_log_event_service_link_deleted_variant",
    "AuditLogEventSftpAccountCreatedVariant": "audit_log_event_sftp_account_created_variant",
    "AuditLogEventSftpAccountDeletedVariant": "audit_log_event_sftp_account_deleted_variant",
    "AuditLogEventSftpAccountUpdatedVariant": "audit_log_event_sftp_account_updated_variant",
    "AuditLogEventSftpExposureChangedVariant": "audit_log_event_sftp_exposure_changed_variant",
    "AuditLogEventSftpKeyAddedVariant": "audit_log_event_sftp_key_added_variant",
    "AuditLogEventSftpKeyRevokedVariant": "audit_log_event_sftp_key_revoked_variant",
    "AuditLogEventSftpSessionVariant": "audit_log_event_sftp_session_variant",
    "AuditLogEventSponsoredAccessRemovedVariant": "audit_log_event_sponsored_access_removed_variant",
    "AuditLogEventTemporaryGrantExpiredVariant": "audit_log_event_temporary_grant_expired_variant",
    "AuditLogEventTrinoQueryCompletedVariant": "audit_log_event_trino_query_completed_variant",
    "AuditLogEventType": "audit_log_event_type",
    "AuditLogEventTypeLiteral": "audit_log_event_type",
    "AuditLogEventVirtualDesktopSessionVariant": "audit_log_event_virtual_desktop_session_variant",
    "AuditLogEventVirtualMachineChangeVariant": "audit_log_event_virtual_machine_change_variant",
    "AuditLogEventVirtualMachineConsoleSessionVariant": "audit_log_event_virtual_machine_console_session_variant",
    "AuditLogEventVolumeBackupActionVariant": "audit_log_event_volume_backup_action_variant",
    "AuditLogEventVolumeBackupWorkspaceAccessedVariant": "audit_log_event_volume_backup_workspace_accessed_variant",
    "AuditLogEventVolumeLifecycleVariant": "audit_log_event_volume_lifecycle_variant",
    "AuditLogEventWorkstationAgentRequestVariant": "audit_log_event_workstation_agent_request_variant",
    "AuditLogEventWorkstationFileAccessVariant": "audit_log_event_workstation_file_access_variant",
    "AuditLogEventWorkstationPreviewSessionVariant": "audit_log_event_workstation_preview_session_variant",
    "AuditLogEventWorkstationTerminalCommandVariant": "audit_log_event_workstation_terminal_command_variant",
    "AuditLogFreshness": "audit_log_freshness",
    "AuditLogPageAuditEntryDataItem": "audit_log_page_audit_entry_data_item",
    "AuditLogPageListAuditLogItemDataItem": "audit_log_page_list_audit_log_item_data_item",
    "AuditLogPageAuditEntry": "audit_log_page_audit_entry",
    "AuditLogPageListAuditLogItem": "audit_log_page_list_audit_log_item",
    "AuditLogProtocol": "audit_log_protocol",
    "AuditLogProtocolLiteral": "audit_log_protocol",
    "AuthorizePreviewResponse": "authorize_preview_response",
    "AuthzBreakGlassUsedLog": "authz_break_glass_used_log",
    "AuthzOrganizationPolicyRevokedLog": "authz_organization_policy_revoked_log",
    "AutoSuspendInput": "auto_suspend_input",
    "AutoSuspendInputParam": "auto_suspend_input",
    "AutoscalingSpec": "autoscaling_spec",
    "AutoscalingSpecParam": "autoscaling_spec",
    "Availability": "availability",
    "AvailabilityState": "availability_state",
    "AvailabilityStateLiteral": "availability_state",
    "AvailableImage": "available_image",
    "BackendDriver": "backend_driver",
    "BackendDriverLiteral": "backend_driver",
    "BackupOrigin": "backup_origin",
    "BackupOriginLiteral": "backup_origin",
    "BackupPlacement": "backup_placement",
    "BackupPlacementLiteral": "backup_placement",
    "BackupPolicy": "backup_policy",
    "BackupPolicyLiteral": "backup_policy",
    "BackupTargetCrdSpecResponse": "backup_target_crd_spec_response",
    "BackupTargetInstance": "backup_target_instance",
    "BackupTargetInstanceLiteral": "backup_target_instance",
    "BackupTargetResponse": "backup_target_response",
    "BackupTargetSourceRequest": "backup_target_source_request",
    "BackupTargetSourceRequestParam": "backup_target_source_request",
    "BackupTargetSourceRequestExternalVariant": "backup_target_source_request_external_variant",
    "BackupTargetSourceRequestExternalVariantParam": "backup_target_source_request_external_variant",
    "BackupTargetSourceRequestInternalVariant": "backup_target_source_request_internal_variant",
    "BackupTargetSourceRequestInternalVariantParam": "backup_target_source_request_internal_variant",
    "BackupTargetVolumePointsResponse": "backup_target_volume_points_response",
    "BifrostEventDto": "bifrost_event_dto",
    "BifrostEventStatus": "bifrost_event_status",
    "BifrostEventStatusLiteral": "bifrost_event_status",
    "BifrostEventsResponse": "bifrost_events_response",
    "BifrostFeatureStatusResponse": "bifrost_feature_status_response",
    "BifrostInfoResponse": "bifrost_info_response",
    "BifrostOverviewResponse": "bifrost_overview_response",
    "BifrostProtocol": "bifrost_protocol",
    "BifrostProtocolLiteral": "bifrost_protocol",
    "BifrostTimeseriesPointDto": "bifrost_timeseries_point_dto",
    "BifrostTimeseriesResponse": "bifrost_timeseries_response",
    "BifrostTopResponse": "bifrost_top_response",
    "BifrostTopRowDto": "bifrost_top_row_dto",
    "BranchList": "branch_list",
    "BucketArchiveOperation": "bucket_archive_operation",
    "BucketCreatedLog": "bucket_created_log",
    "BucketCredentials": "bucket_credentials",
    "BucketField": "bucket_field",
    "BucketFieldLiteral": "bucket_field",
    "BucketLifecycleResponse": "bucket_lifecycle_response",
    "BucketLifecycleUpdatedLog": "bucket_lifecycle_updated_log",
    "BucketObject": "bucket_object",
    "BucketObjectListing": "bucket_object_listing",
    "BucketObjectLockResponse": "bucket_object_lock_response",
    "BucketObjectLockStatus": "bucket_object_lock_status",
    "BucketObjectLockStatusLiteral": "bucket_object_lock_status",
    "BucketObjectLockUpdatedLog": "bucket_object_lock_updated_log",
    "BucketObjectVersion": "bucket_object_version",
    "BucketObjectVersionListing": "bucket_object_version_listing",
    "BucketOptionUnavailable": "bucket_option_unavailable",
    "BucketOptionUnavailableLiteral": "bucket_option_unavailable",
    "BucketRefSpecResponse": "bucket_ref_spec_response",
    "BucketTagInput": "bucket_tag_input",
    "BucketTagInputParam": "bucket_tag_input",
    "BucketTagsView": "bucket_tags_view",
    "BucketVersioningRequestStatus": "bucket_versioning_request_status",
    "BucketVersioningRequestStatusLiteral": "bucket_versioning_request_status",
    "BucketVersioningResponse": "bucket_versioning_response",
    "BucketVersioningSetting": "bucket_versioning_setting",
    "BucketVersioningSettingLiteral": "bucket_versioning_setting",
    "BucketVersioningStatus": "bucket_versioning_status",
    "BucketVersioningStatusLiteral": "bucket_versioning_status",
    "BudgetAuthor": "budget_author",
    "BudgetAuthorLiteral": "budget_author",
    "BudgetWindow": "budget_window",
    "BudgetWindowLiteral": "budget_window",
    "BudgetsOverview": "budgets_overview",
    "CanonicalRefs": "canonical_refs",
    "CapacityUsageItemResponse": "capacity_usage_item_response",
    "CatalogExposureResponse": "catalog_exposure_response",
    "CatalogExposureTableEntry": "catalog_exposure_table_entry",
    "CatalogFailureKind": "catalog_failure_kind",
    "CatalogFailureKindLiteral": "catalog_failure_kind",
    "CatalogIntrospectionFailure": "catalog_introspection_failure",
    "CatalogItem": "catalog_item",
    "CatalogModel": "catalog_model",
    "CatalogRepositoryResponse": "catalog_repository_response",
    "CatalogResponse": "catalog_response",
    "CatalogueMode": "catalogue_mode",
    "CatalogueModeLiteral": "catalogue_mode",
    "CephZoneResponse": "ceph_zone_response",
    "ChangelogEntryResponse": "changelog_entry_response",
    "ChannelBody": "channel_body",
    "ChannelBodyParam": "channel_body",
    "ChannelKind": "channel_kind",
    "ChannelKindLiteral": "channel_kind",
    "ChannelTestDto": "channel_test_dto",
    "ChartEncodings": "chart_encodings",
    "ChartEncodingsParam": "chart_encodings",
    "ChartOptions": "chart_options",
    "ChartOptionsParam": "chart_options",
    "ChartType": "chart_type",
    "ChartTypeLiteral": "chart_type",
    "CheckImageSourceResponse": "check_image_source_response",
    "CheckMethod": "check_method",
    "CheckMethodLiteral": "check_method",
    "CheckNameAvailabilityResponseData": "check_name_availability_response_data",
    "CheckOrganizationNameAvailabilityResponseData": "check_organization_name_availability_response_data",
    "CheckoutRequest": "checkout_request",
    "CheckoutRequestParam": "checkout_request",
    "ClassSource": "class_source",
    "ClassSourceLiteral": "class_source",
    "ClassificationConfig": "classification_config",
    "ClassificationConfigParam": "classification_config",
    "ClassificationStatsResponse": "classification_stats_response",
    "CliVersionResponse": "cli_version_response",
    "CloneIcebergTableRequestBody": "clone_iceberg_table_request_body",
    "CloneIcebergTableRequestBodyParam": "clone_iceberg_table_request_body",
    "CodeAbortResponse": "code_abort_response",
    "CodeAlwaysAllowedDto": "code_always_allowed_dto",
    "CodeAlwaysAllowedDtoLiteral": "code_always_allowed_dto",
    "CodeBlockedDestination": "code_blocked_destination",
    "CodeChange": "code_change",
    "CodeChangedFile": "code_changed_file",
    "CodeChanges": "code_changes",
    "CodeCommandKind": "code_command_kind",
    "CodeCommandKindLiteral": "code_command_kind",
    "CodeContextUsage": "code_context_usage",
    "CodeEditQueuedMessageRequest": "code_edit_queued_message_request",
    "CodeEditQueuedMessageRequestParam": "code_edit_queued_message_request",
    "CodeFileContent": "code_file_content",
    "CodeFileEntry": "code_file_entry",
    "CodeHandoffInput": "code_handoff_input",
    "CodeHandoffInputParam": "code_handoff_input",
    "CodeMessage": "code_message",
    "CodeMessageAuthor": "code_message_author",
    "CodeNetworkAccessDto": "code_network_access_dto",
    "CodeNetworkAccessDtoLiteral": "code_network_access_dto",
    "CodeNetworkDto": "code_network_dto",
    "CodeNetworkDtoParam": "code_network_dto",
    "CodeOwnerDto": "code_owner_dto",
    "CodePermissionModeDto": "code_permission_mode_dto",
    "CodePermissionModeDtoLiteral": "code_permission_mode_dto",
    "CodePrincipalKindDto": "code_principal_kind_dto",
    "CodePrincipalKindDtoLiteral": "code_principal_kind_dto",
    "CodeProfileResponse": "code_profile_response",
    "CodeProfileSharingDto": "code_profile_sharing_dto",
    "CodeProfileSharingDtoLiteral": "code_profile_sharing_dto",
    "CodePullRequestRequest": "code_pull_request_request",
    "CodePullRequestRequestParam": "code_pull_request_request",
    "CodePullRequestResponse": "code_pull_request_response",
    "CodeQueueWait": "code_queue_wait",
    "CodeQueueWaitLiteral": "code_queue_wait",
    "CodeQueuedAttachment": "code_queued_attachment",
    "CodeQueuedMessage": "code_queued_message",
    "CodeRepositoryDto": "code_repository_dto",
    "CodeRepositoryInput": "code_repository_input",
    "CodeRepositoryInputParam": "code_repository_input",
    "CodeRepositoryProviderDto": "code_repository_provider_dto",
    "CodeRepositoryProviderDtoLiteral": "code_repository_provider_dto",
    "CodeSandboxSizeDto": "code_sandbox_size_dto",
    "CodeSandboxSizeDtoLiteral": "code_sandbox_size_dto",
    "CodeSecretRefDto": "code_secret_ref_dto",
    "CodeSecretRefDtoParam": "code_secret_ref_dto",
    "CodeSecretScopeDto": "code_secret_scope_dto",
    "CodeSecretScopeDtoLiteral": "code_secret_scope_dto",
    "CodeSecretVariableDto": "code_secret_variable_dto",
    "CodeSecretVariableDtoParam": "code_secret_variable_dto",
    "CodeSendMessageRequest": "code_send_message_request",
    "CodeSendMessageRequestParam": "code_send_message_request",
    "CodeSendMessageResponse": "code_send_message_response",
    "CodeSessionAccessDto": "code_session_access_dto",
    "CodeSessionActionLog": "code_session_action_log",
    "CodeSessionActivityDto": "code_session_activity_dto",
    "CodeSessionActivityDtoLiteral": "code_session_activity_dto",
    "CodeSessionConditionDto": "code_session_condition_dto",
    "CodeSessionNetwork": "code_session_network",
    "CodeSessionPhaseDto": "code_session_phase_dto",
    "CodeSessionPhaseDtoLiteral": "code_session_phase_dto",
    "CodeSessionPurposeDto": "code_session_purpose_dto",
    "CodeSessionPurposeDtoLiteral": "code_session_purpose_dto",
    "CodeSessionResources": "code_session_resources",
    "CodeSessionResponse": "code_session_response",
    "CodeSessionScope": "code_session_scope",
    "CodeSessionScopeLiteral": "code_session_scope",
    "CodeSessionSummary": "code_session_summary",
    "CodeSetupDto": "code_setup_dto",
    "CodeSetupStateDto": "code_setup_state_dto",
    "CodeSetupStateDtoLiteral": "code_setup_state_dto",
    "CodeSlashCommand": "code_slash_command",
    "CodeTitleSourceDto": "code_title_source_dto",
    "CodeTitleSourceDtoLiteral": "code_title_source_dto",
    "CodeUnregisteredDto": "code_unregistered_dto",
    "CodeUnregisteredState": "code_unregistered_state",
    "CodeUnregisteredStateLiteral": "code_unregistered_state",
    "CodeVariableDto": "code_variable_dto",
    "CodeVariableDtoParam": "code_variable_dto",
    "CodeVisibilityDto": "code_visibility_dto",
    "CodeVisibilityDtoLiteral": "code_visibility_dto",
    "CollectorState": "collector_state",
    "CollectorStateLiteral": "collector_state",
    "CollectorStatus": "collector_status",
    "CommitRequest": "commit_request",
    "CommitRequestParam": "commit_request",
    "CommitResponse": "commit_response",
    "Comparator": "comparator",
    "ComparatorLiteral": "comparator",
    "CompleteManagedPostgresqlImportUploadRequestBody": "complete_managed_postgresql_import_upload_request_body",
    "CompleteManagedPostgresqlImportUploadRequestBodyParam": "complete_managed_postgresql_import_upload_request_body",
    "CompleteMultipartUploadRequest": "complete_multipart_upload_request",
    "CompleteMultipartUploadRequestParam": "complete_multipart_upload_request",
    "CompletedPartInfo": "completed_part_info",
    "CompletedPartInfoParam": "completed_part_info",
    "ComputeDockCrdPartition": "compute_dock_crd_partition",
    "ComputeDockCrdSpecResponse": "compute_dock_crd_spec_response",
    "ComputeDockPartitionStatus": "compute_dock_partition_status",
    "ComputeDockResponse": "compute_dock_response",
    "ComputeEngineInput": "compute_engine_input",
    "ComputeEngineInputLiteral": "compute_engine_input",
    "Condition": "condition",
    "ConditionParam": "condition",
    "ConditionKind": "condition_kind",
    "ConditionKindLiteral": "condition_kind",
    "ConditionPrincipalAttributeEqualsVariant": "condition_principal_attribute_equals_variant",
    "ConditionPrincipalAttributeEqualsVariantParam": "condition_principal_attribute_equals_variant",
    "ConditionRequestAttributeEqualsVariant": "condition_request_attribute_equals_variant",
    "ConditionRequestAttributeEqualsVariantParam": "condition_request_attribute_equals_variant",
    "ConditionView": "condition_view",
    "Confidence": "confidence",
    "ConfidenceLiteral": "confidence",
    "ConfidenceAssessment": "confidence_assessment",
    "ConfigAppliedState": "config_applied_state",
    "ConfigAppliedStateLiteral": "config_applied_state",
    "ConfigAppliedView": "config_applied_view",
    "ConfigurationModel": "configuration_model",
    "ConfigurationModelLiteral": "configuration_model",
    "ConnectorDescriptorResponse": "connector_descriptor_response",
    "ConsoleAuthzDecisionLog": "console_authz_decision_log",
    "ConsoleConfigFeatureFlag": "console_config_feature_flag",
    "ConsoleConfigFeatureFlagLiteral": "console_config_feature_flag",
    "ConsoleSessionPhase": "console_session_phase",
    "ConsoleSessionPhaseLiteral": "console_session_phase",
    "ContainerAppArgocdResponse": "container_app_argocd_response",
    "ContainerAppArgocdState": "container_app_argocd_state",
    "ContainerAppArgocdStateLiteral": "container_app_argocd_state",
    "ContainerAppCrdSpecResponse": "container_app_crd_spec_response",
    "ContainerAppImageSyncedLog": "container_app_image_synced_log",
    "ContainerAppMetrics": "container_app_metrics",
    "ContainerAppMetricsParam": "container_app_metrics",
    "ContainerAppPlatformUrlResponse": "container_app_platform_url_response",
    "ContainerAppPodInfo": "container_app_pod_info",
    "ContainerAppPortInput": "container_app_port_input",
    "ContainerAppPortInputParam": "container_app_port_input",
    "ContainerAppPortResponse": "container_app_port_response",
    "ContainerAppResponse": "container_app_response",
    "ContainerAppUsageDto": "container_app_usage_dto",
    "ContainerAppVolumeUsageDto": "container_app_volume_usage_dto",
    "ContainerAppVolumesResponse": "container_app_volumes_response",
    "ContainerAppsUsageResponse": "container_apps_usage_response",
    "ContainerRow": "container_row",
    "ContextProviderResponse": "context_provider_response",
    "ContextualRestrictionResponse": "contextual_restriction_response",
    "CopilotGenerateRequest": "copilot_generate_request",
    "CopilotGenerateRequestParam": "copilot_generate_request",
    "CopilotGenerateResponse": "copilot_generate_response",
    "CopilotRepairContext": "copilot_repair_context",
    "CopilotRepairContextParam": "copilot_repair_context",
    "CopilotTurn": "copilot_turn",
    "CopilotTurnParam": "copilot_turn",
    "CopilotWidgetProposal": "copilot_widget_proposal",
    "CopyDestinationConfig": "copy_destination_config",
    "CopyDestinationConfigParam": "copy_destination_config",
    "CopyDestinationConfigDataContainerVariant": "copy_destination_config_data_container_variant",
    "CopyDestinationConfigDataContainerVariantParam": "copy_destination_config_data_container_variant",
    "CopyDestinationConfigExternalS3Variant": "copy_destination_config_external_s3_variant",
    "CopyDestinationConfigExternalS3VariantParam": "copy_destination_config_external_s3_variant",
    "CopyDestinationConfigHarborBucketVariant": "copy_destination_config_harbor_bucket_variant",
    "CopyDestinationConfigHarborBucketVariantParam": "copy_destination_config_harbor_bucket_variant",
    "CopyS3SourceConfig": "copy_s3_source_config",
    "CopyS3SourceConfigParam": "copy_s3_source_config",
    "CopyS3SourceConfigDataContainerVariant": "copy_s3_source_config_data_container_variant",
    "CopyS3SourceConfigDataContainerVariantParam": "copy_s3_source_config_data_container_variant",
    "CopyS3SourceConfigExternalS3Variant": "copy_s3_source_config_external_s3_variant",
    "CopyS3SourceConfigExternalS3VariantParam": "copy_s3_source_config_external_s3_variant",
    "CopyS3SourceConfigHarborBucketVariant": "copy_s3_source_config_harbor_bucket_variant",
    "CopyS3SourceConfigHarborBucketVariantParam": "copy_s3_source_config_harbor_bucket_variant",
    "CopySourceConfig": "copy_source_config",
    "CopySourceConfigParam": "copy_source_config",
    "CountRefRequest": "count_ref_request",
    "CountRefRequestParam": "count_ref_request",
    "CountSecretsResponse": "count_secrets_response",
    "CoverageAttempt": "coverage_attempt",
    "CoverageStatus": "coverage_status",
    "CoverageStatusLiteral": "coverage_status",
    "CoverageUnit": "coverage_unit",
    "CrdOwner": "crd_owner",
    "CrdOwnerGitopsVariant": "crd_owner_gitops_variant",
    "CrdOwnerPipelineVariant": "crd_owner_pipeline_variant",
    "CrdOwnerUiVariant": "crd_owner_ui_variant",
    "CrdOwnerUnknownVariant": "crd_owner_unknown_variant",
    "CrdStatusSnapshot": "crd_status_snapshot",
    "CreateAccessRequestBody": "create_access_request_body",
    "CreateAccessRequestBodyParam": "create_access_request_body",
    "CreateActionTypeRequest": "create_action_type_request",
    "CreateActionTypeRequestParam": "create_action_type_request",
    "CreateAiAgentRequest": "create_ai_agent_request",
    "CreateAiAgentRequestParam": "create_ai_agent_request",
    "CreateAirflowConnectionRequest": "create_airflow_connection_request",
    "CreateAirflowConnectionRequestParam": "create_airflow_connection_request",
    "CreateAirflowCrdRequestBody": "create_airflow_crd_request_body",
    "CreateAirflowCrdRequestBodyParam": "create_airflow_crd_request_body",
    "CreateApiKeyRequest": "create_api_key_request",
    "CreateApiKeyRequestParam": "create_api_key_request",
    "CreateApiKeyResponse": "create_api_key_response",
    "CreateAppInstanceCrdRequestBody": "create_app_instance_crd_request_body",
    "CreateAppInstanceCrdRequestBodyParam": "create_app_instance_crd_request_body",
    "CreateBackupTargetCrdRequestBody": "create_backup_target_crd_request_body",
    "CreateBackupTargetCrdRequestBodyParam": "create_backup_target_crd_request_body",
    "CreateCodeSessionRequest": "create_code_session_request",
    "CreateCodeSessionRequestParam": "create_code_session_request",
    "CreateComputeDockCrdRequestBody": "create_compute_dock_crd_request_body",
    "CreateComputeDockCrdRequestBodyParam": "create_compute_dock_crd_request_body",
    "CreateConnectorIngestRequest": "create_connector_ingest_request",
    "CreateConnectorIngestRequestParam": "create_connector_ingest_request",
    "CreateContainerAppCrdRequestBody": "create_container_app_crd_request_body",
    "CreateContainerAppCrdRequestBodyParam": "create_container_app_crd_request_body",
    "CreateContextEnricherPipelineRequest": "create_context_enricher_pipeline_request",
    "CreateContextProviderBody": "create_context_provider_body",
    "CreateContextProviderBodyParam": "create_context_provider_body",
    "CreateContextualRestrictionBody": "create_contextual_restriction_body",
    "CreateContextualRestrictionBodyParam": "create_contextual_restriction_body",
    "CreateCopyPipelineRequest": "create_copy_pipeline_request",
    "CreateDashboardRequest": "create_dashboard_request",
    "CreateDashboardRequestParam": "create_dashboard_request",
    "CreateDataDockCatalogRequest": "create_data_dock_catalog_request",
    "CreateDataDockCatalogRequestParam": "create_data_dock_catalog_request",
    "CreateDataDockCatalogResponse": "create_data_dock_catalog_response",
    "CreateDataDockRequestBody": "create_data_dock_request_body",
    "CreateDataDockRequestBodyParam": "create_data_dock_request_body",
    "CreateDecisionScanPipelineRequest": "create_decision_scan_pipeline_request",
    "CreateDevWorkstationRequest": "create_dev_workstation_request",
    "CreateDevWorkstationRequestParam": "create_dev_workstation_request",
    "CreateDomainVerificationRequestBody": "create_domain_verification_request_body",
    "CreateDomainVerificationRequestBodyParam": "create_domain_verification_request_body",
    "CreateFakerSchemaRequest": "create_faker_schema_request",
    "CreateFakerSchemaRequestParam": "create_faker_schema_request",
    "CreateFakerTableRequest": "create_faker_table_request",
    "CreateFakerTableRequestParam": "create_faker_table_request",
    "CreateFakerTableStructuredRequest": "create_faker_table_structured_request",
    "CreateFakerTableStructuredRequestParam": "create_faker_table_structured_request",
    "CreateFileRouterPipelineRequest": "create_file_router_pipeline_request",
    "CreateFileSorterRequest": "create_file_sorter_request",
    "CreateFolderRequest": "create_folder_request",
    "CreateFolderRequestParam": "create_folder_request",
    "CreateForgejoRunnerRequest": "create_forgejo_runner_request",
    "CreateForgejoRunnerRequestParam": "create_forgejo_runner_request",
    "CreateGDrivePipelineRequest": "create_g_drive_pipeline_request",
    "CreateGithubConnectionRequest": "create_github_connection_request",
    "CreateGithubConnectionRequestParam": "create_github_connection_request",
    "CreateGithubRunnerRequest": "create_github_runner_request",
    "CreateGithubRunnerRequestParam": "create_github_runner_request",
    "CreateGrantRequestBody": "create_grant_request_body",
    "CreateGrantRequestBodyParam": "create_grant_request_body",
    "CreateGroupRequestBody": "create_group_request_body",
    "CreateGroupRequestBodyParam": "create_group_request_body",
    "CreateHfBucketRequest": "create_hf_bucket_request",
    "CreateHfBucketRequestParam": "create_hf_bucket_request",
    "CreateHarborCrdRequestBody": "create_harbor_crd_request_body",
    "CreateHarborCrdRequestBodyParam": "create_harbor_crd_request_body",
    "CreateHfKeyValueCacheCrdRequestBody": "create_hf_key_value_cache_crd_request_body",
    "CreateHfKeyValueCacheCrdRequestBodyParam": "create_hf_key_value_cache_crd_request_body",
    "CreateHfRabbitMqCrdRequestBody": "create_hf_rabbit_mq_crd_request_body",
    "CreateHfRabbitMqCrdRequestBodyParam": "create_hf_rabbit_mq_crd_request_body",
    "CreateIcebergDataContainerRequestBody": "create_iceberg_data_container_request_body",
    "CreateIcebergDataContainerRequestBodyParam": "create_iceberg_data_container_request_body",
    "CreateIcebergTableMetadataRequest": "create_iceberg_table_metadata_request",
    "CreateIcebergTableMetadataRequestParam": "create_iceberg_table_metadata_request",
    "CreateIdentityProviderRequest": "create_identity_provider_request",
    "CreateIdentityProviderRequestParam": "create_identity_provider_request",
    "CreateInboundEmailPipelineRequest": "create_inbound_email_pipeline_request",
    "CreateInvitationRequest": "create_invitation_request",
    "CreateInvitationRequestParam": "create_invitation_request",
    "CreateKafkaHfServiceRequest": "create_kafka_hf_service_request",
    "CreateKafkaHfServiceRequestParam": "create_kafka_hf_service_request",
    "CreateKafkaHfTopicRequest": "create_kafka_hf_topic_request",
    "CreateKafkaHfTopicRequestParam": "create_kafka_hf_topic_request",
    "CreateLinkTypeRequest": "create_link_type_request",
    "CreateLinkTypeRequestParam": "create_link_type_request",
    "CreateLogInvestigationRequest": "create_log_investigation_request",
    "CreateLogInvestigationRequestParam": "create_log_investigation_request",
    "CreateManagedPostgresqlBackupCrdRequestBody": "create_managed_postgresql_backup_crd_request_body",
    "CreateManagedPostgresqlBackupCrdRequestBodyParam": "create_managed_postgresql_backup_crd_request_body",
    "CreateManagedPostgresqlCrdRequestBody": "create_managed_postgresql_crd_request_body",
    "CreateManagedPostgresqlCrdRequestBodyParam": "create_managed_postgresql_crd_request_body",
    "CreateManagedPostgresqlImportCrdRequestBody": "create_managed_postgresql_import_crd_request_body",
    "CreateManagedPostgresqlImportCrdRequestBodyParam": "create_managed_postgresql_import_crd_request_body",
    "CreateManagedPostgresqlUserCrdRequestBody": "create_managed_postgresql_user_crd_request_body",
    "CreateManagedPostgresqlUserCrdRequestBodyParam": "create_managed_postgresql_user_crd_request_body",
    "CreateMedallionSchemaRequest": "create_medallion_schema_request",
    "CreateMedallionSchemaRequestParam": "create_medallion_schema_request",
    "CreateModelServingRequest": "create_model_serving_request",
    "CreateModelServingRequestParam": "create_model_serving_request",
    "CreateNextflowCrdRequestBody": "create_nextflow_crd_request_body",
    "CreateNextflowCrdRequestBodyParam": "create_nextflow_crd_request_body",
    "CreateObjectTypeRequest": "create_object_type_request",
    "CreateObjectTypeRequestParam": "create_object_type_request",
    "CreateOpenDataPipelineRequest": "create_open_data_pipeline_request",
    "CreateOrUpdateEgressAllowlistRequest": "create_or_update_egress_allowlist_request",
    "CreateOrUpdateEgressAllowlistRequestParam": "create_or_update_egress_allowlist_request",
    "CreateOrganizationPolicyRequestBody": "create_organization_policy_request_body",
    "CreateOrganizationPolicyRequestBodyParam": "create_organization_policy_request_body",
    "CreateOrganizationRequestBody": "create_organization_request_body",
    "CreateOrganizationRequestBodyParam": "create_organization_request_body",
    "CreatePageSplitterPipelineRequest": "create_page_splitter_pipeline_request",
    "CreatePipelineRequestV2": "create_pipeline_request_v2",
    "CreatePipelineRequestV2Param": "create_pipeline_request_v2",
    "CreatePipelineRequestV2ContextEnricherVariant": "create_pipeline_request_v2_context_enricher_variant",
    "CreatePipelineRequestV2ContextEnricherVariantParam": "create_pipeline_request_v2_context_enricher_variant",
    "CreatePipelineRequestV2CopyVariant": "create_pipeline_request_v2_copy_variant",
    "CreatePipelineRequestV2CopyVariantParam": "create_pipeline_request_v2_copy_variant",
    "CreatePipelineRequestV2DecisionScanVariant": "create_pipeline_request_v2_decision_scan_variant",
    "CreatePipelineRequestV2DecisionScanVariantParam": "create_pipeline_request_v2_decision_scan_variant",
    "CreatePipelineRequestV2FileRouterVariant": "create_pipeline_request_v2_file_router_variant",
    "CreatePipelineRequestV2FileRouterVariantParam": "create_pipeline_request_v2_file_router_variant",
    "CreatePipelineRequestV2FileSorterVariant": "create_pipeline_request_v2_file_sorter_variant",
    "CreatePipelineRequestV2FileSorterVariantParam": "create_pipeline_request_v2_file_sorter_variant",
    "CreatePipelineRequestV2gDriveVariant": "create_pipeline_request_v2g_drive_variant",
    "CreatePipelineRequestV2gDriveVariantParam": "create_pipeline_request_v2g_drive_variant",
    "CreatePipelineRequestV2InboundEmailVariant": "create_pipeline_request_v2_inbound_email_variant",
    "CreatePipelineRequestV2InboundEmailVariantParam": "create_pipeline_request_v2_inbound_email_variant",
    "CreatePipelineRequestV2OpenDataVariant": "create_pipeline_request_v2_open_data_variant",
    "CreatePipelineRequestV2OpenDataVariantParam": "create_pipeline_request_v2_open_data_variant",
    "CreatePipelineRequestV2PageSplitterVariant": "create_pipeline_request_v2_page_splitter_variant",
    "CreatePipelineRequestV2PageSplitterVariantParam": "create_pipeline_request_v2_page_splitter_variant",
    "CreatePipelineRequestV2s3CopyVariant": "create_pipeline_request_v2s3_copy_variant",
    "CreatePipelineRequestV2s3CopyVariantParam": "create_pipeline_request_v2s3_copy_variant",
    "CreatePipelineRequestV2SharePointVariant": "create_pipeline_request_v2_share_point_variant",
    "CreatePipelineRequestV2SharePointVariantParam": "create_pipeline_request_v2_share_point_variant",
    "CreatePipelineRequestV2TrinoVariant": "create_pipeline_request_v2_trino_variant",
    "CreatePipelineRequestV2TrinoVariantParam": "create_pipeline_request_v2_trino_variant",
    "CreatePostgresqlDataContainerRequestBody": "create_postgresql_data_container_request_body",
    "CreatePostgresqlDataContainerRequestBodyParam": "create_postgresql_data_container_request_body",
    "CreatePropertyDefinitionRequest": "create_property_definition_request",
    "CreatePropertyDefinitionRequestParam": "create_property_definition_request",
    "CreateRedTeamScheduleRequest": "create_red_team_schedule_request",
    "CreateRedTeamScheduleRequestParam": "create_red_team_schedule_request",
    "CreateRefRequest": "create_ref_request",
    "CreateRefRequestParam": "create_ref_request",
    "CreateRegistryProjectRequestBody": "create_registry_project_request_body",
    "CreateRegistryProjectRequestBodyParam": "create_registry_project_request_body",
    "CreateRegistryProxyRequestBody": "create_registry_proxy_request_body",
    "CreateRegistryProxyRequestBodyParam": "create_registry_proxy_request_body",
    "CreateRoleRequestBody": "create_role_request_body",
    "CreateRoleRequestBodyParam": "create_role_request_body",
    "CreateS3CopyPipelineRequest": "create_s3_copy_pipeline_request",
    "CreateSavedQueryRequest": "create_saved_query_request",
    "CreateSavedQueryRequestParam": "create_saved_query_request",
    "CreateSecretRequestBody": "create_secret_request_body",
    "CreateSecretRequestBodyParam": "create_secret_request_body",
    "CreateServiceAccountCrdRequestBody": "create_service_account_crd_request_body",
    "CreateServiceAccountCrdRequestBodyParam": "create_service_account_crd_request_body",
    "CreateServiceLinkRequestBody": "create_service_link_request_body",
    "CreateServiceLinkRequestBodyParam": "create_service_link_request_body",
    "CreateSessionRequest": "create_session_request",
    "CreateSessionRequestParam": "create_session_request",
    "CreateSessionResponse": "create_session_response",
    "CreateSftpAccountRequest": "create_sftp_account_request",
    "CreateSftpAccountRequestParam": "create_sftp_account_request",
    "CreateSharePointPipelineRequest": "create_share_point_pipeline_request",
    "CreateSignupRequestBody": "create_signup_request_body",
    "CreateSignupRequestBodyParam": "create_signup_request_body",
    "CreateSignupRequestResponse": "create_signup_request_response",
    "CreateSkillRegistryRequest": "create_skill_registry_request",
    "CreateSkillRegistryRequestParam": "create_skill_registry_request",
    "CreateSkillRequest": "create_skill_request",
    "CreateSkillRequestParam": "create_skill_request",
    "CreateSupportMessageRequest": "create_support_message_request",
    "CreateSupportMessageRequestParam": "create_support_message_request",
    "CreateSupportTicketRequest": "create_support_ticket_request",
    "CreateSupportTicketRequestParam": "create_support_ticket_request",
    "CreateTableClassificationBody": "create_table_classification_body",
    "CreateTableClassificationBodyParam": "create_table_classification_body",
    "CreateTrinoPipelineRequest": "create_trino_pipeline_request",
    "CreateUser": "create_user",
    "CreateUserParam": "create_user",
    "CreateVirtualMachineCrdRequestBody": "create_virtual_machine_crd_request_body",
    "CreateVirtualMachineCrdRequestBodyParam": "create_virtual_machine_crd_request_body",
    "CreateVirtualMachineDesktopBody": "create_virtual_machine_desktop_body",
    "CreateVirtualMachineDesktopBodyParam": "create_virtual_machine_desktop_body",
    "CreateVirtualMachineUserCrdRequestBody": "create_virtual_machine_user_crd_request_body",
    "CreateVirtualMachineUserCrdRequestBodyParam": "create_virtual_machine_user_crd_request_body",
    "CreateVolumeBackupRequest": "create_volume_backup_request",
    "CreateVolumeBackupRequestParam": "create_volume_backup_request",
    "CreateVolumeCrdRequestBody": "create_volume_crd_request_body",
    "CreateVolumeCrdRequestBodyParam": "create_volume_crd_request_body",
    "CreateVolumeRestoreRequest": "create_volume_restore_request",
    "CreateVolumeRestoreRequestParam": "create_volume_restore_request",
    "CreateWorkstationTemplateRequest": "create_workstation_template_request",
    "CreateWorkstationTemplateRequestParam": "create_workstation_template_request",
    "CredentialLocation": "credential_location",
    "CredentialLocationLiteral": "credential_location",
    "CreditBalance": "credit_balance",
    "CreditBudgetsResponse": "credit_budgets_response",
    "CreditLedgerLine": "credit_ledger_line",
    "CreditLedgerResponse": "credit_ledger_response",
    "CreditSpendByModel": "credit_spend_by_model",
    "CreditSpendByModelResponse": "credit_spend_by_model_response",
    "CustomDomainAvailabilityResponse": "custom_domain_availability_response",
    "CustomDomainDnsRecord": "custom_domain_dns_record",
    "CustomDomainHolder": "custom_domain_holder",
    "CustomDomainInput": "custom_domain_input",
    "CustomDomainInputParam": "custom_domain_input",
    "CustomDomainResponse": "custom_domain_response",
    "CustomDomainTargetResponse": "custom_domain_target_response",
    "CustomDomainTlsModeInput": "custom_domain_tls_mode_input",
    "CustomDomainTlsModeInputLiteral": "custom_domain_tls_mode_input",
    "CustomFlavorBoundsDto": "custom_flavor_bounds_dto",
    "CustomLimitField": "custom_limit_field",
    "CustomLimitFieldLiteral": "custom_limit_field",
    "CustomMetricNamesResponse": "custom_metric_names_response",
    "CustomMetricSeriesDto": "custom_metric_series_dto",
    "CustomMetricsQueryRequest": "custom_metrics_query_request",
    "CustomMetricsQueryRequestParam": "custom_metrics_query_request",
    "CustomMetricsQueryResponse": "custom_metrics_query_response",
    "CustomResourceInput": "custom_resource_input",
    "CustomResourceInputParam": "custom_resource_input",
    "CutOwner": "cut_owner",
    "CutOwnerLiteral": "cut_owner",
    "CveAction": "cve_action",
    "CveActionLiteral": "cve_action",
    "CveEnforcement": "cve_enforcement",
    "CvePlatformPolicy": "cve_platform_policy",
    "CvePolicyPreset": "cve_policy_preset",
    "CvePolicyPresetLiteral": "cve_policy_preset",
    "CveRule": "cve_rule",
    "CveRuleInput": "cve_rule_input",
    "CveRuleInputParam": "cve_rule_input",
    "Dashboard": "dashboard",
    "DashboardStatus": "dashboard_status",
    "DashboardStatusLiteral": "dashboard_status",
    "DashboardSummary": "dashboard_summary",
    "DashboardVariable": "dashboard_variable",
    "DashboardVariableParam": "dashboard_variable",
    "DashboardVersionSummary": "dashboard_version_summary",
    "DashboardWidget": "dashboard_widget",
    "DashboardWidgetParam": "dashboard_widget",
    "DataAccessBaseline": "data_access_baseline",
    "DataAccessBaselineLiteral": "data_access_baseline",
    "DataContainerOverview": "data_container_overview",
    "DataDock": "data_dock",
    "DataDockCatalogInfo": "data_dock_catalog_info",
    "DataDockCatalogKind": "data_dock_catalog_kind",
    "DataDockCatalogKindLiteral": "data_dock_catalog_kind",
    "DataDockExternalResponseData": "data_dock_external_response_data",
    "DataDockInternetExposureResponse": "data_dock_internet_exposure_response",
    "DataDockKind": "data_dock_kind",
    "DataDockKindExternalResponse": "data_dock_kind_external_response",
    "DataDockKindExternalResponseTrinoInternalVariant": "data_dock_kind_external_response_trino_internal_variant",
    "DataDockKindRequest": "data_dock_kind_request",
    "DataDockKindRequestParam": "data_dock_kind_request",
    "DataDockKindRequestTrinoInternalVariant": "data_dock_kind_request_trino_internal_variant",
    "DataDockKindRequestTrinoInternalVariantParam": "data_dock_kind_request_trino_internal_variant",
    "DataDockKindTrinoInternalVariant": "data_dock_kind_trino_internal_variant",
    "DataDockResourceGroupsResponse": "data_dock_resource_groups_response",
    "DataDockSearchRequest": "data_dock_search_request",
    "DataDockSearchRequestParam": "data_dock_search_request",
    "DataDockSearchResponse": "data_dock_search_response",
    "DataDockSearchResultItem": "data_dock_search_result_item",
    "DataDockSecuritySettingsResponse": "data_dock_security_settings_response",
    "DataDockStatus": "data_dock_status",
    "DataDockStatusLiteral": "data_dock_status",
    "DataDockType": "data_dock_type",
    "DataDockTypeLiteral": "data_dock_type",
    "DataVerb": "data_verb",
    "DataVerbLiteral": "data_verb",
    "DataVerbDecision": "data_verb_decision",
    "DecideAccessRequestBody": "decide_access_request_body",
    "DecideAccessRequestBodyParam": "decide_access_request_body",
    "DecideSensitivity": "decide_sensitivity",
    "DecideSensitivityParam": "decide_sensitivity",
    "DecideStepConfig": "decide_step_config",
    "DecideStepConfigParam": "decide_step_config",
    "DecisionRunner": "decision_runner",
    "DecisionRunnerLiteral": "decision_runner",
    "DecisionServingConfig": "decision_serving_config",
    "DecisionServingConfigParam": "decision_serving_config",
    "DecisionSurface": "decision_surface",
    "DecisionSurfaceLiteral": "decision_surface",
    "DeclaredBy": "declared_by",
    "DeclaredExtension": "declared_extension",
    "DeclaredKind": "declared_kind",
    "DeclaredKindLiteral": "declared_kind",
    "DeclaredLink": "declared_link",
    "DeclaredNetwork": "declared_network",
    "DedupingStrategy": "deduping_strategy",
    "DedupingStrategyParam": "deduping_strategy",
    "DefaultRetentionInput": "default_retention_input",
    "DefaultRetentionInputParam": "default_retention_input",
    "DeleteDirectoryResponse": "delete_directory_response",
    "DeletePrefixResult": "delete_prefix_result",
    "DeletePreviewDownstream": "delete_preview_downstream",
    "DeletePreviewResponse": "delete_preview_response",
    "DeleteWarning": "delete_warning",
    "DestinationConfig": "destination_config",
    "DestinationConfigParam": "destination_config",
    "DetachImageSourceRequest": "detach_image_source_request",
    "DetachImageSourceRequestParam": "detach_image_source_request",
    "DevWorkstationAuditStatus": "dev_workstation_audit_status",
    "DevWorkstationEgressFlowsResponse": "dev_workstation_egress_flows_response",
    "DevWorkstationEgressResponse": "dev_workstation_egress_response",
    "DevWorkstationMetrics": "dev_workstation_metrics",
    "DevWorkstationNetworkResponse": "dev_workstation_network_response",
    "DevWorkstationResponse": "dev_workstation_response",
    "DevWorkstationSetupReportResponse": "dev_workstation_setup_report_response",
    "DevWorkstationStatusResponse": "dev_workstation_status_response",
    "DevWorkstationTranscriptEntry": "dev_workstation_transcript_entry",
    "DigestSignature": "digest_signature",
    "DigestSignaturesRequest": "digest_signatures_request",
    "DigestSignaturesRequestParam": "digest_signatures_request",
    "DigestSignaturesResponse": "digest_signatures_response",
    "DirectAccessChangeAcknowledgedLog": "direct_access_change_acknowledged_log",
    "DirectAccessChangeBypassedRuleLog": "direct_access_change_bypassed_rule_log",
    "DirectAccessChangePage": "direct_access_change_page",
    "DirectAccessChangeResponse": "direct_access_change_response",
    "DirectAccessChangedLog": "direct_access_changed_log",
    "DirectChangeText": "direct_change_text",
    "DiscardRequest": "discard_request",
    "DiscardRequestParam": "discard_request",
    "DiskApplyMode": "disk_apply_mode",
    "DiskApplyModeLiteral": "disk_apply_mode",
    "DocumentKind": "document_kind",
    "DocumentKindLiteral": "document_kind",
    "DomainVerificationResponse": "domain_verification_response",
    "DomainVerificationStateDto": "domain_verification_state_dto",
    "DomainVerificationStateDtoLiteral": "domain_verification_state_dto",
    "DowngradeOffer": "downgrade_offer",
    "DownloadServiceAccountResponse": "download_service_account_response",
    "DropReasonCount": "drop_reason_count",
    "DuplicateDashboardRequest": "duplicate_dashboard_request",
    "DuplicateDashboardRequestParam": "duplicate_dashboard_request",
    "DynamicLabel": "dynamic_label",
    "DynamicLabelPlaceholder": "dynamic_label_placeholder",
    "DynamicLabelPlaceholderParam": "dynamic_label_placeholder",
    "EarlierRecoveryWindow": "earlier_recovery_window",
    "EdgeActionBody": "edge_action_body",
    "EdgeActionBodyParam": "edge_action_body",
    "EdgeActionResponse": "edge_action_response",
    "EdgeClass": "edge_class",
    "EdgeClassLiteral": "edge_class",
    "EdgeCut": "edge_cut",
    "EdgeLink": "edge_link",
    "EdgeTrafficResponse": "edge_traffic_response",
    "Effect": "effect",
    "EffectLiteral": "effect",
    "EffectiveDataAccessResponse": "effective_data_access_response",
    "EffectiveSecuritySettingsResponse": "effective_security_settings_response",
    "EffectiveVolumeBackend": "effective_volume_backend",
    "EgressAllowlistResponse": "egress_allowlist_response",
    "EgressDestinationKindDto": "egress_destination_kind_dto",
    "EgressDestinationKindDtoLiteral": "egress_destination_kind_dto",
    "EgressFlowSummaryDto": "egress_flow_summary_dto",
    "EgressVerdictDto": "egress_verdict_dto",
    "EgressVerdictDtoLiteral": "egress_verdict_dto",
    "EligibilityBasis": "eligibility_basis",
    "EligibilitySource": "eligibility_source",
    "EligibilityVia": "eligibility_via",
    "EligibilityViaLiteral": "eligibility_via",
    "EmailAuthPolicy": "email_auth_policy",
    "EmailAuthPolicyLiteral": "email_auth_policy",
    "EnableSqlEngineRequest": "enable_sql_engine_request",
    "EnableSqlEngineRequestParam": "enable_sql_engine_request",
    "EnableSqlEngineResponse": "enable_sql_engine_response",
    "EncryptionAtRest": "encryption_at_rest",
    "EncryptionAtRestLiteral": "encryption_at_rest",
    "EndingAccessRef": "ending_access_ref",
    "EnforcementStatus": "enforcement_status",
    "EnforcementStatusLiteral": "enforcement_status",
    "Engine": "engine",
    "EngineLiteral": "engine",
    "EnvVarInput": "env_var_input",
    "EnvVarInputParam": "env_var_input",
    "EnvVarSpecResponse": "env_var_spec_response",
    "EnvironmentClassification": "environment_classification",
    "EnvironmentClassificationLiteral": "environment_classification",
    "EnvironmentClassifiedLog": "environment_classified_log",
    "EnvironmentDirectoryEntry": "environment_directory_entry",
    "EnvironmentGovernance": "environment_governance",
    "EnvironmentGovernanceParam": "environment_governance",
    "EnvironmentLabel": "environment_label",
    "EnvironmentLabelLiteral": "environment_label",
    "EnvironmentMapNode": "environment_map_node",
    "EnvironmentMapResponse": "environment_map_response",
    "EnvironmentRef": "environment_ref",
    "Evidence": "evidence",
    "EvidenceItem": "evidence_item",
    "EvidenceLink": "evidence_link",
    "EvidenceLinkKind": "evidence_link_kind",
    "EvidenceLinkKindLiteral": "evidence_link_kind",
    "ExcludedBlock": "excluded_block",
    "ExecuteActionRequest": "execute_action_request",
    "ExecuteActionRequestParam": "execute_action_request",
    "ExecuteRequest": "execute_request",
    "ExecuteRequestParam": "execute_request",
    "Execution": "execution",
    "ExplainAccessBody": "explain_access_body",
    "ExplainAccessBodyParam": "explain_access_body",
    "ExplainReason": "explain_reason",
    "ExplainReasonLiteral": "explain_reason",
    "ExposedTableRef": "exposed_table_ref",
    "ExposedTableRefParam": "exposed_table_ref",
    "ExposureMode": "exposure_mode",
    "ExposureModeLiteral": "exposure_mode",
    "ExtensionCatalogItem": "extension_catalog_item",
    "ExtensionChain": "extension_chain",
    "ExtensionEnsure": "extension_ensure",
    "ExtensionEnsureLiteral": "extension_ensure",
    "ExtensionPhase": "extension_phase",
    "ExtensionPhaseLiteral": "extension_phase",
    "ExtensionRequestItem": "extension_request_item",
    "ExtensionRequestItemParam": "extension_request_item",
    "ExtensionStatus": "extension_status",
    "ExternalS3Bucket": "external_s3_bucket",
    "ExternalS3BucketParam": "external_s3_bucket",
    "FakerFieldType": "faker_field_type",
    "FakerSchemaOverview": "faker_schema_overview",
    "FakerTableFieldOptions": "faker_table_field_options",
    "FakerTableFieldOptionsParam": "faker_table_field_options",
    "FakerTableFields": "faker_table_fields",
    "FakerTableFieldsParam": "faker_table_fields",
    "FakerTableOverview": "faker_table_overview",
    "FakerTableTemplate": "faker_table_template",
    "FeatureRequest": "feature_request",
    "FeatureRequestParam": "feature_request",
    "FileContent": "file_content",
    "FileImportResult": "file_import_result",
    "FileMountInput": "file_mount_input",
    "FileMountInputParam": "file_mount_input",
    "FileMountResponse": "file_mount_response",
    "FileMountSourceInput": "file_mount_source_input",
    "FileMountSourceInputParam": "file_mount_source_input",
    "FileMountSourceInputInlineVariant": "file_mount_source_input_inline_variant",
    "FileMountSourceInputInlineVariantParam": "file_mount_source_input_inline_variant",
    "FileMountSourceInputSecretManagerVariant": "file_mount_source_input_secret_manager_variant",
    "FileMountSourceInputSecretManagerVariantParam": "file_mount_source_input_secret_manager_variant",
    "FileMountSourceResponse": "file_mount_source_response",
    "FileMountSourceResponseInlineVariant": "file_mount_source_response_inline_variant",
    "FileMountSourceResponseSecretManagerVariant": "file_mount_source_response_secret_manager_variant",
    "FilePreview": "file_preview",
    "FileSorterDestinationConfig": "file_sorter_destination_config",
    "FileSorterDestinationConfigParam": "file_sorter_destination_config",
    "FileSorterRoutingConfig": "file_sorter_routing_config",
    "FileSorterRoutingConfigParam": "file_sorter_routing_config",
    "FileSorterSourceConfig": "file_sorter_source_config",
    "FileSorterSourceConfigParam": "file_sorter_source_config",
    "FileSorterSourceConfigDataContainerVariant": "file_sorter_source_config_data_container_variant",
    "FileSorterSourceConfigDataContainerVariantParam": "file_sorter_source_config_data_container_variant",
    "FileSorterSourceConfigExternalS3Variant": "file_sorter_source_config_external_s3_variant",
    "FileSorterSourceConfigExternalS3VariantParam": "file_sorter_source_config_external_s3_variant",
    "FileSorterSourceConfigHarborBucketVariant": "file_sorter_source_config_harbor_bucket_variant",
    "FileSorterSourceConfigHarborBucketVariantParam": "file_sorter_source_config_harbor_bucket_variant",
    "Finding": "finding",
    "FindingFilter": "finding_filter",
    "FindingFilterParam": "finding_filter",
    "FixTarget": "fix_target",
    "FixTargetLiteral": "fix_target",
    "FixableCounts": "fixable_counts",
    "FlowDirection": "flow_direction",
    "FlowDirectionLiteral": "flow_direction",
    "FlowVerdict": "flow_verdict",
    "FlowVerdictLiteral": "flow_verdict",
    "FollowUpLogInvestigationRequest": "follow_up_log_investigation_request",
    "FollowUpLogInvestigationRequestParam": "follow_up_log_investigation_request",
    "ForgeAlignmentResponse": "forge_alignment_response",
    "ForgejoRepoEntry": "forgejo_repo_entry",
    "ForgejoRunnerResponse": "forgejo_runner_response",
    "ForgejoRunnerStatusResponse": "forgejo_runner_status_response",
    "ForkCodeSessionRequest": "fork_code_session_request",
    "ForkCodeSessionRequestParam": "fork_code_session_request",
    "GDriveExtractionConfig": "g_drive_extraction_config",
    "GDriveExtractionConfigParam": "g_drive_extraction_config",
    "GDriveExtractionType": "g_drive_extraction_type",
    "GDriveExtractionTypeLiteral": "g_drive_extraction_type",
    "GDriveSourceConfig": "g_drive_source_config",
    "GDriveSourceConfigParam": "g_drive_source_config",
    "GcStatusResponse": "gc_status_response",
    "GenerateOntologyRequest": "generate_ontology_request",
    "GenerateOntologyRequestParam": "generate_ontology_request",
    "GetConsoleConfigResponse": "get_console_config_response",
    "GetFakerFieldTypesResponse": "get_faker_field_types_response",
    "GetFakerSchemaResponse": "get_faker_schema_response",
    "GetFakerTableResponse": "get_faker_table_response",
    "GetFakerTablesResponse": "get_faker_tables_response",
    "GetRunResponse": "get_run_response",
    "GitDiff": "git_diff",
    "GitFileStatus": "git_file_status",
    "GitImageSource": "git_image_source",
    "GitImageSourceParam": "git_image_source",
    "GitProvider": "git_provider",
    "GitProviderLiteral": "git_provider",
    "GitRef": "git_ref",
    "GitRefParam": "git_ref",
    "GitRefBranchVariant": "git_ref_branch_variant",
    "GitRefBranchVariantParam": "git_ref_branch_variant",
    "GitRefTagVariant": "git_ref_tag_variant",
    "GitRefTagVariantParam": "git_ref_tag_variant",
    "GitRepoStatus": "git_repo_status",
    "GithubConnectionCredentialDto": "github_connection_credential_dto",
    "GithubConnectionCredentialDtoParam": "github_connection_credential_dto",
    "GithubConnectionCredentialDtoGithubAppVariant": "github_connection_credential_dto_github_app_variant",
    "GithubConnectionCredentialDtoGithubAppVariantParam": "github_connection_credential_dto_github_app_variant",
    "GithubConnectionCredentialDtoPatVariant": "github_connection_credential_dto_pat_variant",
    "GithubConnectionCredentialDtoPatVariantParam": "github_connection_credential_dto_pat_variant",
    "GithubConnectionResponse": "github_connection_response",
    "GithubConnectionTarget": "github_connection_target",
    "GithubConnectionTargetKind": "github_connection_target_kind",
    "GithubConnectionTargetKindLiteral": "github_connection_target_kind",
    "GithubRunnerEgressModeDto": "github_runner_egress_mode_dto",
    "GithubRunnerEgressModeDtoLiteral": "github_runner_egress_mode_dto",
    "GithubRunnerPoolEgressFlowsResponse": "github_runner_pool_egress_flows_response",
    "GithubRunnerResponse": "github_runner_response",
    "GithubRunnerScope": "github_runner_scope",
    "GithubRunnerScopeParam": "github_runner_scope",
    "GithubRunnerScopeOrgVariant": "github_runner_scope_org_variant",
    "GithubRunnerScopeOrgVariantParam": "github_runner_scope_org_variant",
    "GithubRunnerScopeRepoVariant": "github_runner_scope_repo_variant",
    "GithubRunnerScopeRepoVariantParam": "github_runner_scope_repo_variant",
    "GithubRunnerStatusResponse": "github_runner_status_response",
    "GpuAvailabilityResponse": "gpu_availability_response",
    "GpuConsumerView": "gpu_consumer_view",
    "GpuFleetSummary": "gpu_fleet_summary",
    "GpuNodeView": "gpu_node_view",
    "GpuResourcesResponse": "gpu_resources_response",
    "Grant": "grant",
    "Group": "group",
    "GroupMember": "group_member",
    "GroupRef": "group_ref",
    "HfBucketDetail": "hf_bucket_detail",
    "HfBucketView": "hf_bucket_view",
    "Harbor": "harbor",
    "HarborBudgetCell": "harbor_budget_cell",
    "HarborBudgetResponse": "harbor_budget_response",
    "HarborBudgetView": "harbor_budget_view",
    "HarborBudgetsResponse": "harbor_budgets_response",
    "HarborNetworkIsolationResponse": "harbor_network_isolation_response",
    "HarborPosture": "harbor_posture",
    "HarborRef": "harbor_ref",
    "HarborStorageBindingView": "harbor_storage_binding_view",
    "HarborStorageBudget": "harbor_storage_budget",
    "HarborStorageBudgetParam": "harbor_storage_budget",
    "HealthThresholds": "health_thresholds",
    "HelmConversionBranchPushedLog": "helm_conversion_branch_pushed_log",
    "HelmConversionDeliveryAttemptedLog": "helm_conversion_delivery_attempted_log",
    "HelmConversionDeliveryFailedLog": "helm_conversion_delivery_failed_log",
    "HelmConversionDeliveryOutcome": "helm_conversion_delivery_outcome",
    "HelmConversionDeliveryOutcomeLiteral": "helm_conversion_delivery_outcome",
    "HelmConversionDeliveryResponse": "helm_conversion_delivery_response",
    "HelmConversionEngine": "helm_conversion_engine",
    "HelmConversionEngineLiteral": "helm_conversion_engine",
    "HelmConversionInferenceKeyKind": "helm_conversion_inference_key_kind",
    "HelmConversionInferenceKeyKindLiteral": "helm_conversion_inference_key_kind",
    "HelmConversionLedgerEntry": "helm_conversion_ledger_entry",
    "HelmConversionLedgerResponse": "helm_conversion_ledger_response",
    "HelmConversionLedgerSecret": "helm_conversion_ledger_secret",
    "HelmConversionMaskedValue": "helm_conversion_masked_value",
    "HelmConversionObjectRef": "helm_conversion_object_ref",
    "HelmConversionPullRequestOpenedLog": "helm_conversion_pull_request_opened_log",
    "HelmConversionPullRequestsConsentLog": "helm_conversion_pull_requests_consent_log",
    "HelmConversionPullRequestsRequest": "helm_conversion_pull_requests_request",
    "HelmConversionPullRequestsRequestParam": "helm_conversion_pull_requests_request",
    "HelmConversionRenderResponse": "helm_conversion_render_response",
    "HelmConversionRepositoryDeletedLog": "helm_conversion_repository_deleted_log",
    "HelmConversionRepositoryRegisteredLog": "helm_conversion_repository_registered_log",
    "HelmConversionRepositoryResponse": "helm_conversion_repository_response",
    "HelmConversionRunCancelledLog": "helm_conversion_run_cancelled_log",
    "HelmConversionRunFailureReason": "helm_conversion_run_failure_reason",
    "HelmConversionRunFailureReasonLiteral": "helm_conversion_run_failure_reason",
    "HelmConversionRunFileResponse": "helm_conversion_run_file_response",
    "HelmConversionRunResponse": "helm_conversion_run_response",
    "HelmConversionRunStartedLog": "helm_conversion_run_started_log",
    "HelmConversionRunState": "helm_conversion_run_state",
    "HelmConversionRunStateLiteral": "helm_conversion_run_state",
    "HelmConversionSettingsResponse": "helm_conversion_settings_response",
    "HelmConversionSettingsUpdatedLog": "helm_conversion_settings_updated_log",
    "HelmConversionUsageResponse": "helm_conversion_usage_response",
    "HelmConversionValidationError": "helm_conversion_validation_error",
    "HelmConversionValidationErrors": "helm_conversion_validation_errors",
    "HfCollumn": "hf_collumn",
    "HfDataType": "hf_data_type",
    "HfDataTypeLiteral": "hf_data_type",
    "HfKeyValueCacheCrdSpecResponse": "hf_key_value_cache_crd_spec_response",
    "HfKeyValueCacheResponse": "hf_key_value_cache_response",
    "HfRabbitMqCrdSpecResponse": "hf_rabbit_mq_crd_spec_response",
    "HfRabbitMqResponse": "hf_rabbit_mq_response",
    "HfTable": "hf_table",
    "HfVolumeAttachmentState": "hf_volume_attachment_state",
    "HfVolumeAttachmentStateLiteral": "hf_volume_attachment_state",
    "HfVolumePhase": "hf_volume_phase",
    "HfVolumePhaseLiteral": "hf_volume_phase",
    "HistogramBucketDto": "histogram_bucket_dto",
    "HoldersSummary": "holders_summary",
    "IcebergColumnDefinition": "iceberg_column_definition",
    "IcebergColumnDefinitionParam": "iceberg_column_definition",
    "IcebergConnectorDataContainer": "iceberg_connector_data_container",
    "IcebergHealthReport": "iceberg_health_report",
    "IcebergHealthScan": "iceberg_health_scan",
    "IcebergHealthSummary": "iceberg_health_summary",
    "IcebergOptimizeConfig": "iceberg_optimize_config",
    "IcebergOptimizeRun": "iceberg_optimize_run",
    "IcebergOptimizeRunsPage": "iceberg_optimize_runs_page",
    "IcebergOptimizeSummary": "iceberg_optimize_summary",
    "IcebergSchemaMetadata": "iceberg_schema_metadata",
    "IcebergTableHealth": "iceberg_table_health",
    "IcebergTableMetadata": "iceberg_table_metadata",
    "IcebergTableResponseData": "iceberg_table_response_data",
    "IdentityProvider": "identity_provider",
    "IdentityProviderKind": "identity_provider_kind",
    "IdentityProviderKindLiteral": "identity_provider_kind",
    "IdentityProviderList": "identity_provider_list",
    "ImagePosture": "image_posture",
    "ImageRef": "image_ref",
    "ImageScan": "image_scan",
    "ImageScanDetail": "image_scan_detail",
    "ImageSource": "image_source",
    "ImageSourceParam": "image_source",
    "ImageSourceError": "image_source_error",
    "ImageSourceStatus": "image_source_status",
    "ImageSourceSyncsPage": "image_source_syncs_page",
    "ImapTransportConfig": "imap_transport_config",
    "ImpactKey": "impact_key",
    "ImpactScope": "impact_scope",
    "ImportApiExtraFilter": "import_api_extra_filter",
    "ImportApiExtraFilterParam": "import_api_extra_filter",
    "ImportColumnType": "import_column_type",
    "ImportColumnTypeLiteral": "import_column_type",
    "ImportFileFormat": "import_file_format",
    "ImportFileFormatLiteral": "import_file_format",
    "ImportSamlMetadataRequest": "import_saml_metadata_request",
    "ImportSamlMetadataRequestParam": "import_saml_metadata_request",
    "ImportedColumn": "imported_column",
    "InboundEmailDestinationConfig": "inbound_email_destination_config",
    "InboundEmailDestinationConfigParam": "inbound_email_destination_config",
    "InboundEmailDestinationConfigDataContainerVariant": "inbound_email_destination_config_data_container_variant",
    "InboundEmailDestinationConfigDataContainerVariantParam": "inbound_email_destination_config_data_container_variant",
    "InboundEmailDestinationConfigExternalS3Variant": "inbound_email_destination_config_external_s3_variant",
    "InboundEmailDestinationConfigExternalS3VariantParam": "inbound_email_destination_config_external_s3_variant",
    "InboundEmailDestinationConfigHarborBucketVariant": "inbound_email_destination_config_harbor_bucket_variant",
    "InboundEmailDestinationConfigHarborBucketVariantParam": "inbound_email_destination_config_harbor_bucket_variant",
    "InboundEmailExtractionConfig": "inbound_email_extraction_config",
    "InboundEmailExtractionConfigParam": "inbound_email_extraction_config",
    "InboundEmailSecurityConfig": "inbound_email_security_config",
    "InboundEmailSecurityConfigParam": "inbound_email_security_config",
    "InboundEmailSourceConfig": "inbound_email_source_config",
    "InboundEmailSourceConfigParam": "inbound_email_source_config",
    "InboundEmailSourceConfigImapVariant": "inbound_email_source_config_imap_variant",
    "InboundEmailSourceConfigImapVariantParam": "inbound_email_source_config_imap_variant",
    "InitContainerInput": "init_container_input",
    "InitContainerInputParam": "init_container_input",
    "InitContainerResponse": "init_container_response",
    "InstallMedia": "install_media",
    "InstallMediaLiteral": "install_media",
    "InstancePage": "instance_page",
    "InstanceUsageDto": "instance_usage_dto",
    "InternetExposureState": "internet_exposure_state",
    "InternetExposureStateLiteral": "internet_exposure_state",
    "InvalidatedApprovalView": "invalidated_approval_view",
    "InvalidationReason": "invalidation_reason",
    "InvalidationReasonLiteral": "invalidation_reason",
    "InventoryCounts": "inventory_counts",
    "InventoryFilter": "inventory_filter",
    "InventoryFilterLiteral": "inventory_filter",
    "InvestigationConfidence": "investigation_confidence",
    "InvestigationConfidenceLiteral": "investigation_confidence",
    "InvestigationResourceKind": "investigation_resource_kind",
    "InvestigationResourceKindLiteral": "investigation_resource_kind",
    "InvestigationSubject": "investigation_subject",
    "InvestigationSubjectParam": "investigation_subject",
    "InvestigationSubjectContainerAppVariant": "investigation_subject_container_app_variant",
    "InvestigationSubjectContainerAppVariantParam": "investigation_subject_container_app_variant",
    "InvestigationSubjectManagedPostgresqlVariant": "investigation_subject_managed_postgresql_variant",
    "InvestigationSubjectManagedPostgresqlVariantParam": "investigation_subject_managed_postgresql_variant",
    "InvestigationSubjectOrganizationVariant": "investigation_subject_organization_variant",
    "InvestigationSubjectOrganizationVariantParam": "investigation_subject_organization_variant",
    "InvestigationSubjectView": "investigation_subject_view",
    "InvitationDelivery": "invitation_delivery",
    "InvitationDeliveryLiteral": "invitation_delivery",
    "InvitationEmailStatus": "invitation_email_status",
    "InvitationEmailStatusLiteral": "invitation_email_status",
    "InvitationIdentityProvider": "invitation_identity_provider",
    "InvitationKind": "invitation_kind",
    "InvitationKindLiteral": "invitation_kind",
    "InvitationLink": "invitation_link",
    "InvitationPreview": "invitation_preview",
    "IssueS3KeyRequest": "issue_s3_key_request",
    "IssueS3KeyRequestParam": "issue_s3_key_request",
    "IssueScopedS3KeyRequest": "issue_scoped_s3_key_request",
    "IssueScopedS3KeyRequestParam": "issue_scoped_s3_key_request",
    "IssuedInvitation": "issued_invitation",
    "IssuedS3Key": "issued_s3_key",
    "IssuedScopedS3Key": "issued_scoped_s3_key",
    "KafkaConsumerGroup": "kafka_consumer_group",
    "KafkaHfServiceResponse": "kafka_hf_service_response",
    "KafkaHfTopicResponse": "kafka_hf_topic_response",
    "KafkaMetadata": "kafka_metadata",
    "KafkaTopicInfo": "kafka_topic_info",
    "KpiThreshold": "kpi_threshold",
    "KpiThresholdParam": "kpi_threshold",
    "Label": "label",
    "LabelTypeDynamicVariant": "label_type_dynamic_variant",
    "LabelTypeDynamicVariantParam": "label_type_dynamic_variant",
    "LabelTypeStaticVariant": "label_type_static_variant",
    "LabelTypeStaticVariantParam": "label_type_static_variant",
    "LaunchNextflowRunRequestBody": "launch_nextflow_run_request_body",
    "LaunchNextflowRunRequestBodyParam": "launch_nextflow_run_request_body",
    "LifecycleExpirationInput": "lifecycle_expiration_input",
    "LifecycleExpirationInputParam": "lifecycle_expiration_input",
    "LifecycleFilterInput": "lifecycle_filter_input",
    "LifecycleFilterInputParam": "lifecycle_filter_input",
    "LifecycleRuleAudit": "lifecycle_rule_audit",
    "LifecycleRuleInput": "lifecycle_rule_input",
    "LifecycleRuleInputParam": "lifecycle_rule_input",
    "LifecycleRuleStatusInput": "lifecycle_rule_status_input",
    "LifecycleRuleStatusInputLiteral": "lifecycle_rule_status_input",
    "LifecycleTransitionInput": "lifecycle_transition_input",
    "LifecycleTransitionInputParam": "lifecycle_transition_input",
    "LiftAgentVerdictBody": "lift_agent_verdict_body",
    "LiftAgentVerdictBodyParam": "lift_agent_verdict_body",
    "LimitSource": "limit_source",
    "LimitSourceLiteral": "limit_source",
    "LinkForgejoCredentialRequest": "link_forgejo_credential_request",
    "LinkForgejoCredentialRequestParam": "link_forgejo_credential_request",
    "LinkForgejoCredentialResponse": "link_forgejo_credential_response",
    "LinkPort": "link_port",
    "LinkType": "link_type",
    "ListAuditLogItem": "list_audit_log_item",
    "ListChangelogsResponse": "list_changelogs_response",
    "ListConnectorsResponse": "list_connectors_response",
    "ListContextProvidersResponse": "list_context_providers_response",
    "ListContextualRestrictionsResponse": "list_contextual_restrictions_response",
    "ListMyVirtualDesktopsResponse": "list_my_virtual_desktops_response",
    "ListQuotaProfilesResponse": "list_quota_profiles_response",
    "ListRolesResponseData": "list_roles_response_data",
    "ListRunsResponse": "list_runs_response",
    "ListSecretsResponse": "list_secrets_response",
    "ListSecurityDecisionsResponse": "list_security_decisions_response",
    "ListServiceAccountsResponseData": "list_service_accounts_response_data",
    "ListTableClassificationsResponse": "list_table_classifications_response",
    "ListUserAttributesResponse": "list_user_attributes_response",
    "LiveAuditLog": "live_audit_log",
    "LlmKeyLimit": "llm_key_limit",
    "LlmKeyLimitParam": "llm_key_limit",
    "LlmKeyLimitBudgetVariant": "llm_key_limit_budget_variant",
    "LlmKeyLimitBudgetVariantParam": "llm_key_limit_budget_variant",
    "LlmKeyLimitRateVariant": "llm_key_limit_rate_variant",
    "LlmKeyLimitRateVariantParam": "llm_key_limit_rate_variant",
    "LlmKeyLimitRequest": "llm_key_limit_request",
    "LlmKeyLimitRequestParam": "llm_key_limit_request",
    "LoadCell": "load_cell",
    "LocalCheck": "local_check",
    "LogEntryDto": "log_entry_dto",
    "LogInvestigationAction": "log_investigation_action",
    "LogInvestigationActionLiteral": "log_investigation_action",
    "LogInvestigationEvent": "log_investigation_event",
    "LogInvestigationEventMaskedTotalVariant": "log_investigation_event_masked_total_variant",
    "LogInvestigationEventReconnectVariant": "log_investigation_event_reconnect_variant",
    "LogInvestigationEventResultVariant": "log_investigation_event_result_variant",
    "LogInvestigationEventRunStatusVariant": "log_investigation_event_run_status_variant",
    "LogInvestigationEventStepFinishedVariant": "log_investigation_event_step_finished_variant",
    "LogInvestigationEventStepStartedVariant": "log_investigation_event_step_started_variant",
    "LogInvestigationEventUserMessageVariant": "log_investigation_event_user_message_variant",
    "LogInvestigationFeedbackRequest": "log_investigation_feedback_request",
    "LogInvestigationFeedbackRequestParam": "log_investigation_feedback_request",
    "LogInvestigationLog": "log_investigation_log",
    "LogInvestigationResponse": "log_investigation_response",
    "LogInvestigationResult": "log_investigation_result",
    "LogInvestigationResultFoundVariant": "log_investigation_result_found_variant",
    "LogInvestigationResultInconclusiveVariant": "log_investigation_result_inconclusive_variant",
    "LogInvestigationSummary": "log_investigation_summary",
    "LogLevel": "log_level",
    "LogLevelLiteral": "log_level",
    "LogSourceDto": "log_source_dto",
    "LogStream": "log_stream",
    "LogStreamLiteral": "log_stream",
    "LogView": "log_view",
    "LogViewParam": "log_view",
    "LogsInclude": "logs_include",
    "LogsIncludeLiteral": "logs_include",
    "LogsPartsDto": "logs_parts_dto",
    "ManagedMailConfigResponse": "managed_mail_config_response",
    "ManagedPostgresqlBackupCrdResponse": "managed_postgresql_backup_crd_response",
    "ManagedPostgresqlBackupResponse": "managed_postgresql_backup_response",
    "ManagedPostgresqlBackupsPage": "managed_postgresql_backups_page",
    "ManagedPostgresqlCrdSpecResponse": "managed_postgresql_crd_spec_response",
    "ManagedPostgresqlExtensionsResponse": "managed_postgresql_extensions_response",
    "ManagedPostgresqlImportCompression": "managed_postgresql_import_compression",
    "ManagedPostgresqlImportCompressionLiteral": "managed_postgresql_import_compression",
    "ManagedPostgresqlImportCondition": "managed_postgresql_import_condition",
    "ManagedPostgresqlImportCrdResponse": "managed_postgresql_import_crd_response",
    "ManagedPostgresqlImportCreatedLog": "managed_postgresql_import_created_log",
    "ManagedPostgresqlImportFormat": "managed_postgresql_import_format",
    "ManagedPostgresqlImportFormatLiteral": "managed_postgresql_import_format",
    "ManagedPostgresqlImportPhase": "managed_postgresql_import_phase",
    "ManagedPostgresqlImportPhaseLiteral": "managed_postgresql_import_phase",
    "ManagedPostgresqlImportResponse": "managed_postgresql_import_response",
    "ManagedPostgresqlImportUpload": "managed_postgresql_import_upload",
    "ManagedPostgresqlImportUploadMultipartVariant": "managed_postgresql_import_upload_multipart_variant",
    "ManagedPostgresqlImportUploadSimpleVariant": "managed_postgresql_import_upload_simple_variant",
    "ManagedPostgresqlImportsPage": "managed_postgresql_imports_page",
    "ManagedPostgresqlResponse": "managed_postgresql_response",
    "ManagedPostgresqlUserCrdSpecResponse": "managed_postgresql_user_crd_spec_response",
    "ManagedPostgresqlUserResponse": "managed_postgresql_user_response",
    "ManifestOutcome": "manifest_outcome",
    "ManifestOutcomeLiteral": "manifest_outcome",
    "ManifestResult": "manifest_result",
    "ManifestsAppliedLog": "manifests_applied_log",
    "MapBadge": "map_badge",
    "MaskedCount": "masked_count",
    "MatchedFinding": "matched_finding",
    "MatchingTag": "matching_tag",
    "MatrixAutoJoinDto": "matrix_auto_join_dto",
    "MatrixAutoJoinDtoLiteral": "matrix_auto_join_dto",
    "MatrixBotBody": "matrix_bot_body",
    "MatrixBotBodyParam": "matrix_bot_body",
    "MatrixBotDto": "matrix_bot_dto",
    "MatrixBotPhase": "matrix_bot_phase",
    "MatrixBotPhaseLiteral": "matrix_bot_phase",
    "MatrixBotPreset": "matrix_bot_preset",
    "MatrixBotPresetLiteral": "matrix_bot_preset",
    "MatrixBotReloginRequestedLog": "matrix_bot_relogin_requested_log",
    "MatrixBotRoomDto": "matrix_bot_room_dto",
    "MatrixBotRoomState": "matrix_bot_room_state",
    "MatrixBotRoomStateLiteral": "matrix_bot_room_state",
    "MatrixBotStatusDto": "matrix_bot_status_dto",
    "MatrixChannelBody": "matrix_channel_body",
    "MatrixChannelBodyParam": "matrix_channel_body",
    "MatrixChannelDto": "matrix_channel_dto",
    "MatrixPresetDto": "matrix_preset_dto",
    "MatrixPresetDtoLiteral": "matrix_preset_dto",
    "MatrixUnencryptedRoomsDto": "matrix_unencrypted_rooms_dto",
    "MatrixUnencryptedRoomsDtoLiteral": "matrix_unencrypted_rooms_dto",
    "McpToolCallLog": "mcp_tool_call_log",
    "McpToolCallOutcome": "mcp_tool_call_outcome",
    "McpToolCallOutcomeLiteral": "mcp_tool_call_outcome",
    "MedallionTier": "medallion_tier",
    "MedallionTierLiteral": "medallion_tier",
    "MessageAttachment": "message_attachment",
    "MessageAttachmentParam": "message_attachment",
    "MessageAuthorKind": "message_author_kind",
    "MessageAuthorKindLiteral": "message_author_kind",
    "MessagePart": "message_part",
    "MessagePartFileVariant": "message_part_file_variant",
    "MessagePartPatchVariant": "message_part_patch_variant",
    "MessagePartReasoningVariant": "message_part_reasoning_variant",
    "MessagePartTextVariant": "message_part_text_variant",
    "MessagePartToolVariant": "message_part_tool_variant",
    "MessageRetry": "message_retry",
    "MessageRole": "message_role",
    "MessageRoleLiteral": "message_role",
    "MetadataStorageConfig": "metadata_storage_config",
    "MetadataStorageConfigParam": "metadata_storage_config",
    "MetricPanelDto": "metric_panel_dto",
    "MetricPointDto": "metric_point_dto",
    "MetricSeriesDto": "metric_series_dto",
    "MetricsRange": "metrics_range",
    "MetricsRangeLiteral": "metrics_range",
    "MirrorBody": "mirror_body",
    "MirrorBodyParam": "mirror_body",
    "MirrorImageBody": "mirror_image_body",
    "MirrorImageBodyParam": "mirror_image_body",
    "MirrorRunResponse": "mirror_run_response",
    "MirrorStateResponse": "mirror_state_response",
    "ModelCatalogResponse": "model_catalog_response",
    "ModelConfig": "model_config",
    "ModelOption": "model_option",
    "ModelOwner": "model_owner",
    "ModelOwnerLiteral": "model_owner",
    "ModelProtocol": "model_protocol",
    "ModelProtocolLiteral": "model_protocol",
    "ModelResources": "model_resources",
    "ModelRuntime": "model_runtime",
    "ModelRuntimeLiteral": "model_runtime",
    "ModelServiceClass": "model_service_class",
    "ModelServingPhase": "model_serving_phase",
    "ModelServingPhaseLiteral": "model_serving_phase",
    "ModelServingResponse": "model_serving_response",
    "ModelType": "model_type",
    "ModelTypeLiteral": "model_type",
    "ModelUsage": "model_usage",
    "ModelUsageTimePoint": "model_usage_time_point",
    "MoveWorkstationPathRequest": "move_workstation_path_request",
    "MoveWorkstationPathRequestParam": "move_workstation_path_request",
    "MultipartPartUrl": "multipart_part_url",
    "NarrowAccessRequestBody": "narrow_access_request_body",
    "NarrowAccessRequestBodyParam": "narrow_access_request_body",
    "NetworkCondition": "network_condition",
    "NetworkConditionLiteral": "network_condition",
    "NetworkDirection": "network_direction",
    "NetworkDirectionLiteral": "network_direction",
    "NetworkEdge": "network_edge",
    "NetworkEdgeAuditLog": "network_edge_audit_log",
    "NetworkIsolationView": "network_isolation_view",
    "NetworkIsolationViewLiteral": "network_isolation_view",
    "NetworkMapResponse": "network_map_response",
    "NetworkNode": "network_node",
    "NetworkNodeKind": "network_node_kind",
    "NetworkNodeKindLiteral": "network_node_kind",
    "NetworkProtocol": "network_protocol",
    "NetworkProtocolLiteral": "network_protocol",
    "NetworkVerdict": "network_verdict",
    "NetworkVerdictLiteral": "network_verdict",
    "NextAction": "next_action",
    "NextActionKeepDiggingVariant": "next_action_keep_digging_variant",
    "NextActionWidenWindowVariant": "next_action_widen_window_variant",
    "NextflowCrdResponse": "nextflow_crd_response",
    "NextflowCrdStatusResponse": "nextflow_crd_status_response",
    "NextflowDefaultsResponse": "nextflow_defaults_response",
    "NextflowEgressRequest": "nextflow_egress_request",
    "NextflowEgressRequestParam": "nextflow_egress_request",
    "NextflowHeadRequest": "nextflow_head_request",
    "NextflowHeadRequestParam": "nextflow_head_request",
    "NextflowPodRole": "nextflow_pod_role",
    "NextflowPodRoleLiteral": "nextflow_pod_role",
    "NextflowResponse": "nextflow_response",
    "NextflowRunCountsResponse": "nextflow_run_counts_response",
    "NextflowRunDetailResponse": "nextflow_run_detail_response",
    "NextflowRunResponse": "nextflow_run_response",
    "NextflowRunTaskResponse": "nextflow_run_task_response",
    "NextflowScmPlatform": "nextflow_scm_platform",
    "NextflowScmPlatformLiteral": "nextflow_scm_platform",
    "NextflowScmRequest": "nextflow_scm_request",
    "NextflowScmRequestParam": "nextflow_scm_request",
    "NextflowStorageRequest": "nextflow_storage_request",
    "NextflowStorageRequestParam": "nextflow_storage_request",
    "NextflowTaskQuotaRequest": "nextflow_task_quota_request",
    "NextflowTaskQuotaRequestParam": "nextflow_task_quota_request",
    "NodeTier": "node_tier",
    "NodeTierLiteral": "node_tier",
    "NoncurrentVersionExpirationInput": "noncurrent_version_expiration_input",
    "NoncurrentVersionExpirationInputParam": "noncurrent_version_expiration_input",
    "NoncurrentVersionTransitionInput": "noncurrent_version_transition_input",
    "NoncurrentVersionTransitionInputParam": "noncurrent_version_transition_input",
    "NormalizedMessage": "normalized_message",
    "NotificationChannelDto": "notification_channel_dto",
    "NoulCriteria": "noul_criteria",
    "NoulCriteriaParam": "noul_criteria",
    "OpaDecisionLog": "opa_decision_log",
    "ObjectDeleteFailure": "object_delete_failure",
    "ObjectInstance": "object_instance",
    "ObjectLockInput": "object_lock_input",
    "ObjectLockInputParam": "object_lock_input",
    "ObjectLockModeInput": "object_lock_mode_input",
    "ObjectLockModeInputLiteral": "object_lock_mode_input",
    "ObjectStorageOwnerKeyRevealedLog": "object_storage_owner_key_revealed_log",
    "ObjectStorageReplicatedLog": "object_storage_replicated_log",
    "ObjectStorageUsageCollectedLog": "object_storage_usage_collected_log",
    "ObjectType": "object_type",
    "ObjectTypeWithProperties": "object_type_with_properties",
    "ObservedFlow": "observed_flow",
    "ObservedFlows": "observed_flows",
    "OciRegistryAuth": "oci_registry_auth",
    "OciRegistryConfigValue": "oci_registry_config_value",
    "OcrProviderConfig": "ocr_provider_config",
    "OcrProviderConfigParam": "ocr_provider_config",
    "OcrProviderConfigLocalVariant": "ocr_provider_config_local_variant",
    "OcrProviderConfigLocalVariantParam": "ocr_provider_config_local_variant",
    "OcrProviderConfigMistralVariant": "ocr_provider_config_mistral_variant",
    "OcrProviderConfigMistralVariantParam": "ocr_provider_config_mistral_variant",
    "OffPeakMode": "off_peak_mode",
    "OffPeakModeLiteral": "off_peak_mode",
    "OffPeakState": "off_peak_state",
    "OffPeakWindow": "off_peak_window",
    "OntologyProposal": "ontology_proposal",
    "OntologyProposalParam": "ontology_proposal",
    "OpenDataCatalogResponse": "open_data_catalog_response",
    "OpenDataColumnResponse": "open_data_column_response",
    "OpenDataDatasetResponse": "open_data_dataset_response",
    "OpenDataSourceConfig": "open_data_source_config",
    "OpenDataSourceConfigParam": "open_data_source_config",
    "OpenRequestRefView": "open_request_ref_view",
    "OpenVirtualDesktopSessionResponse": "open_virtual_desktop_session_response",
    "OptionAvailability": "option_availability",
    "Org": "org",
    "OrgAiUsageGroupBy": "org_ai_usage_group_by",
    "OrgAiUsageGroupByLiteral": "org_ai_usage_group_by",
    "OrgCvePolicyView": "org_cve_policy_view",
    "OrgFeature": "org_feature",
    "OrgFeatureLiteral": "org_feature",
    "OrgFeatureState": "org_feature_state",
    "OrgFeaturesResponse": "org_features_response",
    "OrgPosture": "org_posture",
    "OrgRef": "org_ref",
    "OrgRescanRequestBody": "org_rescan_request_body",
    "OrgRescanRequestBodyParam": "org_rescan_request_body",
    "OrgSecurityPoliciesResponse": "org_security_policies_response",
    "OrgSecurityPolicyState": "org_security_policy_state",
    "OrgSecuritySettingsResponse": "org_security_settings_response",
    "OrgStorageView": "org_storage_view",
    "OrgUserAttributesResponse": "org_user_attributes_response",
    "OrgWorkloadScanSettingsResponse": "org_workload_scan_settings_response",
    "OrganizationInvitation": "organization_invitation",
    "OrganizationOverviewResponse": "organization_overview_response",
    "OrganizationPolicy": "organization_policy",
    "OrganizationQuotaResponse": "organization_quota_response",
    "OrganizationWorkloadView": "organization_workload_view",
    "OwnUsageCell": "own_usage_cell",
    "PanelKind": "panel_kind",
    "PanelKindLiteral": "panel_kind",
    "PartStatus": "part_status",
    "PartStatusLiteral": "part_status",
    "PartitionInput": "partition_input",
    "PartitionInputParam": "partition_input",
    "PatchAirflowConnectionRequest": "patch_airflow_connection_request",
    "PatchAirflowConnectionRequestParam": "patch_airflow_connection_request",
    "PatchAirflowCrdRequestBody": "patch_airflow_crd_request_body",
    "PatchAirflowCrdRequestBodyParam": "patch_airflow_crd_request_body",
    "PatchAppInstanceRequestBody": "patch_app_instance_request_body",
    "PatchAppInstanceRequestBodyParam": "patch_app_instance_request_body",
    "PatchBackupTargetCrdRequestBody": "patch_backup_target_crd_request_body",
    "PatchBackupTargetCrdRequestBodyParam": "patch_backup_target_crd_request_body",
    "PatchComputeDockCrdRequestBody": "patch_compute_dock_crd_request_body",
    "PatchComputeDockCrdRequestBodyParam": "patch_compute_dock_crd_request_body",
    "PatchComputeDockCrdResponse": "patch_compute_dock_crd_response",
    "PatchContainerAppCrdRequestBody": "patch_container_app_crd_request_body",
    "PatchContainerAppCrdRequestBodyParam": "patch_container_app_crd_request_body",
    "PatchContainerAppRequestBody": "patch_container_app_request_body",
    "PatchContainerAppRequestBodyParam": "patch_container_app_request_body",
    "PatchHfBucketRequest": "patch_hf_bucket_request",
    "PatchHfBucketRequestParam": "patch_hf_bucket_request",
    "PatchHarborStorageBindingRequest": "patch_harbor_storage_binding_request",
    "PatchHarborStorageBindingRequestParam": "patch_harbor_storage_binding_request",
    "PatchHfKeyValueCacheCrdRequestBody": "patch_hf_key_value_cache_crd_request_body",
    "PatchHfKeyValueCacheCrdRequestBodyParam": "patch_hf_key_value_cache_crd_request_body",
    "PatchHfRabbitMqCrdRequestBody": "patch_hf_rabbit_mq_crd_request_body",
    "PatchHfRabbitMqCrdRequestBodyParam": "patch_hf_rabbit_mq_crd_request_body",
    "PatchManagedPostgresqlCrdRequestBody": "patch_managed_postgresql_crd_request_body",
    "PatchManagedPostgresqlCrdRequestBodyParam": "patch_managed_postgresql_crd_request_body",
    "PatchManagedPostgresqlUserCrdRequestBody": "patch_managed_postgresql_user_crd_request_body",
    "PatchManagedPostgresqlUserCrdRequestBodyParam": "patch_managed_postgresql_user_crd_request_body",
    "PatchModelServingRequest": "patch_model_serving_request",
    "PatchModelServingRequestParam": "patch_model_serving_request",
    "PatchNextflowCrdRequestBody": "patch_nextflow_crd_request_body",
    "PatchNextflowCrdRequestBodyParam": "patch_nextflow_crd_request_body",
    "PatchOrgStorageRequest": "patch_org_storage_request",
    "PatchOrgStorageRequestParam": "patch_org_storage_request",
    "PatchSftpAccountRequest": "patch_sftp_account_request",
    "PatchSftpAccountRequestParam": "patch_sftp_account_request",
    "PatchSftpSettingsRequest": "patch_sftp_settings_request",
    "PatchSftpSettingsRequestParam": "patch_sftp_settings_request",
    "PatchVirtualMachineCrdRequestBody": "patch_virtual_machine_crd_request_body",
    "PatchVirtualMachineCrdRequestBodyParam": "patch_virtual_machine_crd_request_body",
    "PatchVolumeCrdRequestBody": "patch_volume_crd_request_body",
    "PatchVolumeCrdRequestBodyParam": "patch_volume_crd_request_body",
    "PauseReason": "pause_reason",
    "PauseReasonLiteral": "pause_reason",
    "PendingPermission": "pending_permission",
    "PendingQuestion": "pending_question",
    "PermissionAction": "permission_action",
    "PermissionActionLiteral": "permission_action",
    "PermissionCatalogEntry": "permission_catalog_entry",
    "PermissionKey": "permission_key",
    "PermissionKeyLiteral": "permission_key",
    "PermissionLevel": "permission_level",
    "PermissionLevelLiteral": "permission_level",
    "PermissionPolicyView": "permission_policy_view",
    "PermissionReply": "permission_reply",
    "PermissionReplyLiteral": "permission_reply",
    "PermissionReplyRequest": "permission_reply_request",
    "PermissionReplyRequestParam": "permission_reply_request",
    "PermissionRequest": "permission_request",
    "PermissionRequestParam": "permission_request",
    "PermissionTarget": "permission_target",
    "PermissionTargetParam": "permission_target",
    "PermissionTargetPermissionVariant": "permission_target_permission_variant",
    "PermissionTargetPermissionVariantParam": "permission_target_permission_variant",
    "PermissionTargetRoleVariant": "permission_target_role_variant",
    "PermissionTargetRoleVariantParam": "permission_target_role_variant",
    "PersistenceAccess": "persistence_access",
    "PersistenceAccessLiteral": "persistence_access",
    "PersistenceInput": "persistence_input",
    "PersistenceInputParam": "persistence_input",
    "PersistenceResponse": "persistence_response",
    "PersonName": "person_name",
    "PersonRef": "person_ref",
    "PersonView": "person_view",
    "PipelineDetailField": "pipeline_detail_field",
    "PipelineDetailGroup": "pipeline_detail_group",
    "PipelineDetailResponse": "pipeline_detail_response",
    "PipelineFieldReference": "pipeline_field_reference",
    "PipelineFieldReferenceBucketVariant": "pipeline_field_reference_bucket_variant",
    "PipelineFieldReferenceCredentialVariant": "pipeline_field_reference_credential_variant",
    "PipelineFieldReferenceSharedModelVariant": "pipeline_field_reference_shared_model_variant",
    "PipelineFieldReferenceTableVariant": "pipeline_field_reference_table_variant",
    "PipelineMetadata": "pipeline_metadata",
    "PipelineMetadataParam": "pipeline_metadata",
    "PipelineResponseData": "pipeline_response_data",
    "PipelineRun": "pipeline_run",
    "PipelineRunStatus": "pipeline_run_status",
    "PipelineRunStatusLiteral": "pipeline_run_status",
    "PipelineStats": "pipeline_stats",
    "PipelineStatusFilter": "pipeline_status_filter",
    "PipelineStatusFilterLiteral": "pipeline_status_filter",
    "PipelineType": "pipeline_type",
    "PipelineTypeLiteral": "pipeline_type",
    "PipelineTypeCount": "pipeline_type_count",
    "PipelinesPage": "pipelines_page",
    "PipelinesStats": "pipelines_stats",
    "PitrRequest": "pitr_request",
    "PitrRequestParam": "pitr_request",
    "PlacementDefaultItem": "placement_default_item",
    "PlacementDefaults": "placement_defaults",
    "PlacementEditDto": "placement_edit_dto",
    "PlacementEditDtoParam": "placement_edit_dto",
    "PlacementGroupDefault": "placement_group_default",
    "PlacementGroupListing": "placement_group_listing",
    "PlacementGroupOption": "placement_group_option",
    "PlacementProduct": "placement_product",
    "PlacementProductLiteral": "placement_product",
    "PlacementSource": "placement_source",
    "PlacementSourceLiteral": "placement_source",
    "PlannedEffect": "planned_effect",
    "PlannedEffectLiteral": "planned_effect",
    "PlannedWrite": "planned_write",
    "Platform": "platform",
    "PlatformAdminActionLog": "platform_admin_action_log",
    "PlatformRole": "platform_role",
    "PlatformRoleLiteral": "platform_role",
    "PlatformUplinkAction": "platform_uplink_action",
    "PlatformUplinkActionLiteral": "platform_uplink_action",
    "PlatformUplinkActorKind": "platform_uplink_actor_kind",
    "PlatformUplinkActorKindLiteral": "platform_uplink_actor_kind",
    "PlatformUplinkEventLog": "platform_uplink_event_log",
    "PolicyMode": "policy_mode",
    "PolicyModeLiteral": "policy_mode",
    "PolicyPreset": "policy_preset",
    "PolicyPresetLiteral": "policy_preset",
    "PortForwardEndReason": "port_forward_end_reason",
    "PortForwardEndReasonLiteral": "port_forward_end_reason",
    "PortForwardLog": "port_forward_log",
    "PortForwardPhase": "port_forward_phase",
    "PortForwardPhaseLiteral": "port_forward_phase",
    "PortForwardPrincipalKind": "port_forward_principal_kind",
    "PortForwardPrincipalKindLiteral": "port_forward_principal_kind",
    "PortProtocol": "port_protocol",
    "PortProtocolLiteral": "port_protocol",
    "PostMessageRequest": "post_message_request",
    "PostMessageRequestParam": "post_message_request",
    "PostgresqlConnectorDetail": "postgresql_connector_detail",
    "PrChecks": "pr_checks",
    "PrChecksLiteral": "pr_checks",
    "PrRequest": "pr_request",
    "PrRequestParam": "pr_request",
    "PrResponse": "pr_response",
    "PrSummary": "pr_summary",
    "PrepareArchiveImportRequest": "prepare_archive_import_request",
    "PrepareArchiveImportRequestParam": "prepare_archive_import_request",
    "PrepareArchiveImportResponse": "prepare_archive_import_response",
    "PrepareArchiveImportResponseMultipartVariant": "prepare_archive_import_response_multipart_variant",
    "PrepareArchiveImportResponseSimpleVariant": "prepare_archive_import_response_simple_variant",
    "PrepareManagedPostgresqlImportUploadRequestBody": "prepare_managed_postgresql_import_upload_request_body",
    "PrepareManagedPostgresqlImportUploadRequestBodyParam": "prepare_managed_postgresql_import_upload_request_body",
    "PrepareManagedPostgresqlImportUploadResponse": "prepare_managed_postgresql_import_upload_response",
    "PreviewImageSourceRequest": "preview_image_source_request",
    "PreviewImageSourceRequestParam": "preview_image_source_request",
    "PreviewImageSourceResponse": "preview_image_source_response",
    "PreviewOutcome": "preview_outcome",
    "PreviewOutcomeLiteral": "preview_outcome",
    "PreviewPort": "preview_port",
    "PreviewPortsResponse": "preview_ports_response",
    "PreviewPosture": "preview_posture",
    "PreviewPostureLiteral": "preview_posture",
    "PrincipalRef": "principal_ref",
    "PrincipalUsage": "principal_usage",
    "PrincipalUsageTimePoint": "principal_usage_time_point",
    "PriorStatus": "prior_status",
    "PriorStatusLiteral": "prior_status",
    "PropertyDefinition": "property_definition",
    "ProposedLinkType": "proposed_link_type",
    "ProposedLinkTypeParam": "proposed_link_type",
    "ProposedObjectType": "proposed_object_type",
    "ProposedObjectTypeParam": "proposed_object_type",
    "ProposedProperty": "proposed_property",
    "ProposedPropertyParam": "proposed_property",
    "PublicSignupPageCopy": "public_signup_page_copy",
    "PublicSignupPageSettings": "public_signup_page_settings",
    "PublicSignupSizeOption": "public_signup_size_option",
    "PurgeLogInvestigationsResponse": "purge_log_investigations_response",
    "PutArgocdConnectionRequest": "put_argocd_connection_request",
    "PutArgocdConnectionRequestParam": "put_argocd_connection_request",
    "QueryHistoryEntry": "query_history_entry",
    "QueryHistoryPage": "query_history_page",
    "QueryResult": "query_result",
    "QueryResultColumn": "query_result_column",
    "QueryRun": "query_run",
    "QueryRunError": "query_run_error",
    "QueryRunStatus": "query_run_status",
    "QueryRunStatusLiteral": "query_run_status",
    "QuestionInfo": "question_info",
    "QuestionOption": "question_option",
    "QuestionReplyRequest": "question_reply_request",
    "QuestionReplyRequestParam": "question_reply_request",
    "QuotaCapacityDimension": "quota_capacity_dimension",
    "QuotaCapacityDimensionLiteral": "quota_capacity_dimension",
    "QuotaProfileResponse": "quota_profile_response",
    "QuotaRequest": "quota_request",
    "QuotaRequestParam": "quota_request",
    "QuotaResourceType": "quota_resource_type",
    "QuotaResourceTypeLiteral": "quota_resource_type",
    "QuotaStatus": "quota_status",
    "QuotaStatusLiteral": "quota_status",
    "QuotaTemporaryRaiseRevertedLog": "quota_temporary_raise_reverted_log",
    "QuotaUsageItemResponse": "quota_usage_item_response",
    "RabbitMqPlugin": "rabbit_mq_plugin",
    "RabbitMqPluginLiteral": "rabbit_mq_plugin",
    "RateAxis": "rate_axis",
    "RateAxisLiteral": "rate_axis",
    "ReasoningKind": "reasoning_kind",
    "ReasoningKindLiteral": "reasoning_kind",
    "RedTeamActivityEventResponse": "red_team_activity_event_response",
    "RedTeamCodeHandoffResponse": "red_team_code_handoff_response",
    "RedTeamCondition": "red_team_condition",
    "RedTeamCoverageCounts": "red_team_coverage_counts",
    "RedTeamCoverageSummaryResponse": "red_team_coverage_summary_response",
    "RedTeamCoverageUnitResponse": "red_team_coverage_unit_response",
    "RedTeamDocumentResponse": "red_team_document_response",
    "RedTeamEnvironmentOverview": "red_team_environment_overview",
    "RedTeamExportedRun": "red_team_exported_run",
    "RedTeamFinding": "red_team_finding",
    "RedTeamFindingConfirmedVariant": "red_team_finding_confirmed_variant",
    "RedTeamFindingHandedOffLog": "red_team_finding_handed_off_log",
    "RedTeamFindingNeedsValidationVariant": "red_team_finding_needs_validation_variant",
    "RedTeamFindingRejectedVariant": "red_team_finding_rejected_variant",
    "RedTeamFindingResponse": "red_team_finding_response",
    "RedTeamFindingTriagedLog": "red_team_finding_triaged_log",
    "RedTeamFindingsExport": "red_team_findings_export",
    "RedTeamFindingsExportedLog": "red_team_findings_exported_log",
    "RedTeamHandoffPromptResponse": "red_team_handoff_prompt_response",
    "RedTeamIdentityDetailResponse": "red_team_identity_detail_response",
    "RedTeamIdentityResponse": "red_team_identity_response",
    "RedTeamIncompleteReason": "red_team_incomplete_reason",
    "RedTeamIncompleteReasonLiteral": "red_team_incomplete_reason",
    "RedTeamLineage": "red_team_lineage",
    "RedTeamLineageLiteral": "red_team_lineage",
    "RedTeamOrganizationOverview": "red_team_organization_overview",
    "RedTeamOwnerValidationRequest": "red_team_owner_validation_request",
    "RedTeamOwnerValidationRequestParam": "red_team_owner_validation_request",
    "RedTeamPrincipalKind": "red_team_principal_kind",
    "RedTeamPrincipalKindLiteral": "red_team_principal_kind",
    "RedTeamPriorContext": "red_team_prior_context",
    "RedTeamPriorContextLiteral": "red_team_prior_context",
    "RedTeamProfile": "red_team_profile",
    "RedTeamProfileLiteral": "red_team_profile",
    "RedTeamRepositoryRegisteredLog": "red_team_repository_registered_log",
    "RedTeamRepositoryResponse": "red_team_repository_response",
    "RedTeamRepositoryTrendResponse": "red_team_repository_trend_response",
    "RedTeamRunActivityResponse": "red_team_run_activity_response",
    "RedTeamRunCancelledLog": "red_team_run_cancelled_log",
    "RedTeamRunFailure": "red_team_run_failure",
    "RedTeamRunFailureLiteral": "red_team_run_failure",
    "RedTeamRunProgressResponse": "red_team_run_progress_response",
    "RedTeamRunRequestedLog": "red_team_run_requested_log",
    "RedTeamRunResponse": "red_team_run_response",
    "RedTeamRunState": "red_team_run_state",
    "RedTeamRunStateLiteral": "red_team_run_state",
    "RedTeamRunSummary": "red_team_run_summary",
    "RedTeamRunTrigger": "red_team_run_trigger",
    "RedTeamRunTriggerLiteral": "red_team_run_trigger",
    "RedTeamScheduleDisabledLog": "red_team_schedule_disabled_log",
    "RedTeamScheduleRefusal": "red_team_schedule_refusal",
    "RedTeamScheduleRefusalLiteral": "red_team_schedule_refusal",
    "RedTeamScheduleResponse": "red_team_schedule_response",
    "RedTeamScmProvider": "red_team_scm_provider",
    "RedTeamScmProviderLiteral": "red_team_scm_provider",
    "RedTeamSettingsChangedLog": "red_team_settings_changed_log",
    "RedTeamSettingsResponse": "red_team_settings_response",
    "RedTeamSeverity": "red_team_severity",
    "RedTeamSeverityLiteral": "red_team_severity",
    "RedTeamSeverityCounts": "red_team_severity_counts",
    "RedTeamTrendPoint": "red_team_trend_point",
    "RedTeamTriageActorKind": "red_team_triage_actor_kind",
    "RedTeamTriageActorKindLiteral": "red_team_triage_actor_kind",
    "RedTeamTriageEventKind": "red_team_triage_event_kind",
    "RedTeamTriageEventKindLiteral": "red_team_triage_event_kind",
    "RedTeamTriageEventResponse": "red_team_triage_event_response",
    "RedTeamTriageRequest": "red_team_triage_request",
    "RedTeamTriageRequestParam": "red_team_triage_request",
    "RedTeamTriageState": "red_team_triage_state",
    "RedTeamTriageStateLiteral": "red_team_triage_state",
    "RedTeamValidationErrorsResponse": "red_team_validation_errors_response",
    "RedTeamVerdictCounts": "red_team_verdict_counts",
    "Ref": "ref",
    "RefStatus": "ref_status",
    "RefStatusLiteral": "ref_status",
    "RefreshCredentialsSummary": "refresh_credentials_summary",
    "RefreshDataDocksResponse": "refresh_data_docks_response",
    "RefreshWorkstationScmCredentialRequest": "refresh_workstation_scm_credential_request",
    "RefreshWorkstationScmCredentialRequestParam": "refresh_workstation_scm_credential_request",
    "RefusalReason": "refusal_reason",
    "RefusalReasonLiteral": "refusal_reason",
    "RegisterHelmConversionRepositoryRequest": "register_helm_conversion_repository_request",
    "RegisterHelmConversionRepositoryRequestParam": "register_helm_conversion_repository_request",
    "RegisterInvitationRequest": "register_invitation_request",
    "RegisterInvitationRequestParam": "register_invitation_request",
    "RegisterPerson": "register_person",
    "RegisterRedTeamRepositoryRequest": "register_red_team_repository_request",
    "RegisterRedTeamRepositoryRequestParam": "register_red_team_repository_request",
    "RegisterRoute": "register_route",
    "RegisterRouteLiteral": "register_route",
    "RegistryProjectResponse": "registry_project_response",
    "RegistryProjectUsageResponse": "registry_project_usage_response",
    "RegistryProxiesResponse": "registry_proxies_response",
    "RegistryProxyImageResponse": "registry_proxy_image_response",
    "RegistryProxyImagesResponse": "registry_proxy_images_response",
    "RegistryProxyResponse": "registry_proxy_response",
    "RegistryResponse": "registry_response",
    "RegistryUsageResponse": "registry_usage_response",
    "RejectAccessRequestBody": "reject_access_request_body",
    "RejectAccessRequestBodyParam": "reject_access_request_body",
    "ReleaseRootDiskRequestBody": "release_root_disk_request_body",
    "ReleaseRootDiskRequestBodyParam": "release_root_disk_request_body",
    "ReleaseRootDiskResponse": "release_root_disk_response",
    "Remediation": "remediation",
    "RenameTerminalRequest": "rename_terminal_request",
    "RenameTerminalRequestParam": "rename_terminal_request",
    "RenewAccessRequestBody": "renew_access_request_body",
    "RenewAccessRequestBodyParam": "renew_access_request_body",
    "ReplaceWorkstationScmCredentialRequest": "replace_workstation_scm_credential_request",
    "ReplaceWorkstationScmCredentialRequestParam": "replace_workstation_scm_credential_request",
    "RequestChannel": "request_channel",
    "RequestChannelLiteral": "request_channel",
    "RequestClosure": "request_closure",
    "RequestClosureLiteral": "request_closure",
    "RequestKind": "request_kind",
    "RequestKindLiteral": "request_kind",
    "RequestPayload": "request_payload",
    "RequestPayloadParam": "request_payload",
    "RequestPayloadApprovalRuleChangeVariant": "request_payload_approval_rule_change_variant",
    "RequestPayloadApprovalRuleChangeVariantParam": "request_payload_approval_rule_change_variant",
    "RequestPayloadFeatureVariant": "request_payload_feature_variant",
    "RequestPayloadFeatureVariantParam": "request_payload_feature_variant",
    "RequestPayloadLlmKeyLimitVariant": "request_payload_llm_key_limit_variant",
    "RequestPayloadLlmKeyLimitVariantParam": "request_payload_llm_key_limit_variant",
    "RequestPayloadPermissionVariant": "request_payload_permission_variant",
    "RequestPayloadPermissionVariantParam": "request_payload_permission_variant",
    "RequestPayloadQuotaVariant": "request_payload_quota_variant",
    "RequestPayloadQuotaVariantParam": "request_payload_quota_variant",
    "RequestPayloadRoleChangeVariant": "request_payload_role_change_variant",
    "RequestPayloadRoleChangeVariantParam": "request_payload_role_change_variant",
    "RequestPayloadServiceAccountAccessVariant": "request_payload_service_account_access_variant",
    "RequestPayloadServiceAccountAccessVariantParam": "request_payload_service_account_access_variant",
    "RequestState": "request_state",
    "RequestStateLiteral": "request_state",
    "RescanResponse": "rescan_response",
    "RescanScope": "rescan_scope",
    "RescanScopeLiteral": "rescan_scope",
    "ResolutionSource": "resolution_source",
    "ResolutionSourceLiteral": "resolution_source",
    "ResolveFailureReason": "resolve_failure_reason",
    "ResolveFailureReasonLiteral": "resolve_failure_reason",
    "ResolvedGrant": "resolved_grant",
    "ResolvedImage": "resolved_image",
    "ResourceDenialCount": "resource_denial_count",
    "ResourceFamily": "resource_family",
    "ResourceKind": "resource_kind",
    "ResourceKindLiteral": "resource_kind",
    "ResourceLogsResponse": "resource_logs_response",
    "ResourceMetricsResponse": "resource_metrics_response",
    "ResourceMode": "resource_mode",
    "ResourceModeLiteral": "resource_mode",
    "ResourceOrigin": "resource_origin",
    "ResourceOverviewResponse": "resource_overview_response",
    "ResourceRef": "resource_ref",
    "ResourceRequirementsSpec": "resource_requirements_spec",
    "ResourceRequirementsSpecParam": "resource_requirements_spec",
    "ResourceSource": "resource_source",
    "ResourceSourceLiteral": "resource_source",
    "ResourceSpec": "resource_spec",
    "ResourceSpecParam": "resource_spec",
    "ResourceTier": "resource_tier",
    "ResourceTierLiteral": "resource_tier",
    "ResourceTierCatalogEntry": "resource_tier_catalog_entry",
    "ResourceTierCatalogResponse": "resource_tier_catalog_response",
    "RestartRow": "restart_row",
    "RestartVirtualMachineResponse": "restart_virtual_machine_response",
    "RestoreFromBackup": "restore_from_backup",
    "RestoreFromBackupParam": "restore_from_backup",
    "RestrictionEvaluationResult": "restriction_evaluation_result",
    "ResultsPage": "results_page",
    "RetentionAudit": "retention_audit",
    "RevokeSessionsResponse": "revoke_sessions_response",
    "RevokedS3Key": "revoked_s3_key",
    "RightsizingDirection": "rightsizing_direction",
    "RightsizingDirectionLiteral": "rightsizing_direction",
    "RightsizingSuggestionResponse": "rightsizing_suggestion_response",
    "RiskClass": "risk_class",
    "RiskClassLiteral": "risk_class",
    "RiskTag": "risk_tag",
    "RiskTagLiteral": "risk_tag",
    "Role": "role",
    "RoleChangePreview": "role_change_preview",
    "RoleChangeRequest": "role_change_request",
    "RoleChangeRequestParam": "role_change_request",
    "RoleHolders": "role_holders",
    "RoleRef": "role_ref",
    "RuleConditions": "rule_conditions",
    "RuleConditionsParam": "rule_conditions",
    "RuleId": "rule_id",
    "RuleIdLiteral": "rule_id",
    "RuleMatch": "rule_match",
    "RuleOrigin": "rule_origin",
    "RuleOriginLiteral": "rule_origin",
    "RuleSummary": "rule_summary",
    "RuledOut": "ruled_out",
    "RunOutcome": "run_outcome",
    "RunOutcomeLiteral": "run_outcome",
    "RunStatus": "run_status",
    "RunStatusLiteral": "run_status",
    "RunnerFlavorCatalogEntry": "runner_flavor_catalog_entry",
    "RunnerFlavorCatalogResponse": "runner_flavor_catalog_response",
    "RunnerFlavorDto": "runner_flavor_dto",
    "RunnerFlavorDtoParam": "runner_flavor_dto",
    "RunnerFlavorDtoC2Variant": "runner_flavor_dto_c2_variant",
    "RunnerFlavorDtoC2VariantParam": "runner_flavor_dto_c2_variant",
    "RunnerFlavorDtoC3Variant": "runner_flavor_dto_c3_variant",
    "RunnerFlavorDtoC3VariantParam": "runner_flavor_dto_c3_variant",
    "RunnerFlavorDtoC4Variant": "runner_flavor_dto_c4_variant",
    "RunnerFlavorDtoC4VariantParam": "runner_flavor_dto_c4_variant",
    "RunnerFlavorDtoC8Variant": "runner_flavor_dto_c8_variant",
    "RunnerFlavorDtoC8VariantParam": "runner_flavor_dto_c8_variant",
    "RunnerFlavorDtoCustomVariant": "runner_flavor_dto_custom_variant",
    "RunnerFlavorDtoCustomVariantParam": "runner_flavor_dto_custom_variant",
    "RunnerFlavorDtoLVariant": "runner_flavor_dto_l_variant",
    "RunnerFlavorDtoLVariantParam": "runner_flavor_dto_l_variant",
    "RunnerFlavorDtoMVariant": "runner_flavor_dto_m_variant",
    "RunnerFlavorDtoMVariantParam": "runner_flavor_dto_m_variant",
    "RunnerFlavorDtoSVariant": "runner_flavor_dto_s_variant",
    "RunnerFlavorDtoSVariantParam": "runner_flavor_dto_s_variant",
    "RunnerFlavorDtoXlVariant": "runner_flavor_dto_xl_variant",
    "RunnerFlavorDtoXlVariantParam": "runner_flavor_dto_xl_variant",
    "RunnerFlavorName": "runner_flavor_name",
    "RunnerFlavorNameLiteral": "runner_flavor_name",
    "RunnerResourcesDto": "runner_resources_dto",
    "RuntimeAlertPriority": "runtime_alert_priority",
    "RuntimeAlertPriorityLiteral": "runtime_alert_priority",
    "RuntimeSecurityAlertLog": "runtime_security_alert_log",
    "S3GatewayAccessSummaryLog": "s3_gateway_access_summary_log",
    "S3GatewayDecisionLog": "s3_gateway_decision_log",
    "S3GatewayDelegatedLog": "s3_gateway_delegated_log",
    "S3GatewayGateDeniedLog": "s3_gateway_gate_denied_log",
    "S3GatewaySessionIssuedLog": "s3_gateway_session_issued_log",
    "S3KeyListEntry": "s3_key_list_entry",
    "S3SessionCredentials": "s3_session_credentials",
    "S3VersionedKey": "s3_versioned_key",
    "SamlMetadata": "saml_metadata",
    "SamlNameIdFormat": "saml_name_id_format",
    "SamlNameIdFormatLiteral": "saml_name_id_format",
    "SamlSettings": "saml_settings",
    "SamlSettingsParam": "saml_settings",
    "SavedQueriesPage": "saved_queries_page",
    "SavedQuery": "saved_query",
    "SavedQuerySort": "saved_query_sort",
    "SavedQuerySortLiteral": "saved_query_sort",
    "ScanPipelineHealth": "scan_pipeline_health",
    "ScanState": "scan_state",
    "ScanStateLiteral": "scan_state",
    "ScanStatus": "scan_status",
    "ScanStatusLiteral": "scan_status",
    "ScanSummary": "scan_summary",
    "ScanTrigger": "scan_trigger",
    "ScanTriggerLiteral": "scan_trigger",
    "ScheduleState": "schedule_state",
    "ScheduledRunStatus": "scheduled_run_status",
    "ScheduledRunStatusLiteral": "scheduled_run_status",
    "SchedulingPolicy": "scheduling_policy",
    "SchedulingPolicyLiteral": "scheduling_policy",
    "ScmBranch": "scm_branch",
    "ScmCredentialChangeAction": "scm_credential_change_action",
    "ScmCredentialChangeActionLiteral": "scm_credential_change_action",
    "ScmCredentialChangedLog": "scm_credential_changed_log",
    "ScmCredentialCheck": "scm_credential_check",
    "ScmCredentialSource": "scm_credential_source",
    "ScmCredentialSourceLiteral": "scm_credential_source",
    "ScmCredentialState": "scm_credential_state",
    "ScmCredentialStateLiteral": "scm_credential_state",
    "ScmPodCheck": "scm_pod_check",
    "ScmPodRepoCheck": "scm_pod_repo_check",
    "ScmPodState": "scm_pod_state",
    "ScmPodStateLiteral": "scm_pod_state",
    "ScmRepoAccess": "scm_repo_access",
    "ScmRepoAccessLiteral": "scm_repo_access",
    "ScmRepository": "scm_repository",
    "ScmRepositoryAccess": "scm_repository_access",
    "ScmSecretScope": "scm_secret_scope",
    "ScmSecretScopeLiteral": "scm_secret_scope",
    "ScmTokenVerification": "scm_token_verification",
    "ScopeBudget": "scope_budget",
    "ScopedBucketRequest": "scoped_bucket_request",
    "ScopedBucketRequestParam": "scoped_bucket_request",
    "ScoredReason": "scored_reason",
    "SearchMode": "search_mode",
    "SearchModeLiteral": "search_mode",
    "SecretManagerRef": "secret_manager_ref",
    "SecretManagerRefParam": "secret_manager_ref",
    "SecretManagerType": "secret_manager_type",
    "SecretManagerTypeLiteral": "secret_manager_type",
    "SecretMetadataResponse": "secret_metadata_response",
    "SecretOrigin": "secret_origin",
    "SecretOriginLiteral": "secret_origin",
    "SecretRef": "secret_ref",
    "SecretRefParam": "secret_ref",
    "SecretRefInput": "secret_ref_input",
    "SecretRefInputParam": "secret_ref_input",
    "SecretRefSpecResponse": "secret_ref_spec_response",
    "SecretScope": "secret_scope",
    "SecretScopeLiteral": "secret_scope",
    "SecretType": "secret_type",
    "SecretTypeLiteral": "secret_type",
    "SecretValue": "secret_value",
    "SecretValueJsonVariant": "secret_value_json_variant",
    "SecretValueOciRegistryConfigVariant": "secret_value_oci_registry_config_variant",
    "SecretValuePlaintextVariant": "secret_value_plaintext_variant",
    "SecretValueResponse": "secret_value_response",
    "SecurityDecision": "security_decision",
    "SecurityDecisionLiteral": "security_decision",
    "SecurityDecisionLog": "security_decision_log",
    "SecurityDecisionLogResponse": "security_decision_log_response",
    "SecurityPolicy": "security_policy",
    "SecurityPolicyLiteral": "security_policy",
    "SecurityPolicyValue": "security_policy_value",
    "SecurityPolicyValueBoolVariant": "security_policy_value_bool_variant",
    "SecurityPolicyValueChoiceVariant": "security_policy_value_choice_variant",
    "SecurityPolicyValueIntegerVariant": "security_policy_value_integer_variant",
    "SecurityPolicyValueStringListVariant": "security_policy_value_string_list_variant",
    "SecurityResourceType": "security_resource_type",
    "SecurityResourceTypeLiteral": "security_resource_type",
    "SecuritySummaryResponse": "security_summary_response",
    "SelectedLogLine": "selected_log_line",
    "SelectedLogLineParam": "selected_log_line",
    "SelfLimit": "self_limit",
    "SelfLimitInput": "self_limit_input",
    "SelfLimitInputParam": "self_limit_input",
    "SelfLimits": "self_limits",
    "SenderPattern": "sender_pattern",
    "SenderPatternParam": "sender_pattern",
    "SensitivityLevel": "sensitivity_level",
    "SensitivityLevelLiteral": "sensitivity_level",
    "ServiceAccount": "service_account",
    "ServiceAccountAccess": "service_account_access",
    "ServiceAccountAccessRequest": "service_account_access_request",
    "ServiceAccountAccessRequestParam": "service_account_access_request",
    "ServiceAccountAttributesResponse": "service_account_attributes_response",
    "ServiceAccountCrdConfig": "service_account_crd_config",
    "ServiceAccountCredentialsAction": "service_account_credentials_action",
    "ServiceAccountCredentialsActionLiteral": "service_account_credentials_action",
    "ServiceAccountCredentialsIssuedLog": "service_account_credentials_issued_log",
    "ServiceAccountImpact": "service_account_impact",
    "ServiceAccountSponsor": "service_account_sponsor",
    "ServiceAccountSponsorChangedLog": "service_account_sponsor_changed_log",
    "ServiceAccountSponsorLostLog": "service_account_sponsor_lost_log",
    "ServiceLinkAuditEndpoint": "service_link_audit_endpoint",
    "ServiceLinkAuditLog": "service_link_audit_log",
    "ServiceLinkKind": "service_link_kind",
    "ServiceLinkKindLiteral": "service_link_kind",
    "ServiceLinkPort": "service_link_port",
    "ServiceLinkPortParam": "service_link_port",
    "ServiceLinkResponse": "service_link_response",
    "ServiceRef": "service_ref",
    "ServiceRefParam": "service_ref",
    "SessionSummary": "session_summary",
    "SessionWorkspace": "session_workspace",
    "SessionWorkspaceRequest": "session_workspace_request",
    "SessionWorkspaceRequestParam": "session_workspace_request",
    "SetApiKeyRateLimitsRequest": "set_api_key_rate_limits_request",
    "SetApiKeyRateLimitsRequestParam": "set_api_key_rate_limits_request",
    "SetBindingsBody": "set_bindings_body",
    "SetBindingsBodyParam": "set_bindings_body",
    "SetBucketLifecycleRequest": "set_bucket_lifecycle_request",
    "SetBucketLifecycleRequestParam": "set_bucket_lifecycle_request",
    "SetBucketObjectLockRequest": "set_bucket_object_lock_request",
    "SetBucketObjectLockRequestParam": "set_bucket_object_lock_request",
    "SetBucketVersioningRequest": "set_bucket_versioning_request",
    "SetBucketVersioningRequestParam": "set_bucket_versioning_request",
    "SetHarborNetworkIsolationRequest": "set_harbor_network_isolation_request",
    "SetHarborNetworkIsolationRequestParam": "set_harbor_network_isolation_request",
    "SetKeyBudgetBody": "set_key_budget_body",
    "SetKeyBudgetBodyParam": "set_key_budget_body",
    "SetManagedPostgresqlExtensionsRequestBody": "set_managed_postgresql_extensions_request_body",
    "SetManagedPostgresqlExtensionsRequestBodyParam": "set_managed_postgresql_extensions_request_body",
    "SetOrgSettingsBody": "set_org_settings_body",
    "SetOrgSettingsBodyParam": "set_org_settings_body",
    "SetOrganizationLogsRetentionRequestBody": "set_organization_logs_retention_request_body",
    "SetOrganizationLogsRetentionRequestBodyParam": "set_organization_logs_retention_request_body",
    "SetPipelineOffPeakRequest": "set_pipeline_off_peak_request",
    "SetPipelineOffPeakRequestParam": "set_pipeline_off_peak_request",
    "SetPlacementDefaultRequest": "set_placement_default_request",
    "SetPlacementDefaultRequestParam": "set_placement_default_request",
    "SetRolePermissionsRequestBody": "set_role_permissions_request_body",
    "SetRolePermissionsRequestBodyParam": "set_role_permissions_request_body",
    "SetSelfLimitsRequest": "set_self_limits_request",
    "SetSelfLimitsRequestParam": "set_self_limits_request",
    "SetServiceAccountAttributesRequest": "set_service_account_attributes_request",
    "SetServiceAccountAttributesRequestParam": "set_service_account_attributes_request",
    "SetServiceAccountSponsorRequest": "set_service_account_sponsor_request",
    "SetServiceAccountSponsorRequestParam": "set_service_account_sponsor_request",
    "SetThresholdsBody": "set_thresholds_body",
    "SetThresholdsBodyParam": "set_thresholds_body",
    "SetUserAttributesRequest": "set_user_attributes_request",
    "SetUserAttributesRequestParam": "set_user_attributes_request",
    "SetupOutcome": "setup_outcome",
    "SetupOutcomeLiteral": "setup_outcome",
    "Severity": "severity",
    "SeverityLiteral": "severity",
    "SeverityAssessment": "severity_assessment",
    "SftpAccess": "sftp_access",
    "SftpAccessLiteral": "sftp_access",
    "SftpAccessChange": "sftp_access_change",
    "SftpAccessSetting": "sftp_access_setting",
    "SftpAccessSettingLiteral": "sftp_access_setting",
    "SftpAccountCreatedLog": "sftp_account_created_log",
    "SftpAccountDeletedLog": "sftp_account_deleted_log",
    "SftpAccountUpdatedLog": "sftp_account_updated_log",
    "SftpAccountView": "sftp_account_view",
    "SftpBucketView": "sftp_bucket_view",
    "SftpClientAddress": "sftp_client_address",
    "SftpClientAddressLiteral": "sftp_client_address",
    "SftpConditionView": "sftp_condition_view",
    "SftpExposure": "sftp_exposure",
    "SftpExposureLiteral": "sftp_exposure",
    "SftpExposureChangedLog": "sftp_exposure_changed_log",
    "SftpExposureSetting": "sftp_exposure_setting",
    "SftpExposureSettingLiteral": "sftp_exposure_setting",
    "SftpKeyAddedLog": "sftp_key_added_log",
    "SftpKeyInput": "sftp_key_input",
    "SftpKeyInputParam": "sftp_key_input",
    "SftpKeyRevokedLog": "sftp_key_revoked_log",
    "SftpKeyView": "sftp_key_view",
    "SftpSessionEventKind": "sftp_session_event_kind",
    "SftpSessionEventKindLiteral": "sftp_session_event_kind",
    "SftpSessionEventLog": "sftp_session_event_log",
    "SftpSettingsView": "sftp_settings_view",
    "SftpSourceCidrsChange": "sftp_source_cidrs_change",
    "SftpTextChange": "sftp_text_change",
    "SftpZoneExposureChange": "sftp_zone_exposure_change",
    "SftpZoneView": "sftp_zone_view",
    "Sha256HashDedupingStrategy": "sha256_hash_deduping_strategy",
    "Sha256HashDedupingStrategyParam": "sha256_hash_deduping_strategy",
    "SharePointSourceConfig": "share_point_source_config",
    "SharePointSourceConfigParam": "share_point_source_config",
    "SharedModelResponse": "shared_model_response",
    "SheetPreview": "sheet_preview",
    "SignComputeDockSshKeyRequest": "sign_compute_dock_ssh_key_request",
    "SignComputeDockSshKeyRequestParam": "sign_compute_dock_ssh_key_request",
    "SignComputeDockSshKeyResponse": "sign_compute_dock_ssh_key_response",
    "SignalBindingsDto": "signal_bindings_dto",
    "SignalThresholdsDto": "signal_thresholds_dto",
    "SignupFieldMode": "signup_field_mode",
    "SignupFieldModeLiteral": "signup_field_mode",
    "SignupIntendedUseOption": "signup_intended_use_option",
    "SignupRequesterKindOption": "signup_requester_kind_option",
    "SkillFileDto": "skill_file_dto",
    "SkillFileDtoParam": "skill_file_dto",
    "SkillRegistryCatalogEntry": "skill_registry_catalog_entry",
    "SkillRegistryRefDto": "skill_registry_ref_dto",
    "SkillRegistryRefDtoParam": "skill_registry_ref_dto",
    "SkillRegistryResponse": "skill_registry_response",
    "SkillRegistryScopeDto": "skill_registry_scope_dto",
    "SkillRegistryScopeDtoLiteral": "skill_registry_scope_dto",
    "SkillResponse": "skill_response",
    "SkippedPreviewPort": "skipped_preview_port",
    "SlotHistory": "slot_history",
    "SlotUsage": "slot_usage",
    "SortDir": "sort_dir",
    "SortDirLiteral": "sort_dir",
    "SourceSyncEvent": "source_sync_event",
    "SourceSyncKind": "source_sync_kind",
    "SourceSyncKindLiteral": "source_sync_kind",
    "SpendBudget": "spend_budget",
    "SpendWindow": "spend_window",
    "SpendWindowLiteral": "spend_window",
    "SponsoredAccessRemovedLog": "sponsored_access_removed_log",
    "SpreadLevel": "spread_level",
    "SpreadLevelLiteral": "spread_level",
    "SqlCopilotRepairContext": "sql_copilot_repair_context",
    "SqlCopilotRepairContextParam": "sql_copilot_repair_context",
    "SqlCopilotRequest": "sql_copilot_request",
    "SqlCopilotRequestParam": "sql_copilot_request",
    "SqlCopilotResponse": "sql_copilot_response",
    "StartHealthScanResponse": "start_health_scan_response",
    "StartHelmConversionRunRequest": "start_helm_conversion_run_request",
    "StartHelmConversionRunRequestParam": "start_helm_conversion_run_request",
    "StartRedTeamRunRequest": "start_red_team_run_request",
    "StartRedTeamRunRequestParam": "start_red_team_run_request",
    "SteerLogInvestigationRequest": "steer_log_investigation_request",
    "SteerLogInvestigationRequestParam": "steer_log_investigation_request",
    "StorageLimitCell": "storage_limit_cell",
    "StorageLimitMatrix": "storage_limit_matrix",
    "StorageLimitScope": "storage_limit_scope",
    "StorageLimitScopeLiteral": "storage_limit_scope",
    "StorageLimits": "storage_limits",
    "StorageZoneView": "storage_zone_view",
    "StoredValidationError": "stored_validation_error",
    "SuggestedFix": "suggested_fix",
    "SupportTicketEventResponse": "support_ticket_event_response",
    "SupportTicketMessageResponse": "support_ticket_message_response",
    "SupportTicketResponse": "support_ticket_response",
    "SyncImageSourceRequest": "sync_image_source_request",
    "SyncImageSourceRequestParam": "sync_image_source_request",
    "SyncImageSourceResponse": "sync_image_source_response",
    "SyncPolicy": "sync_policy",
    "SyncPolicyLiteral": "sync_policy",
    "SystemOneAnswer": "system_one_answer",
    "SystemOneAnswerChoiceVariant": "system_one_answer_choice_variant",
    "SystemOneAnswerNoulVariant": "system_one_answer_noul_variant",
    "SystemOneAnswerScoreVariant": "system_one_answer_score_variant",
    "SystemOneQuestion": "system_one_question",
    "SystemOneQuestionParam": "system_one_question",
    "SystemOneQuestionChoiceVariant": "system_one_question_choice_variant",
    "SystemOneQuestionChoiceVariantParam": "system_one_question_choice_variant",
    "SystemOneQuestionNoulVariant": "system_one_question_noul_variant",
    "SystemOneQuestionNoulVariantParam": "system_one_question_noul_variant",
    "SystemOneQuestionScoreVariant": "system_one_question_score_variant",
    "SystemOneQuestionScoreVariantParam": "system_one_question_score_variant",
    "SystemOneRequest": "system_one_request",
    "SystemOneRequestParam": "system_one_request",
    "SystemOneResponse": "system_one_response",
    "SystemOneUsage": "system_one_usage",
    "SystemRole": "system_role",
    "SystemRoleLiteral": "system_role",
    "TableClassificationResponse": "table_classification_response",
    "TableColumnResponse": "table_column_response",
    "TableDataProductResponse": "table_data_product_response",
    "TableHealthFinding": "table_health_finding",
    "TableHealthFindingKind": "table_health_finding_kind",
    "TableHealthFindingKindLiteral": "table_health_finding_kind",
    "TableHealthSeverity": "table_health_severity",
    "TableHealthSeverityLiteral": "table_health_severity",
    "TagReport": "tag_report",
    "TagResponse": "tag_response",
    "TagsResponse": "tags_response",
    "TargetLine": "target_line",
    "TargetSummary": "target_summary",
    "TemplateFakerField": "template_faker_field",
    "TemporaryGrantExpiredLog": "temporary_grant_expired_log",
    "TestArgocdConnectionRequest": "test_argocd_connection_request",
    "TestArgocdConnectionRequestParam": "test_argocd_connection_request",
    "TestGitCredentialRequest": "test_git_credential_request",
    "TestGitCredentialRequestParam": "test_git_credential_request",
    "TestGitCredentialResponse": "test_git_credential_response",
    "TestImagePullFailure": "test_image_pull_failure",
    "TestImagePullFailureReason": "test_image_pull_failure_reason",
    "TestImagePullFailureReasonLiteral": "test_image_pull_failure_reason",
    "TestImagePullRequestBody": "test_image_pull_request_body",
    "TestImagePullRequestBodyParam": "test_image_pull_request_body",
    "TestImagePullResponse": "test_image_pull_response",
    "TestImapConnectionRequest": "test_imap_connection_request",
    "TestImapConnectionRequestParam": "test_imap_connection_request",
    "TestImapConnectionResponse": "test_imap_connection_response",
    "TestOciLoginFailure": "test_oci_login_failure",
    "TestOciLoginFailureReason": "test_oci_login_failure_reason",
    "TestOciLoginFailureReasonLiteral": "test_oci_login_failure_reason",
    "TestOciLoginRequestBody": "test_oci_login_request_body",
    "TestOciLoginRequestBodyParam": "test_oci_login_request_body",
    "TestOciLoginResponse": "test_oci_login_response",
    "TestOciLoginVerdict": "test_oci_login_verdict",
    "TestOciLoginVerdictLiteral": "test_oci_login_verdict",
    "TestS3ConnectionRequest": "test_s3_connection_request",
    "TestS3ConnectionRequestParam": "test_s3_connection_request",
    "TestS3ConnectionResponse": "test_s3_connection_response",
    "TicketCategory": "ticket_category",
    "TicketCategoryLiteral": "ticket_category",
    "TicketPriority": "ticket_priority",
    "TicketPriorityLiteral": "ticket_priority",
    "TicketStatus": "ticket_status",
    "TicketStatusLiteral": "ticket_status",
    "TimeseriesMetric": "timeseries_metric",
    "TimeseriesMetricLiteral": "timeseries_metric",
    "TinyQueryLimitsResponse": "tiny_query_limits_response",
    "ToolErrorCode": "tool_error_code",
    "ToolErrorCodeLiteral": "tool_error_code",
    "ToolName": "tool_name",
    "ToolNameLiteral": "tool_name",
    "ToolPermission": "tool_permission",
    "ToolPermissionParam": "tool_permission",
    "TopDimension": "top_dimension",
    "TopDimensionLiteral": "top_dimension",
    "TraceKind": "trace_kind",
    "TraceKindLiteral": "trace_kind",
    "TraceStep": "trace_step",
    "TrafficPoint": "traffic_point",
    "TrafficScope": "traffic_scope",
    "TrafficScopeLiteral": "traffic_scope",
    "TransferDashboardRequest": "transfer_dashboard_request",
    "TransferDashboardRequestParam": "transfer_dashboard_request",
    "TriggerAt": "trigger_at",
    "TriggerAtLiteral": "trigger_at",
    "TrinoCatalog": "trino_catalog",
    "TrinoConnectorDescriptorResponse": "trino_connector_descriptor_response",
    "TrinoInternalConfig": "trino_internal_config",
    "TrinoInternalConfigParam": "trino_internal_config",
    "TrinoInternalConfigResponse": "trino_internal_config_response",
    "TrinoMetadata": "trino_metadata",
    "TrinoQueryCompletedLog": "trino_query_completed_log",
    "TrinoResourceGroup": "trino_resource_group",
    "TrinoResourceGroupParam": "trino_resource_group",
    "TrinoResourceGroupSelector": "trino_resource_group_selector",
    "TrinoResourceGroupSelectorParam": "trino_resource_group_selector",
    "TrinoResourceGroups": "trino_resource_groups",
    "TrinoResourceGroupsParam": "trino_resource_groups",
    "TrinoSchema": "trino_schema",
    "UnifiedCatalogResponse": "unified_catalog_response",
    "Unit": "unit",
    "UnitLiteral": "unit",
    "UntrustedText": "untrusted_text",
    "UpdateAccountProfile": "update_account_profile",
    "UpdateAccountProfileParam": "update_account_profile",
    "UpdateActionTypeRequest": "update_action_type_request",
    "UpdateActionTypeRequestParam": "update_action_type_request",
    "UpdateAiAgentRequest": "update_ai_agent_request",
    "UpdateAiAgentRequestParam": "update_ai_agent_request",
    "UpdateCatalogExposureRequestBody": "update_catalog_exposure_request_body",
    "UpdateCatalogExposureRequestBodyParam": "update_catalog_exposure_request_body",
    "UpdateCodeSessionRequest": "update_code_session_request",
    "UpdateCodeSessionRequestParam": "update_code_session_request",
    "UpdateContextProviderBody": "update_context_provider_body",
    "UpdateContextProviderBodyParam": "update_context_provider_body",
    "UpdateContextualRestrictionBody": "update_contextual_restriction_body",
    "UpdateContextualRestrictionBodyParam": "update_contextual_restriction_body",
    "UpdateDashboardRequest": "update_dashboard_request",
    "UpdateDashboardRequestParam": "update_dashboard_request",
    "UpdateDataDockInternetExposureRequestBody": "update_data_dock_internet_exposure_request_body",
    "UpdateDataDockInternetExposureRequestBodyParam": "update_data_dock_internet_exposure_request_body",
    "UpdateDataDockRequest": "update_data_dock_request",
    "UpdateDataDockRequestParam": "update_data_dock_request",
    "UpdateDataDockRequestKind": "update_data_dock_request_kind",
    "UpdateDataDockRequestKindParam": "update_data_dock_request_kind",
    "UpdateDataDockRequestKindTrinoInternalVariant": "update_data_dock_request_kind_trino_internal_variant",
    "UpdateDataDockRequestKindTrinoInternalVariantParam": "update_data_dock_request_kind_trino_internal_variant",
    "UpdateDataDockResourceGroupsRequestBody": "update_data_dock_resource_groups_request_body",
    "UpdateDataDockResourceGroupsRequestBodyParam": "update_data_dock_resource_groups_request_body",
    "UpdateDataDockSecuritySettingsBody": "update_data_dock_security_settings_body",
    "UpdateDataDockSecuritySettingsBodyParam": "update_data_dock_security_settings_body",
    "UpdateDevWorkstationNetworkRequest": "update_dev_workstation_network_request",
    "UpdateDevWorkstationNetworkRequestParam": "update_dev_workstation_network_request",
    "UpdateDevWorkstationRequest": "update_dev_workstation_request",
    "UpdateDevWorkstationRequestParam": "update_dev_workstation_request",
    "UpdateFakerTableRequest": "update_faker_table_request",
    "UpdateFakerTableRequestParam": "update_faker_table_request",
    "UpdateForgejoRunnerRequest": "update_forgejo_runner_request",
    "UpdateForgejoRunnerRequestParam": "update_forgejo_runner_request",
    "UpdateGDrivePipelineRequest": "update_g_drive_pipeline_request",
    "UpdateGDriveSourceConfig": "update_g_drive_source_config",
    "UpdateGDriveSourceConfigParam": "update_g_drive_source_config",
    "UpdateGithubConnectionRequest": "update_github_connection_request",
    "UpdateGithubConnectionRequestParam": "update_github_connection_request",
    "UpdateGithubRunnerRequest": "update_github_runner_request",
    "UpdateGithubRunnerRequestParam": "update_github_runner_request",
    "UpdateGroupRequestBody": "update_group_request_body",
    "UpdateGroupRequestBodyParam": "update_group_request_body",
    "UpdateHelmConversionSettingsRequest": "update_helm_conversion_settings_request",
    "UpdateHelmConversionSettingsRequestParam": "update_helm_conversion_settings_request",
    "UpdateIdentityProviderRequest": "update_identity_provider_request",
    "UpdateIdentityProviderRequestParam": "update_identity_provider_request",
    "UpdateKafkaHfServiceRequest": "update_kafka_hf_service_request",
    "UpdateKafkaHfServiceRequestParam": "update_kafka_hf_service_request",
    "UpdateKafkaHfTopicRequest": "update_kafka_hf_topic_request",
    "UpdateKafkaHfTopicRequestParam": "update_kafka_hf_topic_request",
    "UpdateLinkTypeRequest": "update_link_type_request",
    "UpdateLinkTypeRequestParam": "update_link_type_request",
    "UpdateObjectTypeRequest": "update_object_type_request",
    "UpdateObjectTypeRequestParam": "update_object_type_request",
    "UpdateOrgSecuritySettingsBody": "update_org_security_settings_body",
    "UpdateOrgSecuritySettingsBodyParam": "update_org_security_settings_body",
    "UpdatePermissionPolicyRequest": "update_permission_policy_request",
    "UpdatePermissionPolicyRequestParam": "update_permission_policy_request",
    "UpdatePipelineConfigRequest": "update_pipeline_config_request",
    "UpdatePipelineConfigRequestParam": "update_pipeline_config_request",
    "UpdatePipelineConfigRequestGDriveVariant": "update_pipeline_config_request_g_drive_variant",
    "UpdatePipelineConfigRequestGDriveVariantParam": "update_pipeline_config_request_g_drive_variant",
    "UpdatePipelineConfigRequestSharePointVariant": "update_pipeline_config_request_share_point_variant",
    "UpdatePipelineConfigRequestSharePointVariantParam": "update_pipeline_config_request_share_point_variant",
    "UpdatePipelineRequest": "update_pipeline_request",
    "UpdatePipelineRequestParam": "update_pipeline_request",
    "UpdatePropertyDefinitionRequest": "update_property_definition_request",
    "UpdatePropertyDefinitionRequestParam": "update_property_definition_request",
    "UpdateRedTeamScheduleRequest": "update_red_team_schedule_request",
    "UpdateRedTeamScheduleRequestParam": "update_red_team_schedule_request",
    "UpdateRedTeamSettingsRequest": "update_red_team_settings_request",
    "UpdateRedTeamSettingsRequestParam": "update_red_team_settings_request",
    "UpdateRefRequest": "update_ref_request",
    "UpdateRefRequestParam": "update_ref_request",
    "UpdateRoleRequestBody": "update_role_request_body",
    "UpdateRoleRequestBodyParam": "update_role_request_body",
    "UpdateSavedQueryRequest": "update_saved_query_request",
    "UpdateSavedQueryRequestParam": "update_saved_query_request",
    "UpdateSecretRequestBody": "update_secret_request_body",
    "UpdateSecretRequestBodyParam": "update_secret_request_body",
    "UpdateServiceAccountCrdRequestBody": "update_service_account_crd_request_body",
    "UpdateServiceAccountCrdRequestBodyParam": "update_service_account_crd_request_body",
    "UpdateSharePointPipelineRequest": "update_share_point_pipeline_request",
    "UpdateSharePointSourceConfig": "update_share_point_source_config",
    "UpdateSharePointSourceConfigParam": "update_share_point_source_config",
    "UpdateSkillRegistryRequest": "update_skill_registry_request",
    "UpdateSkillRegistryRequestParam": "update_skill_registry_request",
    "UpdateSkillRequest": "update_skill_request",
    "UpdateSkillRequestParam": "update_skill_request",
    "UpdateTableClassificationBody": "update_table_classification_body",
    "UpdateTableClassificationBodyParam": "update_table_classification_body",
    "UpdateTicketStatusRequest": "update_ticket_status_request",
    "UpdateTicketStatusRequestParam": "update_ticket_status_request",
    "UpdateWorkstationSkillRegistriesRequest": "update_workstation_skill_registries_request",
    "UpdateWorkstationSkillRegistriesRequestParam": "update_workstation_skill_registries_request",
    "UpdateWorkstationTemplateRequest": "update_workstation_template_request",
    "UpdateWorkstationTemplateRequestParam": "update_workstation_template_request",
    "UploadManagedPostgresqlImportResponse": "upload_managed_postgresql_import_response",
    "UpsertCodeProfileRequest": "upsert_code_profile_request",
    "UpsertCodeProfileRequestParam": "upsert_code_profile_request",
    "UpsertOptimizeConfigRequest": "upsert_optimize_config_request",
    "UpsertOptimizeConfigRequestParam": "upsert_optimize_config_request",
    "UsageSource": "usage_source",
    "UsageSourceLiteral": "usage_source",
    "UsageSummary": "usage_summary",
    "User": "user",
    "UserAttributesEntry": "user_attributes_entry",
    "UserContextResponse": "user_context_response",
    "UserDenialCount": "user_denial_count",
    "UserMessageKind": "user_message_kind",
    "UserMessageKindLiteral": "user_message_kind",
    "UserWithRoles": "user_with_roles",
    "ValidationPlan": "validation_plan",
    "Value": "value",
    "ValueFormat": "value_format",
    "ValueFormatLiteral": "value_format",
    "Verdict": "verdict",
    "VerdictLiteral": "verdict",
    "VerdictEvidence": "verdict_evidence",
    "VerdictEvidenceCatalogueSweepVariant": "verdict_evidence_catalogue_sweep_variant",
    "VerdictEvidenceLoopingAgentVariant": "verdict_evidence_looping_agent_variant",
    "VerdictRule": "verdict_rule",
    "VerdictRuleLiteral": "verdict_rule",
    "VerifyScmTokenRequest": "verify_scm_token_request",
    "VerifyScmTokenRequestParam": "verify_scm_token_request",
    "VerifySignupRequestBody": "verify_signup_request_body",
    "VerifySignupRequestBodyParam": "verify_signup_request_body",
    "VersionEntry": "version_entry",
    "VersionsResponse": "versions_response",
    "VettedBaseResponse": "vetted_base_response",
    "VirtualDesktopEndReason": "virtual_desktop_end_reason",
    "VirtualDesktopEndReasonLiteral": "virtual_desktop_end_reason",
    "VirtualDesktopResponse": "virtual_desktop_response",
    "VirtualDesktopSessionLog": "virtual_desktop_session_log",
    "VirtualDesktopSessionPhase": "virtual_desktop_session_phase",
    "VirtualDesktopSessionPhaseLiteral": "virtual_desktop_session_phase",
    "VirtualMachineAppliedDiskDto": "virtual_machine_applied_disk_dto",
    "VirtualMachineAppliedDto": "virtual_machine_applied_dto",
    "VirtualMachineBootDiskPatch": "virtual_machine_boot_disk_patch",
    "VirtualMachineBootDiskPatchParam": "virtual_machine_boot_disk_patch",
    "VirtualMachineChangeAction": "virtual_machine_change_action",
    "VirtualMachineChangeActionLiteral": "virtual_machine_change_action",
    "VirtualMachineChangeLog": "virtual_machine_change_log",
    "VirtualMachineConsoleSessionLog": "virtual_machine_console_session_log",
    "VirtualMachineDesktopResponse": "virtual_machine_desktop_response",
    "VirtualMachineDiskDto": "virtual_machine_disk_dto",
    "VirtualMachineDiskState": "virtual_machine_disk_state",
    "VirtualMachineDiskStateLiteral": "virtual_machine_disk_state",
    "VirtualMachineImageCatalog": "virtual_machine_image_catalog",
    "VirtualMachineImageCatalogImage": "virtual_machine_image_catalog_image",
    "VirtualMachineImageCatalogSource": "virtual_machine_image_catalog_source",
    "VirtualMachineMediaDto": "virtual_machine_media_dto",
    "VirtualMachineMediaDtoParam": "virtual_machine_media_dto",
    "VirtualMachineNetworkResponse": "virtual_machine_network_response",
    "VirtualMachinePortDto": "virtual_machine_port_dto",
    "VirtualMachinePortDtoParam": "virtual_machine_port_dto",
    "VirtualMachinePortProtocol": "virtual_machine_port_protocol",
    "VirtualMachinePortProtocolLiteral": "virtual_machine_port_protocol",
    "VirtualMachineResourcesPatch": "virtual_machine_resources_patch",
    "VirtualMachineResourcesPatchParam": "virtual_machine_resources_patch",
    "VirtualMachineResponse": "virtual_machine_response",
    "VirtualMachineServiceState": "virtual_machine_service_state",
    "VirtualMachineServiceStateLiteral": "virtual_machine_service_state",
    "VirtualMachineUsageDto": "virtual_machine_usage_dto",
    "VirtualMachineUserResponse": "virtual_machine_user_response",
    "VirtualMachineUsersPage": "virtual_machine_users_page",
    "VirtualMachinesPage": "virtual_machines_page",
    "VirtualMachinesUsageResponse": "virtual_machines_usage_response",
    "VmImageKind": "vm_image_kind",
    "VmImageKindLiteral": "vm_image_kind",
    "VolumeAccessMode": "volume_access_mode",
    "VolumeAccessModeLiteral": "volume_access_mode",
    "VolumeAttachmentDto": "volume_attachment_dto",
    "VolumeBackendDefault": "volume_backend_default",
    "VolumeBackendListing": "volume_backend_listing",
    "VolumeBackendView": "volume_backend_view",
    "VolumeBackupActionLog": "volume_backup_action_log",
    "VolumeBackupCoverageResponse": "volume_backup_coverage_response",
    "VolumeBackupCoverageState": "volume_backup_coverage_state",
    "VolumeBackupCoverageStateLiteral": "volume_backup_coverage_state",
    "VolumeBackupInput": "volume_backup_input",
    "VolumeBackupInputParam": "volume_backup_input",
    "VolumeBackupLocationKind": "volume_backup_location_kind",
    "VolumeBackupLocationKindLiteral": "volume_backup_location_kind",
    "VolumeBackupPointOrigin": "volume_backup_point_origin",
    "VolumeBackupPointOriginLiteral": "volume_backup_point_origin",
    "VolumeBackupPointPhase": "volume_backup_point_phase",
    "VolumeBackupPointPhaseLiteral": "volume_backup_point_phase",
    "VolumeBackupResponse": "volume_backup_response",
    "VolumeBackupSourceKind": "volume_backup_source_kind",
    "VolumeBackupSourceKindLiteral": "volume_backup_source_kind",
    "VolumeBackupUncoveredReason": "volume_backup_uncovered_reason",
    "VolumeBackupUncoveredReasonLiteral": "volume_backup_uncovered_reason",
    "VolumeBackupWorkspaceAccessedLog": "volume_backup_workspace_accessed_log",
    "VolumeDefaultLevel": "volume_default_level",
    "VolumeDefaultLevelLiteral": "volume_default_level",
    "VolumeFillDto": "volume_fill_dto",
    "VolumeLifecycleAction": "volume_lifecycle_action",
    "VolumeLifecycleActionLiteral": "volume_lifecycle_action",
    "VolumeLifecycleLog": "volume_lifecycle_log",
    "VolumeMode": "volume_mode",
    "VolumeModeLiteral": "volume_mode",
    "VolumeProduct": "volume_product",
    "VolumeProductLiteral": "volume_product",
    "VolumeResponse": "volume_response",
    "VolumeRestoreMode": "volume_restore_mode",
    "VolumeRestoreModeLiteral": "volume_restore_mode",
    "VolumeRestorePhase": "volume_restore_phase",
    "VolumeRestorePhaseLiteral": "volume_restore_phase",
    "VolumeRestoreResponse": "volume_restore_response",
    "VolumesPage": "volumes_page",
    "VolumesUsageResponse": "volumes_usage_response",
    "VulnerabilityCounts": "vulnerability_counts",
    "WarningSeverity": "warning_severity",
    "WarningSeverityLiteral": "warning_severity",
    "WidenWindowRequest": "widen_window_request",
    "WidenWindowRequestParam": "widen_window_request",
    "WidgetChart": "widget_chart",
    "WidgetChartParam": "widget_chart",
    "WidgetHealth": "widget_health",
    "WidgetLayout": "widget_layout",
    "WidgetLayoutParam": "widget_layout",
    "WorkerAutoScaling": "worker_auto_scaling",
    "WorkerAutoScalingParam": "worker_auto_scaling",
    "WorkerAutoScalingResponse": "worker_auto_scaling_response",
    "WorkloadDetail": "workload_detail",
    "WorkloadKind": "workload_kind",
    "WorkloadKindLiteral": "workload_kind",
    "WorkloadPlacementGroupRef": "workload_placement_group_ref",
    "WorkloadPlacementView": "workload_placement_view",
    "WorkloadRef": "workload_ref",
    "WorkloadRow": "workload_row",
    "WorkloadScanTrigger": "workload_scan_trigger",
    "WorkloadScanTriggerLiteral": "workload_scan_trigger",
    "WorkloadSpreadView": "workload_spread_view",
    "WorkspaceMode": "workspace_mode",
    "WorkspaceModeLiteral": "workspace_mode",
    "WorkstationAgentRequestLog": "workstation_agent_request_log",
    "WorkstationFile": "workstation_file",
    "WorkstationFileAccessLog": "workstation_file_access_log",
    "WorkstationFileFindResponse": "workstation_file_find_response",
    "WorkstationFileOp": "workstation_file_op",
    "WorkstationFileOpLiteral": "workstation_file_op",
    "WorkstationPreviewSessionLog": "workstation_preview_session_log",
    "WorkstationRepositoryInput": "workstation_repository_input",
    "WorkstationRepositoryInputParam": "workstation_repository_input",
    "WorkstationRepositoryResponse": "workstation_repository_response",
    "WorkstationScmCredentialHealth": "workstation_scm_credential_health",
    "WorkstationScmCredentialRefreshResponse": "workstation_scm_credential_refresh_response",
    "WorkstationSearchMatch": "workstation_search_match",
    "WorkstationSearchResponse": "workstation_search_response",
    "WorkstationSkillRegistriesResponse": "workstation_skill_registries_response",
    "WorkstationTemplateResponse": "workstation_template_response",
    "WorkstationTemplateScopeDto": "workstation_template_scope_dto",
    "WorkstationTemplateScopeDtoLiteral": "workstation_template_scope_dto",
    "WorkstationTerminalCommandLog": "workstation_terminal_command_log",
    "WorkstationToolDto": "workstation_tool_dto",
    "WorkstationToolDtoParam": "workstation_tool_dto",
    "WriteFileRequest": "write_file_request",
    "WriteFileRequestParam": "write_file_request",
    "WriteFileResponse": "write_file_response",
    "ZoneBucketOptions": "zone_bucket_options",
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
    "UNSET",
    "Unset",
    "UnknownVariant",
    "AbortIncompleteMultipartUploadInput",
    "AbortIncompleteMultipartUploadInputParam",
    "AbortManagedPostgresqlImportUploadRequestBody",
    "AbortManagedPostgresqlImportUploadRequestBodyParam",
    "AbortMultipartUploadRequest",
    "AbortMultipartUploadRequestParam",
    "AcceptInvitationBody",
    "AcceptInvitationBodyParam",
    "AccessBinding",
    "AccessCheckItem",
    "AccessCheckItemParam",
    "AccessCheckRequestBody",
    "AccessCheckRequestBodyParam",
    "AccessCheckResult",
    "AccessExplanation",
    "AccessInventoryPage",
    "AccessLine",
    "AccessOrigin",
    "AccessOriginDirectVariant",
    "AccessOriginInvitationVariant",
    "AccessOriginRequestVariant",
    "AccessOriginSystemVariant",
    "AccessOriginUnknownVariant",
    "AccessRelinquishedLog",
    "AccessRequestAppliedLog",
    "AccessRequestApplyFailedLog",
    "AccessRequestApprovalInvalidatedLog",
    "AccessRequestApprovedLog",
    "AccessRequestCancelledLog",
    "AccessRequestCreatedLog",
    "AccessRequestEscalatedLog",
    "AccessRequestExpiredLog",
    "AccessRequestImpact",
    "AccessRequestListResponse",
    "AccessRequestNarrowedLog",
    "AccessRequestPlatformApprovedLog",
    "AccessRequestPreview",
    "AccessRequestRegisterItem",
    "AccessRequestRegisterPage",
    "AccessRequestRejectedLog",
    "AccessRequestReplacedLog",
    "AccessRequestResponse",
    "AccessRequestRetriedLog",
    "AccessRequestSummary",
    "AccessThrough",
    "AccessThroughLiteral",
    "AccountCredential",
    "AccountIdentityProvider",
    "AccountOverview",
    "AccountPassword",
    "AccountSession",
    "AcknowledgeChangelogsRequest",
    "AcknowledgeChangelogsRequestParam",
    "AcknowledgeDirectAccessChangeBody",
    "AcknowledgeDirectAccessChangeBodyParam",
    "Acknowledgement",
    "ActionParameter",
    "ActionParameterParam",
    "ActionResult",
    "ActionType",
    "AddGroupMemberRequestBody",
    "AddGroupMemberRequestBodyParam",
    "AddServiceAccountAttributeRequest",
    "AddServiceAccountAttributeRequestParam",
    "AddUser",
    "AddUserParam",
    "AddUserAttributeRequest",
    "AddUserAttributeRequestParam",
    "AddWorkstationRepositoryResponse",
    "AgentDecisionUseDto",
    "AgentDecisionUseDtoParam",
    "AgentMode",
    "AgentRequestKind",
    "AgentRequestKindLiteral",
    "AgentVerdictDto",
    "AgentWorkspaces",
    "AgentWorktree",
    "AiAgentBudgetsDto",
    "AiAgentBudgetsDtoParam",
    "AiAgentCapabilitiesResponse",
    "AiAgentCapabilityResponse",
    "AiAgentChannelLimitsDto",
    "AiAgentChannelLimitsDtoParam",
    "AiAgentChannelPhaseDto",
    "AiAgentChannelPhaseDtoLiteral",
    "AiAgentChannelStateDto",
    "AiAgentChannelsResponse",
    "AiAgentDataSourceDto",
    "AiAgentDataSourceDtoParam",
    "AiAgentDecisionsDto",
    "AiAgentDecisionsDtoParam",
    "AiAgentDesiredStateDto",
    "AiAgentDesiredStateDtoLiteral",
    "AiAgentDiscordChannelConfig",
    "AiAgentDiscordChannelConfigParam",
    "AiAgentDiscordChannelView",
    "AiAgentInferenceDto",
    "AiAgentInferenceDtoParam",
    "AiAgentMailDto",
    "AiAgentMailDtoParam",
    "AiAgentMailModeDto",
    "AiAgentMailModeDtoLiteral",
    "AiAgentMailStatsResponse",
    "AiAgentMailStatusDto",
    "AiAgentMailboxPhaseDto",
    "AiAgentMailboxPhaseDtoLiteral",
    "AiAgentMatrixChannelConfig",
    "AiAgentMatrixChannelConfigParam",
    "AiAgentMatrixChannelView",
    "AiAgentMatrixReloginRequestedLog",
    "AiAgentMemoryResponse",
    "AiAgentResponse",
    "AiAgentSessionSummary",
    "AiAgentSessionTurn",
    "AiAgentSessionTurnsResponse",
    "AiAgentSessionsResponse",
    "AiAgentSlackChannelConfig",
    "AiAgentSlackChannelConfigParam",
    "AiAgentSlackChannelView",
    "AiAgentSlackManifestResponse",
    "AiAgentStatusResponse",
    "AiAgentWidgetConfig",
    "AiAgentWidgetConfigParam",
    "AiAgentWidgetPhaseDto",
    "AiAgentWidgetPhaseDtoLiteral",
    "AiAgentWidgetResponse",
    "AiAgentWidgetScript",
    "AiClassificationResultResponse",
    "AiClassifyRequestBody",
    "AiClassifyRequestBodyParam",
    "AiClassifyResponseBody",
    "AiEditRequest",
    "AiEditRequestParam",
    "AiEditResponse",
    "AiUsageBreakdownResponse",
    "AiUsageBreakdownRow",
    "AiUsageModelKind",
    "AiUsageModelKindLiteral",
    "AiUsagePoint",
    "AiUsagePrincipalType",
    "AiUsagePrincipalTypeLiteral",
    "AiUsageSeries",
    "AiUsageSummaryResponse",
    "AiUsageTimeseriesResponse",
    "AiUsageTotals",
    "AirflowConnectionConditionResponse",
    "AirflowConnectionResponse",
    "AirflowConnectionS3Session",
    "AirflowCrdSpecResponse",
    "AirflowCrdStatusResponse",
    "AirflowEgressRequest",
    "AirflowEgressRequestParam",
    "AirflowInClusterLinkRequest",
    "AirflowInClusterLinkRequestParam",
    "AirflowLinkKind",
    "AirflowLinkKindLiteral",
    "AirflowNodeTier",
    "AirflowNodeTierLiteral",
    "AirflowPodResponse",
    "AirflowResponse",
    "AirflowUiPermissionsResponse",
    "AlertEventDto",
    "AlertLevel",
    "AlertLevelLiteral",
    "AlertRuleBody",
    "AlertRuleBodyParam",
    "AlertRuleDto",
    "AlertablePanelDto",
    "AnalyticsSummary",
    "AnalyticsTrendPoint",
    "AnalyticsTrends",
    "AntivirusConfig",
    "AntivirusConfigParam",
    "ApiErrorBody",
    "ApiKeyResponse",
    "AppInstanceCustomDomain",
    "AppInstanceCustomDomainParam",
    "AppInstanceResponse",
    "AppProtocol",
    "AppProtocolLiteral",
    "AppTemplateResponse",
    "AppUsageRef",
    "AppliedEffect",
    "AppliedEffectLiteral",
    "AppliedProposal",
    "ApplyApprovalPresetResponse",
    "ApplyManifestsRequest",
    "ApplyManifestsRequestParam",
    "ApplyManifestsResponse",
    "ApplyOntologyProposalRequest",
    "ApplyOntologyProposalRequestParam",
    "ApprovalCommentView",
    "ApprovalKind",
    "ApprovalKindLiteral",
    "ApprovalRule",
    "ApprovalRuleChangeRequest",
    "ApprovalRuleChangeRequestParam",
    "ApprovalRuleChangedLog",
    "ApprovalRuleHistoryEntry",
    "ApprovalRuleKey",
    "ApprovalRuleKeyLiteral",
    "ApprovalRulesResponse",
    "ApprovalView",
    "ApproverGroup",
    "ApproverGroupLiteral",
    "ArchiveDownloadResponse",
    "ArchiveExportRequest",
    "ArchiveExportRequestParam",
    "ArchiveFileType",
    "ArchiveFileTypeLiteral",
    "ArchiveImportRequest",
    "ArchiveImportRequestParam",
    "ArchiveOperationStatus",
    "ArchiveOperationStatusLiteral",
    "ArchiveOperationType",
    "ArchiveOperationTypeLiteral",
    "ArgocdApplicationDeletedLog",
    "ArgocdApplicationDetail",
    "ArgocdApplicationListResponse",
    "ArgocdApplicationSummary",
    "ArgocdAutoSync",
    "ArgocdAutoSyncPausedLog",
    "ArgocdAutoSyncResumedLog",
    "ArgocdAutoSyncState",
    "ArgocdAutoSyncStateLiteral",
    "ArgocdChangeRevisionRequest",
    "ArgocdChangeRevisionRequestParam",
    "ArgocdConnectionAction",
    "ArgocdConnectionActionLiteral",
    "ArgocdConnectionChangedLog",
    "ArgocdConnectionResponse",
    "ArgocdConnectionSummary",
    "ArgocdConnectionTestResponse",
    "ArgocdCounters",
    "ArgocdDeployedContainerApp",
    "ArgocdErrorCode",
    "ArgocdErrorCodeLiteral",
    "ArgocdFieldChange",
    "ArgocdGeneratorKind",
    "ArgocdGeneratorKindLiteral",
    "ArgocdHealthStatus",
    "ArgocdHealthStatusLiteral",
    "ArgocdLastSync",
    "ArgocdLiveDiffResponse",
    "ArgocdNotice",
    "ArgocdNoticeAutoSyncReenabledOutsideVariant",
    "ArgocdNoticePausedOutsideHyperfluidVariant",
    "ArgocdNoticeRevisionRevertedVariant",
    "ArgocdNoticeSyncDeferredVariant",
    "ArgocdOpenRecord",
    "ArgocdOpenRecordKind",
    "ArgocdOpenRecordKindLiteral",
    "ArgocdOperationInfo",
    "ArgocdOperationPhase",
    "ArgocdOperationPhaseLiteral",
    "ArgocdOrigin",
    "ArgocdOriginAppOfAppsVariant",
    "ArgocdOriginApplicationSetVariant",
    "ArgocdOriginStandaloneVariant",
    "ArgocdPauseInfo",
    "ArgocdPauseRequest",
    "ArgocdPauseRequestParam",
    "ArgocdProjectWarning",
    "ArgocdProjectWarningClusterResourcesAllowedVariant",
    "ArgocdProjectWarningDestinationOutsideEnvironmentsVariant",
    "ArgocdProjectWarningProjectUnreadableVariant",
    "ArgocdReadOnlyReason",
    "ArgocdReadOnlyReasonLiteral",
    "ArgocdRefreshRequest",
    "ArgocdRefreshRequestParam",
    "ArgocdResourceDiff",
    "ArgocdResumeRequest",
    "ArgocdResumeRequestParam",
    "ArgocdRevisionChangedLog",
    "ArgocdRevisionLockedReason",
    "ArgocdRevisionLockedReasonLiteral",
    "ArgocdRevisionOptionsResponse",
    "ArgocdRevisionOverride",
    "ArgocdSourceInfo",
    "ArgocdSourceKind",
    "ArgocdSourceKindLiteral",
    "ArgocdSyncRequest",
    "ArgocdSyncRequestParam",
    "ArgocdSyncRequestedLog",
    "ArgocdSyncStatus",
    "ArgocdSyncStatusLiteral",
    "ArgocdUnresolvedReason",
    "ArgocdUnresolvedReasonLiteral",
    "ArgocdVersionWarning",
    "ArgocdVersionWarningLiteral",
    "AskAiAgentRequest",
    "AskAiAgentRequestParam",
    "AskAiAgentResponse",
    "AssistantAnswer",
    "AssistantRequest",
    "AssistantRequestParam",
    "AtlasArticle",
    "AtlasArticleSummary",
    "AtlasAssistantRequest",
    "AtlasAssistantRequestParam",
    "AtlasAssistantResponse",
    "AtlasAssistantSource",
    "AtlasAssistantStatus",
    "AtlasAssistantStatusLiteral",
    "AtlasEntry",
    "AtlasEntryKind",
    "AtlasEntryKindLiteral",
    "AtlasLocalizedText",
    "AtlasManifest",
    "AtlasPersona",
    "AtlasProcedureRevision",
    "AtlasSaveEntry",
    "AtlasSaveEntryParam",
    "AtlasSearchRequest",
    "AtlasSearchRequestParam",
    "AtlasSearchResponse",
    "AtlasSearchResult",
    "AtlasStatus",
    "AtlasStatusLiteral",
    "AtlasVerification",
    "AtlasVisibility",
    "AtlasVisibilityLiteral",
    "AtlasWorkspace",
    "AttachVirtualMachineDiskRequestBody",
    "AttachVirtualMachineDiskRequestBodyParam",
    "AttemptStatus",
    "AttemptStatusLiteral",
    "AuditActor",
    "AuditActorKind",
    "AuditActorKindLiteral",
    "AuditEntryKind",
    "AuditEntryKindLiteral",
    "AuditLogEvent",
    "AuditLogEventAccessRelinquishedVariant",
    "AuditLogEventAccessRequestAppliedVariant",
    "AuditLogEventAccessRequestApplyFailedVariant",
    "AuditLogEventAccessRequestApprovalInvalidatedVariant",
    "AuditLogEventAccessRequestApprovedVariant",
    "AuditLogEventAccessRequestCancelledVariant",
    "AuditLogEventAccessRequestCreatedVariant",
    "AuditLogEventAccessRequestEscalatedVariant",
    "AuditLogEventAccessRequestExpiredVariant",
    "AuditLogEventAccessRequestNarrowedVariant",
    "AuditLogEventAccessRequestPlatformApprovedVariant",
    "AuditLogEventAccessRequestRejectedVariant",
    "AuditLogEventAccessRequestReplacedVariant",
    "AuditLogEventAccessRequestRetriedVariant",
    "AuditLogEventAiAgentMatrixReloginRequestedVariant",
    "AuditLogEventApprovalRuleChangedVariant",
    "AuditLogEventArgocdApplicationDeletedVariant",
    "AuditLogEventArgocdAutoSyncPausedVariant",
    "AuditLogEventArgocdAutoSyncResumedVariant",
    "AuditLogEventArgocdConnectionChangedVariant",
    "AuditLogEventArgocdRevisionChangedVariant",
    "AuditLogEventArgocdSyncRequestedVariant",
    "AuditLogEventAuthzBreakGlassUsedVariant",
    "AuditLogEventAuthzOrganizationPolicyRevokedVariant",
    "AuditLogEventBucketCreatedVariant",
    "AuditLogEventBucketLifecycleUpdatedVariant",
    "AuditLogEventBucketObjectLockUpdatedVariant",
    "AuditLogEventCodeSessionActionVariant",
    "AuditLogEventConsoleAuthzDecisionVariant",
    "AuditLogEventContainerAppImageSyncedVariant",
    "AuditLogEventDataDockOpaEvaluationVariant",
    "AuditLogEventDirectAccessChangeAcknowledgedVariant",
    "AuditLogEventDirectAccessChangeBypassedRuleVariant",
    "AuditLogEventDirectAccessChangedVariant",
    "AuditLogEventEnvironmentClassifiedVariant",
    "AuditLogEventHelmConversionBranchPushedVariant",
    "AuditLogEventHelmConversionDeliveryAttemptedVariant",
    "AuditLogEventHelmConversionDeliveryFailedVariant",
    "AuditLogEventHelmConversionPullRequestOpenedVariant",
    "AuditLogEventHelmConversionPullRequestsConsentVariant",
    "AuditLogEventHelmConversionRepositoryDeletedVariant",
    "AuditLogEventHelmConversionRepositoryRegisteredVariant",
    "AuditLogEventHelmConversionRunCancelledVariant",
    "AuditLogEventHelmConversionRunStartedVariant",
    "AuditLogEventHelmConversionSettingsUpdatedVariant",
    "AuditLogEventLogInvestigationVariant",
    "AuditLogEventManagedPostgresqlImportCreatedVariant",
    "AuditLogEventManifestsAppliedVariant",
    "AuditLogEventMatrixBotReloginRequestedVariant",
    "AuditLogEventMcpToolCallVariant",
    "AuditLogEventNetworkEdgeCutVariant",
    "AuditLogEventNetworkEdgeRestoredVariant",
    "AuditLogEventObjectStorageOwnerKeyRevealedVariant",
    "AuditLogEventObjectStorageReplicatedVariant",
    "AuditLogEventObjectStorageUsageCollectedVariant",
    "AuditLogEventPlatformAdminActionVariant",
    "AuditLogEventPlatformUplinkEventVariant",
    "AuditLogEventPortForwardVariant",
    "AuditLogEventQuotaTemporaryRaiseRevertedVariant",
    "AuditLogEventRedTeamFindingHandedOffVariant",
    "AuditLogEventRedTeamFindingTriagedVariant",
    "AuditLogEventRedTeamFindingsExportedVariant",
    "AuditLogEventRedTeamRepositoryRegisteredVariant",
    "AuditLogEventRedTeamRunCancelledVariant",
    "AuditLogEventRedTeamRunRequestedVariant",
    "AuditLogEventRedTeamScheduleDisabledVariant",
    "AuditLogEventRedTeamSettingsChangedVariant",
    "AuditLogEventRuntimeSecurityAlertVariant",
    "AuditLogEventS3GatewayAccessSummaryVariant",
    "AuditLogEventS3GatewayDecisionVariant",
    "AuditLogEventS3GatewayDelegatedVariant",
    "AuditLogEventS3GatewayGateDeniedVariant",
    "AuditLogEventS3GatewaySessionIssuedVariant",
    "AuditLogEventScmCredentialChangedVariant",
    "AuditLogEventSecurityDecisionVariant",
    "AuditLogEventServiceAccountCredentialsIssuedVariant",
    "AuditLogEventServiceAccountSponsorChangedVariant",
    "AuditLogEventServiceAccountSponsorLostVariant",
    "AuditLogEventServiceLinkCreatedVariant",
    "AuditLogEventServiceLinkDeletedVariant",
    "AuditLogEventSftpAccountCreatedVariant",
    "AuditLogEventSftpAccountDeletedVariant",
    "AuditLogEventSftpAccountUpdatedVariant",
    "AuditLogEventSftpExposureChangedVariant",
    "AuditLogEventSftpKeyAddedVariant",
    "AuditLogEventSftpKeyRevokedVariant",
    "AuditLogEventSftpSessionVariant",
    "AuditLogEventSponsoredAccessRemovedVariant",
    "AuditLogEventTemporaryGrantExpiredVariant",
    "AuditLogEventTrinoQueryCompletedVariant",
    "AuditLogEventType",
    "AuditLogEventTypeLiteral",
    "AuditLogEventVirtualDesktopSessionVariant",
    "AuditLogEventVirtualMachineChangeVariant",
    "AuditLogEventVirtualMachineConsoleSessionVariant",
    "AuditLogEventVolumeBackupActionVariant",
    "AuditLogEventVolumeBackupWorkspaceAccessedVariant",
    "AuditLogEventVolumeLifecycleVariant",
    "AuditLogEventWorkstationAgentRequestVariant",
    "AuditLogEventWorkstationFileAccessVariant",
    "AuditLogEventWorkstationPreviewSessionVariant",
    "AuditLogEventWorkstationTerminalCommandVariant",
    "AuditLogFreshness",
    "AuditLogPageAuditEntryDataItem",
    "AuditLogPageListAuditLogItemDataItem",
    "AuditLogPageAuditEntry",
    "AuditLogPageListAuditLogItem",
    "AuditLogProtocol",
    "AuditLogProtocolLiteral",
    "AuthorizePreviewResponse",
    "AuthzBreakGlassUsedLog",
    "AuthzOrganizationPolicyRevokedLog",
    "AutoSuspendInput",
    "AutoSuspendInputParam",
    "AutoscalingSpec",
    "AutoscalingSpecParam",
    "Availability",
    "AvailabilityState",
    "AvailabilityStateLiteral",
    "AvailableImage",
    "BackendDriver",
    "BackendDriverLiteral",
    "BackupOrigin",
    "BackupOriginLiteral",
    "BackupPlacement",
    "BackupPlacementLiteral",
    "BackupPolicy",
    "BackupPolicyLiteral",
    "BackupTargetCrdSpecResponse",
    "BackupTargetInstance",
    "BackupTargetInstanceLiteral",
    "BackupTargetResponse",
    "BackupTargetSourceRequest",
    "BackupTargetSourceRequestParam",
    "BackupTargetSourceRequestExternalVariant",
    "BackupTargetSourceRequestExternalVariantParam",
    "BackupTargetSourceRequestInternalVariant",
    "BackupTargetSourceRequestInternalVariantParam",
    "BackupTargetVolumePointsResponse",
    "BifrostEventDto",
    "BifrostEventStatus",
    "BifrostEventStatusLiteral",
    "BifrostEventsResponse",
    "BifrostFeatureStatusResponse",
    "BifrostInfoResponse",
    "BifrostOverviewResponse",
    "BifrostProtocol",
    "BifrostProtocolLiteral",
    "BifrostTimeseriesPointDto",
    "BifrostTimeseriesResponse",
    "BifrostTopResponse",
    "BifrostTopRowDto",
    "BranchList",
    "BucketArchiveOperation",
    "BucketCreatedLog",
    "BucketCredentials",
    "BucketField",
    "BucketFieldLiteral",
    "BucketLifecycleResponse",
    "BucketLifecycleUpdatedLog",
    "BucketObject",
    "BucketObjectListing",
    "BucketObjectLockResponse",
    "BucketObjectLockStatus",
    "BucketObjectLockStatusLiteral",
    "BucketObjectLockUpdatedLog",
    "BucketObjectVersion",
    "BucketObjectVersionListing",
    "BucketOptionUnavailable",
    "BucketOptionUnavailableLiteral",
    "BucketRefSpecResponse",
    "BucketTagInput",
    "BucketTagInputParam",
    "BucketTagsView",
    "BucketVersioningRequestStatus",
    "BucketVersioningRequestStatusLiteral",
    "BucketVersioningResponse",
    "BucketVersioningSetting",
    "BucketVersioningSettingLiteral",
    "BucketVersioningStatus",
    "BucketVersioningStatusLiteral",
    "BudgetAuthor",
    "BudgetAuthorLiteral",
    "BudgetWindow",
    "BudgetWindowLiteral",
    "BudgetsOverview",
    "CanonicalRefs",
    "CapacityUsageItemResponse",
    "CatalogExposureResponse",
    "CatalogExposureTableEntry",
    "CatalogFailureKind",
    "CatalogFailureKindLiteral",
    "CatalogIntrospectionFailure",
    "CatalogItem",
    "CatalogModel",
    "CatalogRepositoryResponse",
    "CatalogResponse",
    "CatalogueMode",
    "CatalogueModeLiteral",
    "CephZoneResponse",
    "ChangelogEntryResponse",
    "ChannelBody",
    "ChannelBodyParam",
    "ChannelKind",
    "ChannelKindLiteral",
    "ChannelTestDto",
    "ChartEncodings",
    "ChartEncodingsParam",
    "ChartOptions",
    "ChartOptionsParam",
    "ChartType",
    "ChartTypeLiteral",
    "CheckImageSourceResponse",
    "CheckMethod",
    "CheckMethodLiteral",
    "CheckNameAvailabilityResponseData",
    "CheckOrganizationNameAvailabilityResponseData",
    "CheckoutRequest",
    "CheckoutRequestParam",
    "ClassSource",
    "ClassSourceLiteral",
    "ClassificationConfig",
    "ClassificationConfigParam",
    "ClassificationStatsResponse",
    "CliVersionResponse",
    "CloneIcebergTableRequestBody",
    "CloneIcebergTableRequestBodyParam",
    "CodeAbortResponse",
    "CodeAlwaysAllowedDto",
    "CodeAlwaysAllowedDtoLiteral",
    "CodeBlockedDestination",
    "CodeChange",
    "CodeChangedFile",
    "CodeChanges",
    "CodeCommandKind",
    "CodeCommandKindLiteral",
    "CodeContextUsage",
    "CodeEditQueuedMessageRequest",
    "CodeEditQueuedMessageRequestParam",
    "CodeFileContent",
    "CodeFileEntry",
    "CodeHandoffInput",
    "CodeHandoffInputParam",
    "CodeMessage",
    "CodeMessageAuthor",
    "CodeNetworkAccessDto",
    "CodeNetworkAccessDtoLiteral",
    "CodeNetworkDto",
    "CodeNetworkDtoParam",
    "CodeOwnerDto",
    "CodePermissionModeDto",
    "CodePermissionModeDtoLiteral",
    "CodePrincipalKindDto",
    "CodePrincipalKindDtoLiteral",
    "CodeProfileResponse",
    "CodeProfileSharingDto",
    "CodeProfileSharingDtoLiteral",
    "CodePullRequestRequest",
    "CodePullRequestRequestParam",
    "CodePullRequestResponse",
    "CodeQueueWait",
    "CodeQueueWaitLiteral",
    "CodeQueuedAttachment",
    "CodeQueuedMessage",
    "CodeRepositoryDto",
    "CodeRepositoryInput",
    "CodeRepositoryInputParam",
    "CodeRepositoryProviderDto",
    "CodeRepositoryProviderDtoLiteral",
    "CodeSandboxSizeDto",
    "CodeSandboxSizeDtoLiteral",
    "CodeSecretRefDto",
    "CodeSecretRefDtoParam",
    "CodeSecretScopeDto",
    "CodeSecretScopeDtoLiteral",
    "CodeSecretVariableDto",
    "CodeSecretVariableDtoParam",
    "CodeSendMessageRequest",
    "CodeSendMessageRequestParam",
    "CodeSendMessageResponse",
    "CodeSessionAccessDto",
    "CodeSessionActionLog",
    "CodeSessionActivityDto",
    "CodeSessionActivityDtoLiteral",
    "CodeSessionConditionDto",
    "CodeSessionNetwork",
    "CodeSessionPhaseDto",
    "CodeSessionPhaseDtoLiteral",
    "CodeSessionPurposeDto",
    "CodeSessionPurposeDtoLiteral",
    "CodeSessionResources",
    "CodeSessionResponse",
    "CodeSessionScope",
    "CodeSessionScopeLiteral",
    "CodeSessionSummary",
    "CodeSetupDto",
    "CodeSetupStateDto",
    "CodeSetupStateDtoLiteral",
    "CodeSlashCommand",
    "CodeTitleSourceDto",
    "CodeTitleSourceDtoLiteral",
    "CodeUnregisteredDto",
    "CodeUnregisteredState",
    "CodeUnregisteredStateLiteral",
    "CodeVariableDto",
    "CodeVariableDtoParam",
    "CodeVisibilityDto",
    "CodeVisibilityDtoLiteral",
    "CollectorState",
    "CollectorStateLiteral",
    "CollectorStatus",
    "CommitRequest",
    "CommitRequestParam",
    "CommitResponse",
    "Comparator",
    "ComparatorLiteral",
    "CompleteManagedPostgresqlImportUploadRequestBody",
    "CompleteManagedPostgresqlImportUploadRequestBodyParam",
    "CompleteMultipartUploadRequest",
    "CompleteMultipartUploadRequestParam",
    "CompletedPartInfo",
    "CompletedPartInfoParam",
    "ComputeDockCrdPartition",
    "ComputeDockCrdSpecResponse",
    "ComputeDockPartitionStatus",
    "ComputeDockResponse",
    "ComputeEngineInput",
    "ComputeEngineInputLiteral",
    "Condition",
    "ConditionParam",
    "ConditionKind",
    "ConditionKindLiteral",
    "ConditionPrincipalAttributeEqualsVariant",
    "ConditionPrincipalAttributeEqualsVariantParam",
    "ConditionRequestAttributeEqualsVariant",
    "ConditionRequestAttributeEqualsVariantParam",
    "ConditionView",
    "Confidence",
    "ConfidenceLiteral",
    "ConfidenceAssessment",
    "ConfigAppliedState",
    "ConfigAppliedStateLiteral",
    "ConfigAppliedView",
    "ConfigurationModel",
    "ConfigurationModelLiteral",
    "ConnectorDescriptorResponse",
    "ConsoleAuthzDecisionLog",
    "ConsoleConfigFeatureFlag",
    "ConsoleConfigFeatureFlagLiteral",
    "ConsoleSessionPhase",
    "ConsoleSessionPhaseLiteral",
    "ContainerAppArgocdResponse",
    "ContainerAppArgocdState",
    "ContainerAppArgocdStateLiteral",
    "ContainerAppCrdSpecResponse",
    "ContainerAppImageSyncedLog",
    "ContainerAppMetrics",
    "ContainerAppMetricsParam",
    "ContainerAppPlatformUrlResponse",
    "ContainerAppPodInfo",
    "ContainerAppPortInput",
    "ContainerAppPortInputParam",
    "ContainerAppPortResponse",
    "ContainerAppResponse",
    "ContainerAppUsageDto",
    "ContainerAppVolumeUsageDto",
    "ContainerAppVolumesResponse",
    "ContainerAppsUsageResponse",
    "ContainerRow",
    "ContextProviderResponse",
    "ContextualRestrictionResponse",
    "CopilotGenerateRequest",
    "CopilotGenerateRequestParam",
    "CopilotGenerateResponse",
    "CopilotRepairContext",
    "CopilotRepairContextParam",
    "CopilotTurn",
    "CopilotTurnParam",
    "CopilotWidgetProposal",
    "CopyDestinationConfig",
    "CopyDestinationConfigParam",
    "CopyDestinationConfigDataContainerVariant",
    "CopyDestinationConfigDataContainerVariantParam",
    "CopyDestinationConfigExternalS3Variant",
    "CopyDestinationConfigExternalS3VariantParam",
    "CopyDestinationConfigHarborBucketVariant",
    "CopyDestinationConfigHarborBucketVariantParam",
    "CopyS3SourceConfig",
    "CopyS3SourceConfigParam",
    "CopyS3SourceConfigDataContainerVariant",
    "CopyS3SourceConfigDataContainerVariantParam",
    "CopyS3SourceConfigExternalS3Variant",
    "CopyS3SourceConfigExternalS3VariantParam",
    "CopyS3SourceConfigHarborBucketVariant",
    "CopyS3SourceConfigHarborBucketVariantParam",
    "CopySourceConfig",
    "CopySourceConfigParam",
    "CountRefRequest",
    "CountRefRequestParam",
    "CountSecretsResponse",
    "CoverageAttempt",
    "CoverageStatus",
    "CoverageStatusLiteral",
    "CoverageUnit",
    "CrdOwner",
    "CrdOwnerGitopsVariant",
    "CrdOwnerPipelineVariant",
    "CrdOwnerUiVariant",
    "CrdOwnerUnknownVariant",
    "CrdStatusSnapshot",
    "CreateAccessRequestBody",
    "CreateAccessRequestBodyParam",
    "CreateActionTypeRequest",
    "CreateActionTypeRequestParam",
    "CreateAiAgentRequest",
    "CreateAiAgentRequestParam",
    "CreateAirflowConnectionRequest",
    "CreateAirflowConnectionRequestParam",
    "CreateAirflowCrdRequestBody",
    "CreateAirflowCrdRequestBodyParam",
    "CreateApiKeyRequest",
    "CreateApiKeyRequestParam",
    "CreateApiKeyResponse",
    "CreateAppInstanceCrdRequestBody",
    "CreateAppInstanceCrdRequestBodyParam",
    "CreateBackupTargetCrdRequestBody",
    "CreateBackupTargetCrdRequestBodyParam",
    "CreateCodeSessionRequest",
    "CreateCodeSessionRequestParam",
    "CreateComputeDockCrdRequestBody",
    "CreateComputeDockCrdRequestBodyParam",
    "CreateConnectorIngestRequest",
    "CreateConnectorIngestRequestParam",
    "CreateContainerAppCrdRequestBody",
    "CreateContainerAppCrdRequestBodyParam",
    "CreateContextEnricherPipelineRequest",
    "CreateContextProviderBody",
    "CreateContextProviderBodyParam",
    "CreateContextualRestrictionBody",
    "CreateContextualRestrictionBodyParam",
    "CreateCopyPipelineRequest",
    "CreateDashboardRequest",
    "CreateDashboardRequestParam",
    "CreateDataDockCatalogRequest",
    "CreateDataDockCatalogRequestParam",
    "CreateDataDockCatalogResponse",
    "CreateDataDockRequestBody",
    "CreateDataDockRequestBodyParam",
    "CreateDecisionScanPipelineRequest",
    "CreateDevWorkstationRequest",
    "CreateDevWorkstationRequestParam",
    "CreateDomainVerificationRequestBody",
    "CreateDomainVerificationRequestBodyParam",
    "CreateFakerSchemaRequest",
    "CreateFakerSchemaRequestParam",
    "CreateFakerTableRequest",
    "CreateFakerTableRequestParam",
    "CreateFakerTableStructuredRequest",
    "CreateFakerTableStructuredRequestParam",
    "CreateFileRouterPipelineRequest",
    "CreateFileSorterRequest",
    "CreateFolderRequest",
    "CreateFolderRequestParam",
    "CreateForgejoRunnerRequest",
    "CreateForgejoRunnerRequestParam",
    "CreateGDrivePipelineRequest",
    "CreateGithubConnectionRequest",
    "CreateGithubConnectionRequestParam",
    "CreateGithubRunnerRequest",
    "CreateGithubRunnerRequestParam",
    "CreateGrantRequestBody",
    "CreateGrantRequestBodyParam",
    "CreateGroupRequestBody",
    "CreateGroupRequestBodyParam",
    "CreateHfBucketRequest",
    "CreateHfBucketRequestParam",
    "CreateHarborCrdRequestBody",
    "CreateHarborCrdRequestBodyParam",
    "CreateHfKeyValueCacheCrdRequestBody",
    "CreateHfKeyValueCacheCrdRequestBodyParam",
    "CreateHfRabbitMqCrdRequestBody",
    "CreateHfRabbitMqCrdRequestBodyParam",
    "CreateIcebergDataContainerRequestBody",
    "CreateIcebergDataContainerRequestBodyParam",
    "CreateIcebergTableMetadataRequest",
    "CreateIcebergTableMetadataRequestParam",
    "CreateIdentityProviderRequest",
    "CreateIdentityProviderRequestParam",
    "CreateInboundEmailPipelineRequest",
    "CreateInvitationRequest",
    "CreateInvitationRequestParam",
    "CreateKafkaHfServiceRequest",
    "CreateKafkaHfServiceRequestParam",
    "CreateKafkaHfTopicRequest",
    "CreateKafkaHfTopicRequestParam",
    "CreateLinkTypeRequest",
    "CreateLinkTypeRequestParam",
    "CreateLogInvestigationRequest",
    "CreateLogInvestigationRequestParam",
    "CreateManagedPostgresqlBackupCrdRequestBody",
    "CreateManagedPostgresqlBackupCrdRequestBodyParam",
    "CreateManagedPostgresqlCrdRequestBody",
    "CreateManagedPostgresqlCrdRequestBodyParam",
    "CreateManagedPostgresqlImportCrdRequestBody",
    "CreateManagedPostgresqlImportCrdRequestBodyParam",
    "CreateManagedPostgresqlUserCrdRequestBody",
    "CreateManagedPostgresqlUserCrdRequestBodyParam",
    "CreateMedallionSchemaRequest",
    "CreateMedallionSchemaRequestParam",
    "CreateModelServingRequest",
    "CreateModelServingRequestParam",
    "CreateNextflowCrdRequestBody",
    "CreateNextflowCrdRequestBodyParam",
    "CreateObjectTypeRequest",
    "CreateObjectTypeRequestParam",
    "CreateOpenDataPipelineRequest",
    "CreateOrUpdateEgressAllowlistRequest",
    "CreateOrUpdateEgressAllowlistRequestParam",
    "CreateOrganizationPolicyRequestBody",
    "CreateOrganizationPolicyRequestBodyParam",
    "CreateOrganizationRequestBody",
    "CreateOrganizationRequestBodyParam",
    "CreatePageSplitterPipelineRequest",
    "CreatePipelineRequestV2",
    "CreatePipelineRequestV2Param",
    "CreatePipelineRequestV2ContextEnricherVariant",
    "CreatePipelineRequestV2ContextEnricherVariantParam",
    "CreatePipelineRequestV2CopyVariant",
    "CreatePipelineRequestV2CopyVariantParam",
    "CreatePipelineRequestV2DecisionScanVariant",
    "CreatePipelineRequestV2DecisionScanVariantParam",
    "CreatePipelineRequestV2FileRouterVariant",
    "CreatePipelineRequestV2FileRouterVariantParam",
    "CreatePipelineRequestV2FileSorterVariant",
    "CreatePipelineRequestV2FileSorterVariantParam",
    "CreatePipelineRequestV2gDriveVariant",
    "CreatePipelineRequestV2gDriveVariantParam",
    "CreatePipelineRequestV2InboundEmailVariant",
    "CreatePipelineRequestV2InboundEmailVariantParam",
    "CreatePipelineRequestV2OpenDataVariant",
    "CreatePipelineRequestV2OpenDataVariantParam",
    "CreatePipelineRequestV2PageSplitterVariant",
    "CreatePipelineRequestV2PageSplitterVariantParam",
    "CreatePipelineRequestV2s3CopyVariant",
    "CreatePipelineRequestV2s3CopyVariantParam",
    "CreatePipelineRequestV2SharePointVariant",
    "CreatePipelineRequestV2SharePointVariantParam",
    "CreatePipelineRequestV2TrinoVariant",
    "CreatePipelineRequestV2TrinoVariantParam",
    "CreatePostgresqlDataContainerRequestBody",
    "CreatePostgresqlDataContainerRequestBodyParam",
    "CreatePropertyDefinitionRequest",
    "CreatePropertyDefinitionRequestParam",
    "CreateRedTeamScheduleRequest",
    "CreateRedTeamScheduleRequestParam",
    "CreateRefRequest",
    "CreateRefRequestParam",
    "CreateRegistryProjectRequestBody",
    "CreateRegistryProjectRequestBodyParam",
    "CreateRegistryProxyRequestBody",
    "CreateRegistryProxyRequestBodyParam",
    "CreateRoleRequestBody",
    "CreateRoleRequestBodyParam",
    "CreateS3CopyPipelineRequest",
    "CreateSavedQueryRequest",
    "CreateSavedQueryRequestParam",
    "CreateSecretRequestBody",
    "CreateSecretRequestBodyParam",
    "CreateServiceAccountCrdRequestBody",
    "CreateServiceAccountCrdRequestBodyParam",
    "CreateServiceLinkRequestBody",
    "CreateServiceLinkRequestBodyParam",
    "CreateSessionRequest",
    "CreateSessionRequestParam",
    "CreateSessionResponse",
    "CreateSftpAccountRequest",
    "CreateSftpAccountRequestParam",
    "CreateSharePointPipelineRequest",
    "CreateSignupRequestBody",
    "CreateSignupRequestBodyParam",
    "CreateSignupRequestResponse",
    "CreateSkillRegistryRequest",
    "CreateSkillRegistryRequestParam",
    "CreateSkillRequest",
    "CreateSkillRequestParam",
    "CreateSupportMessageRequest",
    "CreateSupportMessageRequestParam",
    "CreateSupportTicketRequest",
    "CreateSupportTicketRequestParam",
    "CreateTableClassificationBody",
    "CreateTableClassificationBodyParam",
    "CreateTrinoPipelineRequest",
    "CreateUser",
    "CreateUserParam",
    "CreateVirtualMachineCrdRequestBody",
    "CreateVirtualMachineCrdRequestBodyParam",
    "CreateVirtualMachineDesktopBody",
    "CreateVirtualMachineDesktopBodyParam",
    "CreateVirtualMachineUserCrdRequestBody",
    "CreateVirtualMachineUserCrdRequestBodyParam",
    "CreateVolumeBackupRequest",
    "CreateVolumeBackupRequestParam",
    "CreateVolumeCrdRequestBody",
    "CreateVolumeCrdRequestBodyParam",
    "CreateVolumeRestoreRequest",
    "CreateVolumeRestoreRequestParam",
    "CreateWorkstationTemplateRequest",
    "CreateWorkstationTemplateRequestParam",
    "CredentialLocation",
    "CredentialLocationLiteral",
    "CreditBalance",
    "CreditBudgetsResponse",
    "CreditLedgerLine",
    "CreditLedgerResponse",
    "CreditSpendByModel",
    "CreditSpendByModelResponse",
    "CustomDomainAvailabilityResponse",
    "CustomDomainDnsRecord",
    "CustomDomainHolder",
    "CustomDomainInput",
    "CustomDomainInputParam",
    "CustomDomainResponse",
    "CustomDomainTargetResponse",
    "CustomDomainTlsModeInput",
    "CustomDomainTlsModeInputLiteral",
    "CustomFlavorBoundsDto",
    "CustomLimitField",
    "CustomLimitFieldLiteral",
    "CustomMetricNamesResponse",
    "CustomMetricSeriesDto",
    "CustomMetricsQueryRequest",
    "CustomMetricsQueryRequestParam",
    "CustomMetricsQueryResponse",
    "CustomResourceInput",
    "CustomResourceInputParam",
    "CutOwner",
    "CutOwnerLiteral",
    "CveAction",
    "CveActionLiteral",
    "CveEnforcement",
    "CvePlatformPolicy",
    "CvePolicyPreset",
    "CvePolicyPresetLiteral",
    "CveRule",
    "CveRuleInput",
    "CveRuleInputParam",
    "Dashboard",
    "DashboardStatus",
    "DashboardStatusLiteral",
    "DashboardSummary",
    "DashboardVariable",
    "DashboardVariableParam",
    "DashboardVersionSummary",
    "DashboardWidget",
    "DashboardWidgetParam",
    "DataAccessBaseline",
    "DataAccessBaselineLiteral",
    "DataContainerOverview",
    "DataDock",
    "DataDockCatalogInfo",
    "DataDockCatalogKind",
    "DataDockCatalogKindLiteral",
    "DataDockExternalResponseData",
    "DataDockInternetExposureResponse",
    "DataDockKind",
    "DataDockKindExternalResponse",
    "DataDockKindExternalResponseTrinoInternalVariant",
    "DataDockKindRequest",
    "DataDockKindRequestParam",
    "DataDockKindRequestTrinoInternalVariant",
    "DataDockKindRequestTrinoInternalVariantParam",
    "DataDockKindTrinoInternalVariant",
    "DataDockResourceGroupsResponse",
    "DataDockSearchRequest",
    "DataDockSearchRequestParam",
    "DataDockSearchResponse",
    "DataDockSearchResultItem",
    "DataDockSecuritySettingsResponse",
    "DataDockStatus",
    "DataDockStatusLiteral",
    "DataDockType",
    "DataDockTypeLiteral",
    "DataVerb",
    "DataVerbLiteral",
    "DataVerbDecision",
    "DecideAccessRequestBody",
    "DecideAccessRequestBodyParam",
    "DecideSensitivity",
    "DecideSensitivityParam",
    "DecideStepConfig",
    "DecideStepConfigParam",
    "DecisionRunner",
    "DecisionRunnerLiteral",
    "DecisionServingConfig",
    "DecisionServingConfigParam",
    "DecisionSurface",
    "DecisionSurfaceLiteral",
    "DeclaredBy",
    "DeclaredExtension",
    "DeclaredKind",
    "DeclaredKindLiteral",
    "DeclaredLink",
    "DeclaredNetwork",
    "DedupingStrategy",
    "DedupingStrategyParam",
    "DefaultRetentionInput",
    "DefaultRetentionInputParam",
    "DeleteDirectoryResponse",
    "DeletePrefixResult",
    "DeletePreviewDownstream",
    "DeletePreviewResponse",
    "DeleteWarning",
    "DestinationConfig",
    "DestinationConfigParam",
    "DetachImageSourceRequest",
    "DetachImageSourceRequestParam",
    "DevWorkstationAuditStatus",
    "DevWorkstationEgressFlowsResponse",
    "DevWorkstationEgressResponse",
    "DevWorkstationMetrics",
    "DevWorkstationNetworkResponse",
    "DevWorkstationResponse",
    "DevWorkstationSetupReportResponse",
    "DevWorkstationStatusResponse",
    "DevWorkstationTranscriptEntry",
    "DigestSignature",
    "DigestSignaturesRequest",
    "DigestSignaturesRequestParam",
    "DigestSignaturesResponse",
    "DirectAccessChangeAcknowledgedLog",
    "DirectAccessChangeBypassedRuleLog",
    "DirectAccessChangePage",
    "DirectAccessChangeResponse",
    "DirectAccessChangedLog",
    "DirectChangeText",
    "DiscardRequest",
    "DiscardRequestParam",
    "DiskApplyMode",
    "DiskApplyModeLiteral",
    "DocumentKind",
    "DocumentKindLiteral",
    "DomainVerificationResponse",
    "DomainVerificationStateDto",
    "DomainVerificationStateDtoLiteral",
    "DowngradeOffer",
    "DownloadServiceAccountResponse",
    "DropReasonCount",
    "DuplicateDashboardRequest",
    "DuplicateDashboardRequestParam",
    "DynamicLabel",
    "DynamicLabelPlaceholder",
    "DynamicLabelPlaceholderParam",
    "EarlierRecoveryWindow",
    "EdgeActionBody",
    "EdgeActionBodyParam",
    "EdgeActionResponse",
    "EdgeClass",
    "EdgeClassLiteral",
    "EdgeCut",
    "EdgeLink",
    "EdgeTrafficResponse",
    "Effect",
    "EffectLiteral",
    "EffectiveDataAccessResponse",
    "EffectiveSecuritySettingsResponse",
    "EffectiveVolumeBackend",
    "EgressAllowlistResponse",
    "EgressDestinationKindDto",
    "EgressDestinationKindDtoLiteral",
    "EgressFlowSummaryDto",
    "EgressVerdictDto",
    "EgressVerdictDtoLiteral",
    "EligibilityBasis",
    "EligibilitySource",
    "EligibilityVia",
    "EligibilityViaLiteral",
    "EmailAuthPolicy",
    "EmailAuthPolicyLiteral",
    "EnableSqlEngineRequest",
    "EnableSqlEngineRequestParam",
    "EnableSqlEngineResponse",
    "EncryptionAtRest",
    "EncryptionAtRestLiteral",
    "EndingAccessRef",
    "EnforcementStatus",
    "EnforcementStatusLiteral",
    "Engine",
    "EngineLiteral",
    "EnvVarInput",
    "EnvVarInputParam",
    "EnvVarSpecResponse",
    "EnvironmentClassification",
    "EnvironmentClassificationLiteral",
    "EnvironmentClassifiedLog",
    "EnvironmentDirectoryEntry",
    "EnvironmentGovernance",
    "EnvironmentGovernanceParam",
    "EnvironmentLabel",
    "EnvironmentLabelLiteral",
    "EnvironmentMapNode",
    "EnvironmentMapResponse",
    "EnvironmentRef",
    "Evidence",
    "EvidenceItem",
    "EvidenceLink",
    "EvidenceLinkKind",
    "EvidenceLinkKindLiteral",
    "ExcludedBlock",
    "ExecuteActionRequest",
    "ExecuteActionRequestParam",
    "ExecuteRequest",
    "ExecuteRequestParam",
    "Execution",
    "ExplainAccessBody",
    "ExplainAccessBodyParam",
    "ExplainReason",
    "ExplainReasonLiteral",
    "ExposedTableRef",
    "ExposedTableRefParam",
    "ExposureMode",
    "ExposureModeLiteral",
    "ExtensionCatalogItem",
    "ExtensionChain",
    "ExtensionEnsure",
    "ExtensionEnsureLiteral",
    "ExtensionPhase",
    "ExtensionPhaseLiteral",
    "ExtensionRequestItem",
    "ExtensionRequestItemParam",
    "ExtensionStatus",
    "ExternalS3Bucket",
    "ExternalS3BucketParam",
    "FakerFieldType",
    "FakerSchemaOverview",
    "FakerTableFieldOptions",
    "FakerTableFieldOptionsParam",
    "FakerTableFields",
    "FakerTableFieldsParam",
    "FakerTableOverview",
    "FakerTableTemplate",
    "FeatureRequest",
    "FeatureRequestParam",
    "FileContent",
    "FileImportResult",
    "FileMountInput",
    "FileMountInputParam",
    "FileMountResponse",
    "FileMountSourceInput",
    "FileMountSourceInputParam",
    "FileMountSourceInputInlineVariant",
    "FileMountSourceInputInlineVariantParam",
    "FileMountSourceInputSecretManagerVariant",
    "FileMountSourceInputSecretManagerVariantParam",
    "FileMountSourceResponse",
    "FileMountSourceResponseInlineVariant",
    "FileMountSourceResponseSecretManagerVariant",
    "FilePreview",
    "FileSorterDestinationConfig",
    "FileSorterDestinationConfigParam",
    "FileSorterRoutingConfig",
    "FileSorterRoutingConfigParam",
    "FileSorterSourceConfig",
    "FileSorterSourceConfigParam",
    "FileSorterSourceConfigDataContainerVariant",
    "FileSorterSourceConfigDataContainerVariantParam",
    "FileSorterSourceConfigExternalS3Variant",
    "FileSorterSourceConfigExternalS3VariantParam",
    "FileSorterSourceConfigHarborBucketVariant",
    "FileSorterSourceConfigHarborBucketVariantParam",
    "Finding",
    "FindingFilter",
    "FindingFilterParam",
    "FixTarget",
    "FixTargetLiteral",
    "FixableCounts",
    "FlowDirection",
    "FlowDirectionLiteral",
    "FlowVerdict",
    "FlowVerdictLiteral",
    "FollowUpLogInvestigationRequest",
    "FollowUpLogInvestigationRequestParam",
    "ForgeAlignmentResponse",
    "ForgejoRepoEntry",
    "ForgejoRunnerResponse",
    "ForgejoRunnerStatusResponse",
    "ForkCodeSessionRequest",
    "ForkCodeSessionRequestParam",
    "GDriveExtractionConfig",
    "GDriveExtractionConfigParam",
    "GDriveExtractionType",
    "GDriveExtractionTypeLiteral",
    "GDriveSourceConfig",
    "GDriveSourceConfigParam",
    "GcStatusResponse",
    "GenerateOntologyRequest",
    "GenerateOntologyRequestParam",
    "GetConsoleConfigResponse",
    "GetFakerFieldTypesResponse",
    "GetFakerSchemaResponse",
    "GetFakerTableResponse",
    "GetFakerTablesResponse",
    "GetRunResponse",
    "GitDiff",
    "GitFileStatus",
    "GitImageSource",
    "GitImageSourceParam",
    "GitProvider",
    "GitProviderLiteral",
    "GitRef",
    "GitRefParam",
    "GitRefBranchVariant",
    "GitRefBranchVariantParam",
    "GitRefTagVariant",
    "GitRefTagVariantParam",
    "GitRepoStatus",
    "GithubConnectionCredentialDto",
    "GithubConnectionCredentialDtoParam",
    "GithubConnectionCredentialDtoGithubAppVariant",
    "GithubConnectionCredentialDtoGithubAppVariantParam",
    "GithubConnectionCredentialDtoPatVariant",
    "GithubConnectionCredentialDtoPatVariantParam",
    "GithubConnectionResponse",
    "GithubConnectionTarget",
    "GithubConnectionTargetKind",
    "GithubConnectionTargetKindLiteral",
    "GithubRunnerEgressModeDto",
    "GithubRunnerEgressModeDtoLiteral",
    "GithubRunnerPoolEgressFlowsResponse",
    "GithubRunnerResponse",
    "GithubRunnerScope",
    "GithubRunnerScopeParam",
    "GithubRunnerScopeOrgVariant",
    "GithubRunnerScopeOrgVariantParam",
    "GithubRunnerScopeRepoVariant",
    "GithubRunnerScopeRepoVariantParam",
    "GithubRunnerStatusResponse",
    "GpuAvailabilityResponse",
    "GpuConsumerView",
    "GpuFleetSummary",
    "GpuNodeView",
    "GpuResourcesResponse",
    "Grant",
    "Group",
    "GroupMember",
    "GroupRef",
    "HfBucketDetail",
    "HfBucketView",
    "Harbor",
    "HarborBudgetCell",
    "HarborBudgetResponse",
    "HarborBudgetView",
    "HarborBudgetsResponse",
    "HarborNetworkIsolationResponse",
    "HarborPosture",
    "HarborRef",
    "HarborStorageBindingView",
    "HarborStorageBudget",
    "HarborStorageBudgetParam",
    "HealthThresholds",
    "HelmConversionBranchPushedLog",
    "HelmConversionDeliveryAttemptedLog",
    "HelmConversionDeliveryFailedLog",
    "HelmConversionDeliveryOutcome",
    "HelmConversionDeliveryOutcomeLiteral",
    "HelmConversionDeliveryResponse",
    "HelmConversionEngine",
    "HelmConversionEngineLiteral",
    "HelmConversionInferenceKeyKind",
    "HelmConversionInferenceKeyKindLiteral",
    "HelmConversionLedgerEntry",
    "HelmConversionLedgerResponse",
    "HelmConversionLedgerSecret",
    "HelmConversionMaskedValue",
    "HelmConversionObjectRef",
    "HelmConversionPullRequestOpenedLog",
    "HelmConversionPullRequestsConsentLog",
    "HelmConversionPullRequestsRequest",
    "HelmConversionPullRequestsRequestParam",
    "HelmConversionRenderResponse",
    "HelmConversionRepositoryDeletedLog",
    "HelmConversionRepositoryRegisteredLog",
    "HelmConversionRepositoryResponse",
    "HelmConversionRunCancelledLog",
    "HelmConversionRunFailureReason",
    "HelmConversionRunFailureReasonLiteral",
    "HelmConversionRunFileResponse",
    "HelmConversionRunResponse",
    "HelmConversionRunStartedLog",
    "HelmConversionRunState",
    "HelmConversionRunStateLiteral",
    "HelmConversionSettingsResponse",
    "HelmConversionSettingsUpdatedLog",
    "HelmConversionUsageResponse",
    "HelmConversionValidationError",
    "HelmConversionValidationErrors",
    "HfCollumn",
    "HfDataType",
    "HfDataTypeLiteral",
    "HfKeyValueCacheCrdSpecResponse",
    "HfKeyValueCacheResponse",
    "HfRabbitMqCrdSpecResponse",
    "HfRabbitMqResponse",
    "HfTable",
    "HfVolumeAttachmentState",
    "HfVolumeAttachmentStateLiteral",
    "HfVolumePhase",
    "HfVolumePhaseLiteral",
    "HistogramBucketDto",
    "HoldersSummary",
    "IcebergColumnDefinition",
    "IcebergColumnDefinitionParam",
    "IcebergConnectorDataContainer",
    "IcebergHealthReport",
    "IcebergHealthScan",
    "IcebergHealthSummary",
    "IcebergOptimizeConfig",
    "IcebergOptimizeRun",
    "IcebergOptimizeRunsPage",
    "IcebergOptimizeSummary",
    "IcebergSchemaMetadata",
    "IcebergTableHealth",
    "IcebergTableMetadata",
    "IcebergTableResponseData",
    "IdentityProvider",
    "IdentityProviderKind",
    "IdentityProviderKindLiteral",
    "IdentityProviderList",
    "ImagePosture",
    "ImageRef",
    "ImageScan",
    "ImageScanDetail",
    "ImageSource",
    "ImageSourceParam",
    "ImageSourceError",
    "ImageSourceStatus",
    "ImageSourceSyncsPage",
    "ImapTransportConfig",
    "ImpactKey",
    "ImpactScope",
    "ImportApiExtraFilter",
    "ImportApiExtraFilterParam",
    "ImportColumnType",
    "ImportColumnTypeLiteral",
    "ImportFileFormat",
    "ImportFileFormatLiteral",
    "ImportSamlMetadataRequest",
    "ImportSamlMetadataRequestParam",
    "ImportedColumn",
    "InboundEmailDestinationConfig",
    "InboundEmailDestinationConfigParam",
    "InboundEmailDestinationConfigDataContainerVariant",
    "InboundEmailDestinationConfigDataContainerVariantParam",
    "InboundEmailDestinationConfigExternalS3Variant",
    "InboundEmailDestinationConfigExternalS3VariantParam",
    "InboundEmailDestinationConfigHarborBucketVariant",
    "InboundEmailDestinationConfigHarborBucketVariantParam",
    "InboundEmailExtractionConfig",
    "InboundEmailExtractionConfigParam",
    "InboundEmailSecurityConfig",
    "InboundEmailSecurityConfigParam",
    "InboundEmailSourceConfig",
    "InboundEmailSourceConfigParam",
    "InboundEmailSourceConfigImapVariant",
    "InboundEmailSourceConfigImapVariantParam",
    "InitContainerInput",
    "InitContainerInputParam",
    "InitContainerResponse",
    "InstallMedia",
    "InstallMediaLiteral",
    "InstancePage",
    "InstanceUsageDto",
    "InternetExposureState",
    "InternetExposureStateLiteral",
    "InvalidatedApprovalView",
    "InvalidationReason",
    "InvalidationReasonLiteral",
    "InventoryCounts",
    "InventoryFilter",
    "InventoryFilterLiteral",
    "InvestigationConfidence",
    "InvestigationConfidenceLiteral",
    "InvestigationResourceKind",
    "InvestigationResourceKindLiteral",
    "InvestigationSubject",
    "InvestigationSubjectParam",
    "InvestigationSubjectContainerAppVariant",
    "InvestigationSubjectContainerAppVariantParam",
    "InvestigationSubjectManagedPostgresqlVariant",
    "InvestigationSubjectManagedPostgresqlVariantParam",
    "InvestigationSubjectOrganizationVariant",
    "InvestigationSubjectOrganizationVariantParam",
    "InvestigationSubjectView",
    "InvitationDelivery",
    "InvitationDeliveryLiteral",
    "InvitationEmailStatus",
    "InvitationEmailStatusLiteral",
    "InvitationIdentityProvider",
    "InvitationKind",
    "InvitationKindLiteral",
    "InvitationLink",
    "InvitationPreview",
    "IssueS3KeyRequest",
    "IssueS3KeyRequestParam",
    "IssueScopedS3KeyRequest",
    "IssueScopedS3KeyRequestParam",
    "IssuedInvitation",
    "IssuedS3Key",
    "IssuedScopedS3Key",
    "KafkaConsumerGroup",
    "KafkaHfServiceResponse",
    "KafkaHfTopicResponse",
    "KafkaMetadata",
    "KafkaTopicInfo",
    "KpiThreshold",
    "KpiThresholdParam",
    "Label",
    "LabelTypeDynamicVariant",
    "LabelTypeDynamicVariantParam",
    "LabelTypeStaticVariant",
    "LabelTypeStaticVariantParam",
    "LaunchNextflowRunRequestBody",
    "LaunchNextflowRunRequestBodyParam",
    "LifecycleExpirationInput",
    "LifecycleExpirationInputParam",
    "LifecycleFilterInput",
    "LifecycleFilterInputParam",
    "LifecycleRuleAudit",
    "LifecycleRuleInput",
    "LifecycleRuleInputParam",
    "LifecycleRuleStatusInput",
    "LifecycleRuleStatusInputLiteral",
    "LifecycleTransitionInput",
    "LifecycleTransitionInputParam",
    "LiftAgentVerdictBody",
    "LiftAgentVerdictBodyParam",
    "LimitSource",
    "LimitSourceLiteral",
    "LinkForgejoCredentialRequest",
    "LinkForgejoCredentialRequestParam",
    "LinkForgejoCredentialResponse",
    "LinkPort",
    "LinkType",
    "ListAuditLogItem",
    "ListChangelogsResponse",
    "ListConnectorsResponse",
    "ListContextProvidersResponse",
    "ListContextualRestrictionsResponse",
    "ListMyVirtualDesktopsResponse",
    "ListQuotaProfilesResponse",
    "ListRolesResponseData",
    "ListRunsResponse",
    "ListSecretsResponse",
    "ListSecurityDecisionsResponse",
    "ListServiceAccountsResponseData",
    "ListTableClassificationsResponse",
    "ListUserAttributesResponse",
    "LiveAuditLog",
    "LlmKeyLimit",
    "LlmKeyLimitParam",
    "LlmKeyLimitBudgetVariant",
    "LlmKeyLimitBudgetVariantParam",
    "LlmKeyLimitRateVariant",
    "LlmKeyLimitRateVariantParam",
    "LlmKeyLimitRequest",
    "LlmKeyLimitRequestParam",
    "LoadCell",
    "LocalCheck",
    "LogEntryDto",
    "LogInvestigationAction",
    "LogInvestigationActionLiteral",
    "LogInvestigationEvent",
    "LogInvestigationEventMaskedTotalVariant",
    "LogInvestigationEventReconnectVariant",
    "LogInvestigationEventResultVariant",
    "LogInvestigationEventRunStatusVariant",
    "LogInvestigationEventStepFinishedVariant",
    "LogInvestigationEventStepStartedVariant",
    "LogInvestigationEventUserMessageVariant",
    "LogInvestigationFeedbackRequest",
    "LogInvestigationFeedbackRequestParam",
    "LogInvestigationLog",
    "LogInvestigationResponse",
    "LogInvestigationResult",
    "LogInvestigationResultFoundVariant",
    "LogInvestigationResultInconclusiveVariant",
    "LogInvestigationSummary",
    "LogLevel",
    "LogLevelLiteral",
    "LogSourceDto",
    "LogStream",
    "LogStreamLiteral",
    "LogView",
    "LogViewParam",
    "LogsInclude",
    "LogsIncludeLiteral",
    "LogsPartsDto",
    "ManagedMailConfigResponse",
    "ManagedPostgresqlBackupCrdResponse",
    "ManagedPostgresqlBackupResponse",
    "ManagedPostgresqlBackupsPage",
    "ManagedPostgresqlCrdSpecResponse",
    "ManagedPostgresqlExtensionsResponse",
    "ManagedPostgresqlImportCompression",
    "ManagedPostgresqlImportCompressionLiteral",
    "ManagedPostgresqlImportCondition",
    "ManagedPostgresqlImportCrdResponse",
    "ManagedPostgresqlImportCreatedLog",
    "ManagedPostgresqlImportFormat",
    "ManagedPostgresqlImportFormatLiteral",
    "ManagedPostgresqlImportPhase",
    "ManagedPostgresqlImportPhaseLiteral",
    "ManagedPostgresqlImportResponse",
    "ManagedPostgresqlImportUpload",
    "ManagedPostgresqlImportUploadMultipartVariant",
    "ManagedPostgresqlImportUploadSimpleVariant",
    "ManagedPostgresqlImportsPage",
    "ManagedPostgresqlResponse",
    "ManagedPostgresqlUserCrdSpecResponse",
    "ManagedPostgresqlUserResponse",
    "ManifestOutcome",
    "ManifestOutcomeLiteral",
    "ManifestResult",
    "ManifestsAppliedLog",
    "MapBadge",
    "MaskedCount",
    "MatchedFinding",
    "MatchingTag",
    "MatrixAutoJoinDto",
    "MatrixAutoJoinDtoLiteral",
    "MatrixBotBody",
    "MatrixBotBodyParam",
    "MatrixBotDto",
    "MatrixBotPhase",
    "MatrixBotPhaseLiteral",
    "MatrixBotPreset",
    "MatrixBotPresetLiteral",
    "MatrixBotReloginRequestedLog",
    "MatrixBotRoomDto",
    "MatrixBotRoomState",
    "MatrixBotRoomStateLiteral",
    "MatrixBotStatusDto",
    "MatrixChannelBody",
    "MatrixChannelBodyParam",
    "MatrixChannelDto",
    "MatrixPresetDto",
    "MatrixPresetDtoLiteral",
    "MatrixUnencryptedRoomsDto",
    "MatrixUnencryptedRoomsDtoLiteral",
    "McpToolCallLog",
    "McpToolCallOutcome",
    "McpToolCallOutcomeLiteral",
    "MedallionTier",
    "MedallionTierLiteral",
    "MessageAttachment",
    "MessageAttachmentParam",
    "MessageAuthorKind",
    "MessageAuthorKindLiteral",
    "MessagePart",
    "MessagePartFileVariant",
    "MessagePartPatchVariant",
    "MessagePartReasoningVariant",
    "MessagePartTextVariant",
    "MessagePartToolVariant",
    "MessageRetry",
    "MessageRole",
    "MessageRoleLiteral",
    "MetadataStorageConfig",
    "MetadataStorageConfigParam",
    "MetricPanelDto",
    "MetricPointDto",
    "MetricSeriesDto",
    "MetricsRange",
    "MetricsRangeLiteral",
    "MirrorBody",
    "MirrorBodyParam",
    "MirrorImageBody",
    "MirrorImageBodyParam",
    "MirrorRunResponse",
    "MirrorStateResponse",
    "ModelCatalogResponse",
    "ModelConfig",
    "ModelOption",
    "ModelOwner",
    "ModelOwnerLiteral",
    "ModelProtocol",
    "ModelProtocolLiteral",
    "ModelResources",
    "ModelRuntime",
    "ModelRuntimeLiteral",
    "ModelServiceClass",
    "ModelServingPhase",
    "ModelServingPhaseLiteral",
    "ModelServingResponse",
    "ModelType",
    "ModelTypeLiteral",
    "ModelUsage",
    "ModelUsageTimePoint",
    "MoveWorkstationPathRequest",
    "MoveWorkstationPathRequestParam",
    "MultipartPartUrl",
    "NarrowAccessRequestBody",
    "NarrowAccessRequestBodyParam",
    "NetworkCondition",
    "NetworkConditionLiteral",
    "NetworkDirection",
    "NetworkDirectionLiteral",
    "NetworkEdge",
    "NetworkEdgeAuditLog",
    "NetworkIsolationView",
    "NetworkIsolationViewLiteral",
    "NetworkMapResponse",
    "NetworkNode",
    "NetworkNodeKind",
    "NetworkNodeKindLiteral",
    "NetworkProtocol",
    "NetworkProtocolLiteral",
    "NetworkVerdict",
    "NetworkVerdictLiteral",
    "NextAction",
    "NextActionKeepDiggingVariant",
    "NextActionWidenWindowVariant",
    "NextflowCrdResponse",
    "NextflowCrdStatusResponse",
    "NextflowDefaultsResponse",
    "NextflowEgressRequest",
    "NextflowEgressRequestParam",
    "NextflowHeadRequest",
    "NextflowHeadRequestParam",
    "NextflowPodRole",
    "NextflowPodRoleLiteral",
    "NextflowResponse",
    "NextflowRunCountsResponse",
    "NextflowRunDetailResponse",
    "NextflowRunResponse",
    "NextflowRunTaskResponse",
    "NextflowScmPlatform",
    "NextflowScmPlatformLiteral",
    "NextflowScmRequest",
    "NextflowScmRequestParam",
    "NextflowStorageRequest",
    "NextflowStorageRequestParam",
    "NextflowTaskQuotaRequest",
    "NextflowTaskQuotaRequestParam",
    "NodeTier",
    "NodeTierLiteral",
    "NoncurrentVersionExpirationInput",
    "NoncurrentVersionExpirationInputParam",
    "NoncurrentVersionTransitionInput",
    "NoncurrentVersionTransitionInputParam",
    "NormalizedMessage",
    "NotificationChannelDto",
    "NoulCriteria",
    "NoulCriteriaParam",
    "OpaDecisionLog",
    "ObjectDeleteFailure",
    "ObjectInstance",
    "ObjectLockInput",
    "ObjectLockInputParam",
    "ObjectLockModeInput",
    "ObjectLockModeInputLiteral",
    "ObjectStorageOwnerKeyRevealedLog",
    "ObjectStorageReplicatedLog",
    "ObjectStorageUsageCollectedLog",
    "ObjectType",
    "ObjectTypeWithProperties",
    "ObservedFlow",
    "ObservedFlows",
    "OciRegistryAuth",
    "OciRegistryConfigValue",
    "OcrProviderConfig",
    "OcrProviderConfigParam",
    "OcrProviderConfigLocalVariant",
    "OcrProviderConfigLocalVariantParam",
    "OcrProviderConfigMistralVariant",
    "OcrProviderConfigMistralVariantParam",
    "OffPeakMode",
    "OffPeakModeLiteral",
    "OffPeakState",
    "OffPeakWindow",
    "OntologyProposal",
    "OntologyProposalParam",
    "OpenDataCatalogResponse",
    "OpenDataColumnResponse",
    "OpenDataDatasetResponse",
    "OpenDataSourceConfig",
    "OpenDataSourceConfigParam",
    "OpenRequestRefView",
    "OpenVirtualDesktopSessionResponse",
    "OptionAvailability",
    "Org",
    "OrgAiUsageGroupBy",
    "OrgAiUsageGroupByLiteral",
    "OrgCvePolicyView",
    "OrgFeature",
    "OrgFeatureLiteral",
    "OrgFeatureState",
    "OrgFeaturesResponse",
    "OrgPosture",
    "OrgRef",
    "OrgRescanRequestBody",
    "OrgRescanRequestBodyParam",
    "OrgSecurityPoliciesResponse",
    "OrgSecurityPolicyState",
    "OrgSecuritySettingsResponse",
    "OrgStorageView",
    "OrgUserAttributesResponse",
    "OrgWorkloadScanSettingsResponse",
    "OrganizationInvitation",
    "OrganizationOverviewResponse",
    "OrganizationPolicy",
    "OrganizationQuotaResponse",
    "OrganizationWorkloadView",
    "OwnUsageCell",
    "PanelKind",
    "PanelKindLiteral",
    "PartStatus",
    "PartStatusLiteral",
    "PartitionInput",
    "PartitionInputParam",
    "PatchAirflowConnectionRequest",
    "PatchAirflowConnectionRequestParam",
    "PatchAirflowCrdRequestBody",
    "PatchAirflowCrdRequestBodyParam",
    "PatchAppInstanceRequestBody",
    "PatchAppInstanceRequestBodyParam",
    "PatchBackupTargetCrdRequestBody",
    "PatchBackupTargetCrdRequestBodyParam",
    "PatchComputeDockCrdRequestBody",
    "PatchComputeDockCrdRequestBodyParam",
    "PatchComputeDockCrdResponse",
    "PatchContainerAppCrdRequestBody",
    "PatchContainerAppCrdRequestBodyParam",
    "PatchContainerAppRequestBody",
    "PatchContainerAppRequestBodyParam",
    "PatchHfBucketRequest",
    "PatchHfBucketRequestParam",
    "PatchHarborStorageBindingRequest",
    "PatchHarborStorageBindingRequestParam",
    "PatchHfKeyValueCacheCrdRequestBody",
    "PatchHfKeyValueCacheCrdRequestBodyParam",
    "PatchHfRabbitMqCrdRequestBody",
    "PatchHfRabbitMqCrdRequestBodyParam",
    "PatchManagedPostgresqlCrdRequestBody",
    "PatchManagedPostgresqlCrdRequestBodyParam",
    "PatchManagedPostgresqlUserCrdRequestBody",
    "PatchManagedPostgresqlUserCrdRequestBodyParam",
    "PatchModelServingRequest",
    "PatchModelServingRequestParam",
    "PatchNextflowCrdRequestBody",
    "PatchNextflowCrdRequestBodyParam",
    "PatchOrgStorageRequest",
    "PatchOrgStorageRequestParam",
    "PatchSftpAccountRequest",
    "PatchSftpAccountRequestParam",
    "PatchSftpSettingsRequest",
    "PatchSftpSettingsRequestParam",
    "PatchVirtualMachineCrdRequestBody",
    "PatchVirtualMachineCrdRequestBodyParam",
    "PatchVolumeCrdRequestBody",
    "PatchVolumeCrdRequestBodyParam",
    "PauseReason",
    "PauseReasonLiteral",
    "PendingPermission",
    "PendingQuestion",
    "PermissionAction",
    "PermissionActionLiteral",
    "PermissionCatalogEntry",
    "PermissionKey",
    "PermissionKeyLiteral",
    "PermissionLevel",
    "PermissionLevelLiteral",
    "PermissionPolicyView",
    "PermissionReply",
    "PermissionReplyLiteral",
    "PermissionReplyRequest",
    "PermissionReplyRequestParam",
    "PermissionRequest",
    "PermissionRequestParam",
    "PermissionTarget",
    "PermissionTargetParam",
    "PermissionTargetPermissionVariant",
    "PermissionTargetPermissionVariantParam",
    "PermissionTargetRoleVariant",
    "PermissionTargetRoleVariantParam",
    "PersistenceAccess",
    "PersistenceAccessLiteral",
    "PersistenceInput",
    "PersistenceInputParam",
    "PersistenceResponse",
    "PersonName",
    "PersonRef",
    "PersonView",
    "PipelineDetailField",
    "PipelineDetailGroup",
    "PipelineDetailResponse",
    "PipelineFieldReference",
    "PipelineFieldReferenceBucketVariant",
    "PipelineFieldReferenceCredentialVariant",
    "PipelineFieldReferenceSharedModelVariant",
    "PipelineFieldReferenceTableVariant",
    "PipelineMetadata",
    "PipelineMetadataParam",
    "PipelineResponseData",
    "PipelineRun",
    "PipelineRunStatus",
    "PipelineRunStatusLiteral",
    "PipelineStats",
    "PipelineStatusFilter",
    "PipelineStatusFilterLiteral",
    "PipelineType",
    "PipelineTypeLiteral",
    "PipelineTypeCount",
    "PipelinesPage",
    "PipelinesStats",
    "PitrRequest",
    "PitrRequestParam",
    "PlacementDefaultItem",
    "PlacementDefaults",
    "PlacementEditDto",
    "PlacementEditDtoParam",
    "PlacementGroupDefault",
    "PlacementGroupListing",
    "PlacementGroupOption",
    "PlacementProduct",
    "PlacementProductLiteral",
    "PlacementSource",
    "PlacementSourceLiteral",
    "PlannedEffect",
    "PlannedEffectLiteral",
    "PlannedWrite",
    "Platform",
    "PlatformAdminActionLog",
    "PlatformRole",
    "PlatformRoleLiteral",
    "PlatformUplinkAction",
    "PlatformUplinkActionLiteral",
    "PlatformUplinkActorKind",
    "PlatformUplinkActorKindLiteral",
    "PlatformUplinkEventLog",
    "PolicyMode",
    "PolicyModeLiteral",
    "PolicyPreset",
    "PolicyPresetLiteral",
    "PortForwardEndReason",
    "PortForwardEndReasonLiteral",
    "PortForwardLog",
    "PortForwardPhase",
    "PortForwardPhaseLiteral",
    "PortForwardPrincipalKind",
    "PortForwardPrincipalKindLiteral",
    "PortProtocol",
    "PortProtocolLiteral",
    "PostMessageRequest",
    "PostMessageRequestParam",
    "PostgresqlConnectorDetail",
    "PrChecks",
    "PrChecksLiteral",
    "PrRequest",
    "PrRequestParam",
    "PrResponse",
    "PrSummary",
    "PrepareArchiveImportRequest",
    "PrepareArchiveImportRequestParam",
    "PrepareArchiveImportResponse",
    "PrepareArchiveImportResponseMultipartVariant",
    "PrepareArchiveImportResponseSimpleVariant",
    "PrepareManagedPostgresqlImportUploadRequestBody",
    "PrepareManagedPostgresqlImportUploadRequestBodyParam",
    "PrepareManagedPostgresqlImportUploadResponse",
    "PreviewImageSourceRequest",
    "PreviewImageSourceRequestParam",
    "PreviewImageSourceResponse",
    "PreviewOutcome",
    "PreviewOutcomeLiteral",
    "PreviewPort",
    "PreviewPortsResponse",
    "PreviewPosture",
    "PreviewPostureLiteral",
    "PrincipalRef",
    "PrincipalUsage",
    "PrincipalUsageTimePoint",
    "PriorStatus",
    "PriorStatusLiteral",
    "PropertyDefinition",
    "ProposedLinkType",
    "ProposedLinkTypeParam",
    "ProposedObjectType",
    "ProposedObjectTypeParam",
    "ProposedProperty",
    "ProposedPropertyParam",
    "PublicSignupPageCopy",
    "PublicSignupPageSettings",
    "PublicSignupSizeOption",
    "PurgeLogInvestigationsResponse",
    "PutArgocdConnectionRequest",
    "PutArgocdConnectionRequestParam",
    "QueryHistoryEntry",
    "QueryHistoryPage",
    "QueryResult",
    "QueryResultColumn",
    "QueryRun",
    "QueryRunError",
    "QueryRunStatus",
    "QueryRunStatusLiteral",
    "QuestionInfo",
    "QuestionOption",
    "QuestionReplyRequest",
    "QuestionReplyRequestParam",
    "QuotaCapacityDimension",
    "QuotaCapacityDimensionLiteral",
    "QuotaProfileResponse",
    "QuotaRequest",
    "QuotaRequestParam",
    "QuotaResourceType",
    "QuotaResourceTypeLiteral",
    "QuotaStatus",
    "QuotaStatusLiteral",
    "QuotaTemporaryRaiseRevertedLog",
    "QuotaUsageItemResponse",
    "RabbitMqPlugin",
    "RabbitMqPluginLiteral",
    "RateAxis",
    "RateAxisLiteral",
    "ReasoningKind",
    "ReasoningKindLiteral",
    "RedTeamActivityEventResponse",
    "RedTeamCodeHandoffResponse",
    "RedTeamCondition",
    "RedTeamCoverageCounts",
    "RedTeamCoverageSummaryResponse",
    "RedTeamCoverageUnitResponse",
    "RedTeamDocumentResponse",
    "RedTeamEnvironmentOverview",
    "RedTeamExportedRun",
    "RedTeamFinding",
    "RedTeamFindingConfirmedVariant",
    "RedTeamFindingHandedOffLog",
    "RedTeamFindingNeedsValidationVariant",
    "RedTeamFindingRejectedVariant",
    "RedTeamFindingResponse",
    "RedTeamFindingTriagedLog",
    "RedTeamFindingsExport",
    "RedTeamFindingsExportedLog",
    "RedTeamHandoffPromptResponse",
    "RedTeamIdentityDetailResponse",
    "RedTeamIdentityResponse",
    "RedTeamIncompleteReason",
    "RedTeamIncompleteReasonLiteral",
    "RedTeamLineage",
    "RedTeamLineageLiteral",
    "RedTeamOrganizationOverview",
    "RedTeamOwnerValidationRequest",
    "RedTeamOwnerValidationRequestParam",
    "RedTeamPrincipalKind",
    "RedTeamPrincipalKindLiteral",
    "RedTeamPriorContext",
    "RedTeamPriorContextLiteral",
    "RedTeamProfile",
    "RedTeamProfileLiteral",
    "RedTeamRepositoryRegisteredLog",
    "RedTeamRepositoryResponse",
    "RedTeamRepositoryTrendResponse",
    "RedTeamRunActivityResponse",
    "RedTeamRunCancelledLog",
    "RedTeamRunFailure",
    "RedTeamRunFailureLiteral",
    "RedTeamRunProgressResponse",
    "RedTeamRunRequestedLog",
    "RedTeamRunResponse",
    "RedTeamRunState",
    "RedTeamRunStateLiteral",
    "RedTeamRunSummary",
    "RedTeamRunTrigger",
    "RedTeamRunTriggerLiteral",
    "RedTeamScheduleDisabledLog",
    "RedTeamScheduleRefusal",
    "RedTeamScheduleRefusalLiteral",
    "RedTeamScheduleResponse",
    "RedTeamScmProvider",
    "RedTeamScmProviderLiteral",
    "RedTeamSettingsChangedLog",
    "RedTeamSettingsResponse",
    "RedTeamSeverity",
    "RedTeamSeverityLiteral",
    "RedTeamSeverityCounts",
    "RedTeamTrendPoint",
    "RedTeamTriageActorKind",
    "RedTeamTriageActorKindLiteral",
    "RedTeamTriageEventKind",
    "RedTeamTriageEventKindLiteral",
    "RedTeamTriageEventResponse",
    "RedTeamTriageRequest",
    "RedTeamTriageRequestParam",
    "RedTeamTriageState",
    "RedTeamTriageStateLiteral",
    "RedTeamValidationErrorsResponse",
    "RedTeamVerdictCounts",
    "Ref",
    "RefStatus",
    "RefStatusLiteral",
    "RefreshCredentialsSummary",
    "RefreshDataDocksResponse",
    "RefreshWorkstationScmCredentialRequest",
    "RefreshWorkstationScmCredentialRequestParam",
    "RefusalReason",
    "RefusalReasonLiteral",
    "RegisterHelmConversionRepositoryRequest",
    "RegisterHelmConversionRepositoryRequestParam",
    "RegisterInvitationRequest",
    "RegisterInvitationRequestParam",
    "RegisterPerson",
    "RegisterRedTeamRepositoryRequest",
    "RegisterRedTeamRepositoryRequestParam",
    "RegisterRoute",
    "RegisterRouteLiteral",
    "RegistryProjectResponse",
    "RegistryProjectUsageResponse",
    "RegistryProxiesResponse",
    "RegistryProxyImageResponse",
    "RegistryProxyImagesResponse",
    "RegistryProxyResponse",
    "RegistryResponse",
    "RegistryUsageResponse",
    "RejectAccessRequestBody",
    "RejectAccessRequestBodyParam",
    "ReleaseRootDiskRequestBody",
    "ReleaseRootDiskRequestBodyParam",
    "ReleaseRootDiskResponse",
    "Remediation",
    "RenameTerminalRequest",
    "RenameTerminalRequestParam",
    "RenewAccessRequestBody",
    "RenewAccessRequestBodyParam",
    "ReplaceWorkstationScmCredentialRequest",
    "ReplaceWorkstationScmCredentialRequestParam",
    "RequestChannel",
    "RequestChannelLiteral",
    "RequestClosure",
    "RequestClosureLiteral",
    "RequestKind",
    "RequestKindLiteral",
    "RequestPayload",
    "RequestPayloadParam",
    "RequestPayloadApprovalRuleChangeVariant",
    "RequestPayloadApprovalRuleChangeVariantParam",
    "RequestPayloadFeatureVariant",
    "RequestPayloadFeatureVariantParam",
    "RequestPayloadLlmKeyLimitVariant",
    "RequestPayloadLlmKeyLimitVariantParam",
    "RequestPayloadPermissionVariant",
    "RequestPayloadPermissionVariantParam",
    "RequestPayloadQuotaVariant",
    "RequestPayloadQuotaVariantParam",
    "RequestPayloadRoleChangeVariant",
    "RequestPayloadRoleChangeVariantParam",
    "RequestPayloadServiceAccountAccessVariant",
    "RequestPayloadServiceAccountAccessVariantParam",
    "RequestState",
    "RequestStateLiteral",
    "RescanResponse",
    "RescanScope",
    "RescanScopeLiteral",
    "ResolutionSource",
    "ResolutionSourceLiteral",
    "ResolveFailureReason",
    "ResolveFailureReasonLiteral",
    "ResolvedGrant",
    "ResolvedImage",
    "ResourceDenialCount",
    "ResourceFamily",
    "ResourceKind",
    "ResourceKindLiteral",
    "ResourceLogsResponse",
    "ResourceMetricsResponse",
    "ResourceMode",
    "ResourceModeLiteral",
    "ResourceOrigin",
    "ResourceOverviewResponse",
    "ResourceRef",
    "ResourceRequirementsSpec",
    "ResourceRequirementsSpecParam",
    "ResourceSource",
    "ResourceSourceLiteral",
    "ResourceSpec",
    "ResourceSpecParam",
    "ResourceTier",
    "ResourceTierLiteral",
    "ResourceTierCatalogEntry",
    "ResourceTierCatalogResponse",
    "RestartRow",
    "RestartVirtualMachineResponse",
    "RestoreFromBackup",
    "RestoreFromBackupParam",
    "RestrictionEvaluationResult",
    "ResultsPage",
    "RetentionAudit",
    "RevokeSessionsResponse",
    "RevokedS3Key",
    "RightsizingDirection",
    "RightsizingDirectionLiteral",
    "RightsizingSuggestionResponse",
    "RiskClass",
    "RiskClassLiteral",
    "RiskTag",
    "RiskTagLiteral",
    "Role",
    "RoleChangePreview",
    "RoleChangeRequest",
    "RoleChangeRequestParam",
    "RoleHolders",
    "RoleRef",
    "RuleConditions",
    "RuleConditionsParam",
    "RuleId",
    "RuleIdLiteral",
    "RuleMatch",
    "RuleOrigin",
    "RuleOriginLiteral",
    "RuleSummary",
    "RuledOut",
    "RunOutcome",
    "RunOutcomeLiteral",
    "RunStatus",
    "RunStatusLiteral",
    "RunnerFlavorCatalogEntry",
    "RunnerFlavorCatalogResponse",
    "RunnerFlavorDto",
    "RunnerFlavorDtoParam",
    "RunnerFlavorDtoC2Variant",
    "RunnerFlavorDtoC2VariantParam",
    "RunnerFlavorDtoC3Variant",
    "RunnerFlavorDtoC3VariantParam",
    "RunnerFlavorDtoC4Variant",
    "RunnerFlavorDtoC4VariantParam",
    "RunnerFlavorDtoC8Variant",
    "RunnerFlavorDtoC8VariantParam",
    "RunnerFlavorDtoCustomVariant",
    "RunnerFlavorDtoCustomVariantParam",
    "RunnerFlavorDtoLVariant",
    "RunnerFlavorDtoLVariantParam",
    "RunnerFlavorDtoMVariant",
    "RunnerFlavorDtoMVariantParam",
    "RunnerFlavorDtoSVariant",
    "RunnerFlavorDtoSVariantParam",
    "RunnerFlavorDtoXlVariant",
    "RunnerFlavorDtoXlVariantParam",
    "RunnerFlavorName",
    "RunnerFlavorNameLiteral",
    "RunnerResourcesDto",
    "RuntimeAlertPriority",
    "RuntimeAlertPriorityLiteral",
    "RuntimeSecurityAlertLog",
    "S3GatewayAccessSummaryLog",
    "S3GatewayDecisionLog",
    "S3GatewayDelegatedLog",
    "S3GatewayGateDeniedLog",
    "S3GatewaySessionIssuedLog",
    "S3KeyListEntry",
    "S3SessionCredentials",
    "S3VersionedKey",
    "SamlMetadata",
    "SamlNameIdFormat",
    "SamlNameIdFormatLiteral",
    "SamlSettings",
    "SamlSettingsParam",
    "SavedQueriesPage",
    "SavedQuery",
    "SavedQuerySort",
    "SavedQuerySortLiteral",
    "ScanPipelineHealth",
    "ScanState",
    "ScanStateLiteral",
    "ScanStatus",
    "ScanStatusLiteral",
    "ScanSummary",
    "ScanTrigger",
    "ScanTriggerLiteral",
    "ScheduleState",
    "ScheduledRunStatus",
    "ScheduledRunStatusLiteral",
    "SchedulingPolicy",
    "SchedulingPolicyLiteral",
    "ScmBranch",
    "ScmCredentialChangeAction",
    "ScmCredentialChangeActionLiteral",
    "ScmCredentialChangedLog",
    "ScmCredentialCheck",
    "ScmCredentialSource",
    "ScmCredentialSourceLiteral",
    "ScmCredentialState",
    "ScmCredentialStateLiteral",
    "ScmPodCheck",
    "ScmPodRepoCheck",
    "ScmPodState",
    "ScmPodStateLiteral",
    "ScmRepoAccess",
    "ScmRepoAccessLiteral",
    "ScmRepository",
    "ScmRepositoryAccess",
    "ScmSecretScope",
    "ScmSecretScopeLiteral",
    "ScmTokenVerification",
    "ScopeBudget",
    "ScopedBucketRequest",
    "ScopedBucketRequestParam",
    "ScoredReason",
    "SearchMode",
    "SearchModeLiteral",
    "SecretManagerRef",
    "SecretManagerRefParam",
    "SecretManagerType",
    "SecretManagerTypeLiteral",
    "SecretMetadataResponse",
    "SecretOrigin",
    "SecretOriginLiteral",
    "SecretRef",
    "SecretRefParam",
    "SecretRefInput",
    "SecretRefInputParam",
    "SecretRefSpecResponse",
    "SecretScope",
    "SecretScopeLiteral",
    "SecretType",
    "SecretTypeLiteral",
    "SecretValue",
    "SecretValueJsonVariant",
    "SecretValueOciRegistryConfigVariant",
    "SecretValuePlaintextVariant",
    "SecretValueResponse",
    "SecurityDecision",
    "SecurityDecisionLiteral",
    "SecurityDecisionLog",
    "SecurityDecisionLogResponse",
    "SecurityPolicy",
    "SecurityPolicyLiteral",
    "SecurityPolicyValue",
    "SecurityPolicyValueBoolVariant",
    "SecurityPolicyValueChoiceVariant",
    "SecurityPolicyValueIntegerVariant",
    "SecurityPolicyValueStringListVariant",
    "SecurityResourceType",
    "SecurityResourceTypeLiteral",
    "SecuritySummaryResponse",
    "SelectedLogLine",
    "SelectedLogLineParam",
    "SelfLimit",
    "SelfLimitInput",
    "SelfLimitInputParam",
    "SelfLimits",
    "SenderPattern",
    "SenderPatternParam",
    "SensitivityLevel",
    "SensitivityLevelLiteral",
    "ServiceAccount",
    "ServiceAccountAccess",
    "ServiceAccountAccessRequest",
    "ServiceAccountAccessRequestParam",
    "ServiceAccountAttributesResponse",
    "ServiceAccountCrdConfig",
    "ServiceAccountCredentialsAction",
    "ServiceAccountCredentialsActionLiteral",
    "ServiceAccountCredentialsIssuedLog",
    "ServiceAccountImpact",
    "ServiceAccountSponsor",
    "ServiceAccountSponsorChangedLog",
    "ServiceAccountSponsorLostLog",
    "ServiceLinkAuditEndpoint",
    "ServiceLinkAuditLog",
    "ServiceLinkKind",
    "ServiceLinkKindLiteral",
    "ServiceLinkPort",
    "ServiceLinkPortParam",
    "ServiceLinkResponse",
    "ServiceRef",
    "ServiceRefParam",
    "SessionSummary",
    "SessionWorkspace",
    "SessionWorkspaceRequest",
    "SessionWorkspaceRequestParam",
    "SetApiKeyRateLimitsRequest",
    "SetApiKeyRateLimitsRequestParam",
    "SetBindingsBody",
    "SetBindingsBodyParam",
    "SetBucketLifecycleRequest",
    "SetBucketLifecycleRequestParam",
    "SetBucketObjectLockRequest",
    "SetBucketObjectLockRequestParam",
    "SetBucketVersioningRequest",
    "SetBucketVersioningRequestParam",
    "SetHarborNetworkIsolationRequest",
    "SetHarborNetworkIsolationRequestParam",
    "SetKeyBudgetBody",
    "SetKeyBudgetBodyParam",
    "SetManagedPostgresqlExtensionsRequestBody",
    "SetManagedPostgresqlExtensionsRequestBodyParam",
    "SetOrgSettingsBody",
    "SetOrgSettingsBodyParam",
    "SetOrganizationLogsRetentionRequestBody",
    "SetOrganizationLogsRetentionRequestBodyParam",
    "SetPipelineOffPeakRequest",
    "SetPipelineOffPeakRequestParam",
    "SetPlacementDefaultRequest",
    "SetPlacementDefaultRequestParam",
    "SetRolePermissionsRequestBody",
    "SetRolePermissionsRequestBodyParam",
    "SetSelfLimitsRequest",
    "SetSelfLimitsRequestParam",
    "SetServiceAccountAttributesRequest",
    "SetServiceAccountAttributesRequestParam",
    "SetServiceAccountSponsorRequest",
    "SetServiceAccountSponsorRequestParam",
    "SetThresholdsBody",
    "SetThresholdsBodyParam",
    "SetUserAttributesRequest",
    "SetUserAttributesRequestParam",
    "SetupOutcome",
    "SetupOutcomeLiteral",
    "Severity",
    "SeverityLiteral",
    "SeverityAssessment",
    "SftpAccess",
    "SftpAccessLiteral",
    "SftpAccessChange",
    "SftpAccessSetting",
    "SftpAccessSettingLiteral",
    "SftpAccountCreatedLog",
    "SftpAccountDeletedLog",
    "SftpAccountUpdatedLog",
    "SftpAccountView",
    "SftpBucketView",
    "SftpClientAddress",
    "SftpClientAddressLiteral",
    "SftpConditionView",
    "SftpExposure",
    "SftpExposureLiteral",
    "SftpExposureChangedLog",
    "SftpExposureSetting",
    "SftpExposureSettingLiteral",
    "SftpKeyAddedLog",
    "SftpKeyInput",
    "SftpKeyInputParam",
    "SftpKeyRevokedLog",
    "SftpKeyView",
    "SftpSessionEventKind",
    "SftpSessionEventKindLiteral",
    "SftpSessionEventLog",
    "SftpSettingsView",
    "SftpSourceCidrsChange",
    "SftpTextChange",
    "SftpZoneExposureChange",
    "SftpZoneView",
    "Sha256HashDedupingStrategy",
    "Sha256HashDedupingStrategyParam",
    "SharePointSourceConfig",
    "SharePointSourceConfigParam",
    "SharedModelResponse",
    "SheetPreview",
    "SignComputeDockSshKeyRequest",
    "SignComputeDockSshKeyRequestParam",
    "SignComputeDockSshKeyResponse",
    "SignalBindingsDto",
    "SignalThresholdsDto",
    "SignupFieldMode",
    "SignupFieldModeLiteral",
    "SignupIntendedUseOption",
    "SignupRequesterKindOption",
    "SkillFileDto",
    "SkillFileDtoParam",
    "SkillRegistryCatalogEntry",
    "SkillRegistryRefDto",
    "SkillRegistryRefDtoParam",
    "SkillRegistryResponse",
    "SkillRegistryScopeDto",
    "SkillRegistryScopeDtoLiteral",
    "SkillResponse",
    "SkippedPreviewPort",
    "SlotHistory",
    "SlotUsage",
    "SortDir",
    "SortDirLiteral",
    "SourceSyncEvent",
    "SourceSyncKind",
    "SourceSyncKindLiteral",
    "SpendBudget",
    "SpendWindow",
    "SpendWindowLiteral",
    "SponsoredAccessRemovedLog",
    "SpreadLevel",
    "SpreadLevelLiteral",
    "SqlCopilotRepairContext",
    "SqlCopilotRepairContextParam",
    "SqlCopilotRequest",
    "SqlCopilotRequestParam",
    "SqlCopilotResponse",
    "StartHealthScanResponse",
    "StartHelmConversionRunRequest",
    "StartHelmConversionRunRequestParam",
    "StartRedTeamRunRequest",
    "StartRedTeamRunRequestParam",
    "SteerLogInvestigationRequest",
    "SteerLogInvestigationRequestParam",
    "StorageLimitCell",
    "StorageLimitMatrix",
    "StorageLimitScope",
    "StorageLimitScopeLiteral",
    "StorageLimits",
    "StorageZoneView",
    "StoredValidationError",
    "SuggestedFix",
    "SupportTicketEventResponse",
    "SupportTicketMessageResponse",
    "SupportTicketResponse",
    "SyncImageSourceRequest",
    "SyncImageSourceRequestParam",
    "SyncImageSourceResponse",
    "SyncPolicy",
    "SyncPolicyLiteral",
    "SystemOneAnswer",
    "SystemOneAnswerChoiceVariant",
    "SystemOneAnswerNoulVariant",
    "SystemOneAnswerScoreVariant",
    "SystemOneQuestion",
    "SystemOneQuestionParam",
    "SystemOneQuestionChoiceVariant",
    "SystemOneQuestionChoiceVariantParam",
    "SystemOneQuestionNoulVariant",
    "SystemOneQuestionNoulVariantParam",
    "SystemOneQuestionScoreVariant",
    "SystemOneQuestionScoreVariantParam",
    "SystemOneRequest",
    "SystemOneRequestParam",
    "SystemOneResponse",
    "SystemOneUsage",
    "SystemRole",
    "SystemRoleLiteral",
    "TableClassificationResponse",
    "TableColumnResponse",
    "TableDataProductResponse",
    "TableHealthFinding",
    "TableHealthFindingKind",
    "TableHealthFindingKindLiteral",
    "TableHealthSeverity",
    "TableHealthSeverityLiteral",
    "TagReport",
    "TagResponse",
    "TagsResponse",
    "TargetLine",
    "TargetSummary",
    "TemplateFakerField",
    "TemporaryGrantExpiredLog",
    "TestArgocdConnectionRequest",
    "TestArgocdConnectionRequestParam",
    "TestGitCredentialRequest",
    "TestGitCredentialRequestParam",
    "TestGitCredentialResponse",
    "TestImagePullFailure",
    "TestImagePullFailureReason",
    "TestImagePullFailureReasonLiteral",
    "TestImagePullRequestBody",
    "TestImagePullRequestBodyParam",
    "TestImagePullResponse",
    "TestImapConnectionRequest",
    "TestImapConnectionRequestParam",
    "TestImapConnectionResponse",
    "TestOciLoginFailure",
    "TestOciLoginFailureReason",
    "TestOciLoginFailureReasonLiteral",
    "TestOciLoginRequestBody",
    "TestOciLoginRequestBodyParam",
    "TestOciLoginResponse",
    "TestOciLoginVerdict",
    "TestOciLoginVerdictLiteral",
    "TestS3ConnectionRequest",
    "TestS3ConnectionRequestParam",
    "TestS3ConnectionResponse",
    "TicketCategory",
    "TicketCategoryLiteral",
    "TicketPriority",
    "TicketPriorityLiteral",
    "TicketStatus",
    "TicketStatusLiteral",
    "TimeseriesMetric",
    "TimeseriesMetricLiteral",
    "TinyQueryLimitsResponse",
    "ToolErrorCode",
    "ToolErrorCodeLiteral",
    "ToolName",
    "ToolNameLiteral",
    "ToolPermission",
    "ToolPermissionParam",
    "TopDimension",
    "TopDimensionLiteral",
    "TraceKind",
    "TraceKindLiteral",
    "TraceStep",
    "TrafficPoint",
    "TrafficScope",
    "TrafficScopeLiteral",
    "TransferDashboardRequest",
    "TransferDashboardRequestParam",
    "TriggerAt",
    "TriggerAtLiteral",
    "TrinoCatalog",
    "TrinoConnectorDescriptorResponse",
    "TrinoInternalConfig",
    "TrinoInternalConfigParam",
    "TrinoInternalConfigResponse",
    "TrinoMetadata",
    "TrinoQueryCompletedLog",
    "TrinoResourceGroup",
    "TrinoResourceGroupParam",
    "TrinoResourceGroupSelector",
    "TrinoResourceGroupSelectorParam",
    "TrinoResourceGroups",
    "TrinoResourceGroupsParam",
    "TrinoSchema",
    "UnifiedCatalogResponse",
    "Unit",
    "UnitLiteral",
    "UntrustedText",
    "UpdateAccountProfile",
    "UpdateAccountProfileParam",
    "UpdateActionTypeRequest",
    "UpdateActionTypeRequestParam",
    "UpdateAiAgentRequest",
    "UpdateAiAgentRequestParam",
    "UpdateCatalogExposureRequestBody",
    "UpdateCatalogExposureRequestBodyParam",
    "UpdateCodeSessionRequest",
    "UpdateCodeSessionRequestParam",
    "UpdateContextProviderBody",
    "UpdateContextProviderBodyParam",
    "UpdateContextualRestrictionBody",
    "UpdateContextualRestrictionBodyParam",
    "UpdateDashboardRequest",
    "UpdateDashboardRequestParam",
    "UpdateDataDockInternetExposureRequestBody",
    "UpdateDataDockInternetExposureRequestBodyParam",
    "UpdateDataDockRequest",
    "UpdateDataDockRequestParam",
    "UpdateDataDockRequestKind",
    "UpdateDataDockRequestKindParam",
    "UpdateDataDockRequestKindTrinoInternalVariant",
    "UpdateDataDockRequestKindTrinoInternalVariantParam",
    "UpdateDataDockResourceGroupsRequestBody",
    "UpdateDataDockResourceGroupsRequestBodyParam",
    "UpdateDataDockSecuritySettingsBody",
    "UpdateDataDockSecuritySettingsBodyParam",
    "UpdateDevWorkstationNetworkRequest",
    "UpdateDevWorkstationNetworkRequestParam",
    "UpdateDevWorkstationRequest",
    "UpdateDevWorkstationRequestParam",
    "UpdateFakerTableRequest",
    "UpdateFakerTableRequestParam",
    "UpdateForgejoRunnerRequest",
    "UpdateForgejoRunnerRequestParam",
    "UpdateGDrivePipelineRequest",
    "UpdateGDriveSourceConfig",
    "UpdateGDriveSourceConfigParam",
    "UpdateGithubConnectionRequest",
    "UpdateGithubConnectionRequestParam",
    "UpdateGithubRunnerRequest",
    "UpdateGithubRunnerRequestParam",
    "UpdateGroupRequestBody",
    "UpdateGroupRequestBodyParam",
    "UpdateHelmConversionSettingsRequest",
    "UpdateHelmConversionSettingsRequestParam",
    "UpdateIdentityProviderRequest",
    "UpdateIdentityProviderRequestParam",
    "UpdateKafkaHfServiceRequest",
    "UpdateKafkaHfServiceRequestParam",
    "UpdateKafkaHfTopicRequest",
    "UpdateKafkaHfTopicRequestParam",
    "UpdateLinkTypeRequest",
    "UpdateLinkTypeRequestParam",
    "UpdateObjectTypeRequest",
    "UpdateObjectTypeRequestParam",
    "UpdateOrgSecuritySettingsBody",
    "UpdateOrgSecuritySettingsBodyParam",
    "UpdatePermissionPolicyRequest",
    "UpdatePermissionPolicyRequestParam",
    "UpdatePipelineConfigRequest",
    "UpdatePipelineConfigRequestParam",
    "UpdatePipelineConfigRequestGDriveVariant",
    "UpdatePipelineConfigRequestGDriveVariantParam",
    "UpdatePipelineConfigRequestSharePointVariant",
    "UpdatePipelineConfigRequestSharePointVariantParam",
    "UpdatePipelineRequest",
    "UpdatePipelineRequestParam",
    "UpdatePropertyDefinitionRequest",
    "UpdatePropertyDefinitionRequestParam",
    "UpdateRedTeamScheduleRequest",
    "UpdateRedTeamScheduleRequestParam",
    "UpdateRedTeamSettingsRequest",
    "UpdateRedTeamSettingsRequestParam",
    "UpdateRefRequest",
    "UpdateRefRequestParam",
    "UpdateRoleRequestBody",
    "UpdateRoleRequestBodyParam",
    "UpdateSavedQueryRequest",
    "UpdateSavedQueryRequestParam",
    "UpdateSecretRequestBody",
    "UpdateSecretRequestBodyParam",
    "UpdateServiceAccountCrdRequestBody",
    "UpdateServiceAccountCrdRequestBodyParam",
    "UpdateSharePointPipelineRequest",
    "UpdateSharePointSourceConfig",
    "UpdateSharePointSourceConfigParam",
    "UpdateSkillRegistryRequest",
    "UpdateSkillRegistryRequestParam",
    "UpdateSkillRequest",
    "UpdateSkillRequestParam",
    "UpdateTableClassificationBody",
    "UpdateTableClassificationBodyParam",
    "UpdateTicketStatusRequest",
    "UpdateTicketStatusRequestParam",
    "UpdateWorkstationSkillRegistriesRequest",
    "UpdateWorkstationSkillRegistriesRequestParam",
    "UpdateWorkstationTemplateRequest",
    "UpdateWorkstationTemplateRequestParam",
    "UploadManagedPostgresqlImportResponse",
    "UpsertCodeProfileRequest",
    "UpsertCodeProfileRequestParam",
    "UpsertOptimizeConfigRequest",
    "UpsertOptimizeConfigRequestParam",
    "UsageSource",
    "UsageSourceLiteral",
    "UsageSummary",
    "User",
    "UserAttributesEntry",
    "UserContextResponse",
    "UserDenialCount",
    "UserMessageKind",
    "UserMessageKindLiteral",
    "UserWithRoles",
    "ValidationPlan",
    "Value",
    "ValueFormat",
    "ValueFormatLiteral",
    "Verdict",
    "VerdictLiteral",
    "VerdictEvidence",
    "VerdictEvidenceCatalogueSweepVariant",
    "VerdictEvidenceLoopingAgentVariant",
    "VerdictRule",
    "VerdictRuleLiteral",
    "VerifyScmTokenRequest",
    "VerifyScmTokenRequestParam",
    "VerifySignupRequestBody",
    "VerifySignupRequestBodyParam",
    "VersionEntry",
    "VersionsResponse",
    "VettedBaseResponse",
    "VirtualDesktopEndReason",
    "VirtualDesktopEndReasonLiteral",
    "VirtualDesktopResponse",
    "VirtualDesktopSessionLog",
    "VirtualDesktopSessionPhase",
    "VirtualDesktopSessionPhaseLiteral",
    "VirtualMachineAppliedDiskDto",
    "VirtualMachineAppliedDto",
    "VirtualMachineBootDiskPatch",
    "VirtualMachineBootDiskPatchParam",
    "VirtualMachineChangeAction",
    "VirtualMachineChangeActionLiteral",
    "VirtualMachineChangeLog",
    "VirtualMachineConsoleSessionLog",
    "VirtualMachineDesktopResponse",
    "VirtualMachineDiskDto",
    "VirtualMachineDiskState",
    "VirtualMachineDiskStateLiteral",
    "VirtualMachineImageCatalog",
    "VirtualMachineImageCatalogImage",
    "VirtualMachineImageCatalogSource",
    "VirtualMachineMediaDto",
    "VirtualMachineMediaDtoParam",
    "VirtualMachineNetworkResponse",
    "VirtualMachinePortDto",
    "VirtualMachinePortDtoParam",
    "VirtualMachinePortProtocol",
    "VirtualMachinePortProtocolLiteral",
    "VirtualMachineResourcesPatch",
    "VirtualMachineResourcesPatchParam",
    "VirtualMachineResponse",
    "VirtualMachineServiceState",
    "VirtualMachineServiceStateLiteral",
    "VirtualMachineUsageDto",
    "VirtualMachineUserResponse",
    "VirtualMachineUsersPage",
    "VirtualMachinesPage",
    "VirtualMachinesUsageResponse",
    "VmImageKind",
    "VmImageKindLiteral",
    "VolumeAccessMode",
    "VolumeAccessModeLiteral",
    "VolumeAttachmentDto",
    "VolumeBackendDefault",
    "VolumeBackendListing",
    "VolumeBackendView",
    "VolumeBackupActionLog",
    "VolumeBackupCoverageResponse",
    "VolumeBackupCoverageState",
    "VolumeBackupCoverageStateLiteral",
    "VolumeBackupInput",
    "VolumeBackupInputParam",
    "VolumeBackupLocationKind",
    "VolumeBackupLocationKindLiteral",
    "VolumeBackupPointOrigin",
    "VolumeBackupPointOriginLiteral",
    "VolumeBackupPointPhase",
    "VolumeBackupPointPhaseLiteral",
    "VolumeBackupResponse",
    "VolumeBackupSourceKind",
    "VolumeBackupSourceKindLiteral",
    "VolumeBackupUncoveredReason",
    "VolumeBackupUncoveredReasonLiteral",
    "VolumeBackupWorkspaceAccessedLog",
    "VolumeDefaultLevel",
    "VolumeDefaultLevelLiteral",
    "VolumeFillDto",
    "VolumeLifecycleAction",
    "VolumeLifecycleActionLiteral",
    "VolumeLifecycleLog",
    "VolumeMode",
    "VolumeModeLiteral",
    "VolumeProduct",
    "VolumeProductLiteral",
    "VolumeResponse",
    "VolumeRestoreMode",
    "VolumeRestoreModeLiteral",
    "VolumeRestorePhase",
    "VolumeRestorePhaseLiteral",
    "VolumeRestoreResponse",
    "VolumesPage",
    "VolumesUsageResponse",
    "VulnerabilityCounts",
    "WarningSeverity",
    "WarningSeverityLiteral",
    "WidenWindowRequest",
    "WidenWindowRequestParam",
    "WidgetChart",
    "WidgetChartParam",
    "WidgetHealth",
    "WidgetLayout",
    "WidgetLayoutParam",
    "WorkerAutoScaling",
    "WorkerAutoScalingParam",
    "WorkerAutoScalingResponse",
    "WorkloadDetail",
    "WorkloadKind",
    "WorkloadKindLiteral",
    "WorkloadPlacementGroupRef",
    "WorkloadPlacementView",
    "WorkloadRef",
    "WorkloadRow",
    "WorkloadScanTrigger",
    "WorkloadScanTriggerLiteral",
    "WorkloadSpreadView",
    "WorkspaceMode",
    "WorkspaceModeLiteral",
    "WorkstationAgentRequestLog",
    "WorkstationFile",
    "WorkstationFileAccessLog",
    "WorkstationFileFindResponse",
    "WorkstationFileOp",
    "WorkstationFileOpLiteral",
    "WorkstationPreviewSessionLog",
    "WorkstationRepositoryInput",
    "WorkstationRepositoryInputParam",
    "WorkstationRepositoryResponse",
    "WorkstationScmCredentialHealth",
    "WorkstationScmCredentialRefreshResponse",
    "WorkstationSearchMatch",
    "WorkstationSearchResponse",
    "WorkstationSkillRegistriesResponse",
    "WorkstationTemplateResponse",
    "WorkstationTemplateScopeDto",
    "WorkstationTemplateScopeDtoLiteral",
    "WorkstationTerminalCommandLog",
    "WorkstationToolDto",
    "WorkstationToolDtoParam",
    "WriteFileRequest",
    "WriteFileRequestParam",
    "WriteFileResponse",
    "ZoneBucketOptions",
]
