// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ImageScanDetail;
import cloud.hyperfluid.models.MapBadge;
import cloud.hyperfluid.models.ObservedFlows;
import cloud.hyperfluid.models.OrgRescanRequestBody;
import cloud.hyperfluid.models.OrgWorkloadScanSettingsResponse;
import cloud.hyperfluid.models.OrganizationWorkloadView;
import cloud.hyperfluid.models.RescanResponse;
import cloud.hyperfluid.models.RestartRow;
import cloud.hyperfluid.models.SetOrgSettingsBody;
import cloud.hyperfluid.models.WorkloadDetail;
import cloud.hyperfluid.models.WorkloadKind;
import cloud.hyperfluid.models.WorkloadRow;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecurityAsync {
    private final WorkloadSecurity sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecurityAsync(WorkloadSecurity sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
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
     * The harbor-aggregate form of the per-workload observed-flow read (<code>
     * reads::declared_network_and_observed</code>) — same Hubble/VictoriaMetrics PromQL shape (
     * <code>flows::observed_flows_for_namespaces</code>, reusing <code>flows.rs</code>), summed
     * across every namespace the harbor's workloads currently run in (normally one — ADR-0031), and
     * the same <code>available:
     * false</code> degradation when Hubble metrics are absent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObservedFlows> listFlows(
            final UUID organizationId, final UUID harborId) {
        return listFlows(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The harbor-aggregate form of the per-workload observed-flow read (<code>
     * reads::declared_network_and_observed</code>) — same Hubble/VictoriaMetrics PromQL shape (
     * <code>flows::observed_flows_for_namespaces</code>, reusing <code>flows.rs</code>), summed
     * across every namespace the harbor's workloads currently run in (normally one — ADR-0031), and
     * the same <code>available:
     * false</code> degradation when Hubble metrics are absent.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObservedFlows> listFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListFlows(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<MapBadge>> listMapBadges(
            final UUID organizationId, final UUID harborId) {
        return listMapBadges(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<MapBadge>> listMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListMapBadges(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
     * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from VictoriaMetrics (
     * <code>increase(kube_pod_container_status_restarts_total{...}[window])</code>), namespace
     * values gated through <code>PromIdent</code> (the same injection guard every other PromQL
     * builder in this crate uses — see <code>flows.rs</code>'s module doc). <code>None</code> for
     * both windows when VictoriaMetrics is unreachable or the metric is absent — degrades, never
     * 500s. <code>?window=1h</code> or <code>?window=24h</code> runs only that one PromQL query,
     * leaving the other window <code>None</code> in every row (one backend round trip instead of
     * two). Any other value (including unset) keeps the original both-windows behaviour — <code>
     * window</code> NEVER reaches the PromQL string itself (that stays a hardcoded <code>"1h"
     * </code>/<code>"24h"</code> literal either way), only selects which of the two fixed queries
     * to skip, so this cannot become an injection vector.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId, final UUID harborId) {
        return listRestarts(
                organizationId,
                harborId,
                WorkloadSecurityListRestartsOptions.none(),
                RequestOptions.none());
    }

    /**
     * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
     * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from VictoriaMetrics (
     * <code>increase(kube_pod_container_status_restarts_total{...}[window])</code>), namespace
     * values gated through <code>PromIdent</code> (the same injection guard every other PromQL
     * builder in this crate uses — see <code>flows.rs</code>'s module doc). <code>None</code> for
     * both windows when VictoriaMetrics is unreachable or the metric is absent — degrades, never
     * 500s. <code>?window=1h</code> or <code>?window=24h</code> runs only that one PromQL query,
     * leaving the other window <code>None</code> in every row (one backend round trip instead of
     * two). Any other value (including unset) keeps the original both-windows behaviour — <code>
     * window</code> NEVER reaches the PromQL string itself (that stays a hardcoded <code>"1h"
     * </code>/<code>"24h"</code> literal either way), only selects which of the two fixed queries
     * to skip, so this cannot become an injection vector.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options) {
        return listRestarts(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
     * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from VictoriaMetrics (
     * <code>increase(kube_pod_container_status_restarts_total{...}[window])</code>), namespace
     * values gated through <code>PromIdent</code> (the same injection guard every other PromQL
     * builder in this crate uses — see <code>flows.rs</code>'s module doc). <code>None</code> for
     * both windows when VictoriaMetrics is unreachable or the metric is absent — degrades, never
     * 500s. <code>?window=1h</code> or <code>?window=24h</code> runs only that one PromQL query,
     * leaving the other window <code>None</code> in every row (one backend round trip instead of
     * two). Any other value (including unset) keeps the original both-windows behaviour — <code>
     * window</code> NEVER reaches the PromQL string itself (that stays a hardcoded <code>"1h"
     * </code>/<code>"24h"</code> literal either way), only selects which of the two fixed queries
     * to skip, so this cannot become an injection vector.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return listRestarts(
                organizationId,
                harborId,
                WorkloadSecurityListRestartsOptions.none(),
                requestOptions);
    }

    /**
     * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
     * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from VictoriaMetrics (
     * <code>increase(kube_pod_container_status_restarts_total{...}[window])</code>), namespace
     * values gated through <code>PromIdent</code> (the same injection guard every other PromQL
     * builder in this crate uses — see <code>flows.rs</code>'s module doc). <code>None</code> for
     * both windows when VictoriaMetrics is unreachable or the metric is absent — degrades, never
     * 500s. <code>?window=1h</code> or <code>?window=24h</code> runs only that one PromQL query,
     * leaving the other window <code>None</code> in every row (one backend round trip instead of
     * two). Any other value (including unset) keeps the original both-windows behaviour — <code>
     * window</code> NEVER reaches the PromQL string itself (that stays a hardcoded <code>"1h"
     * </code>/<code>"24h"</code> literal either way), only selects which of the two fixed queries
     * to skip, so this cannot become an injection vector.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRestarts(organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkloadRow>> listWorkloads(
            final UUID organizationId, final UUID harborId) {
        return listWorkloads(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkloadRow>> listWorkloads(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListWorkloads(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param namespace the {@code namespace} path parameter
     * @param kind the {@code kind} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkloadDetail> retrieveWorkload(
            final UUID organizationId,
            final UUID harborId,
            final String namespace,
            final WorkloadKind kind,
            final String name) {
        return retrieveWorkload(
                organizationId, harborId, namespace, kind, name, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param namespace the {@code namespace} path parameter
     * @param kind the {@code kind} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkloadDetail> retrieveWorkload(
            final UUID organizationId,
            final UUID harborId,
            final String namespace,
            final WorkloadKind kind,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveWorkload(
                        organizationId, harborId, namespace, kind, name, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ImageScanDetail> retrieveImage(
            final UUID organizationId, final String digest) {
        return retrieveImage(organizationId, digest, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ImageScanDetail> retrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveImage(organizationId, digest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationWorkloadView> retrieveOverview(final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationWorkloadView> retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<RescanResponse> rescan(
            final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
        return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RescanResponse> rescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> listSettings(
            final UUID organizationId) {
        return listSettings(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> listSettings(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListSettings(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> updateSettings(
            final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
        return updateSettings(organizationId, setOrgSettingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> updateSettings(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateSettings(organizationId, setOrgSettingsBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The harbor-aggregate form of the per-workload observed-flow read (<code>
         * reads::declared_network_and_observed</code>) — same Hubble/VictoriaMetrics PromQL shape (
         * <code>flows::observed_flows_for_namespaces</code>, reusing <code>flows.rs</code>), summed
         * across every namespace the harbor's workloads currently run in (normally one — ADR-0031),
         * and the same <code>available:
         * false</code> degradation when Hubble metrics are absent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObservedFlows>> listFlows(
                final UUID organizationId, final UUID harborId) {
            return listFlows(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The harbor-aggregate form of the per-workload observed-flow read (<code>
         * reads::declared_network_and_observed</code>) — same Hubble/VictoriaMetrics PromQL shape (
         * <code>flows::observed_flows_for_namespaces</code>, reusing <code>flows.rs</code>), summed
         * across every namespace the harbor's workloads currently run in (normally one — ADR-0031),
         * and the same <code>available:
         * false</code> degradation when Hubble metrics are absent.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObservedFlows>> listFlows(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListFlows(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MapBadge>>> listMapBadges(
                final UUID organizationId, final UUID harborId) {
            return listMapBadges(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MapBadge>>> listMapBadges(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListMapBadges(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
         * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from
         * VictoriaMetrics (<code>increase(kube_pod_container_status_restarts_total{...}[window])
         * </code>), namespace values gated through <code>PromIdent</code> (the same injection guard
         * every other PromQL builder in this crate uses — see <code>flows.rs</code>'s module doc).
         * <code>None</code> for both windows when VictoriaMetrics is unreachable or the metric is
         * absent — degrades, never 500s. <code>?window=1h</code> or <code>?window=24h</code> runs
         * only that one PromQL query, leaving the other window <code>None</code> in every row (one
         * backend round trip instead of two). Any other value (including unset) keeps the original
         * both-windows behaviour — <code>window</code> NEVER reaches the PromQL string itself (that
         * stays a hardcoded <code>"1h"</code>/<code>"24h"</code> literal either way), only selects
         * which of the two fixed queries to skip, so this cannot become an injection vector.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId, final UUID harborId) {
            return listRestarts(
                    organizationId,
                    harborId,
                    WorkloadSecurityListRestartsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
         * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from
         * VictoriaMetrics (<code>increase(kube_pod_container_status_restarts_total{...}[window])
         * </code>), namespace values gated through <code>PromIdent</code> (the same injection guard
         * every other PromQL builder in this crate uses — see <code>flows.rs</code>'s module doc).
         * <code>None</code> for both windows when VictoriaMetrics is unreachable or the metric is
         * absent — degrades, never 500s. <code>?window=1h</code> or <code>?window=24h</code> runs
         * only that one PromQL query, leaving the other window <code>None</code> in every row (one
         * backend round trip instead of two). Any other value (including unset) keeps the original
         * both-windows behaviour — <code>window</code> NEVER reaches the PromQL string itself (that
         * stays a hardcoded <code>"1h"</code>/<code>"24h"</code> literal either way), only selects
         * which of the two fixed queries to skip, so this cannot become an injection vector.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options) {
            return listRestarts(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
         * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from
         * VictoriaMetrics (<code>increase(kube_pod_container_status_restarts_total{...}[window])
         * </code>), namespace values gated through <code>PromIdent</code> (the same injection guard
         * every other PromQL builder in this crate uses — see <code>flows.rs</code>'s module doc).
         * <code>None</code> for both windows when VictoriaMetrics is unreachable or the metric is
         * absent — degrades, never 500s. <code>?window=1h</code> or <code>?window=24h</code> runs
         * only that one PromQL query, leaving the other window <code>None</code> in every row (one
         * backend round trip instead of two). Any other value (including unset) keeps the original
         * both-windows behaviour — <code>window</code> NEVER reaches the PromQL string itself (that
         * stays a hardcoded <code>"1h"</code>/<code>"24h"</code> literal either way), only selects
         * which of the two fixed queries to skip, so this cannot become an injection vector.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return listRestarts(
                    organizationId,
                    harborId,
                    WorkloadSecurityListRestartsOptions.none(),
                    requestOptions);
        }

        /**
         * <code>restart_count</code>/<code>last_termination_*</code> come from the latest inventory
         * snapshot; <code>restarts_1h</code>/<code>restarts_24h</code> are read from
         * VictoriaMetrics (<code>increase(kube_pod_container_status_restarts_total{...}[window])
         * </code>), namespace values gated through <code>PromIdent</code> (the same injection guard
         * every other PromQL builder in this crate uses — see <code>flows.rs</code>'s module doc).
         * <code>None</code> for both windows when VictoriaMetrics is unreachable or the metric is
         * absent — degrades, never 500s. <code>?window=1h</code> or <code>?window=24h</code> runs
         * only that one PromQL query, leaving the other window <code>None</code> in every row (one
         * backend round trip instead of two). Any other value (including unset) keeps the original
         * both-windows behaviour — <code>window</code> NEVER reaches the PromQL string itself (that
         * stays a hardcoded <code>"1h"</code>/<code>"24h"</code> literal either way), only selects
         * which of the two fixed queries to skip, so this cannot become an injection vector.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRestarts(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkloadRow>>> listWorkloads(
                final UUID organizationId, final UUID harborId) {
            return listWorkloads(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkloadRow>>> listWorkloads(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListWorkloads(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param namespace the {@code namespace} path parameter
         * @param kind the {@code kind} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkloadDetail>> retrieveWorkload(
                final UUID organizationId,
                final UUID harborId,
                final String namespace,
                final WorkloadKind kind,
                final String name) {
            return retrieveWorkload(
                    organizationId, harborId, namespace, kind, name, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param namespace the {@code namespace} path parameter
         * @param kind the {@code kind} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkloadDetail>> retrieveWorkload(
                final UUID organizationId,
                final UUID harborId,
                final String namespace,
                final WorkloadKind kind,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveWorkload(
                            organizationId, harborId, namespace, kind, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScanDetail>> retrieveImage(
                final UUID organizationId, final String digest) {
            return retrieveImage(organizationId, digest, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScanDetail>> retrieveImage(
                final UUID organizationId,
                final String digest,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveImage(organizationId, digest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationWorkloadView>> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationWorkloadView>> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RescanResponse>> rescan(
                final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
            return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RescanResponse>> rescan(
                final UUID organizationId,
                final OrgRescanRequestBody orgRescanRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> listSettings(
                final UUID organizationId) {
            return listSettings(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> listSettings(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListSettings(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> updateSettings(
                final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
            return updateSettings(organizationId, setOrgSettingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> updateSettings(
                final UUID organizationId,
                final SetOrgSettingsBody setOrgSettingsBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateSettings(organizationId, setOrgSettingsBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
