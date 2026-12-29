// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PutVirtualDesktopChannelRulesBody;
import cloud.hyperfluid.models.VirtualDesktopChannelRulesResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code virtual_desktops.channel_rules} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class VirtualDesktopsChannelRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualDesktopsChannelRules(HyperfluidHttpClient client) {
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
     * The organization's rule on the session channels of its virtual desktops.
     *
     * <p>Returns the stored rule (no rights when the organization never set one: nothing is
     * allowed), the ceiling of the installation and the platform for this organization, and the
     * effective rights and limits within it. Each desktop (its flags) and its host may narrow them
     * further. <code>updated_by</code> is only there for a caller who may change the rule (<code>
     * organization:update</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public VirtualDesktopChannelRulesResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * The organization's rule on the session channels of its virtual desktops.
     *
     * <p>Returns the stored rule (no rights when the organization never set one: nothing is
     * allowed), the ceiling of the installation and the platform for this organization, and the
     * effective rights and limits within it. Each desktop (its flags) and its host may narrow them
     * further. <code>updated_by</code> is only there for a caller who may change the rule (<code>
     * organization:update</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualDesktopChannelRulesResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VirtualDesktopChannelRulesResponse> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("virtual-desktops/channel-rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(VirtualDesktopChannelRulesResponse.class);
    }

    /**
     * Replaces the organization's rule on the session channels of its virtual desktops.
     *
     * <p>Rights are grant names, direction by direction (<code>clipboard_to_host</code> is the
     * user's paste into the desktop, <code>clipboard_from_host</code> the desktop's text leaving
     * it…); <code>drive_from_host</code> needs <code>drive_to_host</code>. A right or a limit above
     * the ceiling of the installation or the platform is refused with the layer that closes it. The
     * body carries the <code>revision</code> the form was loaded with (0 when the organization had
     * no rule): when the rule changed since, nothing is saved and the answer is <code>409</code>
     * <code>CHANNEL_RULE_CHANGED</code>, so that a form opened earlier never puts back a right
     * another administrator turned off. The change is audited (<code>virtual_desktop_channel_rules
     * </code>, before and after) before it is stored, and refused when the audit pipeline cannot
     * take it in <code>failClosed</code> mode. New sessions get the rule; a right turned off
     * reaches running sessions at their next renewal, within about two minutes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putVirtualDesktopChannelRulesBody the request body
     * @return the response body
     */
    public VirtualDesktopChannelRulesResponse update(
            final UUID organizationId,
            final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody) {
        return update(organizationId, putVirtualDesktopChannelRulesBody, RequestOptions.none());
    }

    /**
     * Replaces the organization's rule on the session channels of its virtual desktops.
     *
     * <p>Rights are grant names, direction by direction (<code>clipboard_to_host</code> is the
     * user's paste into the desktop, <code>clipboard_from_host</code> the desktop's text leaving
     * it…); <code>drive_from_host</code> needs <code>drive_to_host</code>. A right or a limit above
     * the ceiling of the installation or the platform is refused with the layer that closes it. The
     * body carries the <code>revision</code> the form was loaded with (0 when the organization had
     * no rule): when the rule changed since, nothing is saved and the answer is <code>409</code>
     * <code>CHANNEL_RULE_CHANGED</code>, so that a form opened earlier never puts back a right
     * another administrator turned off. The change is audited (<code>virtual_desktop_channel_rules
     * </code>, before and after) before it is stored, and refused when the audit pipeline cannot
     * take it in <code>failClosed</code> mode. New sessions get the rule; a right turned off
     * reaches running sessions at their next renewal, within about two minutes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putVirtualDesktopChannelRulesBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualDesktopChannelRulesResponse update(
            final UUID organizationId,
            final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, putVirtualDesktopChannelRulesBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualDesktopChannelRulesResponse> exchangeUpdate(
            final UUID organizationId,
            final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(putVirtualDesktopChannelRulesBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("virtual-desktops/channel-rules")
                        .build();
        return client.call("PUT", url)
                .json(putVirtualDesktopChannelRulesBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(VirtualDesktopChannelRulesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The organization's rule on the session channels of its virtual desktops.
         *
         * <p>Returns the stored rule (no rights when the organization never set one: nothing is
         * allowed), the ceiling of the installation and the platform for this organization, and the
         * effective rights and limits within it. Each desktop (its flags) and its host may narrow
         * them further. <code>updated_by</code> is only there for a caller who may change the rule
         * (<code>organization:update</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualDesktopChannelRulesResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * The organization's rule on the session channels of its virtual desktops.
         *
         * <p>Returns the stored rule (no rights when the organization never set one: nothing is
         * allowed), the ceiling of the installation and the platform for this organization, and the
         * effective rights and limits within it. Each desktop (its flags) and its host may narrow
         * them further. <code>updated_by</code> is only there for a caller who may change the rule
         * (<code>organization:update</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualDesktopChannelRulesResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return VirtualDesktopsChannelRules.this
                    .exchangeList(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Replaces the organization's rule on the session channels of its virtual desktops.
         *
         * <p>Rights are grant names, direction by direction (<code>clipboard_to_host</code> is the
         * user's paste into the desktop, <code>clipboard_from_host</code> the desktop's text
         * leaving it…); <code>drive_from_host</code> needs <code>drive_to_host</code>. A right or a
         * limit above the ceiling of the installation or the platform is refused with the layer
         * that closes it. The body carries the <code>revision</code> the form was loaded with (0
         * when the organization had no rule): when the rule changed since, nothing is saved and the
         * answer is <code>409</code> <code>CHANNEL_RULE_CHANGED</code>, so that a form opened
         * earlier never puts back a right another administrator turned off. The change is audited (
         * <code>virtual_desktop_channel_rules</code>, before and after) before it is stored, and
         * refused when the audit pipeline cannot take it in <code>failClosed</code> mode. New
         * sessions get the rule; a right turned off reaches running sessions at their next renewal,
         * within about two minutes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putVirtualDesktopChannelRulesBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VirtualDesktopChannelRulesResponse> update(
                final UUID organizationId,
                final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody) {
            return update(organizationId, putVirtualDesktopChannelRulesBody, RequestOptions.none());
        }

        /**
         * Replaces the organization's rule on the session channels of its virtual desktops.
         *
         * <p>Rights are grant names, direction by direction (<code>clipboard_to_host</code> is the
         * user's paste into the desktop, <code>clipboard_from_host</code> the desktop's text
         * leaving it…); <code>drive_from_host</code> needs <code>drive_to_host</code>. A right or a
         * limit above the ceiling of the installation or the platform is refused with the layer
         * that closes it. The body carries the <code>revision</code> the form was loaded with (0
         * when the organization had no rule): when the rule changed since, nothing is saved and the
         * answer is <code>409</code> <code>CHANNEL_RULE_CHANGED</code>, so that a form opened
         * earlier never puts back a right another administrator turned off. The change is audited (
         * <code>virtual_desktop_channel_rules</code>, before and after) before it is stored, and
         * refused when the audit pipeline cannot take it in <code>failClosed</code> mode. New
         * sessions get the rule; a right turned off reaches running sessions at their next renewal,
         * within about two minutes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putVirtualDesktopChannelRulesBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualDesktopChannelRulesResponse> update(
                final UUID organizationId,
                final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
                final RequestOptions requestOptions) {
            return VirtualDesktopsChannelRules.this
                    .exchangeUpdate(
                            organizationId, putVirtualDesktopChannelRulesBody, requestOptions)
                    .sendRaw();
        }
    }
}
