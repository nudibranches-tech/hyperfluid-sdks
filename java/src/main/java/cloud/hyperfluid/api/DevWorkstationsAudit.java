// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DevWorkstationAuditStatus;
import cloud.hyperfluid.models.DevWorkstationTranscriptEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_audit} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAudit {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAudit(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/audit}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DevWorkstationAuditStatus retrieveDevWorkstationAudit(final UUID id) {
        return retrieveDevWorkstationAudit(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationAuditStatus retrieveDevWorkstationAudit(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationAudit(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationAuditStatus> exchangeRetrieveDevWorkstationAudit(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("audit")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DevWorkstationAuditStatus.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<DevWorkstationTranscriptEntry> listDevWorkstationAuditTranscript(final UUID id) {
        return listDevWorkstationAuditTranscript(
                id,
                DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DevWorkstationTranscriptEntry> listDevWorkstationAuditTranscript(
            final UUID id,
            final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options) {
        return listDevWorkstationAuditTranscript(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DevWorkstationTranscriptEntry> listDevWorkstationAuditTranscript(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAuditTranscript(
                id,
                DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/audit/transcript}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DevWorkstationTranscriptEntry> listDevWorkstationAuditTranscript(
            final UUID id,
            final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAuditTranscript(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DevWorkstationTranscriptEntry>>
            exchangeListDevWorkstationAuditTranscript(
                    final UUID id,
                    final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("audit/transcript");
        UUID value1 = options.actor().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("actor", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.startDate().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("start_date", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.endDate().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("end_date", Utils.serializeQueryParam(value3));
        }
        Long value4 = options.page().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value4));
        }
        Long value5 = options.limit().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<DevWorkstationTranscriptEntry>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/audit}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationAuditStatus> retrieveDevWorkstationAudit(final UUID id) {
            return retrieveDevWorkstationAudit(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationAuditStatus> retrieveDevWorkstationAudit(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAudit.this
                    .exchangeRetrieveDevWorkstationAudit(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
                final UUID id) {
            return listDevWorkstationAuditTranscript(
                    id,
                    DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
                final UUID id,
                final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options) {
            return listDevWorkstationAuditTranscript(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAuditTranscript(
                    id,
                    DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/audit/transcript}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DevWorkstationTranscriptEntry>> listDevWorkstationAuditTranscript(
                final UUID id,
                final DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAudit.this
                    .exchangeListDevWorkstationAuditTranscript(id, options, requestOptions)
                    .sendRaw();
        }
    }
}
