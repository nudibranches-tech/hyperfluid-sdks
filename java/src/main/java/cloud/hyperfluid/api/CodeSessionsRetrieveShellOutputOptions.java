// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveShellOutput}, immutable: build them with {@link
 * #builder()}.
 */
public final class CodeSessionsRetrieveShellOutputOptions {
    private final Long cursor;

    private CodeSessionsRetrieveShellOutputOptions(Builder builder) {
        this.cursor = builder.cursor;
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
    public static CodeSessionsRetrieveShellOutputOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.cursor = cursor;
        return builder;
    }

    /**
     * Read what was printed since: the <code>cursor</code> of the previous read. Absent = from the
     * start.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> cursor() {
        return Optional.ofNullable(cursor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeSessionsRetrieveShellOutputOptions that = (CodeSessionsRetrieveShellOutputOptions) o;
        return Objects.equals(cursor, that.cursor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cursor);
    }

    @Override
    public String toString() {
        return "CodeSessionsRetrieveShellOutputOptions{" + "cursor=" + cursor + "}";
    }

    /** Builds {@link CodeSessionsRetrieveShellOutputOptions}. */
    public static final class Builder {
        private Long cursor;

        private Builder() {}

        /**
         * Read what was printed since: the <code>cursor</code> of the previous read. Absent = from
         * the start.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CodeSessionsRetrieveShellOutputOptions build() {
            return new CodeSessionsRetrieveShellOutputOptions(this);
        }
    }
}
