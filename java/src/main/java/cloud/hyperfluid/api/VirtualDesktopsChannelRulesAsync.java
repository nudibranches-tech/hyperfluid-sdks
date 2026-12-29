// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PutVirtualDesktopChannelRulesBody;
import cloud.hyperfluid.models.VirtualDesktopChannelRulesResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_desktops.channel_rules} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualDesktopsChannelRulesAsync {
    private final VirtualDesktopsChannelRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualDesktopsChannelRulesAsync(VirtualDesktopsChannelRules sync) {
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
     * The organization's rule on the session channels of its virtual desktops.
     *
     * <p>Returns the stored rule (no rights when the organization never set one: nothing is
     * allowed), the ceiling of the installation and the platform for this organization, and the
     * effective rights and limits within it. Each desktop (its flags) and its host may narrow them
     * further. <code>updated_by</code> is only there for a caller who may change the rule (<code>
     * organization:update</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualDesktopChannelRulesResponse> list(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<VirtualDesktopChannelRulesResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<VirtualDesktopChannelRulesResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<VirtualDesktopChannelRulesResponse> update(
            final UUID organizationId,
            final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, putVirtualDesktopChannelRulesBody, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualDesktopChannelRulesResponse>> list(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualDesktopChannelRulesResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualDesktopChannelRulesResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualDesktopChannelRulesResponse>> update(
                final UUID organizationId,
                final PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, putVirtualDesktopChannelRulesBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
