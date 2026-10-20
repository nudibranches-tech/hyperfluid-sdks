// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertablePanelDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alert_rules} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AlertRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AlertRulesRules rules;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertRules(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.rules = new AlertRulesRules(client);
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
     * The {@code rules} operations.
     *
     * @return the operations
     */
    public AlertRulesRules rules() {
        return rules;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AlertablePanelDto> listOrganizationAlertingAlertablePanels(
            final UUID organizationId) {
        return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AlertablePanelDto> listOrganizationAlertingAlertablePanels(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingAlertablePanels(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<AlertablePanelDto>>
            exchangeListOrganizationAlertingAlertablePanels(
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
                        .addPathSegments("alerting/alertable-panels")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AlertablePanelDto>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code rules} operations.
         *
         * @return the operations
         */
        public AlertRulesRules.WithRawResponse rules() {
            return AlertRules.this.rules.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
                final UUID organizationId) {
            return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertRules.this
                    .exchangeListOrganizationAlertingAlertablePanels(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
