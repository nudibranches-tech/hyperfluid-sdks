# this file is @generated
"""The pages of the list operations, each a subclass of the response model of its request."""

from __future__ import annotations

from ..models import (
    AccessInventoryPage,
    AccessLine,
    AccessRequestRegisterItem,
    AccessRequestRegisterPage,
    AuditLogPageAuditEntry,
    AuditLogPageAuditEntryDataItem,
    AuditLogPageListAuditLogItem,
    AuditLogPageListAuditLogItemDataItem,
    BifrostEventDto,
    BifrostEventsResponse,
    CatalogModel,
    CreditLedgerLine,
    CreditLedgerResponse,
    DirectAccessChangePage,
    DirectAccessChangeResponse,
    FlinkArtifactResponse,
    FlinkArtifactsPage,
    FlinkHfDeploymentResponse,
    FlinkHfDeploymentsPage,
    FlinkHfSavepointResponse,
    FlinkHfSavepointsPage,
    IcebergOptimizeRun,
    IcebergOptimizeRunsPage,
    ImageSourceSyncsPage,
    InstancePage,
    KafkaConsumerGroupsPage,
    KafkaConsumerGroupSummary,
    KafkaHfAccessesPage,
    KafkaHfAccessResponse,
    KafkaHfClientResponse,
    KafkaHfClientsPage,
    KafkaHfReplicationResponse,
    KafkaHfReplicationsPage,
    KafkaHfServiceResponse,
    KafkaHfServicesPage,
    KafkaLiveTopic,
    KafkaLiveTopicsPage,
    KafkaMessage,
    KafkaMessagesPage,
    ListSecretsResponse,
    ListSecurityDecisionsResponse,
    ManagedPostgresqlBackupResponse,
    ManagedPostgresqlBackupsPage,
    ManagedPostgresqlImportResponse,
    ManagedPostgresqlImportsPage,
    McpServerCall,
    McpServerCallsView,
    ModelCatalogResponse,
    ObjectInstance,
    PipelineResponseData,
    PipelinesPage,
    QueryHistoryEntry,
    QueryHistoryPage,
    SavedQueriesPage,
    SavedQuery,
    SecretMetadataResponse,
    SecurityDecisionLogResponse,
    SourceSyncEvent,
    StreamConnectorResponse,
    StreamConnectorsPage,
    TaggedResource,
    TaggedResourcesResponse,
    VirtualMachineResponse,
    VirtualMachinesPage,
    VirtualMachineUserResponse,
    VirtualMachineUsersPage,
    VolumeResponse,
    VolumesPage,
)
from ._pagination import AsyncPage, SyncPage

__all__ = [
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


class AccessRequestsAccessListInventoryPage(
    SyncPage[AccessLine, AccessInventoryPage], AccessInventoryPage
):
    """A page of :class:`AccessLine`, and the :class:`AccessInventoryPage` response of its request."""


class AsyncAccessRequestsAccessListInventoryPage(
    AsyncPage[AccessLine, AccessInventoryPage], AccessInventoryPage
):
    """A page of :class:`AccessLine`, and the :class:`AccessInventoryPage` response of its request."""


class AccessRequestsAccessDirectChangesListPage(
    SyncPage[DirectAccessChangeResponse, DirectAccessChangePage], DirectAccessChangePage
):
    """A page of :class:`DirectAccessChangeResponse`, and the :class:`DirectAccessChangePage` response of its request."""


class AsyncAccessRequestsAccessDirectChangesListPage(
    AsyncPage[DirectAccessChangeResponse, DirectAccessChangePage],
    DirectAccessChangePage,
):
    """A page of :class:`DirectAccessChangeResponse`, and the :class:`DirectAccessChangePage` response of its request."""


class AccessRequestsRequestsListRegisterPage(
    SyncPage[AccessRequestRegisterItem, AccessRequestRegisterPage],
    AccessRequestRegisterPage,
):
    """A page of :class:`AccessRequestRegisterItem`, and the :class:`AccessRequestRegisterPage` response of its request."""


class AsyncAccessRequestsRequestsListRegisterPage(
    AsyncPage[AccessRequestRegisterItem, AccessRequestRegisterPage],
    AccessRequestRegisterPage,
):
    """A page of :class:`AccessRequestRegisterItem`, and the :class:`AccessRequestRegisterPage` response of its request."""


class AuditLogsGetAuditLogsHandlerPage(
    SyncPage[AuditLogPageListAuditLogItemDataItem, AuditLogPageListAuditLogItem],
    AuditLogPageListAuditLogItem,
):
    """A page of :class:`AuditLogPageListAuditLogItemDataItem`, and the :class:`AuditLogPageListAuditLogItem` response of its request."""


class AsyncAuditLogsGetAuditLogsHandlerPage(
    AsyncPage[AuditLogPageListAuditLogItemDataItem, AuditLogPageListAuditLogItem],
    AuditLogPageListAuditLogItem,
):
    """A page of :class:`AuditLogPageListAuditLogItemDataItem`, and the :class:`AuditLogPageListAuditLogItem` response of its request."""


class AuditLogsGetAuditLogHandlerPage(
    SyncPage[AuditLogPageAuditEntryDataItem, AuditLogPageAuditEntry],
    AuditLogPageAuditEntry,
):
    """A page of :class:`AuditLogPageAuditEntryDataItem`, and the :class:`AuditLogPageAuditEntry` response of its request."""


class AsyncAuditLogsGetAuditLogHandlerPage(
    AsyncPage[AuditLogPageAuditEntryDataItem, AuditLogPageAuditEntry],
    AuditLogPageAuditEntry,
):
    """A page of :class:`AuditLogPageAuditEntryDataItem`, and the :class:`AuditLogPageAuditEntry` response of its request."""


class AuditLogsSecurityDecisionsListPage(
    SyncPage[SecurityDecisionLogResponse, ListSecurityDecisionsResponse],
    ListSecurityDecisionsResponse,
):
    """A page of :class:`SecurityDecisionLogResponse`, and the :class:`ListSecurityDecisionsResponse` response of its request."""


class AsyncAuditLogsSecurityDecisionsListPage(
    AsyncPage[SecurityDecisionLogResponse, ListSecurityDecisionsResponse],
    ListSecurityDecisionsResponse,
):
    """A page of :class:`SecurityDecisionLogResponse`, and the :class:`ListSecurityDecisionsResponse` response of its request."""


class ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage(
    SyncPage[SourceSyncEvent, ImageSourceSyncsPage], ImageSourceSyncsPage
):
    """A page of :class:`SourceSyncEvent`, and the :class:`ImageSourceSyncsPage` response of its request."""


class AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage(
    AsyncPage[SourceSyncEvent, ImageSourceSyncsPage], ImageSourceSyncsPage
):
    """A page of :class:`SourceSyncEvent`, and the :class:`ImageSourceSyncsPage` response of its request."""


class FlinkArtifactsListPage(
    SyncPage[FlinkArtifactResponse, FlinkArtifactsPage], FlinkArtifactsPage
):
    """A page of :class:`FlinkArtifactResponse`, and the :class:`FlinkArtifactsPage` response of its request."""


class AsyncFlinkArtifactsListPage(
    AsyncPage[FlinkArtifactResponse, FlinkArtifactsPage], FlinkArtifactsPage
):
    """A page of :class:`FlinkArtifactResponse`, and the :class:`FlinkArtifactsPage` response of its request."""


class FlinkDeploymentsListPage(
    SyncPage[FlinkHfDeploymentResponse, FlinkHfDeploymentsPage], FlinkHfDeploymentsPage
):
    """A page of :class:`FlinkHfDeploymentResponse`, and the :class:`FlinkHfDeploymentsPage` response of its request."""


class AsyncFlinkDeploymentsListPage(
    AsyncPage[FlinkHfDeploymentResponse, FlinkHfDeploymentsPage], FlinkHfDeploymentsPage
):
    """A page of :class:`FlinkHfDeploymentResponse`, and the :class:`FlinkHfDeploymentsPage` response of its request."""


class FlinkSavepointsListFlinkDeploymentSavepointsPage(
    SyncPage[FlinkHfSavepointResponse, FlinkHfSavepointsPage], FlinkHfSavepointsPage
):
    """A page of :class:`FlinkHfSavepointResponse`, and the :class:`FlinkHfSavepointsPage` response of its request."""


class AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage(
    AsyncPage[FlinkHfSavepointResponse, FlinkHfSavepointsPage], FlinkHfSavepointsPage
):
    """A page of :class:`FlinkHfSavepointResponse`, and the :class:`FlinkHfSavepointsPage` response of its request."""


class IcebergOptimizeListDataContainerOptimizeHistoryPage(
    SyncPage[IcebergOptimizeRun, IcebergOptimizeRunsPage], IcebergOptimizeRunsPage
):
    """A page of :class:`IcebergOptimizeRun`, and the :class:`IcebergOptimizeRunsPage` response of its request."""


class AsyncIcebergOptimizeListDataContainerOptimizeHistoryPage(
    AsyncPage[IcebergOptimizeRun, IcebergOptimizeRunsPage], IcebergOptimizeRunsPage
):
    """A page of :class:`IcebergOptimizeRun`, and the :class:`IcebergOptimizeRunsPage` response of its request."""


class KafkaAccessesListKafkaServiceAccessesPage(
    SyncPage[KafkaHfAccessResponse, KafkaHfAccessesPage], KafkaHfAccessesPage
):
    """A page of :class:`KafkaHfAccessResponse`, and the :class:`KafkaHfAccessesPage` response of its request."""


class AsyncKafkaAccessesListKafkaServiceAccessesPage(
    AsyncPage[KafkaHfAccessResponse, KafkaHfAccessesPage], KafkaHfAccessesPage
):
    """A page of :class:`KafkaHfAccessResponse`, and the :class:`KafkaHfAccessesPage` response of its request."""


class KafkaClientsListKafkaServiceClientsPage(
    SyncPage[KafkaHfClientResponse, KafkaHfClientsPage], KafkaHfClientsPage
):
    """A page of :class:`KafkaHfClientResponse`, and the :class:`KafkaHfClientsPage` response of its request."""


class AsyncKafkaClientsListKafkaServiceClientsPage(
    AsyncPage[KafkaHfClientResponse, KafkaHfClientsPage], KafkaHfClientsPage
):
    """A page of :class:`KafkaHfClientResponse`, and the :class:`KafkaHfClientsPage` response of its request."""


class KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage(
    SyncPage[KafkaConsumerGroupSummary, KafkaConsumerGroupsPage],
    KafkaConsumerGroupsPage,
):
    """A page of :class:`KafkaConsumerGroupSummary`, and the :class:`KafkaConsumerGroupsPage` response of its request."""


class AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage(
    AsyncPage[KafkaConsumerGroupSummary, KafkaConsumerGroupsPage],
    KafkaConsumerGroupsPage,
):
    """A page of :class:`KafkaConsumerGroupSummary`, and the :class:`KafkaConsumerGroupsPage` response of its request."""


class KafkaMessagesListKafkaServiceLiveTopicMessagesPage(
    SyncPage[KafkaMessage, KafkaMessagesPage], KafkaMessagesPage
):
    """A page of :class:`KafkaMessage`, and the :class:`KafkaMessagesPage` response of its request."""


class AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage(
    AsyncPage[KafkaMessage, KafkaMessagesPage], KafkaMessagesPage
):
    """A page of :class:`KafkaMessage`, and the :class:`KafkaMessagesPage` response of its request."""


class KafkaReplicationListPage(
    SyncPage[KafkaHfReplicationResponse, KafkaHfReplicationsPage],
    KafkaHfReplicationsPage,
):
    """A page of :class:`KafkaHfReplicationResponse`, and the :class:`KafkaHfReplicationsPage` response of its request."""


class AsyncKafkaReplicationListPage(
    AsyncPage[KafkaHfReplicationResponse, KafkaHfReplicationsPage],
    KafkaHfReplicationsPage,
):
    """A page of :class:`KafkaHfReplicationResponse`, and the :class:`KafkaHfReplicationsPage` response of its request."""


class KafkaServicesListPage(
    SyncPage[KafkaHfServiceResponse, KafkaHfServicesPage], KafkaHfServicesPage
):
    """A page of :class:`KafkaHfServiceResponse`, and the :class:`KafkaHfServicesPage` response of its request."""


class AsyncKafkaServicesListPage(
    AsyncPage[KafkaHfServiceResponse, KafkaHfServicesPage], KafkaHfServicesPage
):
    """A page of :class:`KafkaHfServiceResponse`, and the :class:`KafkaHfServicesPage` response of its request."""


class KafkaTopicsLiveTopicsListPage(
    SyncPage[KafkaLiveTopic, KafkaLiveTopicsPage], KafkaLiveTopicsPage
):
    """A page of :class:`KafkaLiveTopic`, and the :class:`KafkaLiveTopicsPage` response of its request."""


class AsyncKafkaTopicsLiveTopicsListPage(
    AsyncPage[KafkaLiveTopic, KafkaLiveTopicsPage], KafkaLiveTopicsPage
):
    """A page of :class:`KafkaLiveTopic`, and the :class:`KafkaLiveTopicsPage` response of its request."""


class LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage(
    SyncPage[CreditLedgerLine, CreditLedgerResponse], CreditLedgerResponse
):
    """A page of :class:`CreditLedgerLine`, and the :class:`CreditLedgerResponse` response of its request."""


class AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage(
    AsyncPage[CreditLedgerLine, CreditLedgerResponse], CreditLedgerResponse
):
    """A page of :class:`CreditLedgerLine`, and the :class:`CreditLedgerResponse` response of its request."""


class ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage(
    SyncPage[ManagedPostgresqlBackupResponse, ManagedPostgresqlBackupsPage],
    ManagedPostgresqlBackupsPage,
):
    """A page of :class:`ManagedPostgresqlBackupResponse`, and the :class:`ManagedPostgresqlBackupsPage` response of its request."""


class AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage(
    AsyncPage[ManagedPostgresqlBackupResponse, ManagedPostgresqlBackupsPage],
    ManagedPostgresqlBackupsPage,
):
    """A page of :class:`ManagedPostgresqlBackupResponse`, and the :class:`ManagedPostgresqlBackupsPage` response of its request."""


class ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage(
    SyncPage[ManagedPostgresqlImportResponse, ManagedPostgresqlImportsPage],
    ManagedPostgresqlImportsPage,
):
    """A page of :class:`ManagedPostgresqlImportResponse`, and the :class:`ManagedPostgresqlImportsPage` response of its request."""


class AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage(
    AsyncPage[ManagedPostgresqlImportResponse, ManagedPostgresqlImportsPage],
    ManagedPostgresqlImportsPage,
):
    """A page of :class:`ManagedPostgresqlImportResponse`, and the :class:`ManagedPostgresqlImportsPage` response of its request."""


class ModelCatalogRetrievePage(
    SyncPage[CatalogModel, ModelCatalogResponse], ModelCatalogResponse
):
    """A page of :class:`CatalogModel`, and the :class:`ModelCatalogResponse` response of its request."""


class AsyncModelCatalogRetrievePage(
    AsyncPage[CatalogModel, ModelCatalogResponse], ModelCatalogResponse
):
    """A page of :class:`CatalogModel`, and the :class:`ModelCatalogResponse` response of its request."""


class MonitoringBifrostListEventsPage(
    SyncPage[BifrostEventDto, BifrostEventsResponse], BifrostEventsResponse
):
    """A page of :class:`BifrostEventDto`, and the :class:`BifrostEventsResponse` response of its request."""


class AsyncMonitoringBifrostListEventsPage(
    AsyncPage[BifrostEventDto, BifrostEventsResponse], BifrostEventsResponse
):
    """A page of :class:`BifrostEventDto`, and the :class:`BifrostEventsResponse` response of its request."""


class OntologyObjectTypesInstancesListPage(
    SyncPage[ObjectInstance, InstancePage], InstancePage
):
    """A page of :class:`ObjectInstance`, and the :class:`InstancePage` response of its request."""


class AsyncOntologyObjectTypesInstancesListPage(
    AsyncPage[ObjectInstance, InstancePage], InstancePage
):
    """A page of :class:`ObjectInstance`, and the :class:`InstancePage` response of its request."""


class OntologyObjectTypesInstancesRetrieveLinkPage(
    SyncPage[ObjectInstance, InstancePage], InstancePage
):
    """A page of :class:`ObjectInstance`, and the :class:`InstancePage` response of its request."""


class AsyncOntologyObjectTypesInstancesRetrieveLinkPage(
    AsyncPage[ObjectInstance, InstancePage], InstancePage
):
    """A page of :class:`ObjectInstance`, and the :class:`InstancePage` response of its request."""


class PetiteRequeteListHarborTinyQueryHistoryPage(
    SyncPage[QueryHistoryEntry, QueryHistoryPage], QueryHistoryPage
):
    """A page of :class:`QueryHistoryEntry`, and the :class:`QueryHistoryPage` response of its request."""


class AsyncPetiteRequeteListHarborTinyQueryHistoryPage(
    AsyncPage[QueryHistoryEntry, QueryHistoryPage], QueryHistoryPage
):
    """A page of :class:`QueryHistoryEntry`, and the :class:`QueryHistoryPage` response of its request."""


class PetiteRequeteListHarborTinyQueryQueriesPage(
    SyncPage[SavedQuery, SavedQueriesPage], SavedQueriesPage
):
    """A page of :class:`SavedQuery`, and the :class:`SavedQueriesPage` response of its request."""


class AsyncPetiteRequeteListHarborTinyQueryQueriesPage(
    AsyncPage[SavedQuery, SavedQueriesPage], SavedQueriesPage
):
    """A page of :class:`SavedQuery`, and the :class:`SavedQueriesPage` response of its request."""


class PipelinesListPage(SyncPage[PipelineResponseData, PipelinesPage], PipelinesPage):
    """A page of :class:`PipelineResponseData`, and the :class:`PipelinesPage` response of its request."""


class AsyncPipelinesListPage(
    AsyncPage[PipelineResponseData, PipelinesPage], PipelinesPage
):
    """A page of :class:`PipelineResponseData`, and the :class:`PipelinesPage` response of its request."""


class SecretsListPage(
    SyncPage[SecretMetadataResponse, ListSecretsResponse], ListSecretsResponse
):
    """A page of :class:`SecretMetadataResponse`, and the :class:`ListSecretsResponse` response of its request."""


class AsyncSecretsListPage(
    AsyncPage[SecretMetadataResponse, ListSecretsResponse], ListSecretsResponse
):
    """A page of :class:`SecretMetadataResponse`, and the :class:`ListSecretsResponse` response of its request."""


class StreamConnectorsListPage(
    SyncPage[StreamConnectorResponse, StreamConnectorsPage], StreamConnectorsPage
):
    """A page of :class:`StreamConnectorResponse`, and the :class:`StreamConnectorsPage` response of its request."""


class AsyncStreamConnectorsListPage(
    AsyncPage[StreamConnectorResponse, StreamConnectorsPage], StreamConnectorsPage
):
    """A page of :class:`StreamConnectorResponse`, and the :class:`StreamConnectorsPage` response of its request."""


class TagsListResourcesPage(
    SyncPage[TaggedResource, TaggedResourcesResponse], TaggedResourcesResponse
):
    """A page of :class:`TaggedResource`, and the :class:`TaggedResourcesResponse` response of its request."""


class AsyncTagsListResourcesPage(
    AsyncPage[TaggedResource, TaggedResourcesResponse], TaggedResourcesResponse
):
    """A page of :class:`TaggedResource`, and the :class:`TaggedResourcesResponse` response of its request."""


class ToolServersServersListCallsPage(
    SyncPage[McpServerCall, McpServerCallsView], McpServerCallsView
):
    """A page of :class:`McpServerCall`, and the :class:`McpServerCallsView` response of its request."""


class AsyncToolServersServersListCallsPage(
    AsyncPage[McpServerCall, McpServerCallsView], McpServerCallsView
):
    """A page of :class:`McpServerCall`, and the :class:`McpServerCallsView` response of its request."""


class VirtualMachineUsersListOrganizationVirtualMachineUsersPage(
    SyncPage[VirtualMachineUserResponse, VirtualMachineUsersPage],
    VirtualMachineUsersPage,
):
    """A page of :class:`VirtualMachineUserResponse`, and the :class:`VirtualMachineUsersPage` response of its request."""


class AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage(
    AsyncPage[VirtualMachineUserResponse, VirtualMachineUsersPage],
    VirtualMachineUsersPage,
):
    """A page of :class:`VirtualMachineUserResponse`, and the :class:`VirtualMachineUsersPage` response of its request."""


class VirtualMachinesListPage(
    SyncPage[VirtualMachineResponse, VirtualMachinesPage], VirtualMachinesPage
):
    """A page of :class:`VirtualMachineResponse`, and the :class:`VirtualMachinesPage` response of its request."""


class AsyncVirtualMachinesListPage(
    AsyncPage[VirtualMachineResponse, VirtualMachinesPage], VirtualMachinesPage
):
    """A page of :class:`VirtualMachineResponse`, and the :class:`VirtualMachinesPage` response of its request."""


class VolumesListPage(SyncPage[VolumeResponse, VolumesPage], VolumesPage):
    """A page of :class:`VolumeResponse`, and the :class:`VolumesPage` response of its request."""


class AsyncVolumesListPage(AsyncPage[VolumeResponse, VolumesPage], VolumesPage):
    """A page of :class:`VolumeResponse`, and the :class:`VolumesPage` response of its request."""
