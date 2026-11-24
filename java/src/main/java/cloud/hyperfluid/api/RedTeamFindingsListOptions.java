// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.RedTeamTriageState;
import cloud.hyperfluid.models.Verdict;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class RedTeamFindingsListOptions {
    private final UUID repositoryId;
    private final Verdict verdict;
    private final RedTeamTriageState triageState;

    private RedTeamFindingsListOptions(Builder builder) {
        this.repositoryId = builder.repositoryId;
        this.verdict = builder.verdict;
        this.triageState = builder.triageState;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static RedTeamFindingsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.repositoryId = repositoryId;
        builder.verdict = verdict;
        builder.triageState = triageState;
        return builder;
    }

    /**
     * The {@code repository_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> repositoryId() {
        return Optional.ofNullable(repositoryId);
    }

    /**
     * The {@code verdict} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Verdict> verdict() {
        return Optional.ofNullable(verdict);
    }

    /**
     * The {@code triage_state} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<RedTeamTriageState> triageState() {
        return Optional.ofNullable(triageState);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RedTeamFindingsListOptions that = (RedTeamFindingsListOptions) o;
        return Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(triageState, that.triageState);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repositoryId, verdict, triageState);
    }

    @Override
    public String toString() {
        return "RedTeamFindingsListOptions{"
                + "repositoryId="
                + repositoryId
                + ", verdict="
                + verdict
                + ", triageState="
                + triageState
                + "}";
    }

    /** Builds {@link RedTeamFindingsListOptions}. */
    public static final class Builder {
        private UUID repositoryId;
        private Verdict verdict;
        private RedTeamTriageState triageState;

        private Builder() {}

        /**
         * The {@code repository_id} parameter.
         *
         * @param repositoryId the value, null to leave it out
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code verdict} parameter.
         *
         * @param verdict the value, null to leave it out
         * @return this builder
         */
        public Builder verdict(Verdict verdict) {
            this.verdict = verdict;
            return this;
        }

        /**
         * The {@code triage_state} parameter.
         *
         * @param triageState the value, null to leave it out
         * @return this builder
         */
        public Builder triageState(RedTeamTriageState triageState) {
            this.triageState = triageState;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public RedTeamFindingsListOptions build() {
            return new RedTeamFindingsListOptions(this);
        }
    }
}
