// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code code} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Code {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final CodeProfiles profiles;

    private final CodeSessions sessions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Code(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.profiles = new CodeProfiles(client);

        this.sessions = new CodeSessions(client);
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
     * The {@code profiles} operations.
     *
     * @return the operations
     */
    public CodeProfiles profiles() {
        return profiles;
    }

    /**
     * The {@code sessions} operations.
     *
     * @return the operations
     */
    public CodeSessions sessions() {
        return sessions;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code profiles} operations.
         *
         * @return the operations
         */
        public CodeProfiles.WithRawResponse profiles() {
            return Code.this.profiles.withRawResponse();
        }

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public CodeSessions.WithRawResponse sessions() {
            return Code.this.sessions.withRawResponse();
        }
    }
}
