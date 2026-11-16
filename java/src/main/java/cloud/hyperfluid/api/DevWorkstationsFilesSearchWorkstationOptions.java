// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code searchWorkstation}, immutable: build them with {@link #builder()}.
 */
public final class DevWorkstationsFilesSearchWorkstationOptions {
    private final String repo;
    private final Boolean regex;
    private final Boolean caseSensitive;
    private final Boolean wholeWord;
    private final String include;
    private final String exclude;
    private final Integer limit;

    private DevWorkstationsFilesSearchWorkstationOptions(Builder builder) {
        this.repo = builder.repo;
        this.regex = builder.regex;
        this.caseSensitive = builder.caseSensitive;
        this.wholeWord = builder.wholeWord;
        this.include = builder.include;
        this.exclude = builder.exclude;
        this.limit = builder.limit;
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
    public static DevWorkstationsFilesSearchWorkstationOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.repo = repo;
        builder.regex = regex;
        builder.caseSensitive = caseSensitive;
        builder.wholeWord = wholeWord;
        builder.include = include;
        builder.exclude = exclude;
        builder.limit = limit;
        return builder;
    }

    /**
     * Clone directory of the repository to search, as returned by <code>
     * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary one.
     *
     * @return the value, empty when unset
     */
    public Optional<String> repo() {
        return Optional.ofNullable(repo);
    }

    /**
     * Read <code>q</code> as an extended regular expression (POSIX ERE). Back-references (<code>
     * &#92;1</code>-<code>&#92;9</code>) are refused.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> regex() {
        return Optional.ofNullable(regex);
    }

    /**
     * Match the case exactly. Off by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> caseSensitive() {
        return Optional.ofNullable(caseSensitive);
    }

    /**
     * Match whole words only.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> wholeWord() {
        return Optional.ofNullable(wholeWord);
    }

    /**
     * Comma-separated globs a file must match to be searched (at most 8, 128 characters each). A
     * glob without <code>/</code> matches at any depth, one ending in <code>/</code> the whole
     * folder: <code>*.ts</code>, <code>src/</code>, <code>src/**&#47;*.rs</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> include() {
        return Optional.ofNullable(include);
    }

    /**
     * Comma-separated globs of files to leave out, same rules as <code>include</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> exclude() {
        return Optional.ofNullable(exclude);
    }

    /**
     * Most matches to return: 500 by default, 2000 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsFilesSearchWorkstationOptions that =
                (DevWorkstationsFilesSearchWorkstationOptions) o;
        return Objects.equals(repo, that.repo)
                && Objects.equals(regex, that.regex)
                && Objects.equals(caseSensitive, that.caseSensitive)
                && Objects.equals(wholeWord, that.wholeWord)
                && Objects.equals(include, that.include)
                && Objects.equals(exclude, that.exclude)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo, regex, caseSensitive, wholeWord, include, exclude, limit);
    }

    @Override
    public String toString() {
        return "DevWorkstationsFilesSearchWorkstationOptions{"
                + "repo="
                + repo
                + ", regex="
                + regex
                + ", caseSensitive="
                + caseSensitive
                + ", wholeWord="
                + wholeWord
                + ", include="
                + include
                + ", exclude="
                + exclude
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link DevWorkstationsFilesSearchWorkstationOptions}. */
    public static final class Builder {
        private String repo;
        private Boolean regex;
        private Boolean caseSensitive;
        private Boolean wholeWord;
        private String include;
        private String exclude;
        private Integer limit;

        private Builder() {}

        /**
         * Clone directory of the repository to search, as returned by <code>
         * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary one.
         *
         * @param repo the value, null to leave it out
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * Read <code>q</code> as an extended regular expression (POSIX ERE). Back-references (
         * <code>&#92;1</code>-<code>&#92;9</code>) are refused.
         *
         * @param regex the value, null to leave it out
         * @return this builder
         */
        public Builder regex(Boolean regex) {
            this.regex = regex;
            return this;
        }

        /**
         * Match the case exactly. Off by default.
         *
         * @param caseSensitive the value, null to leave it out
         * @return this builder
         */
        public Builder caseSensitive(Boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }

        /**
         * Match whole words only.
         *
         * @param wholeWord the value, null to leave it out
         * @return this builder
         */
        public Builder wholeWord(Boolean wholeWord) {
            this.wholeWord = wholeWord;
            return this;
        }

        /**
         * Comma-separated globs a file must match to be searched (at most 8, 128 characters each).
         * A glob without <code>/</code> matches at any depth, one ending in <code>/</code> the
         * whole folder: <code>*.ts</code>, <code>src/</code>, <code>src/**&#47;*.rs</code>.
         *
         * @param include the value, null to leave it out
         * @return this builder
         */
        public Builder include(String include) {
            this.include = include;
            return this;
        }

        /**
         * Comma-separated globs of files to leave out, same rules as <code>include</code>.
         *
         * @param exclude the value, null to leave it out
         * @return this builder
         */
        public Builder exclude(String exclude) {
            this.exclude = exclude;
            return this;
        }

        /**
         * Most matches to return: 500 by default, 2000 at most.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsFilesSearchWorkstationOptions build() {
            return new DevWorkstationsFilesSearchWorkstationOptions(this);
        }
    }
}
