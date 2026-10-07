// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class WorkloadSecurity {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecurity(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public ObservedFlows listFlows(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public ObservedFlows listFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListFlows(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObservedFlows> exchangeListFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/flows")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ObservedFlows.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<MapBadge> listMapBadges(final UUID organizationId, final UUID harborId) {
        return listMapBadges(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<MapBadge> listMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListMapBadges(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<MapBadge>> exchangeListMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/map-badges")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<MapBadge>>() {});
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListRestarts(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RestartRow>> exchangeListRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/restarts");
        String value1 = options.window().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("window", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<RestartRow>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<WorkloadRow> listWorkloads(final UUID organizationId, final UUID harborId) {
        return listWorkloads(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkloadRow> listWorkloads(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListWorkloads(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkloadRow>> exchangeListWorkloads(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/workloads")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkloadRow>>() {});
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
     * @return the response body
     */
    public WorkloadDetail retrieveWorkload(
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
     * @return the response body
     */
    public WorkloadDetail retrieveWorkload(
            final UUID organizationId,
            final UUID harborId,
            final String namespace,
            final WorkloadKind kind,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrieveWorkload(
                        organizationId, harborId, namespace, kind, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<WorkloadDetail> exchangeRetrieveWorkload(
            final UUID organizationId,
            final UUID harborId,
            final String namespace,
            final WorkloadKind kind,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/workloads")
                        .addPathSegment(Utils.pathSegment("namespace", namespace))
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kind",
                                        Utils.encodePathParam("kind", kind, "simple", false)))
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(WorkloadDetail.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @return the response body
     */
    public ImageScanDetail retrieveImage(final UUID organizationId, final String digest) {
        return retrieveImage(organizationId, digest, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScanDetail retrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        return exchangeRetrieveImage(organizationId, digest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ImageScanDetail> exchangeRetrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(digest, "digest");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/images")
                        .addPathSegment(Utils.pathSegment("digest", digest))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ImageScanDetail.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrganizationWorkloadView retrieveOverview(final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationWorkloadView retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOverview(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrganizationWorkloadView> exchangeRetrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/overview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrganizationWorkloadView.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @return the response body
     */
    public RescanResponse rescan(
            final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
        return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RescanResponse rescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        return exchangeRescan(organizationId, orgRescanRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RescanResponse> exchangeRescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(orgRescanRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/rescan")
                        .build();
        return client.call("POST", url)
                .json(orgRescanRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "429", "500")
                .options(requestOptions)
                .returning(RescanResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse listSettings(final UUID organizationId) {
        return listSettings(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse listSettings(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListSettings(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgWorkloadScanSettingsResponse> exchangeListSettings(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrgWorkloadScanSettingsResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse updateSettings(
            final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
        return updateSettings(organizationId, setOrgSettingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgWorkloadScanSettingsResponse updateSettings(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateSettings(organizationId, setOrgSettingsBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgWorkloadScanSettingsResponse> exchangeUpdateSettings(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setOrgSettingsBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/settings")
                        .build();
        return client.call("PUT", url)
                .json(setOrgSettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(OrgWorkloadScanSettingsResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ObservedFlows> listFlows(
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
         * @return the status, headers and body
         */
        public ApiResponse<ObservedFlows> listFlows(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListFlows(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<MapBadge>> listMapBadges(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<MapBadge>> listMapBadges(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListMapBadges(organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListRestarts(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkloadRow>> listWorkloads(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkloadRow>> listWorkloads(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListWorkloads(organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkloadDetail> retrieveWorkload(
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkloadDetail> retrieveWorkload(
                final UUID organizationId,
                final UUID harborId,
                final String namespace,
                final WorkloadKind kind,
                final String name,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRetrieveWorkload(
                            organizationId, harborId, namespace, kind, name, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ImageScanDetail> retrieveImage(
                final UUID organizationId, final String digest) {
            return retrieveImage(organizationId, digest, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScanDetail> retrieveImage(
                final UUID organizationId,
                final String digest,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRetrieveImage(organizationId, digest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationWorkloadView> retrieveOverview(final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationWorkloadView> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRetrieveOverview(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<RescanResponse> rescan(
                final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
            return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RescanResponse> rescan(
                final UUID organizationId,
                final OrgRescanRequestBody orgRescanRequestBody,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> listSettings(
                final UUID organizationId) {
            return listSettings(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> listSettings(
                final UUID organizationId, final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListSettings(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> updateSettings(
                final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
            return updateSettings(organizationId, setOrgSettingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgWorkloadScanSettingsResponse> updateSettings(
                final UUID organizationId,
                final SetOrgSettingsBody setOrgSettingsBody,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeUpdateSettings(organizationId, setOrgSettingsBody, requestOptions)
                    .sendRaw();
        }
    }
}
