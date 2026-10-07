// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listDevScmRepositories}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsScmListDevScmRepositoriesOptions {
    private final String q;

    private DevWorkstationsScmListDevScmRepositoriesOptions(Builder builder) {
        this.q = builder.q;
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
    public static DevWorkstationsScmListDevScmRepositoriesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.q = q;
        return builder;
    }

    /**
     * Case-insensitive substring filter. A repository matches on its <code>full_name</code>, and on
     * GitLab also on its display name, which the path is only a slug of (<code>Billing Service
     * </code> lives at <code>acme/billing-service</code>).
     *
     * <p>The forge sees it: GitLab searches its whole project list server-side, and GitHub — whose
     * listing is affiliation-scoped and has no server-side search that keeps that scope — is walked
     * page by page until the matches are found. Without that, a needle applied only to the first
     * 100 rows answered "no matches" for any repository outside the 100 most recently active ones,
     * and the picker is a closed list with no way to type the path in by hand.
     *
     * @return the value, empty when unset
     */
    public Optional<String> q() {
        return Optional.ofNullable(q);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsScmListDevScmRepositoriesOptions that =
                (DevWorkstationsScmListDevScmRepositoriesOptions) o;
        return Objects.equals(q, that.q);
    }

    @Override
    public int hashCode() {
        return Objects.hash(q);
    }

    @Override
    public String toString() {
        return "DevWorkstationsScmListDevScmRepositoriesOptions{" + "q=" + q + "}";
    }

    /** Builds {@link DevWorkstationsScmListDevScmRepositoriesOptions}. */
    public static final class Builder {
        private String q;

        private Builder() {}

        /**
         * Case-insensitive substring filter. A repository matches on its <code>full_name</code>,
         * and on GitLab also on its display name, which the path is only a slug of (<code>
         * Billing Service</code> lives at <code>acme/billing-service</code>).
         *
         * <p>The forge sees it: GitLab searches its whole project list server-side, and GitHub —
         * whose listing is affiliation-scoped and has no server-side search that keeps that scope —
         * is walked page by page until the matches are found. Without that, a needle applied only
         * to the first 100 rows answered "no matches" for any repository outside the 100 most
         * recently active ones, and the picker is a closed list with no way to type the path in by
         * hand.
         *
         * @param q the value, null to leave it out
         * @return this builder
         */
        public Builder q(String q) {
            this.q = q;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsScmListDevScmRepositoriesOptions build() {
            return new DevWorkstationsScmListDevScmRepositoriesOptions(this);
        }
    }
}
