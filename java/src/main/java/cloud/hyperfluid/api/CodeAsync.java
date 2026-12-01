// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code code} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class CodeAsync {
    private final Code sync;
    private final WithRawResponse withRawResponse;

    private final CodeProfilesAsync profiles;

    private final CodeSessionsAsync sessions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeAsync(Code sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.profiles = new CodeProfilesAsync(sync.profiles());

        this.sessions = new CodeSessionsAsync(sync.sessions());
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
    public CodeProfilesAsync profiles() {
        return profiles;
    }

    /**
     * The {@code sessions} operations.
     *
     * @return the operations
     */
    public CodeSessionsAsync sessions() {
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
        public CodeProfilesAsync.WithRawResponse profiles() {
            return CodeAsync.this.profiles.withRawResponse();
        }

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public CodeSessionsAsync.WithRawResponse sessions() {
            return CodeAsync.this.sessions.withRawResponse();
        }
    }
}
